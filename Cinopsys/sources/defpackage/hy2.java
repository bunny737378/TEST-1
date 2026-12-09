package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hy2 {
    public static final gy2 Companion = new gy2();
    public static final zj7[] c = {e77.H(ip7.t, new by2(1)), null};
    public final dx2 a;
    public final double b;

    public /* synthetic */ hy2(int i, dx2 dx2Var, double d) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, fy2.a.e());
            throw null;
        }
        this.a = dx2Var;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hy2)) {
            return false;
        }
        hy2 hy2Var = (hy2) obj;
        return this.a == hy2Var.a && Double.compare(this.b, hy2Var.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowHeightRule(operator=" + this.a + ", value=" + this.b + ')';
    }
}
