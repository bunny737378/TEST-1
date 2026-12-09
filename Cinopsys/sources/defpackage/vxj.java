package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class vxj {
    public static final uxj Companion = new uxj();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new avi(26))};
    public final Double a;
    public final Integer b;
    public final Map c;

    public /* synthetic */ vxj(int i, Double d2, Integer num, Map map) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d2;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = map;
        }
    }

    public final Double a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vxj)) {
            return false;
        }
        vxj vxjVar = (vxj) obj;
        return e77.i(this.a, vxjVar.a) && e77.i(this.b, vxjVar.b) && e77.i(this.c, vxjVar.c);
    }

    public final int hashCode() {
        Double d2 = this.a;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Map map = this.c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrRating(rating=" + this.a + ", votes=" + this.b + ", distribution=" + this.c + ")";
    }
}
