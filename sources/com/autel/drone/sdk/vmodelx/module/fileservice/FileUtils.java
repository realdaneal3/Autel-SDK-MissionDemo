package com.autel.drone.sdk.vmodelx.module.fileservice;

import io.netty.channel.internal.ChannelUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/FileUtils.class */
public class FileUtils {
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static synchronized String md5sum(File file) throws NoSuchAlgorithmException, IOException {
        byte[] bArr = new byte[1024];
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    fileInputStream.close();
                    return toHexString(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Exception unused) {
            System.out.println("error");
            return "";
        }
    }

    private static synchronized String toHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = HEX_DIGITS;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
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
        StringBuilder sb = new StringBuilder();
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
                return sb.toString();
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
                    sb.append(new String(bArr, 0, (int) r0));
                }
                fileInputStream2.close();
            } catch (Exception e) {
                fileInputStream = e;
                r0.printStackTrace();
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return sb.toString();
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
            return sb.toString();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    public static String getMD5(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        ?? str2 = str;
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            byte[] bytes = str2.getBytes("utf-8");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            int length = bArrDigest.length;
            char[] cArr2 = new char[length * 2];
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                byte b = bArrDigest[i2];
                int i3 = i;
                int i4 = i + 1;
                cArr2[i3] = cArr[(b >>> 4) & 15];
                int i5 = i4 + 1;
                cArr2[i4] = cArr[b & 15];
                i2++;
                i = i5;
            }
            str2 = new String(cArr2);
            return str2;
        } catch (Exception unused) {
            str2.printStackTrace();
            return null;
        }
    }
}
