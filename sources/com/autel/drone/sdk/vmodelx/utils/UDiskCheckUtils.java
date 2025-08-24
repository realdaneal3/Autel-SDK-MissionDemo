package com.autel.drone.sdk.vmodelx.utils;

import android.content.Context;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/UDiskCheckUtils.class */
public class UDiskCheckUtils {
    private static final String MOUNTS_FILE = "/proc/partitions";

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:14:0x0030
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Exception] */
    public static boolean isMounted() {
        /*
            r0 = 0
            r5 = r0
            r0 = 0
            r6 = r0
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
            r1 = r0
            r7 = r1
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
            r2 = r1
            java.lang.String r3 = "/proc/partitions"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L45
        L15:
            r0 = r7
            java.lang.String r0 = r0.readLine()     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L3c
            r1 = r0
            r6 = r1
            if (r0 == 0) goto L29
            r0 = r6
            java.lang.String r1 = "sda"
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> L36 java.lang.Exception -> L3c
            if (r0 == 0) goto L15
            r0 = 1
            r5 = r0
        L29:
            r0 = r7
            r0.close()     // Catch: java.io.IOException -> L30
            goto L50
        L30:
            r0.printStackTrace()     // Catch: java.io.IOException -> L30
            goto L50
        L36:
            r5 = move-exception
            r0 = r7
            r6 = r0
            goto L52
        L3c:
            r1 = move-exception
            r6 = r1
            goto L45
        L41:
            r5 = move-exception
            goto L52
        L45:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L41
            r0 = r6
            if (r0 == 0) goto L50
            r0 = r6
            r0.close()     // Catch: java.io.IOException -> L30
        L50:
            r0 = r5
            return r0
        L52:
            r0 = r6
            if (r0 == 0) goto L60
            r0 = r6
            r0.close()     // Catch: java.io.IOException -> L5d
            goto L60
        L5d:
            r0.printStackTrace()     // Catch: java.io.IOException -> L5d
        L60:
            r0 = r5
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.utils.UDiskCheckUtils.isMounted():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.os.storage.StorageVolume, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.String] */
    @RequiresApi(api = 24)
    public static String uDiskName(Context context) throws NoSuchMethodException, SecurityException {
        if (context == null) {
            return null;
        }
        for (StorageVolume storageVolume : ((StorageManager) context.getSystemService(StorageManager.class)).getStorageVolumes()) {
            if (storageVolume != null && storageVolume.isRemovable()) {
                ?? r0 = storageVolume;
                r0.getDescription(context);
                r0.getState();
                r0.isEmulated();
                r0.isRemovable();
                try {
                    Method declaredMethod = Class.forName(r0.getClass().getName()).getDeclaredMethod("getPath", new Class[0]);
                    declaredMethod.setAccessible(true);
                    r0 = (String) declaredMethod.invoke(storageVolume, new Object[0]);
                    return r0;
                } catch (ClassNotFoundException unused) {
                    r0.printStackTrace();
                } catch (IllegalAccessException unused2) {
                    r0.printStackTrace();
                } catch (NoSuchMethodException unused3) {
                    r0.printStackTrace();
                } catch (InvocationTargetException unused4) {
                    r0.printStackTrace();
                }
            }
        }
        return null;
    }
}
