package com.autel.drone.sdk.vmodelx.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.autel.base.proguard.m0;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.http.BaseRequest;
import com.autel.drone.sdk.http.Headers;
import com.autel.drone.sdk.http.Mutlipart;
import com.autel.drone.sdk.http.OkHttpManager;
import com.autel.drone.sdk.http.ProgressCallBack;
import com.autel.drone.sdk.http.RequestFactory;
import com.autel.drone.sdk.http.ResponseCallBack;
import com.autel.drone.sdk.http.httpUtil;
import com.autel.drone.sdk.libbase.error.AutelStatusCode;
import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.store.SDKStorage;
import com.autel.drone.sdk.vmodelx.SDKManager;
import com.autel.drone.sdk.vmodelx.interfaces.IAutelDroneDevice;
import com.autel.drone.sdk.vmodelx.manager.DeviceManager;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.AlbumFolderResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.bean.AlbumResultBean;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.MediaTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.OrderTypeEnum;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.value.camera.enums.StorageTypeEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.DeleteFileListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileConstants;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmissionListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTransmitListener;
import com.autel.drone.sdk.vmodelx.module.fileservice.FileTypeEnum;
import com.autel.drone.sdk.vmodelx.module.fileservice.FolderQueryListener;
import com.autel.drone.sdk.vmodelx.utils.ProgressRequestBody;
import com.autel.utils.AutelDirPathUtils;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/MicroFtpUtil.class */
public class MicroFtpUtil {
    private static final String TAG = "SystemUpgrade";
    private static final String ERROR_TAG = "MSDK_PROTO_ERROR";
    private static final String CLASS_NAME = "MicroFtpUtil";
    private static final String BYTES_UNIT = "bytes";
    private static Call mOTAUploadCall;
    private static final String MEDIA_TYPE_MULTI_FORM = "multipart/form-data";
    private static final String REQUEST_MUTLIPART_FILE_KEY = "file";
    private static final String CLENT_ID_KEY = "clientId";
    private static final String REQUEST_MUTLIPART_BIZCODE_KEY = "bizCode";
    private static final String REQUEST_MUTLIPART_REQUESTID_KEY = "requestId";
    private static final String MEDIA_TYPE_STREAM = "application/octet-stream";
    private static final String REQUEST_HEADER_USER_AGENT_KEY = "User-Agent";
    private static final String REQUEST_HEADER_TOKEN_KEY = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";
    private static final int bizcodeKey = 3;
    private static final String REQUEST_HEADER_ID_KEY = "requestId";
    private static final String REQUEST_HEADER_SERIALNUMBER_KEY = "serialNumber";
    private static final String CLENT_ID_SOURCE = "1";

