package com.alyshapursley.punctuowlity;

import android.Manifest;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.webkit.JavascriptInterface;
import org.json.JSONArray;
import org.json.JSONObject;
import java.text.SimpleDateFormat;
import java.util.Locale;

/** Native persistence and permission adapter for the bundled application interface. */
public final class NativeBridge {
    private final ProjectContentActivity activity;
    private final DatabaseHelper db;
    private final SharedPreferences preferences;

    NativeBridge(ProjectContentActivity activity) {
        this.activity = activity;
        db = new DatabaseHelper(activity);
        preferences = activity.getSharedPreferences(SmsReminderReceiver.PREFERENCES_NAME, 0);
    }
    private String username() {
        return LoginActivity.hasValidSession(activity) ? preferences.getString(LoginActivity.CURRENT_USERNAME, "") : "";
    }
    private int owner() { return db.getUserId(username()); }
    private boolean valid(String first, String last, String email, String phone, String user) {
        return !first.trim().isEmpty() && !last.trim().isEmpty() && !user.trim().isEmpty()
                && android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
                && (phone.isEmpty() || phone.matches("[+0-9() .\\-/]+"));
    }
    private void startSession(String user) {
        if (!user.equals(preferences.getString(LoginActivity.CURRENT_USERNAME, ""))) {
            preferences.edit().putBoolean(SmsReminderReceiver.SMS_ENABLED, false)
                    .putBoolean(SmsReminderReceiver.SMS_PREFERENCE_SET, false).apply();
        }
        String[] profile = db.getUserProfile(user);
        preferences.edit().putBoolean(LoginActivity.IS_LOGGED_IN, true)
                .putLong(LoginActivity.LOGIN_AT_MILLIS, System.currentTimeMillis())
                .putString(LoginActivity.CURRENT_USERNAME, user)
                .putString(SmsReminderReceiver.SMS_PHONE_NUMBER, profile == null ? "" : profile[3]).apply();
    }
    @JavascriptInterface public synchronized boolean login(String identity, String password) {
        long now = System.currentTimeMillis();
        if (preferences.getLong("login_locked_until", 0) > now) return false;
        String user = db.resolveIdentity(identity);
        if (user == null || !db.checkUser(user, password)) {
            int failed = preferences.getInt("failed_login_attempts", 0) + 1;
            preferences.edit().putInt("failed_login_attempts", failed >= 5 ? 0 : failed)
                    .putLong("login_locked_until", failed >= 5 ? now + 60000 : 0).apply();
            return false;
        }
        preferences.edit().remove("failed_login_attempts").remove("login_locked_until").apply();
        startSession(user);
        return true;
    }
    @JavascriptInterface public synchronized boolean signup(String first, String last, String email, String phone, String user, String password) {
        if (!valid(first,last,email,phone,user) || password.length() < 8 || !db.insertUser(first,last,email,phone,user,password)) return false;
        startSession(user);
        return true;
    }
    @JavascriptInterface public synchronized void logout() {
        preferences.edit().putBoolean(LoginActivity.IS_LOGGED_IN,false)
                .putBoolean(SmsReminderReceiver.SMS_ENABLED,false)
                .putBoolean(SmsReminderReceiver.SMS_PREFERENCE_SET,false)
                .remove(LoginActivity.CURRENT_USERNAME).remove(LoginActivity.LOGIN_AT_MILLIS)
                .remove(SmsReminderReceiver.SMS_PHONE_NUMBER).apply();
    }
    @JavascriptInterface public synchronized long authenticatedAt() {
        return LoginActivity.hasValidSession(activity) ? preferences.getLong(LoginActivity.LOGIN_AT_MILLIS,0) : 0;
    }
    @JavascriptInterface public synchronized String profile() {
        String user = username();
        if (user.isEmpty()) return "null";
        String[] p = db.getUserProfile(user);
        if (p == null) return "null";
        try { return new JSONObject().put("id",String.valueOf(db.getUserId(user))).put("firstName",p[0])
                .put("lastName",p[1]).put("email",p[2]).put("phone",p[3]).put("username",p[4]).toString(); }
        catch (Exception e) { return "null"; }
    }
    @JavascriptInterface public synchronized boolean updateProfile(String json) {
        if (!LoginActivity.hasRecentAuthentication(activity)) return false;
        try {
            JSONObject p = new JSONObject(json);
            String first=p.getString("firstName"), last=p.getString("lastName"), email=p.getString("email"), phone=p.getString("phone"), user=p.getString("username");
            if (!valid(first,last,email,phone,user) || !db.updateUserProfile(username(),first,last,email,phone,user)) return false;
            preferences.edit().putString(LoginActivity.CURRENT_USERNAME,user).putString(SmsReminderReceiver.SMS_PHONE_NUMBER,phone).apply();
            return true;
        } catch(Exception e) { return false; }
    }
    @JavascriptInterface public synchronized boolean preferenceSet() { return owner() >= 0 && preferences.getBoolean(SmsReminderReceiver.SMS_PREFERENCE_SET,false); }
    @JavascriptInterface public synchronized boolean chooseSms(String phone, boolean allow) {
        if (owner() < 0 || (allow && phone.trim().isEmpty()) || (!phone.isEmpty() && !phone.matches("[+0-9() .\\-/]+"))) return false;
        String user=username(); String[] p=db.getUserProfile(user);
        if (p==null || !db.updateUserProfile(user,p[0],p[1],p[2],phone,user)) return false;
        boolean granted=activity.checkCallingOrSelfPermission(Manifest.permission.SEND_SMS)==PackageManager.PERMISSION_GRANTED;
        preferences.edit().putBoolean(SmsReminderReceiver.SMS_PREFERENCE_SET,true).putBoolean(SmsReminderReceiver.SMS_ENABLED,allow && granted).putString(SmsReminderReceiver.SMS_PHONE_NUMBER,phone).apply();
        activity.runOnUiThread(() -> {
            if (allow && !granted && android.os.Build.VERSION.SDK_INT >= 23) activity.requestPermissions(new String[]{Manifest.permission.SEND_SMS},42);
            else activity.openEvents();
        });
        return true;
    }
    @JavascriptInterface public synchronized String events() {
        JSONArray list=new JSONArray();
        for (Event e:db.getAllEvents(owner())) {
            try {
                String raw=e.getTime();
                if (!raw.equalsIgnoreCase("ALL DAY")) {
                    SimpleDateFormat f=new SimpleDateFormat("h:mm a",Locale.US); f.setLenient(false);
                    raw=new SimpleDateFormat("HH:mm",Locale.US).format(f.parse(raw.replaceAll("(?i)(AM|PM)$"," $1").replaceAll(" +"," ")));
                }
                list.put(new JSONObject().put("id",String.valueOf(e.getId())).put("title",e.getTitle()).put("date",e.getDate()).put("rawTime",raw).put("category",e.getCategory()).put("alert",e.isReminderEnabled()));
            } catch(Exception ex) { android.util.Log.e("PunctuOwlity","Invalid stored event",ex); }
        }
        return list.toString();
    }
    @JavascriptInterface public synchronized boolean deleteEvent(String eventId) {
        int owner=owner(); if(owner<0)return false;
        try { int id=Integer.parseInt(eventId); if(!db.deleteEvent(owner,id))return false; ReminderScheduler.cancel(activity,id);return true; }
        catch(Exception e){return false;}
    }
    @JavascriptInterface public synchronized boolean saveEvent(String json, boolean isUpdate) {
        int owner=owner(); if(owner<0)return false;
        try {
            JSONObject e=new JSONObject(json);
            String title=e.getString("title"),date=e.getString("fullDate"),time=e.getString("rawTime"),category=e.getString("category");
            if(title.trim().isEmpty() || !date.matches("\\d{4}-\\d{2}-\\d{2}") || !(time.matches("([01]\\d|2[0-3]):[0-5]\\d") || time.equals("ALL DAY")))return false;
            SimpleDateFormat iso=new SimpleDateFormat("yyyy-MM-dd",Locale.US);iso.setLenient(false);iso.parse(date);
            String nativeDate=date.substring(5,7)+"/"+date.substring(8,10)+"/"+date.substring(0,4);
            String nativeTime=time;
            if(!time.equals("ALL DAY")) nativeTime=new SimpleDateFormat("h:mm a",Locale.US).format(new SimpleDateFormat("HH:mm",Locale.US).parse(time));
            boolean alert=e.optBoolean("alert"); long id;
            if(isUpdate) {
                id=Integer.parseInt(e.getString("id"));
                if(!db.updateEvent(owner,(int)id,title,nativeDate,nativeTime,alert,category))return false;
                ReminderScheduler.cancel(activity,(int)id);
            } else { id=db.insertEvent(owner,title,nativeDate,nativeTime,alert,category); if(id<0)return false; }
            if(alert && !ReminderScheduler.schedule(activity,db.getEventById(owner,(int)id))) {
                db.updateEvent(owner,(int)id,title,nativeDate,nativeTime,false,category);
                activity.runOnUiThread(() -> android.widget.Toast.makeText(activity,"Event saved; reminder could not be scheduled",android.widget.Toast.LENGTH_LONG).show());
            }
            return true;
        } catch(Exception e){android.util.Log.e("PunctuOwlity","Event save failed",e);return false;}
    }
}
