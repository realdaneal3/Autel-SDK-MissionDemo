package com.autel.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: expose-release.aar:classes.jar:com/autel/utils/AutelSharedPreferencesUtils.class */
public final class AutelSharedPreferencesUtils {
    private AutelSharedPreferencesUtils() {
    }

    public static void setSpValueForInt(Context context, String str, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putInt(str, i);
        editorEdit.commit();
    }

    public static int getSpValueForInt(Context context, String str, int i) {
        return context.getSharedPreferences(str, 0).getInt(str, i);
    }

    public static void setSpValueForString(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    public static String getSpValueForString(Context context, String str, String str2) {
        return context.getSharedPreferences(str, 0).getString(str, str2);
    }

    public static void setSpValueForBoolean(Context context, String str, boolean z) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.putBoolean(str, z);
        editorEdit.commit();
    }

    public static boolean getSpValueForBoolean(Context context, String str, boolean z) {
        return context.getSharedPreferences(str, 0).getBoolean(str, z);
    }

    public static void clearSpValue(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.clear();
        editorEdit.commit();
    }
}