    /* renamed from: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil$17, reason: invalid class name */
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/MicroFtpUtil$17.class */
    public static /* synthetic */ class AnonymousClass17 {
        public static final /* synthetic */ int[] $SwitchMap$com$autel$drone$sdk$vmodelx$module$fileservice$FileTypeEnum;

        static {
            int[] iArr = new int[FileTypeEnum.values().length];
            $SwitchMap$com$autel$drone$sdk$vmodelx$module$fileservice$FileTypeEnum = iArr;
            try {
                iArr[FileTypeEnum.FIXED_NO_FLY_ZONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$autel$drone$sdk$vmodelx$module$fileservice$FileTypeEnum[FileTypeEnum.TEMP_NO_FLY_ZONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$autel$drone$sdk$vmodelx$module$fileservice$FileTypeEnum[FileTypeEnum.AUTHORIZED_ZONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$autel$drone$sdk$vmodelx$module$fileservice$FileTypeEnum[FileTypeEnum.ELECTRIC_BARRIER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static void uploadMissionFile(File file, FileTransmissionListener<String> fileTransmissionListener) {
        uploadFile(file, FileConstants.DES_MISSION_PATH, FileTypeEnum.MISSION, fileTransmissionListener);
    }

    public static void uploadNoFlyZoneFile(File file, FileTypeEnum fileTypeEnum, FileTransmissionListener<String> fileTransmissionListener) {
        String str = null;
        switch (AnonymousClass17.$SwitchMap$com$autel$drone$sdk$vmodelx$module$fileservice$FileTypeEnum[fileTypeEnum.ordinal()]) {
            case 1:
                str = FileConstants.FIXED_NO_FLY_ZONE_PATH;
                break;
            case 2:
                str = FileConstants.TEMP_NO_FLY_ZONE_PATH;
                break;
            case 3:
                str = FileConstants.AUTHORIZED_ZONE_PATH;
                break;
            case 4:
                str = FileConstants.ELECTRIC_BARRIER_PATH;
                break;
        }
        if (str != null) {
            uploadFile(file, str, fileTypeEnum, fileTransmissionListener);
        }
    }

    public static void uploadOTAFile(File file, String str, FileTypeEnum fileTypeEnum, FileTransmitListener<String> fileTransmitListener) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient okHttpClientBuild = builder.connectionPool(new ConnectionPool(10, 20L, timeUnit)).readTimeout(30000L, timeUnit).writeTimeout(30000L, timeUnit).connectTimeout(30000L, timeUnit).retryOnConnectionFailure(true).build();
        String string = p0.a(str).append(file.getName()).toString();
        Headers headers = new Headers();
        SDKLog.i("SystemUpgrade", "MicroFtpUtil[uploadOTAFile] ");
        headers.put(Headers.HEAD_KEY_CONNECTION, Headers.HEAD_VALUE_CONNECTION_CLOSE);
        headers.put(Headers.HEAD_KEY_CONTENT_TYPE, MEDIA_TYPE_STREAM);
        headers.put(FileConstants.AUTEL_ABSOLUTE_FTP_PATH, string);
        headers.put(FileConstants.AUTEL_MAGIC_MSG, String.format("FileName=%s&FileType=%s", string, Integer.valueOf(fileTypeEnum.getValue())));
        headers.put(FileConstants.CONTENT_LENGTH, String.valueOf(file.length()));
        queryPostProgressWithRetry(file, str, fileTypeEnum, fileTransmitListener, okHttpClientBuild, headers, 5);
    }

    private static synchronized void queryPostProgressWithRetry(final File file, final String str, final FileTypeEnum fileTypeEnum, final FileTransmitListener<String> fileTransmitListener, final OkHttpClient okHttpClient, final Headers headers, final int i) {
        queryPostProgress(file, str, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v20 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) throws InterruptedException {
                try {
                    ResumeProgressBean resumeProgressBean = (ResumeProgressBean) new Gson().fromJson(str2, ResumeProgressBean.class);
                    SDKLog.i("SystemUpgrade", "MicroFtpUtil[queryPostProgress][resumeProgressBean.getProgress()]" + resumeProgressBean.getProgress());
                    MicroFtpUtil.uploadWithProgress(file, fileTypeEnum, fileTransmitListener, okHttpClient, headers, resumeProgressBean.getProgress());
                } catch (Exception e) {
                    if (i <= 0) {
                        FileTransmitListener fileTransmitListener2 = fileTransmitListener;
                        if (fileTransmitListener2 != null) {
                            fileTransmitListener2.onFailed(e.getMessage());
                        }
                        SDKLog.i("SystemUpgrade", p0.a("MicroFtpUtil[queryPostProgress][onSuccess Exception] listener.onFailed").append(e.getMessage()).toString());
                        return;
                    }
                    ?? r0 = "SystemUpgrade";
                    SDKLog.i(r0, p0.a("MicroFtpUtil[queryPostProgress][Exception()][onSuccess Exception]").append(e.getMessage()).append(" retryCount ").append(i).toString());
                    try {
                        r0 = 400;
                        Thread.sleep(400L);
                    } catch (InterruptedException unused) {
                        r0.printStackTrace();
                    }
                    MicroFtpUtil.queryPostProgressWithRetry(file, str, fileTypeEnum, fileTransmitListener, okHttpClient, headers, i - 1);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Throwable] */
            /* JADX WARN: Type inference failed for: r0v18 */
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, Throwable th) throws InterruptedException {
                if (i <= 0) {
                    FileTransmitListener fileTransmitListener2 = fileTransmitListener;
                    if (fileTransmitListener2 != null) {
                        fileTransmitListener2.onFailed(th.getMessage());
                    }
                    SDKLog.i("SystemUpgrade", p0.a("MicroFtpUtil[queryPostProgress][onFailure] listener.onFailed").append(th.getMessage()).toString());
                    return;
                }
                ?? r0 = "SystemUpgrade";
                SDKLog.i(r0, p0.a("MicroFtpUtil[queryPostProgress][onFailure()][message]").append(th.getMessage()).toString());
                try {
                    r0 = 400;
                    Thread.sleep(400L);
                } catch (InterruptedException unused) {
                    r0.printStackTrace();
                }
                MicroFtpUtil.queryPostProgressWithRetry(file, str, fileTypeEnum, fileTransmitListener, okHttpClient, headers, i - 1);
            }
        });
    }

    private static synchronized void uploadWithProgress(File file, final FileTypeEnum fileTypeEnum, final FileTransmitListener<String> fileTransmitListener, OkHttpClient okHttpClient, Headers headers, int i) {
        if (i > 0) {
            headers.put(FileConstants.UPLOAD_RESUME, "bytes=" + i);
            headers.put(FileConstants.CONTENT_LENGTH, String.valueOf(file.length() - i));
            if (i > 0) {
                headers.put(Headers.HEAD_KEY_CONTENT_RANGE, m0.a("bytes ", i, "-").append(file.length() - 1).append("/").append(file.length()).toString());
            }
        }
        try {
            Call callNewCall = okHttpClient.newCall(new Request.Builder().url(FileConstants.FILE_UPLOAD_URL).addHeader(Headers.HEAD_KEY_CONTENT_TYPE, "multipart/form-data").post(new ProgressRequestBody(file, MEDIA_TYPE_STREAM, new ProgressRequestBody.ProgressListener() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.2
                @Override // com.autel.drone.sdk.vmodelx.utils.ProgressRequestBody.ProgressListener
                public void onProgress(long j, long j2, long j3) {
                    FileTransmitListener fileTransmitListener2 = fileTransmitListener;
                    if (fileTransmitListener2 != null) {
                        fileTransmitListener2.onProgress(j, j2, Long.valueOf(j3));
                    }
                }

                @Override // com.autel.drone.sdk.vmodelx.utils.ProgressRequestBody.ProgressListener
                public void onFailed(String str) {
                    SDKLog.i("SystemUpgrade", "MicroFtpUtilerror message is " + str);
                    FileTransmitListener fileTransmitListener2 = fileTransmitListener;
                    if (fileTransmitListener2 != null) {
                        fileTransmitListener2.onFailed(str);
                    }
                }
            }, i)).headers(RequestFactory.generateHeaders(headers)).build());
            mOTAUploadCall = callNewCall;
            callNewCall.enqueue(new Callback() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.3
                public void onFailure(Call call, IOException iOException) {
                    FileTransmitListener fileTransmitListener2 = fileTransmitListener;
                    if (fileTransmitListener2 != null) {
                        fileTransmitListener2.onFailed(iOException.getMessage());
                    }
                    SDKLog.i("SystemUpgrade", p0.a("MicroFtpUtil[uploadWithProgress][onFailure][FileType]").append(fileTypeEnum).append("[e]").append(iOException.getMessage()).toString());
                    iOException.printStackTrace();
                }

                public void onResponse(Call call, Response response) {
                    if (!response.isSuccessful()) {
                        SDKLog.i("SystemUpgrade", "MicroFtpUtil[uploadFile][response]Unexpected code " + response);
                    }
                    SDKLog.i("SystemUpgrade", p0.a("MicroFtpUtil[uploadFile][onSuccess][FileType]").append(fileTypeEnum).append("[data]").append(response).toString());
                    FileTransmitListener fileTransmitListener2 = fileTransmitListener;
                    if (fileTransmitListener2 != null) {
                        fileTransmitListener2.onSuccess(response.body().string());
                    }
                }
            });
        } catch (Exception e) {
            SDKLog.i("SystemUpgrade", p0.a("MicroFtpUtil[uploadFile][Exception]  ").append(e.getMessage()).toString());
            if (fileTransmitListener != null) {
                fileTransmitListener.onFailed(e.getMessage());
            }
            e.printStackTrace();
        }
    }

    public static void cancelOTAUpload() {
        Call call = mOTAUploadCall;
        if (call != null) {
            call.cancel();
        }
    }

    public static void uploadFile(File file, String str, final FileTypeEnum fileTypeEnum, final FileTransmissionListener<String> fileTransmissionListener) {
        String string = p0.a(str).append(file.getName()).toString();
        Headers headers = new Headers();
        headers.put(Headers.HEAD_KEY_CONNECTION, Headers.HEAD_VALUE_CONNECTION_CLOSE);
        headers.put(Headers.HEAD_KEY_CONTENT_TYPE, MEDIA_TYPE_STREAM);
        headers.put(FileConstants.AUTEL_FTP_PATH, string);
        headers.put(FileConstants.AUTEL_MAGIC_MSG, String.format("FileName=%s&FileType=%s", string, Integer.valueOf(fileTypeEnum.getValue())));
        headers.put(FileConstants.CONTENT_LENGTH, String.valueOf(file.length()));
        OkHttpManager.getForLongTimeOut().post(FileConstants.FILE_UPLOAD_URL, headers, "multipart/form-data", file, new ProgressCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.4
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("SystemUpgrade", p0.a("MicroFtpUtil[uploadFile][onFailure][FileType]").append(fileTypeEnum).append("[code]").append(i).toString(), th);
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onFailed(MicroFtpUtil.getAutelStatusCodeByResult(i));
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("SystemUpgrade", p0.a("MicroFtpUtil[uploadFile][onSuccess][FileType]").append(fileTypeEnum).append("[data]").append(str2).toString());
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onSuccess(str2);
                }
            }

            @Override // com.autel.drone.sdk.http.ProgressCallBack
            public void Progress(long j, long j2) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onProgress(j, j2);
                }
            }
        });
    }

    public static void uploadFileByToken(File file, String str, String str2, String str3, final FileTransmissionListener<String> fileTransmissionListener) {
        Mutlipart mutlipart = new Mutlipart();
        mutlipart.setType("multipart/form-data");
        mutlipart.addPart(REQUEST_MUTLIPART_FILE_KEY, file.getName(), MEDIA_TYPE_STREAM, file);
        mutlipart.addPart(REQUEST_MUTLIPART_BIZCODE_KEY, String.valueOf(3));
        mutlipart.addPart("requestId", String.valueOf(System.currentTimeMillis()));
        mutlipart.addPart("requestId", str + System.currentTimeMillis());
        mutlipart.addPart(REQUEST_HEADER_SERIALNUMBER_KEY, str);
        mutlipart.addPart(CLENT_ID_KEY, CLENT_ID_SOURCE);
        Headers headers = new Headers();
        headers.put("User-Agent", httpUtil.INSTANCE.getHttpUserAgent());
        headers.put(Headers.HEAD_KEY_CONTENT_TYPE, "multipart/form-data");
        headers.put(REQUEST_HEADER_TOKEN_KEY, TOKEN_PREFIX + str2);
        OkHttpManager.getForLongTimeOut().post(str3, headers, mutlipart, new ProgressCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.5
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("SystemUpgrade", "MicroFtpUtil[uploadFile][onFailure][code]" + i, th);
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onFailed(MicroFtpUtil.getAutelStatusCodeByResult(i));
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str4) {
                SDKLog.i("SystemUpgrade", "MicroFtpUtil[uploadFile][onSuccess][data]" + str4);
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onSuccess(str4);
                }
            }

            @Override // com.autel.drone.sdk.http.ProgressCallBack
            public void Progress(long j, long j2) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onProgress(j, j2);
                }
            }
        });
    }

    public static AutelStatusCode getAutelStatusCodeByResult(int i) {
        if (i == 400) {
            return AutelStatusCode.FILE_BAD_REQUEST;
        }
        if (i == 409) {
            return AutelStatusCode.FILE_CONFLICT;
        }
        if (i == 500) {
            return AutelStatusCode.INTERNAL_SERVER_ERROR;
        }
        if (i == 404) {
            return AutelStatusCode.FILE_NOT_FOUND;
        }
        if (i == 405) {
            return AutelStatusCode.FILE_METHOD_NOT_ALLOWED;
        }
        switch (i) {
            case 1:
                return AutelStatusCode.SYSTEM_ERROR;
            case 2:
                return AutelStatusCode.NO_PARAMS;
            case 3:
                return AutelStatusCode.INVALID_FILE_PARAMS;
            case 4:
                return AutelStatusCode.INVALID_FILE_DIRETORY_PARAMS;
            case 5:
                return AutelStatusCode.INTERNAL_ERROR;
            case 6:
                return AutelStatusCode.MAGIC_MESSAGE_ERROR;
            case 7:
                return AutelStatusCode.MD5_CHECK_ERROR;
            default:
                return AutelStatusCode.Companion.find(i);
        }
    }

    public static void downloadFile(String str, String str2, final FileTransmissionListener<File> fileTransmissionListener) {
        Headers headers = new Headers();
        headers.put(FileConstants.AUTEL_FTP_PATH, str);
        OkHttpManager.getForLongTimeOut().get(FileConstants.FILE_DOWNLOAD_URL, headers, str2, new ProgressCallBack<File>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.6
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(File file) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onSuccess(file);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onFailed(MicroFtpUtil.getAutelStatusCodeByResult(i));
                }
            }

            @Override // com.autel.drone.sdk.http.ProgressCallBack
            public void Progress(long j, long j2) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onProgress(j, j2);
                }
            }
        });
    }

    public static void downloadAbsoluteAutFile(String str, String str2, final FileTransmissionListener<File> fileTransmissionListener) {
        Headers headers = new Headers();
        headers.put(FileConstants.AUTEL_ABSOLUTE_FTP_PATH, str);
        OkHttpManager.getForLongTimeOut().get(FileConstants.FILE_DOWNLOAD_URL, headers, str2, new ProgressCallBack<File>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.7
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(File file) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onSuccess(file);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onFailed(MicroFtpUtil.getAutelStatusCodeByResult(i));
                }
            }

            @Override // com.autel.drone.sdk.http.ProgressCallBack
            public void Progress(long j, long j2) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onProgress(j, j2);
                }
            }
        });
    }

    public static void queryPostProgress(File file, String str, ResponseCallBack<String> responseCallBack) {
        String string = p0.a(str).append(file.getName()).toString();
        Headers headers = new Headers();
        headers.put(FileConstants.AUTEL_ABSOLUTE_FTP_PATH, string);
        OkHttpManager.getForLongTimeOut().get(FileConstants.FILE_PROGRESS_URL, headers, responseCallBack);
    }

    public static void downloadAutFile(String str, String str2, final FileTransmissionListener<File> fileTransmissionListener) {
        OkHttpManager.getForLongTimeOut().get(str, (Headers) null, str2, new ProgressCallBack<File>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.8
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(File file) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onSuccess(file);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onFailed(MicroFtpUtil.getAutelStatusCodeByResult(i));
                }
            }

            @Override // com.autel.drone.sdk.http.ProgressCallBack
            public void Progress(long j, long j2) {
                FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                if (fileTransmissionListener2 != null) {
                    fileTransmissionListener2.onProgress(j, j2);
                }
            }
        });
    }

    public static S3DownloadInterceptor downloadAutFileResumable(String str, final String str2, final FileTransmitListener<File> fileTransmitListener) {
        OkHttpClient s3DownloadInterceptor = new S3DownloadInterceptor(str2, fileTransmitListener);
        OkHttpClient okHttpClientBuild = MicroFtpUtil.class;
        synchronized (okHttpClientBuild) {
            Cache cache = new Cache(new File(SDKManager.get().getSContext().getCacheDir(), "http-cache"), 104857600L);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.retryOnConnectionFailure(true);
            builder.connectTimeout(60000L, TimeUnit.MILLISECONDS);
            TimeUnit timeUnit = TimeUnit.MINUTES;
            builder.readTimeout(10L, timeUnit);
            builder.writeTimeout(10L, timeUnit);
            builder.cache(cache);
            Protocol[] protocolArr = new Protocol[2];
            protocolArr[0] = Protocol.HTTP_1_1;
            protocolArr[1] = Protocol.HTTP_2;
            builder.protocols(Arrays.asList(protocolArr));
            builder.connectionPool(new ConnectionPool(20, 10L, TimeUnit.SECONDS));
            builder.addInterceptor(s3DownloadInterceptor);
            okHttpClientBuild = builder.build();
            try {
                okHttpClientBuild.newCall(new Request.Builder().url(str).build()).enqueue(new Callback() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.9
                    public void onFailure(Call call, IOException iOException) {
                        SDKLog.d("SystemUpgrade", call.toString() + " -----onFailure: : " + Log.getStackTraceString(iOException), iOException);
                        fileTransmitListener.onFailed(iOException.getMessage());
                    }

                    public void onResponse(Call call, Response response) {
                        if (response.isSuccessful()) {
                            fileTransmitListener.onSuccess(new File(str2));
                        } else if (response.code() != 416) {
                            fileTransmitListener.onFailed(p0.a("response.code() ").append(response.code()).toString());
                        } else {
                            fileTransmitListener.onSuccess(new File(str2));
                        }
                    }
                });
            } catch (Exception e) {
                SDKLog.d("SystemUpgrade", " -----Exception onFailure: : " + e.getMessage());
                fileTransmitListener.onFailed(e.getMessage());
                e.printStackTrace();
            }
            okHttpClientBuild = s3DownloadInterceptor;
        }
        return okHttpClientBuild;
    }

    public static void queryFolder(String str, final FolderQueryListener folderQueryListener) {
        Headers headers = new Headers();
        headers.put(FileConstants.AUTEL_FTP_PATH, str);
        OkHttpManager.get().get(FileConstants.FILE_QUERY_URL, headers, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.10
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                FolderQueryListener folderQueryListener2 = folderQueryListener;
                if (folderQueryListener2 != null) {
                    folderQueryListener2.onFail(i);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                FolderQueryListener folderQueryListener2 = folderQueryListener;
                if (folderQueryListener2 != null) {
                    folderQueryListener2.onResponse(200, str2);
                }
            }
        });
    }

    public static void deleteFile(String str, final DeleteFileListener deleteFileListener) {
        Headers headers = new Headers();
        headers.put(FileConstants.AUTEL_FTP_PATH, str);
        OkHttpManager.get().get(FileConstants.FILE_DELETE_URL, headers, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.11
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                DeleteFileListener deleteFileListener2 = deleteFileListener;
                if (deleteFileListener2 != null) {
                    deleteFileListener2.onResponse(i, th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                DeleteFileListener deleteFileListener2 = deleteFileListener;
                if (deleteFileListener2 != null) {
                    deleteFileListener2.onResponse(0, str2);
                }
            }
        });
    }

    public static void getMediaFileList(MediaTypeEnum mediaTypeEnum, StorageTypeEnum storageTypeEnum, String str, int i, int i2, OrderTypeEnum orderTypeEnum, final CommonCallbacks.CompletionCallbackWithParam<AlbumResultBean> completionCallbackWithParam) {
        String string = p0.a("/media?storagetype=").append(storageTypeEnum.getValue()).append(FileConstants.JOINT_MARK).append(FileConstants.OFFSET).append(i).append(FileConstants.JOINT_MARK).append(FileConstants.COUNT).append(i2).append(FileConstants.JOINT_MARK).append(FileConstants.TYPE).append(mediaTypeEnum.getValue()).append(FileConstants.JOINT_MARK).append(FileConstants.SORT_TYPE).append(orderTypeEnum.getValue()).toString();
        SDKLog.i("SystemUpgrade", "MicroFtpUtil[getMediaFileList][queryUrl]" + string);
        OkHttpManager.get().get(FileConstants.ALBUM_BASE_IP + string, null, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.12
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i3, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("MicroFtpUtil[getMediaFileList][code]", i3, "[errorMsg]").append(th.getMessage()).append(Thread.currentThread()).toString());
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(MicroFtpUtil.getAutelStatusCodeByResult(i3), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                SDKLog.i("SystemUpgrade", "MicroFtpUtil[getMediaFileList][data]" + str2);
                AlbumResultBean albumResultBean = (AlbumResultBean) new Gson().fromJson(str2, AlbumResultBean.class);
                SDKLog.i("SystemUpgrade", "MicroFtpUtilonSuccess" + albumResultBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(albumResultBean);
                }
            }
        });
    }

    public static void getMediaFolderList(StorageTypeEnum storageTypeEnum, OrderTypeEnum orderTypeEnum, final CommonCallbacks.CompletionCallbackWithParam<AlbumFolderResultBean> completionCallbackWithParam) {
        String string = p0.a("/albumList?storagetype=").append(storageTypeEnum.getValue()).append(FileConstants.JOINT_MARK).append(FileConstants.SORT_TYPE).append(orderTypeEnum.getValue()).toString();
        SDKLog.i("SystemUpgrade", "MicroFtpUtil[getMediaFolderList][queryUrl]" + string);
        OkHttpManager.get().get(FileConstants.ALBUM_BASE_IP + string, null, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.13
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("MicroFtpUtil[getMediaFolderList][code]", i, "[errorMsg]").append(th.getMessage()).toString());
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(MicroFtpUtil.getAutelStatusCodeByResult(i), th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str) {
                SDKLog.i("SystemUpgrade", "MicroFtpUtil[getMediaFolderList][data]" + str);
                AlbumFolderResultBean albumFolderResultBean = (AlbumFolderResultBean) new Gson().fromJson(str, AlbumFolderResultBean.class);
                SDKLog.i("SystemUpgrade", "MicroFtpUtil[getMediaFolderList][bean]" + albumFolderResultBean);
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(albumFolderResultBean);
                }
            }
        });
    }

    public static void healthCheck(final CommonCallbacks.CompletionCallbackWithParam<String> completionCallbackWithParam) {
        OkHttpManager.get().get(FileConstants.HEALTH_CHECK, null, new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.14
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str) {
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onSuccess(str);
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("MicroFtpUtil[healthCheck][code]", i, "[errorMsg]").append(th.getMessage()).toString());
                CommonCallbacks.CompletionCallbackWithParam completionCallbackWithParam2 = completionCallbackWithParam;
                if (completionCallbackWithParam2 != null) {
                    completionCallbackWithParam2.onFailure(MicroFtpUtil.getAutelStatusCodeByResult(i), th.getMessage());
                }
            }
        });
    }

    public static void deleteMediaFile(int i, final DeleteFileListener deleteFileListener) {
        String str = FileConstants.ALBUM_BASE_IP + FileConstants.MEDIA_DEL + i;
        SDKLog.d("MSDK_PROTO_ERROR", "MicroFtpUtil[deleteMediaFile][url]" + str);
        OkHttpManager.get().get(str, new Headers(), new ResponseCallBack<String>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.15
            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onFailure(int i2, Throwable th) {
                SDKLog.e("MSDK_PROTO_ERROR", m0.a("MicroFtpUtil[deleteMediaFile][code]", i2, "[errorMsg]").append(th.getMessage()).toString());
                DeleteFileListener deleteFileListener2 = deleteFileListener;
                if (deleteFileListener2 != null) {
                    deleteFileListener2.onResponse(i2, th.getMessage());
                }
            }

            @Override // com.autel.drone.sdk.http.ResponseCallBack
            public void onSuccess(String str2) {
                DeleteFileListener deleteFileListener2 = deleteFileListener;
                if (deleteFileListener2 != null) {
                    deleteFileListener2.onResponse(0, str2);
                }
            }
        });
    }

    public static BaseRequest downloadMediaFile(String str, String str2, final FileTransmissionListener<File> fileTransmissionListener) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return OkHttpManager.getForLongTimeOut().get(str, new Headers(), str2, new ProgressCallBack<File>() { // from class: com.autel.drone.sdk.vmodelx.utils.MicroFtpUtil.16
                @Override // com.autel.drone.sdk.http.ResponseCallBack
                public void onSuccess(File file) {
                    FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                    if (fileTransmissionListener2 != null) {
                        fileTransmissionListener2.onSuccess(file);
                    }
                }

                @Override // com.autel.drone.sdk.http.ResponseCallBack
                public void onFailure(int i, Throwable th) {
                    SDKLog.e("MSDK_PROTO_ERROR", m0.a("MicroFtpUtil[downloadMediaFile][code]", i, "[errorMsg]").append(th.getMessage()).toString());
                    FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                    if (fileTransmissionListener2 != null) {
                        fileTransmissionListener2.onFailed(MicroFtpUtil.getAutelStatusCodeByResult(i));
                    }
                }

                @Override // com.autel.drone.sdk.http.ProgressCallBack
                public void Progress(long j, long j2) {
                    FileTransmissionListener fileTransmissionListener2 = fileTransmissionListener;
                    if (fileTransmissionListener2 != null) {
                        fileTransmissionListener2.onProgress(j, j2);
                    }
                }
            });
        }
        if (fileTransmissionListener == null) {
            return null;
        }
        fileTransmissionListener.onFailed(AutelStatusCode.FILE_DOWNLOAD_URL_EMPTY);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, java.lang.Throwable] */
    public static String getCameraAbilityFilePath(Context context, String str) throws IOException {
        File file = new File(Environment.getExternalStorageDirectory(), AutelDirPathUtils.getAppDir(context) + "/camera_capability");
        if (!file.exists() || (!file.isDirectory() && file.delete())) {
            file.mkdirs();
        }
        File file2 = new File(file.getAbsolutePath() + "/" + str);
        ?? Exists = file2.exists();
        if (Exists == 0) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
                Exists.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }

    public static Boolean isNeedDownloadAbilityFile(Context context, String str, String str2) {
        IAutelDroneDevice firstDroneDevice;
        String stringValue = SDKStorage.INSTANCE.getStringValue(str, "");
        String version = stringValue;
        if (TextUtils.isEmpty(stringValue) && (firstDroneDevice = DeviceManager.Companion.getDeviceManager().getFirstDroneDevice()) != null && firstDroneDevice.getCameraAbilitySetManger().getCameraSupport() != null) {
            version = firstDroneDevice.getCameraAbilitySetManger().getCameraSupport().getVersion();
        }
        File file = new File(getCameraAbilityFilePath(context, "$model.json"));
        return Boolean.valueOf((!file.exists() || file.length() == 0 || str2.split(",")[0].equals(version)) ? false : true);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, java.lang.Throwable] */
    public static String getDroneFilePath(Context context, String str) throws IOException {
        File file = new File(Environment.getExternalStorageDirectory(), AutelDirPathUtils.getAppDir(context) + "/drone");
        if (!file.exists() || (!file.isDirectory() && file.delete())) {
            file.mkdirs();
        }
        File file2 = new File(file.getAbsolutePath() + "/" + str);
        ?? Exists = file2.exists();
        if (Exists == 0) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
                Exists.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, java.lang.Throwable] */
    public static String getAppFilePath(String str) throws IOException {
        File file = new File(SDKManager.get().getSContext().getExternalFilesDir(null).getAbsolutePath(), "/app");
        if (!file.exists() || (!file.isDirectory() && file.delete())) {
            file.mkdirs();
        }
        File file2 = new File(file.getAbsolutePath() + "/" + str);
        ?? Exists = file2.exists();
        if (Exists == 0) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
                Exists.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }

    public static void deleteFile(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
        } else if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                deleteFile(file2);
            }
        }
        if (file.isDirectory()) {
            file.delete();
        }
    }
}
