package com.autel.drone.sdk.pbprotocol.interaction.msg;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��8\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000b\n��\n\u0002\u0010\b\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0016\u0018�� \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0006\u0010\t\u001a\u00020\u0004J\b\u0010\n\u001a\u00020\u0004H\u0016J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u0004J\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016J\u001a\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016J0\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n��¨\u0006\u001c"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor;", "", "()V", "mMarkCancel", "", "ackType", "", "msg", "Lcom/autel/drone/sdk/pbprotocol/interaction/msg/BaseProtoMsg;", "innerCancel", "isCancel", "markCancel", "", "needCancel", "onFailed", "reason", "onSuccess", "src", "dst", "onUpdateProgress", "array", "", "offset", "len", "process", "speed", "", "Companion", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor.class */
public class ProtoMsgSendMonitor {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final int REASON_TIME_OUT_QUEUE = 1;
    public static final int REASON_TIME_OUT_ACK = 2;
    public static final int REASON_LOSS = 3;
    public static final int REASON_DISCONNECT = 4;
    public static final int REASON_CANCEL = 5;
    public static final int NO_ACK = -1;
    private boolean mMarkCancel;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��¨\u0006\n"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor$Companion;", "", "()V", "NO_ACK", "", "REASON_CANCEL", "REASON_DISCONNECT", "REASON_LOSS", "REASON_TIME_OUT_ACK", "REASON_TIME_OUT_QUEUE", "protocol_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/msg/ProtoMsgSendMonitor$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public int ackType(@NotNull BaseProtoMsg baseProtoMsg) {
        Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
        return baseProtoMsg.ackType();
    }

    public void onSuccess(@NotNull BaseProtoMsg baseProtoMsg, @Nullable BaseProtoMsg baseProtoMsg2) {
        Intrinsics.checkNotNullParameter(baseProtoMsg, "src");
    }

    public void onFailed(@NotNull BaseProtoMsg baseProtoMsg, int i) {
        Intrinsics.checkNotNullParameter(baseProtoMsg, "msg");
    }

    public int onUpdateProgress(@NotNull byte[] bArr, int i, int i2, int i3, float f) {
        Intrinsics.checkNotNullParameter(bArr, "array");
        return 0;
    }

    public final boolean needCancel() {
        return isCancel() || this.mMarkCancel;
    }

    public final void markCancel() {
        this.mMarkCancel = true;
    }

    public final boolean innerCancel() {
        return this.mMarkCancel;
    }

    public boolean isCancel() {
        return false;
    }
}
