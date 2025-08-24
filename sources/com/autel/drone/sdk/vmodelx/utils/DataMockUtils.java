package com.autel.drone.sdk.vmodelx.utils;

import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.callback.CommonCallbacks;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.AutelEmptyConvert;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.autel.drone.sdk.vmodelx.manager.keyvalue.key.base.AutelKey;
import io.netty.handler.ssl.SslContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��Z\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010%\n\u0002\u0010\u000e\n��\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n��\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018�� (2\u00020\u0001:\u0002()B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0010\u001a\u00020\u0011\"\u0004\b��\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0006J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0002J.\u0010\u0017\u001a\u00020\u0011\"\u0004\b��\u0010\u00122\u0010\u0010\u0013\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u0002H\u00120\u00182\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\u0019J*\u0010\u001a\u001a\u00020\u00112\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u001c2\u0010\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u0019J(\u0010\u001d\u001a\u00020\u0011\"\u0004\b��\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0019JB\u0010\u001e\u001a\u00020\u0011\"\u0004\b��\u0010\u001f2\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001f0\u00050\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u001f0\u001c2\u0012\u0010\u0014\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c\u0018\u00010\u0019J1\u0010!\u001a\u00020\u0011\"\u0004\b��\u0010\"2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\"0\u00052\u0006\u0010#\u001a\u0002H\"2\b\u0010\u0014\u001a\u0004\u0018\u00010$¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u0011J\u001a\u0010'\u001a\u00020\u0011\"\u0004\b��\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0005R&\u0010\u0003\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n��R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nX\u0082\u0004¢\u0006\u0002\n��R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n��R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n��¨\u0006*"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/DataMockUtils;", "", "()V", "listenerList", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$KeyListener;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "testDataForAppMap", "", "", "timer", "Ljava/util/Timer;", "timerTask", "Ljava/util/TimerTask;", "addListen", "", "Result", SslContext.ALIAS, "callback", "cancelTimer", "createTimerTask", "mockActionValue", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey$ActionKey;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallbackWithParam;", "mockGetListValue", "keyList", "", "mockGetValue", "mockSetListValue", "Any", "params", "mockSetValue", "Param", "param", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;", "(Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/key/base/AutelKey;Ljava/lang/Object;Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/callback/CommonCallbacks$CompletionCallback;)V", "removeAllListen", "removeListen", "Companion", "Holder", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/DataMockUtils.class */
public final class DataMockUtils {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final DataMockUtils instance = Holder.INSTANCE.getHolder();

    @NotNull
    private static final String TAG = "DataMockUtils";
    public static final long TIME_INTERVAL = 1000;

    @NotNull
    private final Map<String, Object> testDataForAppMap;

    @NotNull
    private final ConcurrentHashMap<AutelKey<Object>, CommonCallbacks.KeyListener<Object>> listenerList;

    @Nullable
    private TimerTask timerTask;

    @Nullable
    private Timer timer;

    @Nullable
    private CoroutineScope scope;

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n��\n\u0002\u0010\t\n��\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n��R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n��\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/DataMockUtils$Companion;", "", "()V", "TAG", "", "TIME_INTERVAL", "", "instance", "Lcom/autel/drone/sdk/vmodelx/utils/DataMockUtils;", "getInstance", "()Lcom/autel/drone/sdk/vmodelx/utils/DataMockUtils;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/DataMockUtils$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DataMockUtils getInstance() {
            return DataMockUtils.instance;
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/DataMockUtils$Holder;", "", "()V", "holder", "Lcom/autel/drone/sdk/vmodelx/utils/DataMockUtils;", "getHolder", "()Lcom/autel/drone/sdk/vmodelx/utils/DataMockUtils;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/DataMockUtils$Holder.class */
    public static final class Holder {

        @NotNull
        public static final Holder INSTANCE = new Holder();

        @NotNull
        private static final DataMockUtils holder = new DataMockUtils(null);

        private Holder() {
        }

        @NotNull
        public final DataMockUtils getHolder() {
            return holder;
        }
    }

    private DataMockUtils() {
        this.testDataForAppMap = new LinkedHashMap();
        this.listenerList = new ConcurrentHashMap<>();
    }

    private final TimerTask createTimerTask() {
        if (this.timerTask == null) {
            this.timerTask = new TimerTask() { // from class: com.autel.drone.sdk.vmodelx.utils.DataMockUtils.createTimerTask.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Unit unit;
                    String jsonStr;
                    ConcurrentHashMap concurrentHashMap = DataMockUtils.this.listenerList;
                    DataMockUtils dataMockUtils = DataMockUtils.this;
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        IAutelConverter typeConverter = ((AutelKey) entry.getKey()).getKeyInfo().getTypeConverter();
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (typeConverter.fromJsonFile() == null) {
                            unit = null;
                        } else {
                            objectRef.element = typeConverter.fromJsonFile();
                            unit = Unit.INSTANCE;
                        }
                        if (unit == null && (jsonStr = typeConverter.getJsonStr()) != null) {
                            objectRef.element = typeConverter.fromJsonStr2(jsonStr);
                        }
                        if (dataMockUtils.scope == null) {
                            dataMockUtils.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
                        }
                        CoroutineScope coroutineScope = dataMockUtils.scope;
                        Intrinsics.checkNotNull(coroutineScope);
                        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new DataMockUtils$createTimerTask$1$run$1$job$1(objectRef, entry, null), 3, (Object) null);
                    }
                }
            };
        }
        TimerTask timerTask = this.timerTask;
        Intrinsics.checkNotNull(timerTask);
        return timerTask;
    }

    private final void cancelTimer() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
        }
        TimerTask timerTask = this.timerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.timerTask = null;
        this.timer = null;
        CoroutineScope coroutineScope = this.scope;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, (CancellationException) null, 1, (Object) null);
        }
        this.scope = null;
    }

    public /* synthetic */ DataMockUtils(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final <Result> void addListen(@NotNull AutelKey<Result> autelKey, @NotNull CommonCallbacks.KeyListener<Result> keyListener) {
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        Intrinsics.checkNotNullParameter(keyListener, "callback");
        this.listenerList.put(autelKey, keyListener);
        if (this.listenerList.size() == 1 && this.timer == null && this.timerTask == null) {
            this.timerTask = createTimerTask();
            Timer timer = new Timer();
            timer.schedule(this.timerTask, 0L, 1000L);
            this.timer = timer;
        }
    }

    public final <Result> void removeListen(@NotNull AutelKey<Result> autelKey) {
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        this.listenerList.remove(autelKey);
        if (this.listenerList.size() == 0) {
            cancelTimer();
        }
    }

    public final void removeAllListen() {
        this.listenerList.clear();
        cancelTimer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <Result> void mockGetValue(@NotNull AutelKey<Result> autelKey, @NotNull CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam) {
        Result resultFromJsonStr2;
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        SDKLog.d(TAG, "IS_USE_DEBUG_DATA_FOR_APP: true");
        if (this.testDataForAppMap.containsKey(autelKey.getKeyInfo().keyName)) {
            resultFromJsonStr2 = this.testDataForAppMap.get(autelKey.getKeyInfo().keyName);
        } else if (autelKey.getKeyInfo().getTypeConverter().fromJsonFile() != null) {
            resultFromJsonStr2 = autelKey.getKeyInfo().getTypeConverter().fromJsonFile();
        } else {
            IAutelConverter<Result, ?> typeConverter = autelKey.getKeyInfo().getTypeConverter();
            String jsonStr = autelKey.getKeyInfo().getTypeConverter().getJsonStr();
            String str = jsonStr;
            if (jsonStr == null) {
                str = "";
            }
            resultFromJsonStr2 = typeConverter.fromJsonStr2(str);
        }
        completionCallbackWithParam.onSuccess(resultFromJsonStr2);
    }

    public final void mockGetListValue(@NotNull List<? extends AutelKey<?>> list, @NotNull CommonCallbacks.CompletionCallbackWithParam<List<?>> completionCallbackWithParam) {
        Object objFromJsonStr2;
        Intrinsics.checkNotNullParameter(list, "keyList");
        Intrinsics.checkNotNullParameter(completionCallbackWithParam, "callback");
        SDKLog.d(TAG, "IS_USE_DEBUG_DATA_FOR_APP: true");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AutelKey autelKey = (AutelKey) it.next();
            if (this.testDataForAppMap.containsKey(autelKey.getKeyInfo().keyName)) {
                objFromJsonStr2 = this.testDataForAppMap.get(autelKey.getKeyInfo().keyName);
            } else if (autelKey.getKeyInfo().getTypeConverter().fromJsonFile() != null) {
                objFromJsonStr2 = autelKey.getKeyInfo().getTypeConverter().fromJsonFile();
            } else {
                IAutelConverter typeConverter = autelKey.getKeyInfo().getTypeConverter();
                String jsonStr = autelKey.getKeyInfo().getTypeConverter().getJsonStr();
                String str = jsonStr;
                if (jsonStr == null) {
                    str = "";
                }
                objFromJsonStr2 = typeConverter.fromJsonStr2(str);
            }
            arrayList.add(objFromJsonStr2);
        }
        completionCallbackWithParam.onSuccess(arrayList);
    }

    public final <Param> void mockSetValue(@NotNull AutelKey<Param> autelKey, Param param, @Nullable CommonCallbacks.CompletionCallback completionCallback) {
        Intrinsics.checkNotNullParameter(autelKey, SslContext.ALIAS);
        Map<String, Object> map = this.testDataForAppMap;
        String str = autelKey.getKeyInfo().keyName;
        Intrinsics.checkNotNullExpressionValue(str, "key.keyInfo.keyName");
        Intrinsics.checkNotNull(param);
        map.put(str, param);
        SDKLog.d(TAG, "IS_USE_DEBUG_DATA_FOR_APP: true");
        if (completionCallback == null) {
            return;
        }
        completionCallback.onSuccess();
    }

    public final <Any> void mockSetListValue(@NotNull List<? extends AutelKey<Any>> list, @NotNull List<? extends Any> list2, @Nullable CommonCallbacks.CompletionCallbackWithParam<List<?>> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(list, "keyList");
        Intrinsics.checkNotNullParameter(list2, "params");
        SDKLog.d(TAG, "IS_USE_DEBUG_DATA_FOR_APP: true");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = i + 1;
                Map<String, Object> map = this.testDataForAppMap;
                String str = list.get(i).getKeyInfo().keyName;
                Intrinsics.checkNotNullExpressionValue(str, "keyList[i].keyInfo.keyName");
                Any any = list2.get(i);
                Intrinsics.checkNotNull(any);
                map.put(str, any);
                arrayList.add(Boolean.TRUE);
                if (i2 > size) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        if (completionCallbackWithParam == null) {
            return;
        }
        completionCallbackWithParam.onSuccess(arrayList);
    }

    public final <Result> void mockActionValue(@NotNull AutelKey.ActionKey<?, Result> actionKey, @Nullable CommonCallbacks.CompletionCallbackWithParam<Result> completionCallbackWithParam) {
        Intrinsics.checkNotNullParameter(actionKey, SslContext.ALIAS);
        SDKLog.d(TAG, "IS_USE_DEBUG_DATA_FOR_APP: true");
        if (actionKey.getKeyInfo().getResultTypeConverter() instanceof AutelEmptyConvert) {
            if (completionCallbackWithParam == null) {
                return;
            }
            completionCallbackWithParam.onSuccess(null);
            return;
        }
        IAutelConverter<Result, ?> resultTypeConverter = actionKey.getKeyInfo().getResultTypeConverter();
        String jsonStr = actionKey.getKeyInfo().getResultTypeConverter().getJsonStr();
        String str = jsonStr;
        if (jsonStr == null) {
            str = "";
        }
        Result resultFromJsonStr2 = resultTypeConverter.fromJsonStr2(str);
        if (completionCallbackWithParam == null) {
            return;
        }
        completionCallbackWithParam.onSuccess(resultFromJsonStr2);
    }
}
