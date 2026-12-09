package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class yxj {
    public static final xxj Companion = new xxj();
    public static final zj7[] c = {null, e77.H(ip7.t, new avi(27))};
    public final Integer a;
    public final Map b;

    public /* synthetic */ yxj(int i, Integer num, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yxj)) {
            return false;
        }
        yxj yxjVar = (yxj) obj;
        return e77.i(this.a, yxjVar.a) && e77.i(this.b, yxjVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map map = this.b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrRatingCounters(all=" + this.a + ", distribution=" + this.b + ")";
    }
}
