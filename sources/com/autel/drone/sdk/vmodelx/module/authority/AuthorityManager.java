package com.autel.drone.sdk.vmodelx.module.authority;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.autel.base.proguard.p0;
import com.autel.drone.sdk.libbase.callback.CallbackWithOneParam;
import com.autel.drone.sdk.libbase.error.AutelError;
import com.autel.drone.sdk.vmodelx.module.authority.bean.AuthorityState;
import com.autel.drone.sdk.vmodelx.module.authority.network.AuthorServer;
import com.autel.internal.whitelist.NativeUtils;
import com.autel.util.jni.Utils;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/AuthorityManager.class */
public class AuthorityManager {
    private static AuthorityManager authorityManager;
    private static final long checkTimeLamps = 60000;
    private long lastCheckTimeStamp;
    private CheckKeyValidate checkKeyValidate;

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/AuthorityManager$CheckKeyValidate.class */
    public static class CheckKeyValidate extends Thread {
        private AtomicBoolean stopCheck;
        private CallbackWithOneParam<AuthorityState> callback;
        private String appId;
        private String appKey;
        private String appVersion;
        private Context mContext;
        private AuthorServer authorServer;
        private final byte[] lock;

        /* renamed from: com.autel.drone.sdk.vmodelx.module.authority.AuthorityManager$CheckKeyValidate$1, reason: invalid class name */
        /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/AuthorityManager$CheckKeyValidate$1.class */
        public class AnonymousClass1 implements CallbackWithOneParam<AuthorityState> {
            public AnonymousClass1() {
            }

            private void twiceCheck() {
                CheckKeyValidate.this.authorServer.getAuthorStateCallInternational(new CallbackWithOneParam<AuthorityState>() { // from class: com.autel.drone.sdk.vmodelx.module.authority.AuthorityManager.CheckKeyValidate.1.1
                    @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
                    public void onSuccess(AuthorityState authorityState) {
                        CheckKeyValidate.this.stopCheck.set(true);
                        Log.i("authority", "twiceCheck 11  isSdkValidate(data) " + AuthorityManager.isSdkValidate(authorityState));
                        Log.i("authority", "twiceCheck 11 callback  " + CheckKeyValidate.this.callback);
                        if (!AuthorityManager.isSdkValidate(authorityState)) {
                            AnonymousClass1.this.thirdCheck();
                            Log.i("authority", "twiceCheck isSdkValidate false ");
                        } else if (CheckKeyValidate.this.callback != null) {
                            Log.i("authority", "twiceCheck onSuccess 2 " + authorityState);
                            CheckKeyValidate.this.callback.onSuccess(authorityState);
                        }
                    }

                    @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
                    public void onFailure(AutelError autelError) {
                        Log.i("authority", p0.a("twiceCheck onFailure 2 ").append(autelError.getDesc()).toString());
                        AnonymousClass1.this.thirdCheck();
                    }
                });
            }

            private void thirdCheck() {
                CheckKeyValidate.this.authorServer.getAuthorStateChina(new CallbackWithOneParam<AuthorityState>() { // from class: com.autel.drone.sdk.vmodelx.module.authority.AuthorityManager.CheckKeyValidate.1.2
                    @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
                    public void onSuccess(AuthorityState authorityState) {
                        CheckKeyValidate.this.stopCheck.set(true);
                        if (CheckKeyValidate.this.callback != null) {
                            Log.i("authority", "thirdCheck onSuccess 2 " + authorityState);
                            CheckKeyValidate.this.callback.onSuccess(authorityState);
                        }
                    }

                    @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
                    public void onFailure(AutelError autelError) {
                        Log.i("authority", p0.a("thirdCheck onFailure 2 ").append(autelError.getDesc()).toString());
                        CheckKeyValidate.this.stopCheck.set(true);
                        CallbackWithOneParam<AuthorityState> callbackWithOneParam = CheckKeyValidate.this.callback;
                        if (callbackWithOneParam != null) {
                            callbackWithOneParam.onFailure(autelError);
                        }
                    }
                });
            }

            @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
            public void onSuccess(AuthorityState authorityState) {
                CheckKeyValidate.this.stopCheck.set(true);
                if (!AuthorityManager.isSdkValidate(authorityState)) {
                    twiceCheck();
                    Log.i("authority", "twiceCheck 1 ");
                } else {
                    CallbackWithOneParam<AuthorityState> callbackWithOneParam = CheckKeyValidate.this.callback;
                    if (callbackWithOneParam != null) {
                        callbackWithOneParam.onSuccess(authorityState);
                    }
                }
            }

            @Override // com.autel.drone.sdk.libbase.callback.CallbackWithOneParam
            public void onFailure(AutelError autelError) {
                twiceCheck();
                Log.i("authority", p0.a("twiceCheck onFailure 1 ").append(autelError.getDesc()).toString());
            }
        }

        public CheckKeyValidate(String str, String str2, String str3, CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
            this.stopCheck = new AtomicBoolean(false);
            this.lock = new byte[0];
            this.callback = callbackWithOneParam;
            this.appKey = str2;
            this.appId = str;
            this.appVersion = str3;
        }

        public CheckKeyValidate(Context context, String str, CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
            this.stopCheck = new AtomicBoolean(false);
            this.lock = new byte[0];
            this.callback = callbackWithOneParam;
            this.appKey = str;
            this.mContext = context;
        }

