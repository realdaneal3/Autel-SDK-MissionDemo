package com.autel.modelblib.lib.domain.model.noFlyZone;

import java.util.List;

/* loaded from: expose-release.aar:classes.jar:com/autel/modelblib/lib/domain/model/noFlyZone/NoFlyAreaBaseBean.class */
public class NoFlyAreaBaseBean {
    private List<NoFlyAreaDetailBean> areas;

    /* loaded from: expose-release.aar:classes.jar:com/autel/modelblib/lib/domain/model/noFlyZone/NoFlyAreaBaseBean$NoFlyAreaBean.class */
    public static class NoFlyAreaBean {
        private String color;
        private int height;
        private int level;
        private double lat;
        private double lng;
        private int radius;
        private int shape;
        private List<Double[]> polygon_points;

        public String getColor() {
            return this.color;
        }

        public void setColor(String str) {
            this.color = str;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public int getLevel() {
            return this.level;
        }

        public void setLevel(int i) {
            this.level = i;
        }

        public double getLat() {
            return this.lat;
        }

        public void setLat(double d) {
            this.lat = d;
        }

        public double getLng() {
            return this.lng;
        }

        public void setLng(double d) {
            this.lng = d;
        }

        public int getRadius() {
            return this.radius;
        }

        public void setRadius(int i) {
            this.radius = i;
        }

        public int getShape() {
            return this.shape;
        }

        public void setShape(int i) {
            this.shape = i;
        }

        public List<Double[]> getPolygon_points() {
            return this.polygon_points;
        }

        public void setPolygon_points(List<Double[]> list) {
            this.polygon_points = list;
        }
    }

    /* loaded from: expose-release.aar:classes.jar:com/autel/modelblib/lib/domain/model/noFlyZone/NoFlyAreaBaseBean$NoFlyAreaDetailBean.class */
    public static class NoFlyAreaDetailBean {
        private NoFlyAreaBean area;

        public NoFlyAreaBean getArea() {
            return this.area;
        }

        public void setArea(NoFlyAreaBean noFlyAreaBean) {
            this.area = noFlyAreaBean;
        }
    }

    public List<NoFlyAreaDetailBean> getAreas() {
        return this.areas;
    }

    public void setAreas(List<NoFlyAreaDetailBean> list) {
        this.areas = list;
    }
}
