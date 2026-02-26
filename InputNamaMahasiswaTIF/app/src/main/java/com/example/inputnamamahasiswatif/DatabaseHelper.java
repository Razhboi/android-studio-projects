package com.example.inputnamamahasiswatif;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    // Versi database
    private static final int DATABASE_VERSION = 2;
    private static final String DATABASE_NAME = "hima_tif.db";

    // Nama tabel dan kolom
    public static final String TABLE_ANGGOTA = "anggota";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAMA = "nama";
    public static final String COLUMN_NIM = "nim";
    public static final String COLUMN_ANGKATAN = "angkatan";
    public static final String COLUMN_GENDER = "gender";
    public static final String COLUMN_HP = "hp";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_ALAMAT = "alamat";
    public static final String COLUMN_FOTO = "foto";

    // Query pembuatan tabel
    private static final String CREATE_TABLE = "CREATE TABLE " + TABLE_ANGGOTA + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_NAMA + " TEXT,"
            + COLUMN_NIM + " TEXT,"
            + COLUMN_ANGKATAN + " TEXT,"
            + COLUMN_GENDER + " TEXT,"
            + COLUMN_HP + " TEXT,"
            + COLUMN_EMAIL + " TEXT,"
            + COLUMN_ALAMAT + " TEXT,"
            + COLUMN_FOTO + " TEXT"
            + ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ANGGOTA);
        onCreate(db);
    }

    // Method untuk menambah anggota baru
    public long tambahAnggota(String nama, String nim, String angkatan, String gender,
                              String hp, String email, String alamat, String fotoPath) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NAMA, nama);
        values.put(COLUMN_NIM, nim);
        values.put(COLUMN_ANGKATAN, angkatan);
        values.put(COLUMN_GENDER, gender);
        values.put(COLUMN_HP, hp);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_ALAMAT, alamat);
        values.put(COLUMN_FOTO, fotoPath);

        long id = db.insert(TABLE_ANGGOTA, null, values);
        db.close();
        return id;
    }

    // Method untuk mendapatkan semua data anggota
    public Cursor getAllAnggota() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(
                TABLE_ANGGOTA,
                new String[]{
                        COLUMN_ID,
                        COLUMN_NAMA,
                        COLUMN_NIM,
                        COLUMN_ANGKATAN,
                        COLUMN_GENDER,
                        COLUMN_HP,
                        COLUMN_EMAIL,
                        COLUMN_ALAMAT,
                        COLUMN_FOTO
                },
                null, null, null, null,
                COLUMN_NAMA + " ASC"
        );
    }
}