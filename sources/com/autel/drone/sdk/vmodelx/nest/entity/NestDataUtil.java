package com.autel.drone.sdk.vmodelx.nest.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u001a\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000b\n��\n\u0002\u0010\b\n\u0002\b\u0006\u0018�� \n2\u00020\u0001:\u0002\n\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil;", "", "()V", "isError", "", "code", "", "isOpen", "isShortCommand", "actionType", "Companion", "Holder", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil.class */
public final class NestDataUtil {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0012\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\b\u0086\u0003\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil$Companion;", "", "()V", "getInstance", "Lcom/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil$Companion.class */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NestDataUtil getInstance() {
            return Holder.INSTANCE.getInstance();
        }
    }

    @Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\u0014\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n��\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil$Holder;", "", "()V", "instance", "Lcom/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil;", "getInstance", "()Lcom/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil;", "expose_release"})
    /* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/nest/entity/NestDataUtil$Holder.class */
    public static final class Holder {

        @NotNull
        public static final Holder INSTANCE = new Holder();

        @NotNull
        private static final NestDataUtil instance = new NestDataUtil();

        private Holder() {
        }

        @NotNull
        public final NestDataUtil getInstance() {
            return instance;
        }
    }

    public final boolean isError(int i) {
        return i == 1;
    }

    public final boolean isOpen(int i) {
        return i == 1;
    }

    public final boolean isShortCommand(int i) {
        return i == NestActionType.AUTO.getValue() || i == NestActionType.MANUAL.getValue() || i == NestActionType.STOP.getValue();
    }
}
