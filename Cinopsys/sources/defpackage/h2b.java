package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h2b implements lm7 {
    public final u2b a;
    public final g2b b;
    public final px6 c;

    public h2b(u2b u2bVar, g2b g2bVar, px6 px6Var) {
        this.a = u2bVar;
        this.b = g2bVar;
        this.c = px6Var;
    }

    @Override // defpackage.lm7
    public final Object a(int i) {
        Object objE = this.c.e(i);
        return objE == null ? this.b.F(i) : objE;
    }

    @Override // defpackage.lm7
    public final int b() {
        return this.b.u.b;
    }

    @Override // defpackage.lm7
    public final void d(int i, Object obj, uu5 uu5Var, int i2) {
        uu5Var.k0(-1201380429);
        int i3 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.i(obj) ? 32 : 16) | (uu5Var.g(this) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            e9e.b(obj, i, this.a.B, ul8.N(1142237095, new jj3(this, i, (byte) 5), uu5Var), uu5Var, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112) | 512);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yy2(this, i, obj, i2, (byte) 6);
        }
    }

    @Override // defpackage.lm7
    public final int e(Object obj) {
        return this.c.d(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2b)) {
            return false;
        }
        return e77.i(this.b, ((h2b) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
