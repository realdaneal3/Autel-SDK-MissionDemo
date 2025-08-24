package com.autel.drone.sdk.vmodelx.extensions;

import com.autel.drone.sdk.vmodelx.manager.keyvalue.converter.IAutelConverter;
import com.google.protobuf.GeneratedMessageV3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 2, xi = 48, d1 = {"��&\n��\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n��\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010��\u001a\u00020\u0001\"\u0004\b��\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\u0004*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0005\u001a+\u0010\u0006\u001a\u0004\u0018\u0001H\u0002\"\n\b��\u0010\u0002*\u0004\u0018\u00010\u0007*\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"test", "", "T", "D", "Lcom/google/protobuf/GeneratedMessageV3;", "Lcom/autel/drone/sdk/vmodelx/manager/keyvalue/converter/IAutelConverter;", "unpackMessage", "Lcom/google/protobuf/Message;", "Lcom/google/protobuf/Any;", "clazz", "Ljava/lang/Class;", "(Lcom/google/protobuf/Any;Ljava/lang/Class;)Lcom/google/protobuf/Message;", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/extensions/ProtoAnyExtensionKt.class */
public final class ProtoAnyExtensionKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Class, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.protobuf.Message] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T extends com.google.protobuf.Message> T unpackMessage(@org.jetbrains.annotations.NotNull com.google.protobuf.Any r5, @org.jetbrains.annotations.NotNull java.lang.Class<T> r6) {
        /*
            r0 = r6
            r1 = r0
            r2 = r5
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.lang.String r2 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            com.google.protobuf.MessageLite r0 = com.google.protobuf.Internal.getDefaultInstance(r0)     // Catch: java.lang.Exception -> L3c
            com.google.protobuf.Message r0 = (com.google.protobuf.Message) r0     // Catch: java.lang.Exception -> L3c
            r1 = r0
            r6 = r1
            if (r0 != 0) goto L1d
        L18:
            r0 = 0
            r5 = r0
            goto L4c
        L1d:
            r0 = r6
            com.google.protobuf.Parser r0 = r0.getParserForType()     // Catch: java.lang.Exception -> L3c
            r1 = r0
            r6 = r1
            if (r0 != 0) goto L2b
            goto L18
        L2b:
            r0 = r6
            r1 = r5
            com.google.protobuf.ByteString r1 = r1.getValue()     // Catch: java.lang.Exception -> L3c
            java.lang.Object r0 = r0.parseFrom(r1)     // Catch: java.lang.Exception -> L3c
            com.google.protobuf.Message r0 = (com.google.protobuf.Message) r0     // Catch: java.lang.Exception -> L3c
            r5 = r0
            goto L4c
        L3c:
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = "unpackMessage error is " + r0
            java.lang.String r1 = "MSDK"
            r2 = r0; r0 = r1; r1 = r2; 
            com.autel.drone.sdk.log.SDKLog.e(r0, r1)
            r0 = 0
            r5 = r0
        L4c:
            r0 = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.autel.drone.sdk.vmodelx.extensions.ProtoAnyExtensionKt.unpackMessage(com.google.protobuf.Any, java.lang.Class):com.google.protobuf.Message");
    }

    public static final <T, D extends GeneratedMessageV3> boolean test(@NotNull IAutelConverter<T, D> iAutelConverter) {
        Intrinsics.checkNotNullParameter(iAutelConverter, "<this>");
        String jsonStr = iAutelConverter.getJsonStr();
        if (jsonStr == null) {
            return true;
        }
        T tFromJsonStr = iAutelConverter.fromJsonStr(jsonStr);
        return Intrinsics.areEqual(iAutelConverter.unpack(tFromJsonStr == null ? null : iAutelConverter.pack(tFromJsonStr)), tFromJsonStr);
    }
}
