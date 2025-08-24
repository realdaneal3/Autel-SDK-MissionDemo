package com.autel.drone.sdk.pbprotocol.interaction.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/pbprotocol/interaction/annotation/ConvertName.class */
public @interface ConvertName {
    String value();
}
