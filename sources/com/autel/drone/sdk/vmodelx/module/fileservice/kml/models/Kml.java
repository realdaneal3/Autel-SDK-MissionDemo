package com.autel.drone.sdk.vmodelx.module.fileservice.kml.models;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;

@XStreamAlias("kml")
/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/models/Kml.class */
public class Kml {

    @XStreamAlias("xmlns")
    @XStreamAsAttribute
    private String xmlns;

    @XStreamAlias("xmlns:wpml")
    @XStreamAsAttribute
    private String wpml;

    @XStreamAlias("Document")
    private Document document;

    public String getXmlns() {
        return this.xmlns;
    }

    public void setXmlns(String str) {
        this.xmlns = str;
    }

    public String getWpml() {
        return this.wpml;
    }

    public void setWpml(String str) {
        this.wpml = str;
    }

    public Document getDocument() {
        return this.document;
    }

    public void setDocument(Document document) {
        this.document = document;
    }
}
