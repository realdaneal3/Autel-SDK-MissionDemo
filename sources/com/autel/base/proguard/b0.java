package com.autel.base.proguard;

import android.content.Context;
import android.content.res.AssetManager;
import com.autel.drone.sdk.log.SDKLog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/b0.class */
public final class b0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.IOException] */
    public static String a(Context context, String str) throws Throwable {
        InputStreamReader inputStreamReader;
        Throwable th;
        InputStreamReader inputStreamReader2;
        BufferedReader bufferedReader;
        AssetManager assets = context.getAssets();
        InputStream inputStreamOpen = null;
        InputStreamReader inputStreamReader3 = null;
        BufferedReader bufferedReader2 = null;
        ?? sb = new StringBuilder();
        try {
            try {
                inputStreamOpen = assets.open(String.format("json/%s.json", str));
                SDKLog.d("tag_c", "[readStringFromAssets] fileName: filePath");
                inputStreamReader = inputStreamReader2;
                inputStreamReader2 = new InputStreamReader(inputStreamOpen);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                } catch (IOException e) {
                    inputStreamReader3 = e;
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    sb.append(bufferedReader.readLine());
                    while (true) {
                        sb = bufferedReader.readLine();
                        if (sb == 0) {
                            break;
                        }
                        sb.append("\n").append(sb);
                    }
                    ?? r0 = inputStreamOpen;
                    try {
                        bufferedReader.close();
                        inputStreamReader.close();
                        if (r0 != 0) {
                            r0 = inputStreamOpen;
                            r0.close();
                        }
                    } catch (IOException unused) {
                        r0.printStackTrace();
                    }
                } catch (IOException e2) {
                    inputStreamReader3 = inputStreamReader;
                    bufferedReader2 = e2;
                    sb.printStackTrace();
                    ?? r02 = bufferedReader2;
                    if (r02 != 0) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused2) {
                            r02.printStackTrace();
                        }
                    }
                    if (inputStreamReader3 != null) {
                        inputStreamReader3.close();
                    }
                    if (inputStreamOpen != null) {
                        r02 = inputStreamOpen;
                        r02.close();
                    }
                    return sb.toString();
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader2 = bufferedReader;
                    ?? r03 = bufferedReader2;
                    if (r03 != 0) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused3) {
                            r03.printStackTrace();
                            throw th;
                        }
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (inputStreamOpen != null) {
                        r03 = inputStreamOpen;
                        r03.close();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                inputStreamReader = inputStreamReader3;
                th = th4;
            }
        } catch (IOException unused4) {
        }
        return sb.toString();
    }
}
