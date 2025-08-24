package com.autel.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.util.Log;
import com.autel.base.proguard.p0;
import io.netty.channel.internal.ChannelUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: expose-release.aar:classes.jar:com/autel/utils/AutelDirPathUtils.class */
public class AutelDirPathUtils {
    private static final String TAG = "AutelDirPathUtils";
    public static final String DATA_PATH = "/data/.nest_config";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    public static int getVersionCode(Context context) {
        ?? r0 = context;
        int i = 0;
        try {
            r0 = r0.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            i = r0;
        } catch (PackageManager.NameNotFoundException unused) {
            r0.printStackTrace();
        }
        return i;
    }

    public static void setAppDirPath(Context context, String str) {
        AutelSharedPreferencesUtils.setSpValueForString(context, "AppDirName", str);
    }

    public static String getAppDir(Context context) {
        String packageName = context.getPackageName();
        String spValueForString = AutelSharedPreferencesUtils.getSpValueForString(context, "AppDirName", Environment.getExternalStorageDirectory() + "/" + packageName.substring(packageName.lastIndexOf(".") + 1));
        File file = new File(spValueForString);
        if (!file.exists()) {
            file.mkdirs();
        }
        return spValueForString;
    }

    public static String getLogCatPath(Context context) {
        return getAppDir(context) + "/LogCat/";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, java.lang.Throwable] */
    public static boolean writeData(String str, String str2) throws Throwable {
        File file = new File(str2);
        ?? Exists = file.exists();
        if (Exists != 0) {
            file.delete();
        } else {
            try {
                file.createNewFile();
            } catch (IOException unused) {
                Exists.printStackTrace();
            }
        }
        writeFile(file.getAbsolutePath(), str, false);
        String fileToString = readFileToString(file.getAbsolutePath());
        Log.d(TAG, "read sn " + fileToString);
        boolean zEquals = str.equals(fileToString.trim());
        if (zEquals) {
            Log.d(TAG, "ret " + exec(p0.a("chmod 400 ").append(file.getAbsolutePath()).toString()));
        }
        return zEquals;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    public static String exec(String str) throws IOException {
        ?? sb = new StringBuilder();
        ?? property = System.getProperty("line.separator");
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(str).getInputStream()));
            while (true) {
                property = bufferedReader.readLine();
                if (property == 0) {
                    break;
                }
                sb.append(property).append(property);
            }
        } catch (IOException unused) {
            property.printStackTrace();
            sb.insert(0, property).insert(0, "failed IOException");
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.BufferedWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Exception] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void writeFile(java.lang.String r8, java.lang.String r9, boolean r10) throws java.lang.Throwable {
        /*
            r0 = r9
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = r1
            r2.<init>()
            java.lang.String r2 = "descPath "
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = r8
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "writeFile"
            r3 = r1; r1 = r2; r2 = r3; 
            int r1 = android.util.Log.d(r1, r2)
            r1 = 0
            r11 = r1
            if (r0 == 0) goto L9b
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            r1 = r0
            r12 = r1
            r1 = r8
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            r1 = r0
            r2 = r1
            r8 = r2
            r2 = r12
            java.lang.String r2 = r2.getParent()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            if (r0 != 0) goto L43
            r0 = r8
            boolean r0 = r0.mkdirs()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
        L43:
            java.io.BufferedWriter r0 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            r1 = r0
            r2 = r1
            r3 = r1; r4 = r2; 
            r8 = r4
            java.io.FileWriter r4 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            r5 = r4
            r13 = r5
            r5 = r12
            r6 = r10
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            r4 = r13
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7b
            r3 = r9
            r2.write(r3)     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L72
            r1.newLine()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L72
            r0.flush()     // Catch: java.lang.Throwable -> L6a java.lang.Exception -> L72
            r0 = r8
            r11 = r0
            goto L9b
        L6a:
            r9 = move-exception
            r0 = r9
            r1 = r8
            r11 = r1
            r8 = r0
            goto L8d
        L72:
            r1 = move-exception
            r11 = r1
            goto L7b
        L77:
            r8 = move-exception
            goto L8d
        L7b:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L77
            r0 = r11
            if (r0 == 0) goto La2
        L82:
            r0 = r11
            r0.close()     // Catch: java.lang.Exception -> L89
            goto La2
        L89:
            goto La2
        L8d:
            r0 = r11
            if (r0 == 0) goto L99
            r0 = r11
            r0.close()     // Catch: java.lang.Exception -> L98
            goto L99
        L98:
        L99:
            r0 = r8
            throw r0
        L9b:
            r0 = r11
            if (r0 == 0) goto La2
            goto L82
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.utils.AutelDirPathUtils.writeFile(java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Exception] */
    public static String readFileToString(String str) throws Throwable {
        File file;
        StringBuffer stringBuffer = new StringBuffer();
        ?? r0 = 0;
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    file = new File(str);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
            }
            if (!file.exists()) {
                return stringBuffer.toString();
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            r0 = 4096;
            try {
                byte[] bArr = new byte[ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD];
                while (true) {
                    r0 = fileInputStream2.read(bArr);
                    if (r0 == -1) {
                        break;
                    }
                    stringBuffer.append(new String(bArr, 0, (int) r0));
                }
                fileInputStream2.close();
            } catch (Exception e) {
                fileInputStream = e;
                r0.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return stringBuffer.toString();
            } catch (Throwable th) {
                fileInputStream = fileInputStream2;
                th = th;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
            return stringBuffer.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
