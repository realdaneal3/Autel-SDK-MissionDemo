package com.autel.drone.sdk.vmodelx.manager;

import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckResponseBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv = {1, 5, 1}, bv = {}, k = 3, d1 = {"��\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n��\u0010\u0002\u001a\u00020\u0001*\u00020��H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"})
@DebugMetadata(f = "OTAUpgradeManger.kt", l = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.autel.drone.sdk.vmodelx.manager.OTAUpgradeManger$detectAppUpdateInfo$1$onSuccess$1")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/manager/OTAUpgradeManger$detectAppUpdateInfo$1$onSuccess$1.class */
public final class OTAUpgradeManger$detectAppUpdateInfo$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ CheckResponseBean $t;
    public final /* synthetic */ OTAUpgradeManger this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTAUpgradeManger$detectAppUpdateInfo$1$onSuccess$1(CheckResponseBean checkResponseBean, OTAUpgradeManger oTAUpgradeManger, Continuation<? super OTAUpgradeManger$detectAppUpdateInfo$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$t = checkResponseBean;
        this.this$0 = oTAUpgradeManger;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CheckResponseBean.Data data;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CheckResponseBean checkResponseBean = this.$t;
        if (checkResponseBean != null && (data = checkResponseBean.getData()) != null) {
            OTAUpgradeManger oTAUpgradeManger = this.this$0;
            if (data.isNeed_upgrade()) {
                oTAUpgradeManger.getMutableNewAppVersion().setValue(Boxing.boxBoolean(true));
                oTAUpgradeManger.getMutableAppMap().put("App", data);
            }
        }
        if (Intrinsics.areEqual(Boxing.boxBoolean(false), this.this$0.getMutableNewAppVersion().getValue())) {
            this.this$0.detectRemoteUpdateInfo();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OTAUpgradeManger$detectAppUpdateInfo$1$onSuccess$1(this.$t, this.this$0, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
