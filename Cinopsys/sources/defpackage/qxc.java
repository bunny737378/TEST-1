package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qxc {
    public static final pxc Companion = new pxc();
    public static final zj7[] c = {null, e77.H(ip7.t, new noc(7))};
    public final int a;
    public final Map b;

    public /* synthetic */ qxc(int i, int i2, Map map) {
        this.a = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = map;
        }
    }

    public final Map a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxc)) {
            return false;
        }
        qxc qxcVar = (qxc) obj;
        return this.a == qxcVar.a && e77.i(this.b, qxcVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Map map = this.b;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "RatingsStats(total=" + this.a + ", distribution=" + this.b + ")";
    }
}
