package com.autel.drone.sdk.libbase.error;

import autel.protocol.DroneBaseParamModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\n\u0002\u0010\u000e\n\u0002\b?\b\u0086\u0001\u0018�� D2\b\u0012\u0004\u0012\u00020��0\u00012\u00020\u0002:\u0001DB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n��\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n��\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bC¨\u0006E"}, d2 = {"Lcom/autel/drone/sdk/libbase/error/AutelStatusCode;", "", "Lcom/autel/drone/sdk/libbase/error/IAutelCode;", "code", "", "msg", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "setCode", "(I)V", "getMsg", "()Ljava/lang/String;", "setMsg", "(Ljava/lang/String;)V", "UNKNOWN", "PROTO_RESPONSE_SUCCESS", "ROS_ERROR", "ROS_TIMEOUT", "ROS_INTERFACE_CALL_ERROR", "GATEWAY_UNREALIZED_MSG", "GATEWAY_REPORT_TIMEOUT", "UNREGISTERED_MSG", "ILLEGAL_MSG", "PROTO_RESPONSE_PARSE_ERROR", "PROTO_RESPONSE_EMPTY_DATA", "PROTO_RESPONSE_TIMEOUT", "RESPONSE_CODE_ERROR", "DEVICE_DISCONNECTED", "REPEAT_REQUEST", "CHECK_SUCCESS", "OUT_OF_RANGE", "FILE_DATA_LOST", "NET_WORK_EXCEPTION", "DOWNLOAD_FILE_FAILED", "DATA_TRANSFORM_EXCEPTION", "RESPONSE_NULL", "FILE_UPLOAD_UNKNOWN", "FILE_UPLOAD_SUCCESS", "FILE_UPLOAD_UPLOADING", "FILE_UPLOAD_FAILED", "FILE_DOWNLOAD_UNKNOWN", "FILE_DOWNLOAD_SUCCESS", "FILE_DOWNLOAD_UPLOADING", "FILE_DOWNLOAD_FAILED", "FILE_DOWNLOAD_URL_EMPTY", "SYSTEM_ERROR", "NO_PARAMS", "INVALID_FILE_PARAMS", "INVALID_FILE_DIRETORY_PARAMS", "INTERNAL_ERROR", "MAGIC_MESSAGE_ERROR", "MD5_CHECK_ERROR", "FILE_DELETE_UNKNOWN", "FILE_OPERATION_SUCCESS", "SERVICE_CONNECT_FAILED", "FILE_BAD_REQUEST", "FILE_NOT_FOUND", "FILE_METHOD_NOT_ALLOWED", "FILE_CONFLICT", "INTERNAL_SERVER_ERROR", "FILE_GEN_UNKNOWN", "FILE_GEN_SUCCESS", "FILE_GEN_FAILED_PATH_EMPTY", "FILE_GEN_FAILED_CREATE_DIR_FAILED", "FILE_GEN_FAILED_CREATE_DIR_ERROR", "FILE_GEN_FAILED_WAYPOINT_EMPTY", "Companion", "libbase_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/libbase/error/AutelStatusCode.class */
public enum AutelStatusCode implements IAutelCode {
    UNKNOWN(0, "未知"),
    PROTO_RESPONSE_SUCCESS(1, "成功"),
    ROS_ERROR(2, "ROS服务反馈失败"),
    ROS_TIMEOUT(3, "ros接口调用超时"),
    ROS_INTERFACE_CALL_ERROR(4, "ros接口调用失败"),
    GATEWAY_UNREALIZED_MSG(5, "网关未实现该消息"),
    GATEWAY_REPORT_TIMEOUT(6, "网关响应超时"),
    UNREGISTERED_MSG(7, "未注册消息"),
    ILLEGAL_MSG(8, "当前模式下该消息不合法"),
    PROTO_RESPONSE_PARSE_ERROR(-1, "解析失败"),
    PROTO_RESPONSE_EMPTY_DATA(-2, "返回数据为空"),
    PROTO_RESPONSE_TIMEOUT(-3, "响应超时"),
    RESPONSE_CODE_ERROR(-4, "响应码错误"),
    DEVICE_DISCONNECTED(-5, "设备未连接"),
    REPEAT_REQUEST(-6, "重复请求"),
    CHECK_SUCCESS(-101, "数据校验成功"),
    OUT_OF_RANGE(-102, "数据越界"),
    FILE_DATA_LOST(DroneBaseParamModel.ParameterType.FCS_BUZZING_STATUS_MSG_VALUE, "数据丢失"),
    NET_WORK_EXCEPTION(502, "链路异常"),
    DOWNLOAD_FILE_FAILED(302, "文件下载失败"),
    DATA_TRANSFORM_EXCEPTION(303, "数据解析错误"),
    RESPONSE_NULL(304, "响应数据为空"),
    FILE_UPLOAD_UNKNOWN(310200000, "文件上传状态未知"),
    FILE_UPLOAD_SUCCESS(310202000, "文件上传成功"),
    FILE_UPLOAD_UPLOADING(310203000, "文件上传中"),
    FILE_UPLOAD_FAILED(310204000, "文件上传失败"),
    FILE_DOWNLOAD_UNKNOWN(310210000, "文件下载状态未知"),
    FILE_DOWNLOAD_SUCCESS(310212000, "文件下载成功"),
    FILE_DOWNLOAD_UPLOADING(310213000, "文件下载中"),
    FILE_DOWNLOAD_FAILED(310214000, "文件下载失败"),
    FILE_DOWNLOAD_URL_EMPTY(310215000, "文件下载路径或者保存路径为空"),
    SYSTEM_ERROR(310222001, "系统错误"),
    NO_PARAMS(310222002, "未传递参数"),
    INVALID_FILE_PARAMS(310222003, "传递的⽂件参数错误"),
    INVALID_FILE_DIRETORY_PARAMS(310222004, "传递的⽂件夹参数错误"),
    INTERNAL_ERROR(310222005, "系统内部错误"),
    MAGIC_MESSAGE_ERROR(310222006, "消息透传错误"),
    MD5_CHECK_ERROR(310222007, "md5校验错误"),
    FILE_DELETE_UNKNOWN(310224000, "文件删除未知"),
    FILE_OPERATION_SUCCESS(310222200, "文件删除成功"),
    SERVICE_CONNECT_FAILED(310222301, "服务器连接异常"),
    FILE_BAD_REQUEST(310224400, "请求参数错误"),
    FILE_NOT_FOUND(310224404, "资源没找到"),
    FILE_METHOD_NOT_ALLOWED(310224405, "请求的资源的内容特性⽆法满⾜请求头中的条件"),
    FILE_CONFLICT(310224409, "资源冲突"),
    INTERNAL_SERVER_ERROR(310224500, "服务器异常"),
    FILE_GEN_UNKNOWN(310250000, "文件生成状态未知"),
    FILE_GEN_SUCCESS(310252000, "生成成功"),
    FILE_GEN_FAILED_PATH_EMPTY(310254001, "文件生成失败：路径不能为空"),
    FILE_GEN_FAILED_CREATE_DIR_FAILED(310254002, "文件生成失败：创建文件目录失败"),
    FILE_GEN_FAILED_CREATE_DIR_ERROR(310254003, "文件生成失败：创建文件目录异常"),
    FILE_GEN_FAILED_WAYPOINT_EMPTY(310254004, "文件生成失败：任务航线不能为空");


