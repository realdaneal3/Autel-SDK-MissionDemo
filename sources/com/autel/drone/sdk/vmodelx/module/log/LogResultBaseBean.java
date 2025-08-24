package com.autel.drone.sdk.vmodelx.module.log;

import java.io.Serializable;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/log/LogResultBaseBean.class */
public class LogResultBaseBean implements Serializable {
    private int retcode;
    private String retmsg;

    public int getRetcode() {
        return this.retcode;
    }

    public void setRetcode(int i) {
        this.retcode = i;
    }

    public String getRetmsg() {
        return this.retmsg;
    }

    public void setRetmsg(String str) {
        this.retmsg = str;
    }
}
