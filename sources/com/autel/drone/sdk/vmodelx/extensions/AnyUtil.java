package com.autel.drone.sdk.vmodelx.extensions;

import com.google.protobuf.Any;
import com.google.protobuf.Message;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��\"\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\u00020\u0004\"\b\b��\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u0005¢\u0006\u0002\u0010\bJ/\u0010\t\u001a\u0004\u0018\u0001H\u0005\"\n\b��\u0010\u0005*\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00050\f¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/extensions/AnyUtil;", "", "()V", "packMessage", "Lcom/google/protobuf/Any;", "T", "Lcom/google/protobuf/Message;", "message", "(Lcom/google/protobuf/Message;)Lcom/google/protobuf/Any;", "unpackMessage", "data", "clazz", "Ljava/lang/Class;", "(Lcom/google/protobuf/Any;Ljava/lang/Class;)Lcom/google/protobuf/Message;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/extensions/AnyUtil.class */
public final class AnyUtil {

    @NotNull
    public static final AnyUtil INSTANCE = new AnyUtil();

    private AnyUtil() {
    }

    @NotNull
    public final <T extends Message> Any packMessage(@NotNull T t) {
        Intrinsics.checkNotNullParameter(t, "message");
        Any anyBuild = Any.newBuilder().setValue(t.toByteString()).build();
        Intrinsics.checkNotNullExpressionValue(anyBuild, "newBuilder()\n           …g())\n            .build()");
        return anyBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.google.protobuf.Message] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T extends com.google.protobuf.Message> T unpackMessage(@org.jetbrains.annotations.NotNull com.google.protobuf.Any r6, @org.jetbrains.annotations.NotNull java.lang.Class<T> r7) {
        /*
            r5 = this;
            r0 = r7
            r1 = r0
            r2 = r6
            java.lang.String r3 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.lang.String r2 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            com.google.protobuf.MessageLite r0 = com.google.protobuf.Internal.getDefaultInstance(r0)     // Catch: java.lang.Exception -> L3a
            com.google.protobuf.Message r0 = (com.google.protobuf.Message) r0     // Catch: java.lang.Exception -> L3a
            r1 = r0
            r5 = r1
            if (r0 != 0) goto L1b
            goto L3b
        L1b:
            r0 = r5
            com.google.protobuf.Parser r0 = r0.getParserForType()     // Catch: java.lang.Exception -> L3a
            r1 = r0
            r5 = r1
            if (r0 != 0) goto L29
            goto L3b
        L29:
            r0 = r5
            r1 = r6
            com.google.protobuf.ByteString r1 = r1.getValue()     // Catch: java.lang.Exception -> L3a
            java.lang.Object r0 = r0.parseFrom(r1)     // Catch: java.lang.Exception -> L3a
            com.google.protobuf.Message r0 = (com.google.protobuf.Message) r0     // Catch: java.lang.Exception -> L3a
            r5 = r0
            goto L3d
        L3a:
        L3b:
            r0 = 0
            r5 = r0
        L3d:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.extensions.AnyUtil.unpackMessage(com.google.protobuf.Any, java.lang.Class):com.google.protobuf.Message");
    }
}
