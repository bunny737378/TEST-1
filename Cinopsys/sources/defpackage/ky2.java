package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ky2 {
    public static final jy2 Companion = new jy2();
    public static final zj7[] c = {e77.H(ip7.t, new by2(2)), null};
    public final dx2 a;
    public final double b;

    public /* synthetic */ ky2(int i, dx2 dx2Var, double d) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, iy2.a.e());
            throw null;
        }
        this.a = dx2Var;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ky2)) {
            return false;
        }
        ky2 ky2Var = (ky2) obj;
        return this.a == ky2Var.a && Double.compare(this.b, ky2Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowWidthRule(operator=" + this.a + ", value=" + this.b + ')';
    }
}
