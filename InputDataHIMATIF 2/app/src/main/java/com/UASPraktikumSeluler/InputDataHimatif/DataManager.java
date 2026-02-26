package com.UASPraktikumSeluler.InputDataHimatif;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class DataManager {
    private static final String PREFS_NAME = "recyclePrefs";
    private static final String KEY_LIST = "recycleList";

    public static void saveList(Context context, ArrayList<OpsiMenu> list) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        Gson gson = new Gson();
        editor.putString(KEY_LIST, gson.toJson(list));
        editor.apply();
    }

    public static ArrayList<OpsiMenu> loadList(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_LIST, null);
        if (json != null) {
            Type type = new TypeToken<ArrayList<OpsiMenu>>() {}.getType();
            return new Gson().fromJson(json, type);
        } else {
            return new ArrayList<>();
        }
    }
}

