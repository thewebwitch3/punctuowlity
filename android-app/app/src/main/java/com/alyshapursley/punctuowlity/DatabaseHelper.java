/*                                                                              
 *******************************************************************************
 * PunctuOwlity —                                                              *
 * File: /DatabaseHelper.java                                                  *
 * Purpose: Owns the SQLite schema, migrations, account queries, event CRUD,   *
 *          and first-install sample data.                                     *
 * Author: Alysha Pursley                                                      *
 * Copyright: (c) 2026 Alysha Pursley.                                         *
 * License: Proprietary; see LICENSE.txt                                       *
 *******************************************************************************
 */                                                                             

package com.alyshapursley.punctuowlity;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public final class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "PunctuOwlityDB.db";
    private static final int DATABASE_VERSION = 5;

    private static final String USER_TABLE = "users";
    private static final String USER_ID = "id";
    private static final String USERNAME = "username";
    private static final String PASSWORD = "password";
    private static final String FIRST_NAME = "first_name";
    private static final String LAST_NAME = "last_name";
    private static final String EMAIL = "email";
    private static final String PHONE = "phone";

    private static final String EVENT_TABLE = "events";
    private static final String EVENT_ID = "id";
    private static final String EVENT_OWNER = "owner_user_id";
    private static final String EVENT_TITLE = "title";
    private static final String EVENT_DATE = "date";
    private static final String EVENT_TIME = "time";
    private static final String EVENT_REMINDER = "reminder_enabled";
    private static final String EVENT_CATEGORY = "category";

    DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase database) {
        database.execSQL(
                "CREATE TABLE " + USER_TABLE + " (" +
                        USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        USERNAME + " TEXT UNIQUE NOT NULL, " +
                        PASSWORD + " TEXT NOT NULL, " +
                        FIRST_NAME + " TEXT NOT NULL DEFAULT '', " +
                        LAST_NAME + " TEXT NOT NULL DEFAULT '', " +
                        EMAIL + " TEXT NOT NULL DEFAULT '', " +
                        PHONE + " TEXT NOT NULL DEFAULT '')"
        );

        database.execSQL(
                "CREATE TABLE " + EVENT_TABLE + " (" +
                        EVENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        EVENT_TITLE + " TEXT NOT NULL, " +
                        EVENT_DATE + " TEXT NOT NULL, " +
                        EVENT_TIME + " TEXT NOT NULL, " +
                        EVENT_REMINDER + " INTEGER NOT NULL DEFAULT 0, " +
                        EVENT_CATEGORY + " TEXT NOT NULL DEFAULT 'general', " +
                        EVENT_OWNER + " INTEGER REFERENCES " + USER_TABLE + "(" + USER_ID + "))"
        );

        database.execSQL(
                "CREATE INDEX idx_events_owner ON " + EVENT_TABLE + "(" + EVENT_OWNER + ")"
        );
    }

    @Override
    // Preserve existing local accounts and events when migrating database versions.
    public void onUpgrade(SQLiteDatabase database, int oldVersion, int newVersion) {
        // Keep migrations additive: users may already have locally stored accounts and events.
        if (oldVersion < 2) {
            database.execSQL(
                    "ALTER TABLE " + EVENT_TABLE +
                            " ADD COLUMN " + EVENT_REMINDER + " INTEGER NOT NULL DEFAULT 0"
            );
        }
        if (oldVersion < 3) {
            database.execSQL(
                    "ALTER TABLE " + EVENT_TABLE +
                            " ADD COLUMN " + EVENT_CATEGORY + " TEXT NOT NULL DEFAULT 'general'"
            );
        }
        if (oldVersion < 4) {
            database.execSQL(
                    "ALTER TABLE " + USER_TABLE +
                            " ADD COLUMN " + FIRST_NAME + " TEXT NOT NULL DEFAULT ''"
            );
            database.execSQL(
                    "ALTER TABLE " + USER_TABLE +
                            " ADD COLUMN " + LAST_NAME + " TEXT NOT NULL DEFAULT ''"
            );
            database.execSQL(
                    "ALTER TABLE " + USER_TABLE +
                            " ADD COLUMN " + EMAIL + " TEXT NOT NULL DEFAULT ''"
            );
            database.execSQL(
                    "ALTER TABLE " + USER_TABLE +
                            " ADD COLUMN " + PHONE + " TEXT NOT NULL DEFAULT ''"
            );
        }
        if (oldVersion < 5) {
            database.execSQL(
                    "ALTER TABLE " + EVENT_TABLE + " ADD COLUMN " +
                            EVENT_OWNER + " INTEGER REFERENCES " + USER_TABLE + "(" + USER_ID + ")"
            );
            database.execSQL(
                    "CREATE INDEX idx_events_owner ON " + EVENT_TABLE + "(" + EVENT_OWNER + ")"
            );
            // Historical events were shared. Ownership can only be inferred
            // safely when exactly one user exists.
            database.execSQL(
                    "UPDATE " + EVENT_TABLE + " SET " + EVENT_OWNER + " = " +
                            "(SELECT " + USER_ID + " FROM " + USER_TABLE + " LIMIT 1) " +
                            "WHERE (SELECT COUNT(*) FROM " + USER_TABLE + ") = 1"
            );
        }
    }

    String resolveIdentity(String identity) {
        try (Cursor cursor = getReadableDatabase().query(USER_TABLE, new String[]{USERNAME},
                "LOWER(" + USERNAME + ") = LOWER(?) OR LOWER(" + EMAIL + ") = LOWER(?)",
                new String[]{identity, identity}, null, null, null, "1")) {
            return cursor.moveToFirst() ? cursor.getString(0) : null;
        }
    }

    int getUserId(String username) {
        if (username == null || username.isEmpty()) {
            return -1;
        }
        try (Cursor cursor = getReadableDatabase().query(
                USER_TABLE, new String[]{USER_ID}, USERNAME + " = ?",
                new String[]{username}, null, null, null
        )) {
            return cursor.moveToFirst() ? cursor.getInt(0) : -1;
        }
    }

    boolean isEventOwnedBy(int eventId, int ownerId) {
        if (ownerId < 0) {
            return false;
        }
        try (Cursor cursor = getReadableDatabase().query(
                EVENT_TABLE, new String[]{EVENT_ID},
                EVENT_ID + " = ? AND " + EVENT_OWNER + " = ?",
                new String[]{String.valueOf(eventId), String.valueOf(ownerId)},
                null, null, null
        )) {
            return cursor.moveToFirst();
        }
    }

    private boolean isIdentityAvailable(
            SQLiteDatabase database, String username, String email, String excludeUsername
    ) {
        String where =
                "(LOWER(" + USERNAME + ") = ? OR LOWER(" + EMAIL + ") = ? " +
                "OR LOWER(" + USERNAME + ") = ? OR LOWER(" + EMAIL + ") = ?)";
        String[] arguments = new String[]{
                username.toLowerCase(java.util.Locale.US),
                username.toLowerCase(java.util.Locale.US),
                email.toLowerCase(java.util.Locale.US),
                email.toLowerCase(java.util.Locale.US)
        };
        if (excludeUsername != null) {
            where += " AND " + USERNAME + " != ?";
            arguments = new String[]{
                    arguments[0], arguments[1], arguments[2], arguments[3],
                    excludeUsername
            };
        }
        try (Cursor cursor = database.query(
                USER_TABLE, new String[]{USER_ID}, where, arguments,
                null, null, null, "1"
        )) {
            return !cursor.moveToFirst();
        }
    }

    boolean insertUser(
            String firstName,
            String lastName,
            String email,
            String phone,
            String username,
            String password
    ) {
        ContentValues values = new ContentValues();
        values.put(FIRST_NAME, firstName);
        values.put(LAST_NAME, lastName);
        values.put(EMAIL, email);
        values.put(PHONE, phone);
        values.put(USERNAME, username);
        values.put(PASSWORD, PasswordHasher.hash(password));
        SQLiteDatabase database = getWritableDatabase();
        if (!isIdentityAvailable(database, username, email, null)) {
            return false;
        }
        database.beginTransaction();
        try {
            long inserted = database.insert(USER_TABLE, null, values);
            if (inserted == -1) {
                return false;
            }
            // Preserve the sole-account legacy ownership migration. New databases start empty.
            database.execSQL(
                    "UPDATE " + EVENT_TABLE + " SET " + EVENT_OWNER + " = ? " +
                            "WHERE " + EVENT_OWNER + " IS NULL AND " +
                            "(SELECT COUNT(*) FROM " + USER_TABLE + ") = 1",
                    new Object[]{inserted}
            );
            database.setTransactionSuccessful();
            return true;
        } catch (RuntimeException exception) {
            return false;
        } finally {
            database.endTransaction();
        }
    }

    boolean checkUser(String username, String password) {
        SQLiteDatabase database = getWritableDatabase();
        try (Cursor cursor = database.query(
                USER_TABLE,
                new String[]{USER_ID, PASSWORD},
                USERNAME + " = ?",
                new String[]{username},
                null,
                null,
                null
        )) {
            if (!cursor.moveToFirst()) {
                return false;
            }

            String storedPassword = cursor.getString(cursor.getColumnIndexOrThrow(PASSWORD));
            boolean valid = PasswordHasher.verify(password, storedPassword);
            if (valid && PasswordHasher.isLegacyValue(storedPassword)) {
                ContentValues values = new ContentValues();
                values.put(PASSWORD, PasswordHasher.hash(password));
                database.update(
                        USER_TABLE,
                        values,
                        USER_ID + " = ?",
                        new String[]{String.valueOf(cursor.getInt(cursor.getColumnIndexOrThrow(USER_ID)))}
                );
            }
            return valid;
        }
    }

    String[] getUserProfile(String username) {
        try (Cursor cursor = getReadableDatabase().query(
                USER_TABLE,
                new String[]{FIRST_NAME, LAST_NAME, EMAIL, PHONE, USERNAME},
                USERNAME + " = ?",
                new String[]{username},
                null,
                null,
                null
        )) {
            if (!cursor.moveToFirst()) {
                return null;
            }
            return new String[]{
                    cursor.getString(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4)
            };
        }
    }

    boolean updateUserProfile(
            String originalUsername,
            String firstName,
            String lastName,
            String email,
            String phone,
            String username
    ) {
        ContentValues values = new ContentValues();
        values.put(FIRST_NAME, firstName);
        values.put(LAST_NAME, lastName);
        values.put(EMAIL, email);
        values.put(PHONE, phone);
        values.put(USERNAME, username);
        try {
            SQLiteDatabase database = getWritableDatabase();
            if (!isIdentityAvailable(database, username, email, originalUsername)) {
                return false;
            }
            return database.update(
                    USER_TABLE,
                    values,
                    USERNAME + " = ?",
                    new String[]{originalUsername}
            ) > 0;
        } catch (RuntimeException exception) {
            return false;
        }
    }

    long insertEvent(
            int ownerId,
            String title,
            String date,
            String time,
            boolean reminderEnabled,
            String category
    ) {
        if (ownerId < 0) {
            return -1;
        }
        ContentValues values = eventValues(title, date, time, reminderEnabled, category);
        values.put(EVENT_OWNER, ownerId);
        return getWritableDatabase().insert(EVENT_TABLE, null, values);
    }

    boolean updateEvent(
            int ownerId,
            int eventId,
            String title,
            String date,
            String time,
            boolean reminderEnabled,
            String category
    ) {
        if (ownerId < 0) {
            return false;
        }
        return getWritableDatabase().update(
                EVENT_TABLE,
                eventValues(title, date, time, reminderEnabled, category),
                EVENT_ID + " = ? AND " + EVENT_OWNER + " = ?",
                new String[]{String.valueOf(eventId), String.valueOf(ownerId)}
        ) > 0;
    }

    boolean deleteEvent(int ownerId, int eventId) {
        if (ownerId < 0) {
            return false;
        }
        return getWritableDatabase().delete(
                EVENT_TABLE,
                EVENT_ID + " = ? AND " + EVENT_OWNER + " = ?",
                new String[]{String.valueOf(eventId), String.valueOf(ownerId)}
        ) > 0;
    }

    List<Event> getAllEvents(int ownerId) {
        List<Event> events = new ArrayList<>();
        if (ownerId < 0) {
            return events;
        }
        try (Cursor cursor = getReadableDatabase().query(
                EVENT_TABLE, null, EVENT_OWNER + " = ?",
                new String[]{String.valueOf(ownerId)}, null, null, null
        )) {
            while (cursor.moveToNext()) {
                events.add(readEvent(cursor));
            }
        }
        return events;
    }

    Event getEventById(int ownerId, int eventId) {
        if (ownerId < 0) {
            return null;
        }
        try (Cursor cursor = getReadableDatabase().query(
                EVENT_TABLE,
                null,
                EVENT_ID + " = ? AND " + EVENT_OWNER + " = ?",
                new String[]{String.valueOf(eventId), String.valueOf(ownerId)},
                null,
                null,
                null
        )) {
            return cursor.moveToFirst() ? readEvent(cursor) : null;
        }
    }

    /*
 * Seeds the same demonstration events shown by the static browser demo. This runs only
 * when SQLite creates a brand-new database, so existing user event data is untouched.
 */
    private void insertSeedEvents(SQLiteDatabase database) {
        insertSeedEvent(database, "Project Two Due", "04/05/2025", "ALL DAY", false, "all");
        insertSeedEvent(database, "Nich's Birthday", "04/12/2025", "6:30 PM", true, "birthday");
        insertSeedEvent(database, "Dentist", "04/14/2025", "1:30 PM", false, "appointment");
        insertSeedEvent(database, "Jessica's Wedding", "04/20/2025", "3:00 PM", false, "trip");
    }

    private void insertSeedEvent(
            SQLiteDatabase database,
            String title,
            String date,
            String time,
            boolean reminderEnabled,
            String category
    ) {
        database.insert(
                EVENT_TABLE,
                null,
                eventValues(title, date, time, reminderEnabled, category)
        );
    }

    private ContentValues eventValues(
            String title,
            String date,
            String time,
            boolean reminderEnabled,
            String category
    ) {
        ContentValues values = new ContentValues();
        values.put(EVENT_TITLE, title);
        values.put(EVENT_DATE, date);
        values.put(EVENT_TIME, time);
        values.put(EVENT_REMINDER, reminderEnabled ? 1 : 0);
        values.put(EVENT_CATEGORY, category);
        return values;
    }

    private Event readEvent(Cursor cursor) {
        return new Event(
                cursor.getInt(cursor.getColumnIndexOrThrow(EVENT_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(EVENT_TITLE)),
                cursor.getString(cursor.getColumnIndexOrThrow(EVENT_DATE)),
                cursor.getString(cursor.getColumnIndexOrThrow(EVENT_TIME)),
                cursor.getInt(cursor.getColumnIndexOrThrow(EVENT_REMINDER)) == 1,
                cursor.getString(cursor.getColumnIndexOrThrow(EVENT_CATEGORY))
        );
    }
}
