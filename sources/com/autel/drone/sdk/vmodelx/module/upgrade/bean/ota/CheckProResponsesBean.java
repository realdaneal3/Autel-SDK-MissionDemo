package com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota;

import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ResultBean;
import com.autel.drone.sdk.vmodelx.module.upgrade.bean.ota.CheckResponseBean;
import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/upgrade/bean/ota/CheckProResponsesBean.class */
public class CheckProResponsesBean extends ResultBean {
    private List<CheckResponseBean.Data> data;

    public List<CheckResponseBean.Data> getData() {
        return this.data;
    }

    public void setData(List<CheckResponseBean.Data> list) {
        this.data = list;
    }
}
