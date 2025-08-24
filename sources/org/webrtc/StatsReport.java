package org.webrtc;

/* loaded from: expose-release.aar:classes.jar:org/webrtc/StatsReport.class */
public class StatsReport {
    public final String id;
    public final String type;
    public final double timestamp;
    public final Value[] values;

    /* loaded from: expose-release.aar:classes.jar:org/webrtc/StatsReport$Value.class */
    public static class Value {
        public final String name;
        public final String value;

        @CalledByNative("Value")
        public Value(String str, String str2) {
            this.name = str;
            this.value = str2;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[").append(this.name).append(": ").append(this.value).append("]");
            return sb.toString();
        }
    }

    @CalledByNative
    public StatsReport(String str, String str2, double d, Value[] valueArr) {
        this.id = str;
        this.type = str2;
        this.timestamp = d;
        this.values = valueArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("id: ").append(this.id).append(", type: ").append(this.type).append(", timestamp: ").append(this.timestamp).append(", values: ");
        int i = 0;
        while (true) {
            int i2 = i;
            Value[] valueArr = this.values;
            if (i2 >= valueArr.length) {
                return sb.toString();
            }
            sb.append(valueArr[i].toString()).append(", ");
            i++;
        }
    }
}
