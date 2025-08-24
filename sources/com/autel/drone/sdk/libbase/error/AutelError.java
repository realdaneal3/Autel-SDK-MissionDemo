package com.autel.drone.sdk.libbase.error;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0018\n\u0002\u0018\u0002\n\u0002\u0010��\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u000e\n\u0002\b\f\u0018�� \u00102\u00020\u0001:\u0001\u0010B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/autel/drone/sdk/libbase/error/AutelError;", "", "errorCode", "Lcom/autel/drone/sdk/libbase/error/AutelErrorCode;", "desc", "", "(Lcom/autel/drone/sdk/libbase/error/AutelErrorCode;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "getErrorCode", "()Lcom/autel/drone/sdk/libbase/error/AutelErrorCode;", "setErrorCode", "(Lcom/autel/drone/sdk/libbase/error/AutelErrorCode;)V", "toString", "Companion", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/libbase/error/AutelError.class */
public final class AutelError {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final AutelError NORMAL = new AutelError(AutelErrorCode.NORMAL, "common success");

    @NotNull
    private static final AutelError COMMON_UNKNOWN = new AutelError(AutelErrorCode.UNKNOWN, "Server error");

    @NotNull
    private static final AutelError COMMON_CANCEL = new AutelError(AutelErrorCode.COMMAND_CANCEL, "The command is canceled");

    @NotNull
    private static final AutelError COMMON_TIMEOUT = new AutelError(AutelErrorCode.TIMEOUT, "The execution of this process has timed out");

    @NotNull
    private static final AutelError COMMON_DISCONNECTED;

    @NotNull
    private static final AutelError COMMON_DISCARD;

    @NotNull
    private static final AutelError COMMAND_FAILED;

    @NotNull
    private static final AutelError COMMAND_IS_NOT_SUPPORTED_FOR_CURRENT_VERSION;

    @NotNull
    private static final AutelError GET_RECENT_SMALL_THUMBNAIL_FAILURE;

    @NotNull
    private static final AutelError COMMON_PARSER_PARAMETER_FAILED;

    @NotNull
    private static final AutelError PANORAMA_SEND_MISSION_FAILURE;

    @NotNull
    private static final AutelError PANORAMA_FLY_START_FAILURE;

    @NotNull
    private static final AutelError PANORAMA_FLY_STOP_FAILURE;

    @NotNull
    private AutelErrorCode errorCode;

    @NotNull
    private String desc;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0010\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0018\u0010\u0006R\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u001a\u0010\u0006R\u0011\u0010\u001b\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u001c\u0010\u0006R\u0011\u0010\u001d\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u001e\u0010\u0006¨\u0006\u001f"}, d2 = {"Lcom/autel/drone/sdk/libbase/error/AutelError$Companion;", "", "()V", "COMMAND_FAILED", "Lcom/autel/drone/sdk/libbase/error/AutelError;", "getCOMMAND_FAILED", "()Lcom/autel/drone/sdk/libbase/error/AutelError;", "COMMAND_IS_NOT_SUPPORTED_FOR_CURRENT_VERSION", "getCOMMAND_IS_NOT_SUPPORTED_FOR_CURRENT_VERSION", "COMMON_CANCEL", "getCOMMON_CANCEL", "COMMON_DISCARD", "getCOMMON_DISCARD", "COMMON_DISCONNECTED", "getCOMMON_DISCONNECTED", "COMMON_PARSER_PARAMETER_FAILED", "getCOMMON_PARSER_PARAMETER_FAILED", "COMMON_TIMEOUT", "getCOMMON_TIMEOUT", "COMMON_UNKNOWN", "getCOMMON_UNKNOWN", "GET_RECENT_SMALL_THUMBNAIL_FAILURE", "getGET_RECENT_SMALL_THUMBNAIL_FAILURE", "NORMAL", "getNORMAL", "PANORAMA_FLY_START_FAILURE", "getPANORAMA_FLY_START_FAILURE", "PANORAMA_FLY_STOP_FAILURE", "getPANORAMA_FLY_STOP_FAILURE", "PANORAMA_SEND_MISSION_FAILURE", "getPANORAMA_SEND_MISSION_FAILURE", "libbase_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/libbase/error/AutelError$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AutelError getNORMAL() {
            return AutelError.NORMAL;
        }

        @NotNull
        public final AutelError getCOMMON_UNKNOWN() {
            return AutelError.COMMON_UNKNOWN;
        }

        @NotNull
        public final AutelError getCOMMON_CANCEL() {
            return AutelError.COMMON_CANCEL;
        }

        @NotNull
        public final AutelError getCOMMON_TIMEOUT() {
            return AutelError.COMMON_TIMEOUT;
        }

        @NotNull
        public final AutelError getCOMMON_DISCONNECTED() {
            return AutelError.COMMON_DISCONNECTED;
        }

        @NotNull
        public final AutelError getCOMMON_DISCARD() {
            return AutelError.COMMON_DISCARD;
        }

        @NotNull
        public final AutelError getCOMMAND_FAILED() {
            return AutelError.COMMAND_FAILED;
        }

        @NotNull
        public final AutelError getCOMMAND_IS_NOT_SUPPORTED_FOR_CURRENT_VERSION() {
            return AutelError.COMMAND_IS_NOT_SUPPORTED_FOR_CURRENT_VERSION;
        }

        @NotNull
        public final AutelError getGET_RECENT_SMALL_THUMBNAIL_FAILURE() {
            return AutelError.GET_RECENT_SMALL_THUMBNAIL_FAILURE;
        }

        @NotNull
        public final AutelError getCOMMON_PARSER_PARAMETER_FAILED() {
            return AutelError.COMMON_PARSER_PARAMETER_FAILED;
        }

        @NotNull
        public final AutelError getPANORAMA_SEND_MISSION_FAILURE() {
            return AutelError.PANORAMA_SEND_MISSION_FAILURE;
        }

        @NotNull
        public final AutelError getPANORAMA_FLY_START_FAILURE() {
            return AutelError.PANORAMA_FLY_START_FAILURE;
        }

        @NotNull
        public final AutelError getPANORAMA_FLY_STOP_FAILURE() {
            return AutelError.PANORAMA_FLY_STOP_FAILURE;
        }
    }

    public AutelError(@NotNull AutelErrorCode autelErrorCode, @NotNull String str) {
        Intrinsics.checkNotNullParameter(autelErrorCode, "errorCode");
        Intrinsics.checkNotNullParameter(str, "desc");
        this.errorCode = autelErrorCode;
        this.desc = str;
    }

    static {
        AutelErrorCode autelErrorCode = AutelErrorCode.DISCONNECTED;
        COMMON_DISCONNECTED = new AutelError(autelErrorCode, "Disconnected");
        COMMON_DISCARD = new AutelError(autelErrorCode, "discard");
        COMMAND_FAILED = new AutelError(AutelErrorCode.COMMAND_FAILED, "The command failed");
        COMMAND_IS_NOT_SUPPORTED_FOR_CURRENT_VERSION = new AutelError(AutelErrorCode.COMMAND_IS_NOT_SUPPORTED_FOR_CURRENT_VERSION, "The current version does not support this command");
        GET_RECENT_SMALL_THUMBNAIL_FAILURE = new AutelError(AutelErrorCode.GET_RECENT_SMALL_THUMBNAIL_FAILURE, "get recent small thumbnail failure");
        COMMON_PARSER_PARAMETER_FAILED = new AutelError(AutelErrorCode.COMMON_PARSER_PARAMETER_FAILED, "The parser command is failed");
        AutelErrorCode autelErrorCode2 = AutelErrorCode.PANORAMA_FAILURE;
        PANORAMA_SEND_MISSION_FAILURE = new AutelError(autelErrorCode2, "panorama send mission failure");
        PANORAMA_FLY_START_FAILURE = new AutelError(autelErrorCode2, "panorama fly start failure");
        PANORAMA_FLY_STOP_FAILURE = new AutelError(autelErrorCode2, "panorama fly stop failure");
    }

    @NotNull
    public final AutelErrorCode getErrorCode() {
        return this.errorCode;
    }

    public final void setErrorCode(@NotNull AutelErrorCode autelErrorCode) {
        Intrinsics.checkNotNullParameter(autelErrorCode, "<set-?>");
        this.errorCode = autelErrorCode;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    public final void setDesc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.desc = str;
    }

    @NotNull
    public String toString() {
        return "errorCode:" + this.errorCode + " == " + this.desc;
    }
}
