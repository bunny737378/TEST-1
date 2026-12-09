package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q3k {
    public static final p3k Companion = new p3k();
    public static final zj7[] c = {null, e77.H(ip7.t, new o2k((byte) 5))};
    public final Integer a;
    public final List b;

    public /* synthetic */ q3k(int i, Integer num, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q3k)) {
            return false;
        }
        q3k q3kVar = (q3k) obj;
        return e77.i(this.a, q3kVar.a) && e77.i(this.b, q3kVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrTracklogsRemoved(deleted=" + this.a + ", notFound=" + this.b + ")";
    }
}
