package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ey2 {
    public static final dy2 Companion = new dy2();
    public static final zj7[] c = {e77.H(ip7.t, new by2(0)), null};
    public final dx2 a;
    public final double b;

    public /* synthetic */ ey2(int i, dx2 dx2Var, double d) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, cy2.a.e());
            throw null;
        }
        this.a = dx2Var;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey2)) {
            return false;
        }
        ey2 ey2Var = (ey2) obj;
        return this.a == ey2Var.a && Double.compare(this.b, ey2Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowAspectRatioRule(operator=" + this.a + ", value=" + this.b + ')';
    }
}
