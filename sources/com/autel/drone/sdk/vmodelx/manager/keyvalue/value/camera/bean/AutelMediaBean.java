package com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean;

import android.text.TextUtils;
import autel.protocol.MessageTypeOuterClass;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import io.netty.channel.internal.ChannelUtils;
import io.netty.handler.ssl.SslContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��.\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n��\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010!\n\u0002\bN\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018��2\u00020\u0001BÇ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020��0\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0019J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\u0010\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000f\u0010U\u001a\b\u0012\u0004\u0012\u00020��0\u0015HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010X\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010BJ\u000b\u0010[\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u0010_\u001a\u00020\u0007HÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJò\u0001\u0010a\u001a\u00020��2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020��0\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010bJ\u0013\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010f\u001a\u00020\u0005J\u0006\u0010g\u001a\u00020\u0005J\u0006\u0010h\u001a\u00020\u0005J\u0006\u0010i\u001a\u00020\u0005J\t\u0010j\u001a\u00020\u0003HÖ\u0001J\t\u0010k\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b'\u0010\u001b\"\u0004\b(\u0010\u001dR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020��0\u0015X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b-\u0010\u001b\"\u0004\b.\u0010\u001dR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010\u001dR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b9\u0010 \"\u0004\b:\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b;\u0010 \"\u0004\b<\u0010\"R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b=\u0010 \"\u0004\b>\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b?\u0010 \"\u0004\b@\u0010\"R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010E\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bF\u0010 \"\u0004\bG\u0010\"R\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001e\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\bL\u0010\u001b\"\u0004\bM\u0010\u001d¨\u0006l"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AutelMediaBean;", "", "index", "", "path", "", "size", "", "name", "thumbnail", "screennail", "mediaType", "timestamp", "width", "height", "fps", "codingType", "duration", "fileType", "encrypted", "filelist", "", "preview", "cameraType", SslContext.ALIAS, "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getCameraType", "()Ljava/lang/Integer;", "setCameraType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCodingType", "()Ljava/lang/String;", "setCodingType", "(Ljava/lang/String;)V", "getDuration", "setDuration", "getEncrypted", "setEncrypted", "getFileType", "setFileType", "getFilelist", "()Ljava/util/List;", "setFilelist", "(Ljava/util/List;)V", "getFps", "setFps", "getHeight", "setHeight", "getIndex", "()I", "setIndex", "(I)V", "getKey", "setKey", "getMediaType", "setMediaType", "getName", "setName", "getPath", "setPath", "getPreview", "setPreview", "getScreennail", "setScreennail", "getSize", "()Ljava/lang/Long;", "setSize", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getThumbnail", "setThumbnail", "getTimestamp", "()J", "setTimestamp", "(J)V", "getWidth", "setWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AutelMediaBean;", "equals", "", "other", "getOriginPath", "getPreviewPath", "getScreennailPath", "getThumbnailPath", "hashCode", "toString", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/keyvalue/value/camera/bean/AutelMediaBean.class */
public final class AutelMediaBean {
    private int index;

    @Nullable
    private String path;

    @Nullable
    private Long size;

    @Nullable
    private String name;

    @Nullable
    private String thumbnail;

    @Nullable
    private String screennail;

    @Nullable
    private Integer mediaType;
    private long timestamp;

    @Nullable
    private Integer width;

    @Nullable
    private Integer height;

    @Nullable
    private Integer fps;

    @Nullable
    private String codingType;

    @Nullable
    private Integer duration;

    @Nullable
    private Integer fileType;

    @Nullable
    private Integer encrypted;

    @NotNull
    private List<AutelMediaBean> filelist;

    @Nullable
    private String preview;

    @Nullable
    private Integer cameraType;

    @Nullable
    private String key;

    public AutelMediaBean(int i, @Nullable String str, @Nullable Long l, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, long j, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str5, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @NotNull List<AutelMediaBean> list, @Nullable String str6, @Nullable Integer num8, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(list, "filelist");
        this.index = i;
        this.path = str;
        this.size = l;
        this.name = str2;
        this.thumbnail = str3;
        this.screennail = str4;
        this.mediaType = num;
        this.timestamp = j;
        this.width = num2;
        this.height = num3;
        this.fps = num4;
        this.codingType = str5;
        this.duration = num5;
        this.fileType = num6;
        this.encrypted = num7;
        this.filelist = list;
        this.preview = str6;
        this.cameraType = num8;
        this.key = str7;
    }

    public /* synthetic */ AutelMediaBean(int i, String str, Long l, String str2, String str3, String str4, Integer num, long j, Integer num2, Integer num3, Integer num4, String str5, Integer num5, Integer num6, Integer num7, List list, String str6, Integer num8, String str7, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        j = (i2 & 128) != 0 ? 0L : j;
        if ((i2 & 32768) != 0) {
            list = arrayList;
            ArrayList arrayList = new ArrayList();
        }
        this(i, str, l, str2, str3, str4, num, j, num2, num3, num4, str5, num5, num6, num7, list, str6, num8, str7);
    }

    public static /* synthetic */ AutelMediaBean copy$default(AutelMediaBean autelMediaBean, int i, String str, Long l, String str2, String str3, String str4, Integer num, long j, Integer num2, Integer num3, Integer num4, String str5, Integer num5, Integer num6, Integer num7, List list, String str6, Integer num8, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = autelMediaBean.index;
        }
        if ((i2 & 2) != 0) {
            str = autelMediaBean.path;
        }
        if ((i2 & 4) != 0) {
            l = autelMediaBean.size;
        }
        if ((i2 & 8) != 0) {
            str2 = autelMediaBean.name;
        }
        if ((i2 & 16) != 0) {
            str3 = autelMediaBean.thumbnail;
        }
        if ((i2 & 32) != 0) {
            str4 = autelMediaBean.screennail;
        }
        if ((i2 & 64) != 0) {
            num = autelMediaBean.mediaType;
        }
        if ((i2 & 128) != 0) {
            j = autelMediaBean.timestamp;
        }
        if ((i2 & 256) != 0) {
            num2 = autelMediaBean.width;
        }
        if ((i2 & 512) != 0) {
            num3 = autelMediaBean.height;
        }
        if ((i2 & 1024) != 0) {
            num4 = autelMediaBean.fps;
        }
        if ((i2 & 2048) != 0) {
            str5 = autelMediaBean.codingType;
        }
        if ((i2 & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0) {
            num5 = autelMediaBean.duration;
        }
        if ((i2 & 8192) != 0) {
            num6 = autelMediaBean.fileType;
        }
        if ((i2 & 16384) != 0) {
            num7 = autelMediaBean.encrypted;
        }
        if ((i2 & 32768) != 0) {
            list = autelMediaBean.filelist;
        }
        if ((i2 & 65536) != 0) {
            str6 = autelMediaBean.preview;
        }
        if ((i2 & MessageTypeOuterClass.MessageType.CAMERA_REBOOT_MSG_VALUE) != 0) {
            num8 = autelMediaBean.cameraType;
        }
        if ((i2 & 262144) != 0) {
            str7 = autelMediaBean.key;
        }
        return autelMediaBean.copy(i, str, l, str2, str3, str4, num, j, num2, num3, num4, str5, num5, num6, num7, list, str6, num8, str7);
    }

    public final int getIndex() {
        return this.index;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    public final void setPath(@Nullable String str) {
        this.path = str;
    }

    @Nullable
    public final Long getSize() {
        return this.size;
    }

    public final void setSize(@Nullable Long l) {
        this.size = l;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    @Nullable
    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final void setThumbnail(@Nullable String str) {
        this.thumbnail = str;
    }

    @Nullable
    public final String getScreennail() {
        return this.screennail;
    }

    public final void setScreennail(@Nullable String str) {
        this.screennail = str;
    }

    @Nullable
    public final Integer getMediaType() {
        return this.mediaType;
    }

    public final void setMediaType(@Nullable Integer num) {
        this.mediaType = num;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    public final void setWidth(@Nullable Integer num) {
        this.width = num;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    public final void setHeight(@Nullable Integer num) {
        this.height = num;
    }

    @Nullable
    public final Integer getFps() {
        return this.fps;
    }

    public final void setFps(@Nullable Integer num) {
        this.fps = num;
    }

    @Nullable
    public final String getCodingType() {
        return this.codingType;
    }

    public final void setCodingType(@Nullable String str) {
        this.codingType = str;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    public final void setDuration(@Nullable Integer num) {
        this.duration = num;
    }

    @Nullable
    public final Integer getFileType() {
        return this.fileType;
    }

    public final void setFileType(@Nullable Integer num) {
        this.fileType = num;
    }

    @Nullable
    public final Integer getEncrypted() {
        return this.encrypted;
    }

    public final void setEncrypted(@Nullable Integer num) {
        this.encrypted = num;
    }

    @NotNull
    public final List<AutelMediaBean> getFilelist() {
        return this.filelist;
    }

    public final void setFilelist(@NotNull List<AutelMediaBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.filelist = list;
    }

    @Nullable
    public final String getPreview() {
        return this.preview;
    }

    public final void setPreview(@Nullable String str) {
        this.preview = str;
    }

    @Nullable
    public final Integer getCameraType() {
        return this.cameraType;
    }

    public final void setCameraType(@Nullable Integer num) {
        this.cameraType = num;
    }

    @Nullable
    public final String getKey() {
        return this.key;
    }

    public final void setKey(@Nullable String str) {
        this.key = str;
    }

    @NotNull
    public final String getThumbnailPath() {
        return !TextUtils.isEmpty(this.thumbnail) ? FileConstants.ALBUM_BASE_IP + this.thumbnail : "";
    }

    @NotNull
    public final String getPreviewPath() {
        return !TextUtils.isEmpty(this.preview) ? FileConstants.ALBUM_BASE_IP + this.preview : "";
    }

    @NotNull
    public final String getOriginPath() {
        return !TextUtils.isEmpty(this.path) ? FileConstants.ALBUM_BASE_IP + this.path : "";
    }

    @NotNull
    public final String getScreennailPath() {
        return !TextUtils.isEmpty(this.screennail) ? FileConstants.ALBUM_BASE_IP + this.screennail : "";
    }

    public final int component1() {
        return this.index;
    }

    @Nullable
    public final String component2() {
        return this.path;
    }

    @Nullable
    public final Long component3() {
        return this.size;
    }

    @Nullable
    public final String component4() {
        return this.name;
    }

    @Nullable
    public final String component5() {
        return this.thumbnail;
    }

    @Nullable
    public final String component6() {
        return this.screennail;
    }

    @Nullable
    public final Integer component7() {
        return this.mediaType;
    }

    public final long component8() {
        return this.timestamp;
    }

    @Nullable
    public final Integer component9() {
        return this.width;
    }

    @Nullable
    public final Integer component10() {
        return this.height;
    }

    @Nullable
    public final Integer component11() {
        return this.fps;
    }

    @Nullable
    public final String component12() {
        return this.codingType;
    }

    @Nullable
    public final Integer component13() {
        return this.duration;
    }

    @Nullable
    public final Integer component14() {
        return this.fileType;
    }

    @Nullable
    public final Integer component15() {
        return this.encrypted;
    }

    @NotNull
    public final List<AutelMediaBean> component16() {
        return this.filelist;
    }

    @Nullable
    public final String component17() {
        return this.preview;
    }

    @Nullable
    public final Integer component18() {
        return this.cameraType;
    }

    @Nullable
    public final String component19() {
        return this.key;
    }

    @NotNull
    public final AutelMediaBean copy(int i, @Nullable String str, @Nullable Long l, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Integer num, long j, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable String str5, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7, @NotNull List<AutelMediaBean> list, @Nullable String str6, @Nullable Integer num8, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(list, "filelist");
        return new AutelMediaBean(i, str, l, str2, str3, str4, num, j, num2, num3, num4, str5, num5, num6, num7, list, str6, num8, str7);
    }

    @NotNull
    public String toString() {
        int i = this.index;
        String str = this.path;
        Long l = this.size;
        String str2 = this.name;
        String str3 = this.thumbnail;
        String str4 = this.screennail;
        Integer num = this.mediaType;
        long j = this.timestamp;
        Integer num2 = this.width;
        Integer num3 = this.height;
        Integer num4 = this.fps;
        String str5 = this.codingType;
        Integer num5 = this.duration;
        Integer num6 = this.fileType;
        Integer num7 = this.encrypted;
        List<AutelMediaBean> list = this.filelist;
        String str6 = this.preview;
        Integer num8 = this.cameraType;
        String str7 = this.key;
        return "AutelMediaBean(index=" + i + ", path=" + str + ", size=" + l + ", name=" + str2 + ", thumbnail=" + str3 + ", screennail=" + str4 + ", mediaType=" + num + ", timestamp=" + j + ", width=" + i + ", height=" + num2 + ", fps=" + num3 + ", codingType=" + num4 + ", duration=" + str5 + ", fileType=" + num5 + ", encrypted=" + num6 + ", filelist=" + num7 + ", preview=" + list + ", cameraType=" + str6 + ", key=" + num8 + ")";
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.index) * 31;
        String str = this.path;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.size;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbnail;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.screennail;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.mediaType;
        int iHashCode7 = (Long.hashCode(this.timestamp) + ((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        Integer num2 = this.width;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.height;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.fps;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str5 = this.codingType;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num5 = this.duration;
        int iHashCode12 = (iHashCode11 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.fileType;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.encrypted;
        int iHashCode14 = (this.filelist.hashCode() + ((iHashCode13 + (num7 == null ? 0 : num7.hashCode())) * 31)) * 31;
        String str6 = this.preview;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num8 = this.cameraType;
        int iHashCode16 = (iHashCode15 + (num8 == null ? 0 : num8.hashCode())) * 31;
        String str7 = this.key;
        return iHashCode16 + (str7 == null ? 0 : str7.hashCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutelMediaBean)) {
            return false;
        }
        AutelMediaBean autelMediaBean = (AutelMediaBean) obj;
        return this.index == autelMediaBean.index && Intrinsics.areEqual(this.path, autelMediaBean.path) && Intrinsics.areEqual(this.size, autelMediaBean.size) && Intrinsics.areEqual(this.name, autelMediaBean.name) && Intrinsics.areEqual(this.thumbnail, autelMediaBean.thumbnail) && Intrinsics.areEqual(this.screennail, autelMediaBean.screennail) && Intrinsics.areEqual(this.mediaType, autelMediaBean.mediaType) && this.timestamp == autelMediaBean.timestamp && Intrinsics.areEqual(this.width, autelMediaBean.width) && Intrinsics.areEqual(this.height, autelMediaBean.height) && Intrinsics.areEqual(this.fps, autelMediaBean.fps) && Intrinsics.areEqual(this.codingType, autelMediaBean.codingType) && Intrinsics.areEqual(this.duration, autelMediaBean.duration) && Intrinsics.areEqual(this.fileType, autelMediaBean.fileType) && Intrinsics.areEqual(this.encrypted, autelMediaBean.encrypted) && Intrinsics.areEqual(this.filelist, autelMediaBean.filelist) && Intrinsics.areEqual(this.preview, autelMediaBean.preview) && Intrinsics.areEqual(this.cameraType, autelMediaBean.cameraType) && Intrinsics.areEqual(this.key, autelMediaBean.key);
    }
}
