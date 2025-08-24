package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import android.os.Parcel;
import android.os.Parcelable;
import autel.protocol.VersionMessage;
import com.autel.base.proguard.r0;
import com.autel.base.proguard.t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u000b\n��\n\u0002\u0010��\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018�� B2\u00020\u0001:\u0001BB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bk\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b¢\u0006\u0002\u0010\u0012J\u000b\u0010-\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010.\u001a\u00020\bHÆ\u0003J\t\u0010/\u001a\u00020\bHÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\bHÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\u000fHÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003Jo\u00107\u001a\u00020��2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\bHÆ\u0001J\b\u00108\u001a\u00020\u000fH\u0016J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020\u000fHÖ\u0001J\t\u0010>\u001a\u00020\u0006HÖ\u0001J\u0018\u0010?\u001a\u00020@2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u000fH\u0016R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006C"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "filePath", "", "latitude", "", "longitude", "altitude", "heading", "cameraPitch", "cameraYaw", "zoom", "", "cameraRoll", "height", "(Ljava/lang/String;DDDDDDIDD)V", "getAltitude", "()D", "setAltitude", "(D)V", "getCameraPitch", "setCameraPitch", "getCameraRoll", "setCameraRoll", "getCameraYaw", "setCameraYaw", "getFilePath", "()Ljava/lang/String;", "setFilePath", "(Ljava/lang/String;)V", "getHeading", "setHeading", "getHeight", "setHeight", "getLatitude", "setLatitude", "getLongitude", "setLongitude", "getZoom", "()I", "setZoom", "(I)V", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean.class */
public final class MissionRecordWaypointBean implements Parcelable {

    @NotNull
    public static final CREATOR CREATOR = new CREATOR(null);

    @Nullable
    private String filePath;
    private double latitude;
    private double longitude;
    private double altitude;
    private double heading;
    private double cameraPitch;
    private double cameraYaw;
    private int zoom;
    private double cameraRoll;
    private double height;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0011\n��\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018��2\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/MissionRecordWaypointBean$CREATOR.class */
    public static final class CREATOR implements Parcelable.Creator<MissionRecordWaypointBean> {
        private CREATOR() {
        }

        public /* synthetic */ CREATOR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public MissionRecordWaypointBean createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MissionRecordWaypointBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public MissionRecordWaypointBean[] newArray(int i) {
            return new MissionRecordWaypointBean[i];
        }
    }

    public MissionRecordWaypointBean(@Nullable String str, double d, double d2, double d3, double d4, double d5, double d6, int i, double d7, double d8) {
        this.filePath = str;
        this.latitude = d;
        this.longitude = d2;
        this.altitude = d3;
        this.heading = d4;
        this.cameraPitch = d5;
        this.cameraYaw = d6;
        this.zoom = i;
        this.cameraRoll = d7;
        this.height = d8;
    }

    public /* synthetic */ MissionRecordWaypointBean(String str, double d, double d2, double d3, double d4, double d5, double d6, int i, double d7, double d8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? 0.0d : d, (i2 & 4) != 0 ? 0.0d : d2, (i2 & 8) != 0 ? 0.0d : d3, (i2 & 16) != 0 ? 0.0d : d4, (i2 & 32) != 0 ? 0.0d : d5, (i2 & 64) != 0 ? 0.0d : d6, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? 0.0d : d7, (i2 & 512) != 0 ? 0.0d : d8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MissionRecordWaypointBean(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readDouble(), parcel.readInt(), parcel.readDouble(), parcel.readDouble());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    public static /* synthetic */ MissionRecordWaypointBean copy$default(MissionRecordWaypointBean missionRecordWaypointBean, String str, double d, double d2, double d3, double d4, double d5, double d6, int i, double d7, double d8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = missionRecordWaypointBean.filePath;
        }
        if ((i2 & 2) != 0) {
            d = missionRecordWaypointBean.latitude;
        }
        if ((i2 & 4) != 0) {
            d2 = missionRecordWaypointBean.longitude;
        }
        if ((i2 & 8) != 0) {
            d3 = missionRecordWaypointBean.altitude;
        }
        if ((i2 & 16) != 0) {
            d4 = missionRecordWaypointBean.heading;
        }
        if ((i2 & 32) != 0) {
            d5 = missionRecordWaypointBean.cameraPitch;
        }
        if ((i2 & 64) != 0) {
            d6 = missionRecordWaypointBean.cameraYaw;
        }
        if ((i2 & 128) != 0) {
            i = missionRecordWaypointBean.zoom;
        }
        if ((i2 & 256) != 0) {
            d7 = missionRecordWaypointBean.cameraRoll;
        }
        if ((i2 & 512) != 0) {
            d8 = missionRecordWaypointBean.height;
        }
        return missionRecordWaypointBean.copy(str, d, d2, d3, d4, d5, d6, i, d7, d8);
    }

