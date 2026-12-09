package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j7i {
    public static final i7i Companion = new i7i();
    public static final zj7[] d = {null, null, e77.H(ip7.t, new u3i(18))};
    public final double a;
    public final int b;
    public final Map c;

    public /* synthetic */ j7i(int i, double d2, int i2, Map map) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, h7i.a.e());
            throw null;
        }
        this.a = d2;
        this.b = i2;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7i)) {
            return false;
        }
        j7i j7iVar = (j7i) obj;
        return Double.compare(this.a, j7iVar.a) == 0 && this.b == j7iVar.b && e77.i(this.c, j7iVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "TraktRatingDistribution(rating=" + this.a + ", votes=" + this.b + ", distribution=" + this.c + ")";
    }

    public j7i() {
        this.a = 0.0d;
        this.b = 0;
        this.c = np4.q;
    }
}
