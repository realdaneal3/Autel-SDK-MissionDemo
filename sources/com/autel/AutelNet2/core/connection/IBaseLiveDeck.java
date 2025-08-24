package com.autel.AutelNet2.core.connection;

/* loaded from: expose-release.aar:classes.jar:com/autel/AutelNet2/core/connection/IBaseLiveDeck.class */
public abstract class IBaseLiveDeck {
    public abstract void connect();

    public abstract void disconnect();

    public abstract boolean sendPacket(String str);

    public abstract void setDataCallback(ILiveDeckParamsListener iLiveDeckParamsListener);
}
