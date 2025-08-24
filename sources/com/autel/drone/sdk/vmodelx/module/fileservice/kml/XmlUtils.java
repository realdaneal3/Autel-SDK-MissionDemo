package com.autel.drone.sdk.vmodelx.module.fileservice.kml;

import com.autel.base.proguard.p0;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import com.thoughtworks.xstream.security.AnyTypePermission;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/module/fileservice/kml/XmlUtils.class */
public class XmlUtils<T> {
    private XStream XSTREAM;
    private String PACKET;

    public XmlUtils(String str) {
        this.PACKET = str;
        XStream xStream = new XStream(new DomDriver());
        this.XSTREAM = xStream;
        xStream.ignoreUnknownElements();
        this.XSTREAM.addPermission(AnyTypePermission.ANY);
        this.XSTREAM.allowTypesByWildcard(new String[]{str});
    }

    public T xmlToObject(String str, Class<T> cls) {
        this.XSTREAM.processAnnotations(cls);
        return (T) this.XSTREAM.fromXML(str);
    }

    public String objectToXml(Object obj) {
        this.XSTREAM.processAnnotations(obj.getClass());
        this.XSTREAM.allowTypesByWildcard(new String[]{this.PACKET});
        return p0.a("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n").append(this.XSTREAM.toXML(obj)).toString();
    }
}
