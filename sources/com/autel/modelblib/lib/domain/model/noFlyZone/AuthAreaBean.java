package com.autel.modelblib.lib.domain.model.noFlyZone;

import com.autel.base.proguard.p0;

/* loaded from: expose-release.aar:classes.jar:com/autel/modelblib/lib/domain/model/noFlyZone/AuthAreaBean.class */
public class AuthAreaBean {
    private String uniqid;
    private String name;
    private float lng;
    private float lat;
    private float radius;
    private float height;
    private int begin_at;
    private int end_at;

    public String getUniqid() {
        return this.uniqid;
    }

    public void setUniqid(String str) {
        this.uniqid = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public float getLng() {
        return this.lng;
    }

    public void setLng(float f) {
        this.lng = f;
    }

    public float getLat() {
        return this.lat;
    }

    public void setLat(float f) {
        this.lat = f;
    }

    public float getRadius() {
        return this.radius;
    }

    public void setRadius(float f) {
        this.radius = f;
    }

    public float getHeight() {
        return this.height;
    }

    public void setHeight(float f) {
        this.height = f;
    }

    public int getBegin_at() {
        return this.begin_at;
    }

    public void setBegin_at(int i) {
        this.begin_at = i;
    }

    public int getEnd_at() {
        return this.end_at;
    }

    public void setEnd_at(int i) {
        this.end_at = i;
    }

    public String toString() {
        return p0.a("AuthAreaBean{uniqid='").append(this.uniqid).append('\'').append(", name='").append(this.name).append('\'').append(", lng=").append(this.lng).append(", lat=").append(this.lat).append(", radius=").append(this.radius).append(", height=").append(this.height).append(", begin_at=").append(this.begin_at).append(", end_at=").append(this.end_at).append('}').toString();
    }
}
