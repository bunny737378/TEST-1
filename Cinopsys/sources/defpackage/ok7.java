package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ok7 implements lm7 {
    public final ml7 a;
    public final nk7 b;
    public final px6 c;

    public ok7(ml7 ml7Var, nk7 nk7Var, px6 px6Var) {
        this.a = ml7Var;
        this.b = nk7Var;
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
        int i3;
        Object obj2;
        uu5 uu5Var2;
        uu5Var.k0(1493551140);
        int i4 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.i(obj) ? 32 : 16) | (uu5Var.g(this) ? 256 : 128);
        byte b = 1;
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            uu5Var2 = uu5Var;
            e9e.b(obj, i, this.a.o, ul8.N(726189336, new jj3(this, i, b), uu5Var), uu5Var2, ((i4 >> 3) & 14) | 3072 | ((i4 << 3) & 112) | 512);
            obj2 = obj;
            i3 = i;
        } else {
            i3 = i;
            obj2 = obj;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yy2(this, i3, obj2, i2, (byte) 4);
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
        if (!(obj instanceof ok7)) {
            return false;
        }
        return e77.i(this.b, ((ok7) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
