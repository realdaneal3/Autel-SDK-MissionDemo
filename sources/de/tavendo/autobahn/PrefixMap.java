package de.tavendo.autobahn;

import java.util.HashMap;

/* loaded from: expose-release.aar:classes.jar:de/tavendo/autobahn/PrefixMap.class */
public class PrefixMap {
    private final HashMap<String, String> mPrefixes = new HashMap<>();
    private final HashMap<String, String> mUris = new HashMap<>();

    public void set(String str, String str2) {
        this.mPrefixes.put(str, str2);
        this.mUris.put(str2, str);
    }

    public String get(String str) {
        return this.mPrefixes.get(str);
    }

    public String remove(String str) {
        if (!this.mPrefixes.containsKey(str)) {
            return null;
        }
        String str2 = this.mPrefixes.get(str);
        this.mPrefixes.remove(str);
        this.mUris.remove(str2);
        return str2;
    }

    public void clear() {
        this.mPrefixes.clear();
        this.mUris.clear();
    }

    public String resolve(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf <= 0) {
            return null;
        }
        String strSubstring = str.substring(0, iIndexOf);
        if (this.mPrefixes.containsKey(strSubstring)) {
            return String.valueOf(this.mPrefixes.get(strSubstring)) + str.substring(iIndexOf + 1);
        }
        return null;
    }

    public String resolveOrPass(String str) {
        String strResolve = resolve(str);
        return strResolve != null ? strResolve : str;
    }

    public String shrink(String str) {
        for (int length = str.length(); length > 0; length--) {
            String str2 = this.mUris.get(str.substring(0, length));
            if (str2 != null) {
                return str2 + ':' + str.substring(length);
            }
        }
        return str;
    }
}
