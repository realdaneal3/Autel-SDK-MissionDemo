package io.netty.util;

import io.netty.util.Constant;

/* loaded from: expose-release.aar:classes.jar:io/netty/util/Constant.class */
public interface Constant<T extends Constant<T>> extends Comparable<T> {
    int id();

    String name();
}
