package com.autel.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: expose-release.aar:classes.jar:com/autel/utils/LocalLogUtil.class */
public class LocalLogUtil {
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, java.lang.Throwable] */
    public static String getLogPath(Context context) throws IOException {
        File file = new File(Environment.getExternalStorageDirectory(), AutelDirPathUtils.getAppDir(context) + "/autel_log");
        if (!file.exists() || (!file.isDirectory() && file.delete())) {
            file.mkdirs();
        }
        File file2 = new File(file.getAbsolutePath() + "/autel_log.txt");
        ?? Exists = file2.exists();
        if (Exists == 0) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
                Exists.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, java.lang.Throwable] */
    public static String getLogPath(Context context, String str) throws IOException {
        File file = new File(AutelDirPathUtils.getAppDir(context) + "/autel_log");
        if (!file.exists() || (!file.isDirectory() && file.delete())) {
            file.mkdirs();
        }
        File file2 = new File(file.getAbsolutePath() + "/" + str);
        ?? Exists = file2.exists();
        if (Exists == 0) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
                Exists.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable, long] */
    public static long getFileSize(String str) {
        ?? length;
        try {
            length = new File(str).length();
            return length;
        } catch (Exception unused) {
            length.printStackTrace();
            return 0L;
        }
    }

    public static boolean writeLog(Context context, String str, String str2) throws IOException {
        try {
            String logPath = getLogPath(context, str);
            if (TextUtils.isEmpty(logPath)) {
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(logPath), true);
            fileOutputStream.write((str2 + "\n").getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean writeExpection(String str) {
        return false;
    }
}
