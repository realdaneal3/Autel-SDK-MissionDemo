package com.autel.drone.sdk.vmodelx.utils;

import com.autel.drone.sdk.log.SDKLog;
import com.autel.drone.sdk.pbprotocol.interaction.annotation.ConvertIgnore;
import com.autel.drone.sdk.pbprotocol.interaction.annotation.ConvertName;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv = {1, 5, 1}, k = 1, xi = 48, d1 = {"��4\n\u0002\u0018\u0002\n\u0002\u0010��\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018��2\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JC\u0010\b\u001a\u00020\t\"\u0004\b��\u0010\n\"\u0004\b\u0001\u0010\u000b2\u0006\u0010\f\u001a\u0002H\n2\u0006\u0010\r\u001a\u0002H\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\n0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000f¢\u0006\u0002\u0010\u0011JC\u0010\u0012\u001a\u00020\t\"\u0004\b��\u0010\n\"\u0004\b\u0001\u0010\u000b2\u0006\u0010\f\u001a\u0002H\n2\u0006\u0010\r\u001a\u0002H\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\n0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000f¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0002J\u001a\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n��¨\u0006\u001a"}, d2 = {"Lcom/autel/drone/sdk/vmodelx/utils/ReflectUtil;", "", "()V", "ENUM_METHOD_NAME", "", "FIND_ENUM_METHOD_NAME", "SUFFIX_FIELD", "TAG", "evaluationFromProto", "", "T", "D", "bean", "builder", "clazzT", "Ljava/lang/Class;", "clazzD", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/Class;)V", "evaluationToProto", "isBasicClass", "", "clazz", "jointFieldName", "field", "Ljava/lang/reflect/Field;", "suffix", "expose_release"})
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/utils/ReflectUtil.class */
public final class ReflectUtil {

    @NotNull
    public static final ReflectUtil INSTANCE = new ReflectUtil();

    @NotNull
    private static final String TAG = "ReflectUtil";

    @NotNull
    private static final String SUFFIX_FIELD = "_";

    @NotNull
    private static final String ENUM_METHOD_NAME = "getValue";

    @NotNull
    private static final String FIND_ENUM_METHOD_NAME = "findEnum";

    private ReflectUtil() {
    }

    private final boolean isBasicClass(Class<?> cls) {
        return Intrinsics.areEqual(String.class, cls) || cls.isPrimitive() || cls.isEnum();
    }

    private final String jointFieldName(Field field, String str) {
        ConvertName convertName = (ConvertName) field.getAnnotation(ConvertName.class);
        String name = field.getName();
        if (convertName != null) {
            name = convertName.value();
        }
        return name + str;
    }

    public static /* synthetic */ String jointFieldName$default(ReflectUtil reflectUtil, Field field, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = SUFFIX_FIELD;
        }
        return reflectUtil.jointFieldName(field, str);
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Exception, java.lang.reflect.Field] */
    public final <T, D> void evaluationToProto(T t, D d, @NotNull Class<T> cls, @NotNull Class<D> cls2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cls, "clazzT");
        Intrinsics.checkNotNullParameter(cls2, "clazzD");
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "fields");
        int i = 0;
        int length = declaredFields.length;
        while (i < length) {
            Field field = declaredFields[i];
            i++;
            Class<?> type = field.getType();
            Intrinsics.checkNotNullExpressionValue(type, "field.type");
            if (isBasicClass(type) && field.getAnnotation(ConvertIgnore.class) == null) {
                field.setAccessible(true);
                try {
                    Intrinsics.checkNotNullExpressionValue(field, "field");
                    Field declaredField = cls2.getDeclaredField(jointFieldName$default(this, field, null, 2, null));
                    declaredField.setAccessible(true);
                    Object obj = field.get(t);
                    Object objInvoke = obj;
                    if (obj != null) {
                        if (field.getType().isEnum()) {
                            objInvoke = objInvoke.getClass().getDeclaredMethod(ENUM_METHOD_NAME, new Class[0]).invoke(objInvoke, new Object[0]);
                        }
                        declaredField.set(d, objInvoke);
                    }
                } catch (Exception e) {
                    SDKLog.e(TAG, field + "[fieldName]" + e.getName());
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.reflect.Field] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Exception, java.lang.reflect.Field] */
    public final <T, D> void evaluationFromProto(T t, D d, @NotNull Class<T> cls, @NotNull Class<D> cls2) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(cls, "clazzT");
        Intrinsics.checkNotNullParameter(cls2, "clazzD");
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "fields");
        int i = 0;
        int length = declaredFields.length;
        while (i < length) {
            Field field = declaredFields[i];
            i++;
            Class<?> type = field.getType();
            Intrinsics.checkNotNullExpressionValue(type, "field.type");
            if (isBasicClass(type) && field.getAnnotation(ConvertIgnore.class) == null) {
                ?? r0 = field;
                field.setAccessible(true);
                try {
                    Intrinsics.checkNotNullExpressionValue(field, "field");
                    Field declaredField = cls2.getDeclaredField(jointFieldName$default(this, field, null, 2, null));
                    declaredField.setAccessible(true);
                    if (r0.getType().isEnum()) {
                        Object obj = declaredField.get(d);
                        r0 = obj instanceof Integer;
                        if (r0 != 0) {
                            try {
                                r0 = field;
                                Field field2 = field.getType().getField("Companion");
                                Class<?> type2 = field2.getType();
                                Class<?>[] clsArr = new Class[1];
                                clsArr[0] = Integer.TYPE;
                                r0.set(t, type2.getMethod(FIND_ENUM_METHOD_NAME, clsArr).invoke(field2.get(null), obj));
                            } catch (NoSuchFieldException e) {
                                Class<?> type3 = field.getType();
                                Class<?>[] clsArr2 = new Class[1];
                                clsArr2[0] = Integer.TYPE;
                                field.set(t, type3.getMethod(FIND_ENUM_METHOD_NAME, clsArr2).invoke(null, obj));
                                SDKLog.e(TAG, e.toString());
                            }
                        }
                    } else {
                        field.set(t, declaredField.get(d));
                    }
                } catch (Exception e2) {
                    SDKLog.e(TAG, r0 + "[fieldName]" + e2.getName());
                }
            }
        }
    }
}
