package com.example.sqliteassign;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "StudentDB.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "students";

    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_PROGRAM = "program";
    public static final String COL_EMAIL = "email";
    public static final String COL_CODE = "code";
    public static final String COL_SEMESTER = "semester";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTableQuery =
                "CREATE TABLE " + TABLE_NAME + " (" +
                        COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_NAME + " TEXT, " +
                        COL_PROGRAM + " TEXT, " +
                        COL_EMAIL + " TEXT, " +
                        COL_CODE + " TEXT, " +
                        COL_SEMESTER + " TEXT" +
                        ")";

        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Insert student
    public boolean insertStudent(String name, String program, String email,
                                 String code, String semester) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_PROGRAM, program);
        values.put(COL_EMAIL, email);
        values.put(COL_CODE, code);
        values.put(COL_SEMESTER, semester);

        long result = db.insert(TABLE_NAME, null, values);
        return result != -1;
    }

    //Get all students
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                String program = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROGRAM));
                String email = cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL));
                String code = cursor.getString(cursor.getColumnIndexOrThrow(COL_CODE));
                String semester = cursor.getString(cursor.getColumnIndexOrThrow(COL_SEMESTER));

                students.add(new Student(id, name, program, email, code, semester));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return students;
    }

    //Delete student
    public boolean deleteStudent(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_NAME, COL_ID + "=?", new String[]{String.valueOf(id)});
        return result != 0;
    }
}
