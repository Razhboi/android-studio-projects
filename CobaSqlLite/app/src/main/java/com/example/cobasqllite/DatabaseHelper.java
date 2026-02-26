package com.example.cobasqllite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "buku_db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_BUKU = "buku";
    private static final String KEY_ID = "id";
    private static final String KEY_JUDUL = "judul";
    private static final String KEY_PENGARANG = "pengarang";
    private static final String KEY_TAHUN = "tahun";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_BUKU_TABLE = "CREATE TABLE " + TABLE_BUKU + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_JUDUL + " TEXT,"
                + KEY_PENGARANG + " TEXT,"
                + KEY_TAHUN + " INTEGER" + ")";
        db.execSQL(CREATE_BUKU_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUKU);
        onCreate(db);
    }

    public void tambahBuku(Buku buku) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_JUDUL, buku.getJudul());
        values.put(KEY_PENGARANG, buku.getPengarang());
        values.put(KEY_TAHUN, buku.getTahun());
        db.insert(TABLE_BUKU, null, values);
        db.close();
    }

    public List<Buku> semuaBuku() {
        List<Buku> bukuList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BUKU;
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Buku buku = new Buku();
                buku.setId(Integer.parseInt(cursor.getString(0)));
                buku.setJudul(cursor.getString(1));
                buku.setPengarang(cursor.getString(2));
                buku.setTahun(Integer.parseInt(cursor.getString(3)));
                bukuList.add(buku);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return bukuList;
    }
}