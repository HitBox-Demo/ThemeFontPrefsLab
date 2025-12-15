package com.example.themefontprefslab;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {
    private static final String PREF_NAME = "UserSettings";
    private static final String KEY_THEME = "theme";
    private static final String KEY_FONT_SIZE = "font_size";
    private final SharedPreferences pref;

    public PrefManager(Context context) {
        this._context = context;
        pref = _context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    // Default: theme=blue, fontSize=18
    public String getTheme() {
        return pref.getString(KEY_THEME, "blue");
    }

    public int getFondSize() {
        return pref.getInt(KEY_FONT_SIZE, 18);
    }

    public void saveSettings(String theme, int fontSize) {
        editor.putString(KEY_THEME, theme);
        editor.putInt(KEY_FONT_SIZE, fontSize);
        editor.apply();
    }

    public void clear() {
        editor.clear();
        editor.apply();
    }

    SharedPreferences prefs;
    SharedPreferences.Editor editor;
    Context _context;





}

