package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class km2 implements um2 {
    public static final jm2 Companion = new jm2();
    public static final zj7[] c = {null, e77.H(ip7.t, new fd2(7))};
    public final float a;
    public final List b;

    public /* synthetic */ km2(int i, float f, List list) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, im2.a.e());
            throw null;
        }
        this.a = f;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof km2)) {
            return false;
        }
        km2 km2Var = (km2) obj;
        return Float.compare(this.a, km2Var.a) == 0 && e77.i(this.b, km2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Linear(degrees=" + this.a + ", points=" + this.b + ')';
    }
}
