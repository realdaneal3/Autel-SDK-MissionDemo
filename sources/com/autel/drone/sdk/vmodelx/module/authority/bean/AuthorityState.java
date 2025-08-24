package com.autel.drone.sdk.vmodelx.module.authority.bean;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/authority/bean/AuthorityState.class */
public enum AuthorityState {
    DISABLE("disabled", -1),
    RESTRICTED("restricted", 0),
    NORMAL("normal", 1);

    public String value;
    public int level;

    AuthorityState(String str, int i) {
        this.value = str;
        this.level = i;
    }

    public static AuthorityState find(String str) {
        AuthorityState authorityState = DISABLE;
        if (authorityState.value.equals(str)) {
            return authorityState;
        }
        AuthorityState authorityState2 = RESTRICTED;
        if (authorityState2.value.equals(str)) {
            return authorityState2;
        }
        AuthorityState authorityState3 = NORMAL;
        return authorityState3.value.equals(str) ? authorityState3 : authorityState2;
    }

    public String value() {
        return this.value;
    }

    public boolean levelLessThan(AuthorityState authorityState) {
        return authorityState == null || this.level < authorityState.level;
    }
}
