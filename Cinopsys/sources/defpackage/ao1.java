package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ao1 implements xn1 {
    public final xdg a;
    public final long b;

    public ao1(xdg xdgVar, long j) {
        this.a = xdgVar;
        this.b = j;
    }

    @Override // defpackage.xn1
    public final sr9 a(sr9 sr9Var, rg1 rg1Var) {
        return sr9Var.K(new nn1(rg1Var, false));
    }

    public final float b() {
        long j = this.b;
        if (!g63.c(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.h0(g63.g(j));
    }

    public final float c() {
        long j = this.b;
        if (!g63.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.h0(g63.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ao1)) {
            return false;
        }
        ao1 ao1Var = (ao1) obj;
        return e77.i(this.a, ao1Var.a) && g63.b(this.b, ao1Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + g63.l(this.b) + ")";
    }
}