    @NotNull
    public static final Companion Companion = new Companion(null);
    private int code;

    @Nullable
    private String msg;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/libbase/error/AutelStatusCode$Companion;", "", "()V", "find", "Lcom/autel/drone/sdk/libbase/error/AutelStatusCode;", "code", "", "getFuncCode", "statusCode", "getInnerCode", "getModuleCode", "getStatusCode", "libbase_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/libbase/error/AutelStatusCode$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AutelStatusCode find(int i) {
            AutelStatusCode[] autelStatusCodeArrValues = AutelStatusCode.values();
            int i2 = 0;
            int length = autelStatusCodeArrValues.length;
            while (i2 < length) {
                AutelStatusCode autelStatusCode = autelStatusCodeArrValues[i2];
                i2++;
                if (autelStatusCode.getCode() == i) {
                    return autelStatusCode;
                }
            }
            return AutelStatusCode.UNKNOWN;
        }

        public final int getModuleCode(int i) {
            return i / 1000000;
        }

        public final int getModuleCode(@NotNull AutelStatusCode autelStatusCode) {
            Intrinsics.checkNotNullParameter(autelStatusCode, "statusCode");
            return autelStatusCode.getCode() / 1000000;
        }

        public final int getFuncCode(int i) {
            return (i / 10000) % 100;
        }

        public final int getFuncCode(@NotNull AutelStatusCode autelStatusCode) {
            Intrinsics.checkNotNullParameter(autelStatusCode, "statusCode");
            return (autelStatusCode.getCode() / 10000) % 100;
        }

        public final int getStatusCode(int i) {
            return (i / 1000) % 10;
        }

        public final int getStatusCode(@NotNull AutelStatusCode autelStatusCode) {
            Intrinsics.checkNotNullParameter(autelStatusCode, "statusCode");
            return (autelStatusCode.getCode() / 1000) % 10;
        }

        public final int getInnerCode(int i) {
            return i % 1000;
        }

        public final int getInnerCode(@NotNull AutelStatusCode autelStatusCode) {
            Intrinsics.checkNotNullParameter(autelStatusCode, "statusCode");
            return autelStatusCode.getCode() % 1000;
        }
    }

    AutelStatusCode(int i, String str) {
        this.code = i;
        this.msg = str;
    }

    @Override // com.autel.drone.sdk.libbase.error.IAutelCode
    public int getCode() {
        return this.code;
    }

    @Override // com.autel.drone.sdk.libbase.error.IAutelCode
    public void setCode(int i) {
        this.code = i;
    }

    @Nullable
    public final String getMsg() {
        return this.msg;
    }

    public final void setMsg(@Nullable String str) {
        this.msg = str;
    }
}
