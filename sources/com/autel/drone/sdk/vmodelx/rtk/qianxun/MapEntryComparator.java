package com.autel.drone.sdk.vmodelx.rtk.qianxun;

import java.util.Comparator;
import java.util.Map;

/* loaded from: expose-release.aar:classes.jar:com/autel/drone/sdk/vmodelx/rtk/qianxun/MapEntryComparator.class */
class MapEntryComparator<K, V> implements Comparator<Map.Entry<K, V>> {
    @Override // java.util.Comparator
    public int compare(Map.Entry<K, V> entry, Map.Entry<K, V> entry2) {
        char cCharAt;
        if (entry == entry2) {
            return 0;
        }
        String string = entry.getKey().toString();
        String string2 = entry2.getKey().toString();
        int length = string.length();
        int length2 = string2.length();
        for (int i = 0; i < length; i++) {
            int i2 = i;
            char cCharAt2 = string.charAt(i);
            if (i2 >= length2 || cCharAt2 > (cCharAt = string2.charAt(i))) {
                return 1;
            }
            if (cCharAt2 < cCharAt) {
                return -1;
            }
        }
        return (length >= length2 && length == length2) ? 0 : -1;
    }
}
