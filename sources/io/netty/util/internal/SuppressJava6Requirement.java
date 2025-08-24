package io.netty.util.internal;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
/* loaded from: expose-release.aar:classes.jar:io/netty/util/internal/SuppressJava6Requirement.class */
public @interface SuppressJava6Requirement {
    String reason();
}
