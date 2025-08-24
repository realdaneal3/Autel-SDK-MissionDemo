package com.autel.drone.sdk.http;

import java.util.HashMap;
import java.util.Map;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/http/Body.class */
public class Body {
    public Map<String, String> map = new HashMap();

    public Body put(String str, String str2) {
        this.map.put(str, str2);
        return this;
    }

    public Map<String, String> getMap() {
        return this.map;
    }
}
