package com.autel.bean.gimbal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001e\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\t\n��\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018��2\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/autel/bean/gimbal/ScreenDisplay;", "", "Position", "", "CameraNo", "", "ImageRect", "Lcom/autel/bean/gimbal/ImageRect;", "(IJLcom/autel/bean/gimbal/ImageRect;)V", "getCameraNo", "()J", "setCameraNo", "(J)V", "getImageRect", "()Lcom/autel/bean/gimbal/ImageRect;", "setImageRect", "(Lcom/autel/bean/gimbal/ImageRect;)V", "getPosition", "()I", "setPosition", "(I)V", "netty_module_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/bean/gimbal/ScreenDisplay.class */
public final class ScreenDisplay {
    private int Position;
    private long CameraNo;

    @NotNull
    private ImageRect ImageRect;

    public ScreenDisplay(int i, long j, @NotNull ImageRect imageRect) {
        Intrinsics.checkNotNullParameter(imageRect, "ImageRect");
        this.Position = i;
        this.CameraNo = j;
        this.ImageRect = imageRect;
    }

    public /* synthetic */ ScreenDisplay(int i, long j, ImageRect imageRect, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        i = (i2 & 1) != 0 ? 0 : i;
        j = (i2 & 2) != 0 ? 0L : j;
        if ((i2 & 4) != 0) {
            imageRect = imageRect;
            ImageRect imageRect2 = new ImageRect(0, 0, 0, 0, 15, null);
        }
        this(i, j, imageRect);
    }

    public ScreenDisplay() {
        this(0, 0L, null, 7, null);
    }

    public final int getPosition() {
        return this.Position;
    }

    public final void setPosition(int i) {
        this.Position = i;
    }

    public final long getCameraNo() {
        return this.CameraNo;
    }

    public final void setCameraNo(long j) {
        this.CameraNo = j;
    }

    @NotNull
    public final ImageRect getImageRect() {
        return this.ImageRect;
    }

    public final void setImageRect(@NotNull ImageRect imageRect) {
        Intrinsics.checkNotNullParameter(imageRect, "<set-?>");
        this.ImageRect = imageRect;
    }
}
