package com.example.event_planner;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBManager extends SQLiteOpenHelper {

    // Database name and version
    private static final String dbname = "event.db";
    private static final int db_version = 1;

    // Table and column names
    private static final String TABLE_NAME = "student";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_CLGNAME = "college_name";
    private static final String COLUMN_EMAIL = "email";

    // Constructor
    public DBManager(Context context) {
        super(context, dbname, null, db_version);
    }

    // Called when the database is created for the first time
    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery = "CREATE TABLE " + TABLE_NAME + " (" +
                COLUMN_NAME + " TEXT, " +
                COLUMN_CLGNAME + " TEXT, " +
                COLUMN_EMAIL + " TEXT)";
        db.execSQL(createTableQuery);  // Execute the query to create the table
    }

    // Called when the database needs to be upgraded
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop existing table if it exists
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);  // Recreate the table
    }

    // Method to add records to the database
    public String addRecords(String name, String collegeName, String email) {
        SQLiteDatabase db = this.getWritableDatabase();  // Get writable database

        ContentValues cv = new ContentValues();  // Used to pass values to be inserted
        cv.put(COLUMN_NAME, name);  // Name
        cv.put(COLUMN_CLGNAME, collegeName);  // College Name
        cv.put(COLUMN_EMAIL, email);  // Email

        long res = db.insert(TABLE_NAME, null, cv);  // Insert the values into the table

        if (res == -1) {
            return "Insertion failed";  // Return if insertion fails
        } else {
            return "Successfully submitted";  // Return on success
        }
    }
}
