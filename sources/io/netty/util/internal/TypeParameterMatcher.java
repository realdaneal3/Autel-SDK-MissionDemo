package io.netty.util.internal;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/TypeParameterMatcher.class */
public abstract class TypeParameterMatcher {
    private static final TypeParameterMatcher NOOP = new TypeParameterMatcher() { // from class: io.netty.util.internal.TypeParameterMatcher.1
        @Override // io.netty.util.internal.TypeParameterMatcher
        public boolean match(Object obj) {
            return true;
        }
    };

    /* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/TypeParameterMatcher$ReflectiveMatcher.class */
    public static final class ReflectiveMatcher extends TypeParameterMatcher {
        private final Class<?> type;

        public ReflectiveMatcher(Class<?> cls) {
            this.type = cls;
        }

        @Override // io.netty.util.internal.TypeParameterMatcher
        public boolean match(Object obj) {
            return this.type.isInstance(obj);
        }
    }

    public static TypeParameterMatcher get(Class<?> cls) {
        Map<Class<?>, TypeParameterMatcher> mapTypeParameterMatcherGetCache = InternalThreadLocalMap.get().typeParameterMatcherGetCache();
        TypeParameterMatcher typeParameterMatcher = mapTypeParameterMatcherGetCache.get(cls);
        TypeParameterMatcher typeParameterMatcher2 = typeParameterMatcher;
        if (typeParameterMatcher == null) {
            if (cls == Object.class) {
                typeParameterMatcher2 = NOOP;
            } else {
                typeParameterMatcher2 = reflectiveMatcher;
                ReflectiveMatcher reflectiveMatcher = new ReflectiveMatcher(cls);
            }
            mapTypeParameterMatcherGetCache.put(cls, typeParameterMatcher2);
        }
        return typeParameterMatcher2;
    }

    public static TypeParameterMatcher find(Object obj, Class<?> cls, String str) {
        Map<Class<?>, Map<String, TypeParameterMatcher>> mapTypeParameterMatcherFindCache = InternalThreadLocalMap.get().typeParameterMatcherFindCache();
        Class<?> cls2 = obj.getClass();
        Map<String, TypeParameterMatcher> map = mapTypeParameterMatcherFindCache.get(cls2);
        Map<String, TypeParameterMatcher> map2 = map;
        if (map == null) {
            map2 = map;
            HashMap map3 = new HashMap();
            mapTypeParameterMatcherFindCache.put(cls2, map2);
        }
        TypeParameterMatcher typeParameterMatcher = map2.get(str);
        TypeParameterMatcher typeParameterMatcher2 = typeParameterMatcher;
        if (typeParameterMatcher == null) {
            TypeParameterMatcher typeParameterMatcher3 = get(find0(obj, cls, str));
            typeParameterMatcher2 = typeParameterMatcher3;
            map2.put(str, typeParameterMatcher3);
        }
        return typeParameterMatcher2;
    }

    private static Class<?> find0(Object obj, Class<?> cls, String str) {
        Class<?> cls2 = obj.getClass();
        Class<?> cls3 = cls2;
        while (true) {
            if (cls3.getSuperclass() == cls) {
                int i = -1;
                TypeVariable<Class<? super Object>>[] typeParameters = cls3.getSuperclass().getTypeParameters();
                int i2 = 0;
                while (true) {
                    if (i2 >= typeParameters.length) {
                        break;
                    }
                    if (str.equals(typeParameters[i2].getName())) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i < 0) {
                    throw new IllegalStateException("unknown type parameter '" + str + "': " + cls);
                }
                Type genericSuperclass = cls3.getGenericSuperclass();
                if (!(genericSuperclass instanceof ParameterizedType)) {
                    return Object.class;
                }
                Type type = ((ParameterizedType) genericSuperclass).getActualTypeArguments()[i];
                Type rawType = type;
                if (type instanceof ParameterizedType) {
                    rawType = ((ParameterizedType) rawType).getRawType();
                }
                if (rawType instanceof Class) {
                    return (Class) rawType;
                }
                if (rawType instanceof GenericArrayType) {
                    Type genericComponentType = ((GenericArrayType) rawType).getGenericComponentType();
                    Type rawType2 = genericComponentType;
                    if (genericComponentType instanceof ParameterizedType) {
                        rawType2 = ((ParameterizedType) rawType2).getRawType();
                    }
                    if (rawType2 instanceof Class) {
                        return Array.newInstance((Class<?>) rawType2, 0).getClass();
                    }
                }
                if (!(rawType instanceof TypeVariable)) {
                    return fail(cls2, str);
                }
                TypeVariable typeVariable = (TypeVariable) rawType;
                if (!(typeVariable.getGenericDeclaration() instanceof Class)) {
                    return Object.class;
                }
                Class<?> cls4 = (Class) typeVariable.getGenericDeclaration();
                String name = typeVariable.getName();
                if (!cls4.isAssignableFrom(cls2)) {
                    return Object.class;
                }
                str = name;
                cls = cls4;
                cls3 = cls2;
            } else {
                Class<? super Object> superclass = cls3.getSuperclass();
                cls3 = superclass;
                if (superclass == null) {
                    return fail(cls2, str);
                }
            }
        }
    }

    private static Class<?> fail(Class<?> cls, String str) {
        throw new IllegalStateException("cannot determine the type of the type parameter '" + str + "': " + cls);
    }

    public abstract boolean match(Object obj);
}