    public MissionRecordWaypointBean() {
        this(null, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0, 0.0d, 0.0d, VersionMessage.DRONE_COMPONENT_TYPE.COMPONENT_TYPE_MICRO_FTP_VALUE, null);
    }

    @Nullable
    public final String getFilePath() {
        return this.filePath;
    }

    public final void setFilePath(@Nullable String str) {
        this.filePath = str;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final void setLatitude(double d) {
        this.latitude = d;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final void setLongitude(double d) {
        this.longitude = d;
    }

    public final double getAltitude() {
        return this.altitude;
    }

    public final void setAltitude(double d) {
        this.altitude = d;
    }

    public final double getHeading() {
        return this.heading;
    }

    public final void setHeading(double d) {
        this.heading = d;
    }

    public final double getCameraPitch() {
        return this.cameraPitch;
    }

    public final void setCameraPitch(double d) {
        this.cameraPitch = d;
    }

    public final double getCameraYaw() {
        return this.cameraYaw;
    }

    public final void setCameraYaw(double d) {
        this.cameraYaw = d;
    }

    public final int getZoom() {
        return this.zoom;
    }

    public final void setZoom(int i) {
        this.zoom = i;
    }

    public final double getCameraRoll() {
        return this.cameraRoll;
    }

    public final void setCameraRoll(double d) {
        this.cameraRoll = d;
    }

    public final double getHeight() {
        return this.height;
    }

    public final void setHeight(double d) {
        this.height = d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.filePath);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeDouble(this.altitude);
        parcel.writeDouble(this.heading);
        parcel.writeDouble(this.cameraPitch);
        parcel.writeDouble(this.cameraYaw);
        parcel.writeInt(this.zoom);
        parcel.writeDouble(this.cameraRoll);
        parcel.writeDouble(this.height);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String component1() {
        return this.filePath;
    }

    public final double component2() {
        return this.latitude;
    }

    public final double component3() {
        return this.longitude;
    }

    public final double component4() {
        return this.altitude;
    }

    public final double component5() {
        return this.heading;
    }

    public final double component6() {
        return this.cameraPitch;
    }

    public final double component7() {
        return this.cameraYaw;
    }

    public final int component8() {
        return this.zoom;
    }

    public final double component9() {
        return this.cameraRoll;
    }

    public final double component10() {
        return this.height;
    }

    @NotNull
    public final MissionRecordWaypointBean copy(@Nullable String str, double d, double d2, double d3, double d4, double d5, double d6, int i, double d7, double d8) {
        return new MissionRecordWaypointBean(str, d, d2, d3, d4, d5, d6, i, d7, d8);
    }

    @NotNull
    public String toString() {
        String str = this.filePath;
        double d = this.latitude;
        double d2 = this.longitude;
        double d3 = this.altitude;
        double d4 = this.heading;
        double d5 = this.cameraPitch;
        double d6 = this.cameraYaw;
        int i = this.zoom;
        double d7 = this.cameraRoll;
        double d8 = this.height;
        return "MissionRecordWaypointBean(filePath=" + str + ", latitude=" + d + ", longitude=" + str + ", altitude=" + d2 + ", heading=" + str + ", cameraPitch=" + d3 + ", cameraYaw=" + str + ", zoom=" + d4 + ", cameraRoll=" + str + ", height=" + d5 + ")";
    }

    public int hashCode() {
        String str = this.filePath;
        return Double.hashCode(this.height) + t.a(this.cameraRoll, r0.a(this.zoom, t.a(this.cameraYaw, t.a(this.cameraPitch, t.a(this.heading, t.a(this.altitude, t.a(this.longitude, t.a(this.latitude, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MissionRecordWaypointBean)) {
            return false;
        }
        MissionRecordWaypointBean missionRecordWaypointBean = (MissionRecordWaypointBean) obj;
        return Intrinsics.areEqual(this.filePath, missionRecordWaypointBean.filePath) && Intrinsics.areEqual(Double.valueOf(this.latitude), Double.valueOf(missionRecordWaypointBean.latitude)) && Intrinsics.areEqual(Double.valueOf(this.longitude), Double.valueOf(missionRecordWaypointBean.longitude)) && Intrinsics.areEqual(Double.valueOf(this.altitude), Double.valueOf(missionRecordWaypointBean.altitude)) && Intrinsics.areEqual(Double.valueOf(this.heading), Double.valueOf(missionRecordWaypointBean.heading)) && Intrinsics.areEqual(Double.valueOf(this.cameraPitch), Double.valueOf(missionRecordWaypointBean.cameraPitch)) && Intrinsics.areEqual(Double.valueOf(this.cameraYaw), Double.valueOf(missionRecordWaypointBean.cameraYaw)) && this.zoom == missionRecordWaypointBean.zoom && Intrinsics.areEqual(Double.valueOf(this.cameraRoll), Double.valueOf(missionRecordWaypointBean.cameraRoll)) && Intrinsics.areEqual(Double.valueOf(this.height), Double.valueOf(missionRecordWaypointBean.height));
    }
}
