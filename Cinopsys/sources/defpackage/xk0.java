package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xk0 {
    public final wk0 a;
    public final boolean b;
    public final Double c;

    public xk0(wk0 wk0Var, boolean z, Double d) {
        this.a = wk0Var;
        this.b = z;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xk0)) {
            return false;
        }
        xk0 xk0Var = (xk0) obj;
        return this.a == xk0Var.a && this.b == xk0Var.b && e77.i(this.c, xk0Var.c);
    }

    public final int hashCode() {
        int iD = tb2.d(this.a.hashCode() * 31, 31, this.b);
        Double d = this.c;
        return iD + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        return "AttentionBadgeEntry(badge=" + this.a + ", removed=" + this.b + ", rating=" + this.c + ")";
    }
}
