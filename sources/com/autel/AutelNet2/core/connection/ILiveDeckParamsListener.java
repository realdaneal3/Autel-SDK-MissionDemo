package com.autel.AutelNet2.core.connection;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/core/connection/ILiveDeckParamsListener.class */
public interface ILiveDeckParamsListener {
    void onParamRequest();

    void onParamSet(LiveDeckDataInfo liveDeckDataInfo);

    void onParamRecv(String str);
}
