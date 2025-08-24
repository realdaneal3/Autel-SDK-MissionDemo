package com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota;

import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckProsRequestBean.class */
public class CheckProsRequestBean {
    private List<CheckProductRequestBean> prods;

    public List<CheckProductRequestBean> getProds() {
        return this.prods;
    }

    public void setProds(List<CheckProductRequestBean> list) {
        this.prods = list;
    }
}
