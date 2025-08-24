package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.bean;

import com.autel.base.proguard.r0;
import com.autel.base.proguard.y;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.aiservice.enums.DetectTargetEnum;
import com.google.protobuf.ByteString;
import io.netty.channel.internal.ChannelUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��8\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n��\b\u0086\b\u0018��2\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u000bHÆ\u0003J\t\u0010;\u001a\u00020\u000bHÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\t\u0010=\u001a\u00020\u000bHÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\bHÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003J\t\u0010E\u001a\u00020\u000bHÆ\u0003J\t\u0010F\u001a\u00020\u000bHÆ\u0003J\u0097\u0001\u0010G\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u000bHÖ\u0001J\t\u0010L\u001a\u00020MHÖ\u0001R\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001a\u0010\r\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b7\u0010\u001a\"\u0004\b8\u0010\u001c¨\u0006N"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/ObjectInfoBean;", "", "startX", "", "startY", "width", "height", "type", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "confidence", "objectId", "", "status", "truncation", "occlusion", "pose", "age", "gesture", "info", "Lcom/google/protobuf/ByteString;", "(FFFFLcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;FIIIIIIILcom/google/protobuf/ByteString;)V", "getAge", "()I", "setAge", "(I)V", "getConfidence", "()F", "setConfidence", "(F)V", "getGesture", "setGesture", "getHeight", "setHeight", "getInfo", "()Lcom/google/protobuf/ByteString;", "setInfo", "(Lcom/google/protobuf/ByteString;)V", "getObjectId", "setObjectId", "getOcclusion", "setOcclusion", "getPose", "setPose", "getStartX", "setStartX", "getStartY", "setStartY", "getStatus", "setStatus", "getTruncation", "setTruncation", "getType", "()Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;", "setType", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/enums/DetectTargetEnum;)V", "getWidth", "setWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/aiservice/bean/ObjectInfoBean.class */
public final class ObjectInfoBean {
    private float startX;
    private float startY;
    private float width;
    private float height;

    @NotNull
    private DetectTargetEnum type;
    private float confidence;
    private int objectId;
    private int status;
    private int truncation;
    private int occlusion;
    private int pose;
    private int age;
    private int gesture;

    @Nullable
    private ByteString info;

    public ObjectInfoBean(float f, float f2, float f3, float f4, @NotNull DetectTargetEnum detectTargetEnum, float f5, int i, int i2, int i3, int i4, int i5, int i6, int i7, @Nullable ByteString byteString) {
        Intrinsics.checkNotNullParameter(detectTargetEnum, "type");
        this.startX = f;
        this.startY = f2;
        this.width = f3;
        this.height = f4;
        this.type = detectTargetEnum;
        this.confidence = f5;
        this.objectId = i;
        this.status = i2;
        this.truncation = i3;
        this.occlusion = i4;
        this.pose = i5;
        this.age = i6;
        this.gesture = i7;
        this.info = byteString;
    }

    public /* synthetic */ ObjectInfoBean(float f, float f2, float f3, float f4, DetectTargetEnum detectTargetEnum, float f5, int i, int i2, int i3, int i4, int i5, int i6, int i7, ByteString byteString, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? 0.0f : f, (i8 & 2) != 0 ? 0.0f : f2, (i8 & 4) != 0 ? 0.0f : f3, (i8 & 8) != 0 ? 0.0f : f4, (i8 & 16) != 0 ? DetectTargetEnum.UNKNOWN : detectTargetEnum, (i8 & 32) != 0 ? 0.0f : f5, (i8 & 64) != 0 ? 0 : i, (i8 & 128) != 0 ? 0 : i2, (i8 & 256) != 0 ? 0 : i3, (i8 & 512) != 0 ? 0 : i4, (i8 & 1024) != 0 ? 0 : i5, (i8 & 2048) != 0 ? 0 : i6, (i8 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0 ? 0 : i7, (i8 & 8192) != 0 ? null : byteString);
    }

    public static /* synthetic */ ObjectInfoBean copy$default(ObjectInfoBean objectInfoBean, float f, float f2, float f3, float f4, DetectTargetEnum detectTargetEnum, float f5, int i, int i2, int i3, int i4, int i5, int i6, int i7, ByteString byteString, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            f = objectInfoBean.startX;
        }
        if ((i8 & 2) != 0) {
            f2 = objectInfoBean.startY;
        }
        if ((i8 & 4) != 0) {
            f3 = objectInfoBean.width;
        }
        if ((i8 & 8) != 0) {
            f4 = objectInfoBean.height;
        }
        if ((i8 & 16) != 0) {
            detectTargetEnum = objectInfoBean.type;
        }
        if ((i8 & 32) != 0) {
            f5 = objectInfoBean.confidence;
        }
        if ((i8 & 64) != 0) {
            i = objectInfoBean.objectId;
        }
        if ((i8 & 128) != 0) {
            i2 = objectInfoBean.status;
        }
        if ((i8 & 256) != 0) {
            i3 = objectInfoBean.truncation;
        }
        if ((i8 & 512) != 0) {
            i4 = objectInfoBean.occlusion;
        }
        if ((i8 & 1024) != 0) {
            i5 = objectInfoBean.pose;
        }
        if ((i8 & 2048) != 0) {
            i6 = objectInfoBean.age;
        }
        if ((i8 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            i7 = objectInfoBean.gesture;
        }
        if ((i8 & 8192) != 0) {
            byteString = objectInfoBean.info;
        }
        return objectInfoBean.copy(f, f2, f3, f4, detectTargetEnum, f5, i, i2, i3, i4, i5, i6, i7, byteString);
    }

