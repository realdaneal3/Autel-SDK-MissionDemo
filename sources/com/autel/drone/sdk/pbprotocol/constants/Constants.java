package com.autel.drone.sdk.pbprotocol.constants;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"�� \n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n��\n\u0002\u0010\b\n��\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n��R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n��¨\u0006\r"}, d2 = {"Lcom/autel/drone/sdk/pbprotocol/constants/Constants;", "", "()V", "MSDK_ERROR_TAG", "", "MSDK_PROTO_TAG", "MSDK_TAG", "MSDK_TOAST_TAG", "MSDK_UPGRADE", "messageSequence", "Ljava/util/concurrent/atomic/AtomicInteger;", "getSequence", "", "protocol_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/constants/Constants.class */
public final class Constants {

    @NotNull
    public static final String MSDK_TAG = "MSDK";

    @NotNull
    public static final String MSDK_ERROR_TAG = "MSDK_PROTO_ERROR";

    @NotNull
    public static final String MSDK_PROTO_TAG = "MSDK_PROTO";

    @NotNull
    public static final String MSDK_TOAST_TAG = "MSDK_PROTO_TOAST";

    @NotNull
    public static final String MSDK_UPGRADE = "SystemUpgrade";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    private static AtomicInteger messageSequence = new AtomicInteger(0);

    private Constants() {
    }

    public final int getSequence() {
        int iIncrementAndGet = messageSequence.incrementAndGet();
        int iIncrementAndGet2 = iIncrementAndGet;
        if (iIncrementAndGet > 2147483637) {
            messageSequence.set(0);
            iIncrementAndGet2 = messageSequence.incrementAndGet();
        }
        return iIncrementAndGet2;
    }
}
