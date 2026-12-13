/*                                                                              
 *******************************************************************************
 * PunctuOwlity —                                                              *
 * File: /LoginActivity.java                                                   *
 * Purpose: Validates local account credentials, establishes the signed-in     *
 *          session, and routes to reminder consent or the event list.         *
 * Author: Alysha Pursley                                                      *
 * Copyright: (c) 2026 Alysha Pursley.                                         *
 * License: Proprietary; see LICENSE.txt                                       *
 *******************************************************************************
 */                                                                             

package com.alyshapursley.punctuowlity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public final class LoginActivity extends AppCompatActivity {
    static final String CURRENT_USERNAME = "current_username";
    static final String IS_LOGGED_IN = "is_logged_in";
    static final String LOGIN_AT_MILLIS = "login_at_millis";
    private static final long SESSION_MAX_AGE_MILLIS = 12L * 60L * 60L * 1000L;
    private static final long RECENT_AUTH_MAX_AGE_MILLIS = 15L * 60L * 1000L;
    private static final String FAILED_ATTEMPTS = "failed_login_attempts";
    private static final String LOCKED_UNTIL = "login_locked_until";
    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final long LOCK_DURATION_MILLIS = 60_000L;

    static boolean hasValidSession(android.content.Context context) {
        SharedPreferences preferences = context.getSharedPreferences(
                SmsReminderReceiver.PREFERENCES_NAME, android.content.Context.MODE_PRIVATE
        );
        long loginAt = preferences.getLong(LOGIN_AT_MILLIS, 0L);
        long age = System.currentTimeMillis() - loginAt;
        boolean valid = preferences.getBoolean(IS_LOGGED_IN, false)
                && loginAt > 0 && age >= 0 && age < SESSION_MAX_AGE_MILLIS
                && !preferences.getString(CURRENT_USERNAME, "").isEmpty();
        if (!valid) {
            preferences.edit()
                    .putBoolean(IS_LOGGED_IN, false)
                    .putBoolean(SmsReminderReceiver.SMS_ENABLED, false)
                    .remove(SmsReminderReceiver.SMS_PHONE_NUMBER)
                    .remove(CURRENT_USERNAME)
                    .remove(LOGIN_AT_MILLIS)
                    .apply();
        }
        return valid;
    }

    static boolean hasRecentAuthentication(android.content.Context context) {
        if (!hasValidSession(context)) {
            return false;
        }
        long authenticatedAt = context.getSharedPreferences(
                SmsReminderReceiver.PREFERENCES_NAME, android.content.Context.MODE_PRIVATE
        ).getLong(LOGIN_AT_MILLIS, 0L);
        return System.currentTimeMillis() - authenticatedAt < RECENT_AUTH_MAX_AGE_MILLIS;
    }

    private DatabaseHelper databaseHelper;
    private EditText usernameInput;
    private EditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        databaseHelper = new DatabaseHelper(this);
        usernameInput = findViewById(R.id.edit_username);
        passwordInput = findViewById(R.id.edit_password);

        findViewById(R.id.button_back).setOnClickListener(view -> finish());
        findViewById(R.id.button_sign_up).setOnClickListener(
                view -> startActivity(new Intent(this, SignupActivity.class))
        );
        findViewById(R.id.button_login).setOnClickListener(view -> logIn());
    }

    private void logIn() {
        String username = usernameInput.getText().toString().trim();
        String password = passwordInput.getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, R.string.error_login_required, Toast.LENGTH_SHORT).show();
            return;
        }
        SharedPreferences preferences =
                getSharedPreferences(SmsReminderReceiver.PREFERENCES_NAME, MODE_PRIVATE);
        long now = System.currentTimeMillis();
        if (preferences.getLong(LOCKED_UNTIL, 0L) > now) {
            Toast.makeText(this, R.string.error_login_rate_limited, Toast.LENGTH_LONG).show();
            return;
        }
        if (!databaseHelper.checkUser(username, password)) {
            int failures = preferences.getInt(FAILED_ATTEMPTS, 0) + 1;
            preferences.edit()
                    .putInt(FAILED_ATTEMPTS, failures >= MAX_FAILED_ATTEMPTS ? 0 : failures)
                    .putLong(
                            LOCKED_UNTIL,
                            failures >= MAX_FAILED_ATTEMPTS ? now + LOCK_DURATION_MILLIS : 0L
                    )
                    .apply();
            Toast.makeText(
                    this,
                    failures >= MAX_FAILED_ATTEMPTS
                            ? R.string.error_login_rate_limited
                            : R.string.error_invalid_login,
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        preferences.edit()
                .remove(FAILED_ATTEMPTS)
                .remove(LOCKED_UNTIL)
                .apply();
        boolean accountChanged = !username.equals(
                preferences.getString(CURRENT_USERNAME, "")
        );
        if (accountChanged) {
            // SMS consent is specific to the account that granted it.
            preferences.edit()
                    .putBoolean(SmsReminderReceiver.SMS_ENABLED, false)
                    .putBoolean(SmsReminderReceiver.SMS_PREFERENCE_SET, false)
                    .remove(SmsReminderReceiver.SMS_PHONE_NUMBER)
                    .apply();
        }
        preferences.edit()
                .putBoolean(IS_LOGGED_IN, true)
                .putLong(LOGIN_AT_MILLIS, System.currentTimeMillis())
                .putString(CURRENT_USERNAME, username)
                .apply();

        String[] profile = databaseHelper.getUserProfile(username);
        if (profile != null) {
            preferences.edit()
                    .putString(SmsReminderReceiver.SMS_PHONE_NUMBER, profile[3])
                    .apply();
        }

        boolean smsChoiceAlreadyMade = preferences.getBoolean(
                SmsReminderReceiver.SMS_PREFERENCE_SET,
                false
        );
        startActivity(new Intent(
                this,
                smsChoiceAlreadyMade ? MainActivity.class : SmsPermissionActivity.class
        ));
        finish();
    }
}
