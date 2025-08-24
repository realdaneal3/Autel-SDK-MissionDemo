package org.webrtc;

import java.util.Locale;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/SessionDescription.class */
public class SessionDescription {
    public final Type type;
    public final String description;

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/SessionDescription$Type.class */
    public enum Type {
        OFFER,
        PRANSWER,
        ANSWER;

        public String canonicalForm() {
            return name().toLowerCase(Locale.US);
        }
    }

    @CalledByNative
    public SessionDescription(Type type, String str) {
        this.type = type;
        this.description = str;
    }

    @CalledByNative
    public String getDescription() {
        return this.description;
    }

    @CalledByNative
    public String getTypeInCanonicalForm() {
        return this.type.canonicalForm();
    }
}
