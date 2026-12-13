/*                                                                              
 *******************************************************************************
 * PunctuOwlity —                                                              *
 * File: /SmsReminderReceiver.java                                             *
 * Purpose: Receives scheduled alarm broadcasts and sends opted-in SMS         *
 *          reminders only when a phone number and SMS permission are          *
 *          available.                                                         *
 * Author: Alysha Pursley                                                      *
 * Copyright: (c) 2026 Alysha Pursley.                                         *
 * License: Proprietary; see LICENSE.txt                                       *
 *******************************************************************************
 */                                                                             

package com.alyshapursley.punctuowlity;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.telephony.SmsManager;

import androidx.core.content.ContextCompat;

public final class SmsReminderReceiver extends BroadcastReceiver {
    static final String PREFERENCES_NAME = "punctuowlity_preferences";
    static final String SMS_ENABLED = "sms_enabled";
    static final String SMS_PHONE_NUMBER = "sms_phone_number";
    static final String SMS_PREFERENCE_SET = "sms_preference_set";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }

        SharedPreferences preferences =
                context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE);

        boolean signedIn = LoginActivity.hasValidSession(context);
        boolean enabled = preferences.getBoolean(SMS_ENABLED, false);
        String phoneNumber = preferences.getString(SMS_PHONE_NUMBER, "");
        boolean permissionGranted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.SEND_SMS
        ) == PackageManager.PERMISSION_GRANTED;

        if (!signedIn || !enabled || !permissionGranted ||
                phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return;
        }

        String currentUsername = preferences.getString(LoginActivity.CURRENT_USERNAME, "");
        DatabaseHelper databaseHelper = new DatabaseHelper(context);
        int currentUserId = databaseHelper.getUserId(currentUsername);
        int reminderOwnerId = intent.getIntExtra(ReminderScheduler.EXTRA_OWNER_ID, -1);
        int reminderEventId = intent.getIntExtra(ReminderScheduler.EXTRA_EVENT_ID, -1);
        if (currentUserId < 0 || currentUserId != reminderOwnerId ||
                !databaseHelper.isEventOwnedBy(reminderEventId, currentUserId)) {
            return;
        }

        Event currentEvent = databaseHelper.getEventById(currentUserId, reminderEventId);
        if (currentEvent == null || !currentEvent.isReminderEnabled()) {
            return;
        }
        String eventTitle = currentEvent.getTitle();
        String reminderText = eventTitle == null || eventTitle.trim().isEmpty()
                ? context.getString(R.string.sms_reminder_default)
                : eventTitle;
        String message = context.getString(R.string.sms_reminder_message, reminderText);

        try {
            SmsManager smsManager = SmsManager.getDefault();
            if (smsManager != null) {
                smsManager.sendTextMessage(phoneNumber, null, message, null, null);
            }
        } catch (RuntimeException exception) {
            android.util.Log.e("PunctuOwlity", "Unable to send SMS reminder", exception);
        }
    }
}
