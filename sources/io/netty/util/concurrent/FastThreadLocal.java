package io.netty.util.concurrent;

import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.PlatformDependent;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/concurrent/FastThreadLocal.class */
public class FastThreadLocal<V> {
    private static final int variablesToRemoveIndex = InternalThreadLocalMap.nextVariableIndex();
    private final int index = InternalThreadLocalMap.nextVariableIndex();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.util.internal.InternalThreadLocalMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v13, types: [io.netty.util.concurrent.FastThreadLocal] */
    /* JADX WARN: Type inference failed for: r0v8, types: [io.netty.util.concurrent.FastThreadLocal[]] */
    public static void removeAll() {
        ?? ifSet = InternalThreadLocalMap.getIfSet();
        if (ifSet == 0) {
            return;
        }
        Object objIndexedVariable = ifSet.indexedVariable(variablesToRemoveIndex);
        if (objIndexedVariable != null && objIndexedVariable != InternalThreadLocalMap.UNSET) {
            ?? r0 = (FastThreadLocal[]) ((Set) objIndexedVariable).toArray(new FastThreadLocal[0]);
            int length = r0.length;
            for (int i = 0; i < length; i++) {
                ifSet = r0[i];
                ifSet.remove(ifSet);
            }
        }
        InternalThreadLocalMap.remove();
    }

    public static int size() {
        InternalThreadLocalMap ifSet = InternalThreadLocalMap.getIfSet();
        if (ifSet == null) {
            return 0;
        }
        return ifSet.size();
    }

    public static void destroy() {
        InternalThreadLocalMap.destroy();
    }

    private static void addToVariablesToRemove(InternalThreadLocalMap internalThreadLocalMap, FastThreadLocal<?> fastThreadLocal) {
        Set setNewSetFromMap;
        int i = variablesToRemoveIndex;
        Object objIndexedVariable = internalThreadLocalMap.indexedVariable(i);
        if (objIndexedVariable == InternalThreadLocalMap.UNSET || objIndexedVariable == null) {
            setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
            internalThreadLocalMap.setIndexedVariable(i, setNewSetFromMap);
        } else {
            setNewSetFromMap = (Set) objIndexedVariable;
        }
        setNewSetFromMap.add(fastThreadLocal);
    }

    private static void removeFromVariablesToRemove(InternalThreadLocalMap internalThreadLocalMap, FastThreadLocal<?> fastThreadLocal) {
        Object objIndexedVariable = internalThreadLocalMap.indexedVariable(variablesToRemoveIndex);
        if (objIndexedVariable == InternalThreadLocalMap.UNSET || objIndexedVariable == null) {
            return;
        }
        ((Set) objIndexedVariable).remove(fastThreadLocal);
    }

    private void registerCleaner(InternalThreadLocalMap internalThreadLocalMap) {
        if (FastThreadLocalThread.willCleanupFastThreadLocals(Thread.currentThread()) || internalThreadLocalMap.isCleanerFlagSet(this.index)) {
            return;
        }
        internalThreadLocalMap.setCleanerFlag(this.index);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.netty.util.concurrent.FastThreadLocal] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object] */
    private V initialize(InternalThreadLocalMap internalThreadLocalMap) {
        ?? InitialValue = this;
        V v = null;
        try {
            InitialValue = InitialValue.initialValue();
            v = InitialValue;
        } catch (Exception unused) {
            PlatformDependent.throwException(InitialValue);
        }
        V v2 = v;
        internalThreadLocalMap.setIndexedVariable(this.index, v);
        addToVariablesToRemove(internalThreadLocalMap, this);
        return v2;
    }

    private boolean setKnownNotUnset(InternalThreadLocalMap internalThreadLocalMap, V v) {
        if (!internalThreadLocalMap.setIndexedVariable(this.index, v)) {
            return false;
        }
        addToVariablesToRemove(internalThreadLocalMap, this);
        return true;
    }

    public final V get() {
        InternalThreadLocalMap internalThreadLocalMap = InternalThreadLocalMap.get();
        V v = (V) internalThreadLocalMap.indexedVariable(this.index);
        if (v != InternalThreadLocalMap.UNSET) {
            return v;
        }
        V vInitialize = initialize(internalThreadLocalMap);
        registerCleaner(internalThreadLocalMap);
        return vInitialize;
    }

    public final V get(InternalThreadLocalMap internalThreadLocalMap) {
        V v = (V) internalThreadLocalMap.indexedVariable(this.index);
        return v != InternalThreadLocalMap.UNSET ? v : initialize(internalThreadLocalMap);
    }

    public final void set(V v) {
        if (v == InternalThreadLocalMap.UNSET) {
            remove();
            return;
        }
        InternalThreadLocalMap internalThreadLocalMap = InternalThreadLocalMap.get();
        if (setKnownNotUnset(internalThreadLocalMap, v)) {
            registerCleaner(internalThreadLocalMap);
        }
    }

    public final void set(InternalThreadLocalMap internalThreadLocalMap, V v) {
        if (v != InternalThreadLocalMap.UNSET) {
            setKnownNotUnset(internalThreadLocalMap, v);
        } else {
            remove(internalThreadLocalMap);
        }
    }

    public final boolean isSet() {
        return isSet(InternalThreadLocalMap.getIfSet());
    }

    public final boolean isSet(InternalThreadLocalMap internalThreadLocalMap) {
        return internalThreadLocalMap != null && internalThreadLocalMap.isIndexedVariableSet(this.index);
    }

    public final void remove() {
        remove(InternalThreadLocalMap.getIfSet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v4, types: [io.netty.util.concurrent.FastThreadLocal] */
    public final void remove(InternalThreadLocalMap internalThreadLocalMap) {
        if (internalThreadLocalMap == null) {
            return;
        }
        ?? RemoveIndexedVariable = internalThreadLocalMap.removeIndexedVariable(this.index);
        removeFromVariablesToRemove(internalThreadLocalMap, this);
        if (RemoveIndexedVariable != InternalThreadLocalMap.UNSET) {
            try {
                RemoveIndexedVariable = this;
                RemoveIndexedVariable.onRemoval(RemoveIndexedVariable);
            } catch (Exception unused) {
                PlatformDependent.throwException(RemoveIndexedVariable);
            }
        }
    }

    public V initialValue() {
        return null;
    }

    public void onRemoval(V v) {
    }
}