    public ObjectInfoBean() {
        this(0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, null, 16383, null);
    }

    public final float getStartX() {
        return this.startX;
    }

    public final void setStartX(float f) {
        this.startX = f;
    }

    public final float getStartY() {
        return this.startY;
    }

    public final void setStartY(float f) {
        this.startY = f;
    }

    public final float getWidth() {
        return this.width;
    }

    public final void setWidth(float f) {
        this.width = f;
    }

    public final float getHeight() {
        return this.height;
    }

    public final void setHeight(float f) {
        this.height = f;
    }

    @NotNull
    public final DetectTargetEnum getType() {
        return this.type;
    }

    public final void setType(@NotNull DetectTargetEnum detectTargetEnum) {
        Intrinsics.checkNotNullParameter(detectTargetEnum, "<set-?>");
        this.type = detectTargetEnum;
    }

    public final float getConfidence() {
        return this.confidence;
    }

    public final void setConfidence(float f) {
        this.confidence = f;
    }

    public final int getObjectId() {
        return this.objectId;
    }

    public final void setObjectId(int i) {
        this.objectId = i;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final int getTruncation() {
        return this.truncation;
    }

    public final void setTruncation(int i) {
        this.truncation = i;
    }

    public final int getOcclusion() {
        return this.occlusion;
    }

    public final void setOcclusion(int i) {
        this.occlusion = i;
    }

    public final int getPose() {
        return this.pose;
    }

    public final void setPose(int i) {
        this.pose = i;
    }

    public final int getAge() {
        return this.age;
    }

    public final void setAge(int i) {
        this.age = i;
    }

    public final int getGesture() {
        return this.gesture;
    }

    public final void setGesture(int i) {
        this.gesture = i;
    }

    @Nullable
    public final ByteString getInfo() {
        return this.info;
    }

    public final void setInfo(@Nullable ByteString byteString) {
        this.info = byteString;
    }

    public final float component1() {
        return this.startX;
    }

    public final float component2() {
        return this.startY;
    }

    public final float component3() {
        return this.width;
    }

    public final float component4() {
        return this.height;
    }

    @NotNull
    public final DetectTargetEnum component5() {
        return this.type;
    }

    public final float component6() {
        return this.confidence;
    }

    public final int component7() {
        return this.objectId;
    }

    public final int component8() {
        return this.status;
    }

    public final int component9() {
        return this.truncation;
    }

    public final int component10() {
        return this.occlusion;
    }

    public final int component11() {
        return this.pose;
    }

    public final int component12() {
        return this.age;
    }

    public final int component13() {
        return this.gesture;
    }

    @Nullable
    public final ByteString component14() {
        return this.info;
    }

    @NotNull
    public final ObjectInfoBean copy(float f, float f2, float f3, float f4, @NotNull DetectTargetEnum detectTargetEnum, float f5, int i, int i2, int i3, int i4, int i5, int i6, int i7, @Nullable ByteString byteString) {
        Intrinsics.checkNotNullParameter(detectTargetEnum, "type");
        return new ObjectInfoBean(f, f2, f3, f4, detectTargetEnum, f5, i, i2, i3, i4, i5, i6, i7, byteString);
    }

    @NotNull
    public String toString() {
        return "ObjectInfoBean(startX=" + this.startX + ", startY=" + this.startY + ", width=" + this.width + ", height=" + this.height + ", type=" + this.type + ", confidence=" + this.confidence + ", objectId=" + this.objectId + ", status=" + this.status + ", truncation=" + this.truncation + ", occlusion=" + this.occlusion + ", pose=" + this.pose + ", age=" + this.age + ", gesture=" + this.gesture + ", info=" + this.info + ")";
    }

    public int hashCode() {
        int iA = r0.a(this.gesture, r0.a(this.age, r0.a(this.pose, r0.a(this.occlusion, r0.a(this.truncation, r0.a(this.status, r0.a(this.objectId, y.a(this.confidence, (this.type.hashCode() + y.a(this.height, y.a(this.width, y.a(this.startY, Float.hashCode(this.startX) * 31, 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        ByteString byteString = this.info;
        return iA + (byteString == null ? 0 : byteString.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectInfoBean)) {
            return false;
        }
        ObjectInfoBean objectInfoBean = (ObjectInfoBean) obj;
        return Intrinsics.areEqual(Float.valueOf(this.startX), Float.valueOf(objectInfoBean.startX)) && Intrinsics.areEqual(Float.valueOf(this.startY), Float.valueOf(objectInfoBean.startY)) && Intrinsics.areEqual(Float.valueOf(this.width), Float.valueOf(objectInfoBean.width)) && Intrinsics.areEqual(Float.valueOf(this.height), Float.valueOf(objectInfoBean.height)) && this.type == objectInfoBean.type && Intrinsics.areEqual(Float.valueOf(this.confidence), Float.valueOf(objectInfoBean.confidence)) && this.objectId == objectInfoBean.objectId && this.status == objectInfoBean.status && this.truncation == objectInfoBean.truncation && this.occlusion == objectInfoBean.occlusion && this.pose == objectInfoBean.pose && this.age == objectInfoBean.age && this.gesture == objectInfoBean.gesture && Intrinsics.areEqual(this.info, objectInfoBean.info);
    }
}
