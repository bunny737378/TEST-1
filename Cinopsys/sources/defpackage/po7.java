package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class po7 implements lm7 {
    public final fp7 a;
    public final oo7 b;
    public final px6 c;

    public po7(fp7 fp7Var, oo7 oo7Var, px6 px6Var) {
        this.a = fp7Var;
        this.b = oo7Var;
        this.c = px6Var;
    }

    @Override // defpackage.lm7
    public final Object a(int i) {
        Object objE = this.c.e(i);
        return objE == null ? this.b.F(i) : objE;
    }

    @Override // defpackage.lm7
    public final int b() {
        return this.b.E().b;
    }

    @Override // defpackage.lm7
    public final Object c(int i) {
        return this.b.C(i);
    }

    @Override // defpackage.lm7
    public final void d(int i, Object obj, uu5 uu5Var, int i2) {
        uu5Var.k0(89098518);
        int i3 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.i(obj) ? 32 : 16) | (uu5Var.g(this) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            e9e.b(obj, i, this.a.q, ul8.N(608834466, new xk((Object) this, i, (byte) 3), uu5Var), uu5Var, ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112) | 512);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) this, i, obj, i2, (byte) 13);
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
        if (!(obj instanceof po7)) {
            return false;
        }
        return e77.i(this.b, ((po7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
