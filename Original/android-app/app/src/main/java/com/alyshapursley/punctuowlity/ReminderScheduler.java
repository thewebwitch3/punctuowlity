/*                                                                              
 *******************************************************************************
 * PunctuOwlity —                                                              *
 * File: /ReminderScheduler.java                                               *
 * Purpose: Converts event dates into alarm trigger times and manages Android  *
 *          PendingIntent scheduling and cancellation.                         *
 * Author: Alysha Pursley                                                      *
 * Copyright: (c) 2026 Alysha Pursley.                                         *
 * License: Proprietary; see LICENSE.txt                                       *
 *******************************************************************************
 */                                                                             

package com.alyshapursley.punctuowlity;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

final class ReminderScheduler {
    static final String EXTRA_EVENT_TITLE = "event_title";
    static final String EXTRA_EVENT_ID = "reminder_event_id";
    static final String EXTRA_OWNER_ID = "reminder_owner_id";
    private static final String EVENT_DATE_TIME_FORMAT = "MM/dd/yyyy h:mm a";

    private ReminderScheduler() {
    }

    static boolean schedule(Context context, Event event) {
        if (!event.isReminderEnabled()) {
            cancel(context, event.getId());
            return true;
        }

        long triggerAtMillis = parseTriggerTime(event.getDate(), event.getTime());
        if (triggerAtMillis <= System.currentTimeMillis()) {
            return false;
        }

        AlarmManager alarmManager =
                (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (alarmManager == null) {
            return false;
        }

        String username = context.getSharedPreferences(
                SmsReminderReceiver.PREFERENCES_NAME, Context.MODE_PRIVATE
        ).getString(LoginActivity.CURRENT_USERNAME, "");
        DatabaseHelper databaseHelper = new DatabaseHelper(context);
        int ownerId = databaseHelper.getUserId(username);
        if (!databaseHelper.isEventOwnedBy(event.getId(), ownerId)) {
            return false;
        }
        try {
            PendingIntent pendingIntent = createPendingIntent(
                    context, event.getId(), event.getTitle(), ownerId
            );
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMillis,
                        pendingIntent
                );
            } else {
                alarmManager.set(AlarmManager.RTC_WAKEUP, triggerAtMillis, pendingIntent);
            }
            return true;
        } catch (SecurityException | IllegalArgumentException exception) {
            android.util.Log.e("PunctuOwlity", "Unable to schedule reminder", exception);
            return false;
        }
    }

    static void cancel(Context context, int eventId) {
        AlarmManager alarmManager =
                (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (alarmManager != null) {
            alarmManager.cancel(createPendingIntent(context, eventId, "", -1));
        }
    }

    static long parseTriggerTime(String date, String time) {
        SimpleDateFormat formatter =
                new SimpleDateFormat(EVENT_DATE_TIME_FORMAT, Locale.US);
        formatter.setLenient(false);

        if (date == null || time == null) {
            return -1;
        }

        String value = date + " " + normalizeTime(time);
        ParsePosition position = new ParsePosition(0);
        Date parsed = formatter.parse(value, position);
        return parsed != null && position.getIndex() == value.length()
                ? parsed.getTime()
                : -1;
    }

    private static String normalizeTime(String time) {
        if (time == null) {
            return "";
        }
        return time.trim()
                .toUpperCase(Locale.US)
                .replaceAll("\\s+", " ")
                .replaceAll("(?<=\\d)(AM|PM)$", " $1");
    }

    private static PendingIntent createPendingIntent(
            Context context,
            int eventId,
            String eventTitle,
            int ownerId
    ) {
        Intent intent = new Intent(context, SmsReminderReceiver.class);
        intent.putExtra(EXTRA_EVENT_TITLE, eventTitle);
        intent.putExtra(EXTRA_EVENT_ID, eventId);
        intent.putExtra(EXTRA_OWNER_ID, ownerId);

        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            flags |= PendingIntent.FLAG_IMMUTABLE;
        }

        return PendingIntent.getBroadcast(context, eventId, intent, flags);
    }
}
