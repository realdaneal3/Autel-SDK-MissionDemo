package com.autel.drone.sdk.vmodelx.module.log;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/log/LogResultBean.class */
public class LogResultBean extends LogResultBaseBean {
    private String result;

    public String getResult() {
        return this.result;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public String toString() {
        return p0.a("LogResultBean{result='").append(this.result).append('\'').append('}').toString();
    }
}