        private boolean autoApprove(String str) {
            return Utils.checkApp(str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [com.autel.internal.whitelist.NativeUtils] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v6, types: [com.autel.drone.sdk.vmodelx.module.authority.AuthorityManager$CheckKeyValidate] */
        public void initAppInfo() {
            Context context = this.mContext;
            if (context != null) {
                ?? nativeUtils = new NativeUtils();
                PackageManager packageManager = context.getPackageManager();
                try {
                    String packageName = this.mContext.getPackageName();
                    this.appId = packageName;
                    boolean zIsInWhiteListName = nativeUtils.isInWhiteListName(packageName);
                    Log.i("nativeHelp", "isContain " + zIsInWhiteListName);
                    if (zIsInWhiteListName) {
                        this.appId = "com.autel.maxlink";
                    }
                    nativeUtils = this;
                    nativeUtils.appVersion = packageManager.getPackageInfo(this.appId, 0).versionName;
                } catch (PackageManager.NameNotFoundException unused) {
                    nativeUtils.printStackTrace();
                }
                this.mContext = null;
            }
        }

        public boolean isStopped() {
            return this.stopCheck.get();
        }

        public void stopCheck() {
            this.stopCheck.set(true);
            unlock();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AuthorServer authorServer;
            try {
                initAppInfo();
                if (autoApprove(this.appId)) {
                    this.stopCheck.set(true);
                    CallbackWithOneParam<AuthorityState> callbackWithOneParam = this.callback;
                    if (callbackWithOneParam != null) {
                        callbackWithOneParam.onSuccess(AuthorityState.NORMAL);
                    }
                    if (authorServer != null) {
                        return;
                    } else {
                        return;
                    }
                }
                if (this.authorServer == null) {
                    this.authorServer = new AuthorServer.AuthorServerBuild().setAppId(this.appId).setAppKey(this.appKey).setAppVer(this.appVersion).build();
                }
                while (!this.stopCheck.get()) {
                    this.authorServer.getAuthorStateOld(new AnonymousClass1());
                    lock(AuthorityManager.checkTimeLamps);
                }
                Log.i("authority", p0.a(" finally callback 222").append(this.authorServer).toString());
                this.callback = null;
                this.mContext = null;
                AuthorServer authorServer2 = this.authorServer;
                if (authorServer2 != null) {
                    authorServer2.cancelFetchAuthorState();
                }
            } finally {
                Log.i("authority", p0.a(" finally callback 222").append(this.authorServer).toString());
                this.callback = null;
                this.mContext = null;
                authorServer = this.authorServer;
                if (authorServer != null) {
                    authorServer.cancelFetchAuthorState();
                }
            }
        }

        /* JADX WARN: Not initialized variable reg: 0, insn: 0x0021: INVOKE (r0 I:java.lang.Throwable) VIRTUAL call: java.lang.Throwable.printStackTrace():void A[Catch: InterruptedException -> 0x0021, MD:():void (c), TRY_LEAVE], block:B:15:0x0021 */
        /* JADX WARN: Type inference failed for: r0v5, types: [byte[], java.lang.Throwable] */
        public void lock(long j) {
            Throwable thPrintStackTrace;
            try {
                if (this.stopCheck.get()) {
                    return;
                }
                synchronized (this.lock) {
                    this.lock.wait(j);
                }
            } catch (InterruptedException unused) {
                thPrintStackTrace.printStackTrace();
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.lang.Throwable] */
        public void unlock() {
            synchronized (this.lock) {
                this.lock.notify();
            }
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/AuthorityManager$ManualCheckKeyValidate.class */
    public static class ManualCheckKeyValidate extends CheckKeyValidate {
        public ManualCheckKeyValidate(String str, String str2, String str3, CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
            super(str, str2, str3, callbackWithOneParam);
        }

        public ManualCheckKeyValidate(Context context, String str, CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
            super(context, str, callbackWithOneParam);
        }

        @Override // com.autel.drone.sdk.vmodelx.module.authority.AuthorityManager.CheckKeyValidate
        public void initAppInfo() {
        }
    }

    private AuthorityManager() {
    }

    public static synchronized AuthorityManager getInstance() {
        if (authorityManager == null) {
            authorityManager = new AuthorityManager();
        }
        return authorityManager;
    }

    private static boolean isSdkValidate(AuthorityState authorityState) {
        return (authorityState == null || authorityState.levelLessThan(AuthorityState.RESTRICTED)) ? false : true;
    }

    static {
        System.loadLibrary("whitename");
    }

    public void notifyForValidateCheck() {
        CheckKeyValidate checkKeyValidate = this.checkKeyValidate;
        if (checkKeyValidate == null || checkKeyValidate.isStopped()) {
            return;
        }
        this.checkKeyValidate.unlock();
    }

    public synchronized void startCheckKeyValidateState(Context context, String str, CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
        stopCheckKeyValidateState();
        CheckKeyValidate checkKeyValidate = new CheckKeyValidate(context, str, callbackWithOneParam);
        this.checkKeyValidate = checkKeyValidate;
        checkKeyValidate.start();
    }

    public synchronized void startCheckKeyValidateState(String str, String str2, String str3, CallbackWithOneParam<AuthorityState> callbackWithOneParam) {
        stopCheckKeyValidateState();
        ManualCheckKeyValidate manualCheckKeyValidate = new ManualCheckKeyValidate(str, str2, str3, callbackWithOneParam);
        this.checkKeyValidate = manualCheckKeyValidate;
        manualCheckKeyValidate.start();
    }

    public void stopCheckKeyValidateState() {
        CheckKeyValidate checkKeyValidate = this.checkKeyValidate;
        if (checkKeyValidate != null) {
            checkKeyValidate.stopCheck();
        }
    }
}
