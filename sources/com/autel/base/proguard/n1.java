package com.autel.base.proguard;

import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbManager;
import android.os.ParcelFileDescriptor;
import com.autel.drone.sdk.log.SDKLog;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: expose-release.aar:classes.jar:com/autel/base/proguard/n1.class */
public final class n1 implements i0 {

    @NotNull
    public final UsbAccessory a;

    @Nullable
    public final v b;

    @NotNull
    public final ParcelFileDescriptor c;

    @NotNull
    public final FileInputStream d;

    @NotNull
    public final FileOutputStream e;
    public boolean f;

    @NotNull
    public final String[] g;

    @NotNull
    public final r1[] h;

    @NotNull
    public final Thread[] i;

    public n1(@NotNull UsbAccessory usbAccessory, @NotNull UsbManager usbManager, @Nullable v vVar) {
        Intrinsics.checkNotNullParameter(usbAccessory, "mAccessoryDevice");
        Intrinsics.checkNotNullParameter(usbManager, "usbManager");
        this.a = usbAccessory;
        this.b = vVar;
        this.g = new String[]{"UsbAccessoryReceiveThread", "UsbAccessorySendThread"};
        r1[] r1VarArr = new r1[2];
        for (int i = 0; i < 2; i++) {
            r1VarArr[i] = null;
        }
        this.h = r1VarArr;
        Thread[] threadArr = new Thread[2];
        for (int i2 = 0; i2 < 2; i2++) {
            threadArr[i2] = null;
        }
        this.i = threadArr;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenAccessory = usbManager.openAccessory(this.a);
            Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpenAccessory, "usbManager.openAccessory(mAccessoryDevice)");
            this.c = parcelFileDescriptorOpenAccessory;
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenAccessory.getFileDescriptor());
            this.d = fileInputStream;
            FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenAccessory.getFileDescriptor());
            this.e = fileOutputStream;
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            SDKLog.d("n1", "init fileDescriptor:" + parcelFileDescriptorOpenAccessory + ",inputStream:" + fileInputStream + " ,outputStream:" + fileOutputStream);
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            SDKLog.e("n1", "open stream error," + e.getMessage());
            throw new IllegalStateException(e.getMessage());
        }
    }

    @Override // com.autel.base.proguard.i0
    @NotNull
    public final void type() {
    }

    @Override // com.autel.base.proguard.i0
    public final boolean a() {
        return !this.f;
    }

    @Override // com.autel.base.proguard.i0
    public final void getDeviceId() {
    }

    public final boolean a(@Nullable UsbAccessory usbAccessory) {
        if (Intrinsics.areEqual(this.a.getManufacturer(), usbAccessory == null ? null : usbAccessory.getManufacturer())) {
            if (Intrinsics.areEqual(this.a.getModel(), usbAccessory == null ? null : usbAccessory.getModel())) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        Intrinsics.checkNotNullExpressionValue("n1", "TAG");
        SDKLog.i("n1", "Usb Accessory start work");
        this.h[0] = new o1(this.g[0], this.b, this, this.d);
        this.h[1] = new p1(this.g[1], this.b, this, this.e);
        int i = 0;
        int length = this.h.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = i + 1;
            this.i[i] = new Thread(this.h[i], this.g[i]);
            Thread thread = this.i[i];
            if (thread != null) {
                thread.start();
            }
            if (i2 > length) {
                return;
            } else {
                i = i2;
            }
        }
    }

    public final void a(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            Intrinsics.checkNotNullExpressionValue("n1", "TAG");
            SDKLog.w("n1", "Usb Accessory close error ", e);
        }
    }
}
