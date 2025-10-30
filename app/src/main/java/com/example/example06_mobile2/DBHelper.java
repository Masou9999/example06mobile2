package com.example.example06_mobile2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(@Nullable Context context) {
        super(context, "mydb11", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("CREATE TABLE Department("+
                "depcode text primary key,"+
                "name text,"+
                "phone text);");
        sqLiteDatabase.execSQL("CREATE TABLE Employees("+
                "empcode primary key, "+
                " name text, "+
                " gender text," +
                " birthday text, "+
                " address text, "+
                " phone text, "+
                " image Blod," +
                " depcode text not null constraint dep_emp references "+
                " Departments(depcode) ON DELETE CASCADE ON UPDATE CASCADE);");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS Employees");
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS Department");
        onCreate(sqLiteDatabase);
    }
    //Insert, select, delete,update employee
    public int insertEmployee(Emloyee empl) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues content = new ContentValues();
        content.put("empcode", empl.getId());
        content.put("name", empl.getName());
        content.put("gender", empl.getGender());
        content.put("birthday", empl.getBirthday());
        content.put("address", empl.getAddress());
        content.put("phone", empl.getPhone());
        content.put("image", empl.getImage());
        content.put("depcode", empl.getDepartment());
        int result = (int)db.insert("Employees", null,content);
        db.close();
        return result;
    }

    public ArrayList<Emloyee> selectAllEmployees() {
        ArrayList<Emloyee> empllist = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("Select * from Employees", null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                empllist.add(new Emloyee(cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(7),
                        cursor.getBlob(6)));
                cursor.moveToNext();
            }
        }
        return empllist;
    }

    //Insert, select, delete,update department
    public int insertDepartment(Department dept) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues content = new ContentValues();
        content.put("depcode", dept.getId());
        content.put("name", dept.getName());
        content.put("phone", dept.getPhone());
        int result = (int)db.insert("Department", null,content);
        db.close();
        return result;
    }

    public ArrayList<Department> selectAllDepartment() {
        ArrayList<Department> deplist = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("Select * from Department", null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                deplist.add(new Department
                        (cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2)));
                cursor.moveToNext();
            }
        }
        return deplist;
    }
        public ArrayList<Department> selectCodeDepartment(String code) {
            ArrayList<Department> deplist = new ArrayList<>();
            SQLiteDatabase db = getReadableDatabase();
            Cursor cursor = db.rawQuery("Select * from Department where depcode = ?",
                    new String[]{String.valueOf(code)});
            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    deplist.add(new Department(cursor.getInt(0), cursor.getString(1), cursor.getString(2)));
                    cursor.moveToNext();
                }
            } else{
                return null;
            }
        return deplist;
    }
}
