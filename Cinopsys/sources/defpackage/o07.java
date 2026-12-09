package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o07 {
    public final h4a a = new h4a(0, new m07[16]);
    public final f4b b = tl8.B(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final f4b d = tl8.B(Boolean.TRUE);

    public final void a(int i, uu5 uu5Var) {
        uu5Var.k0(-318043801);
        byte b = 2;
        int i2 = (uu5Var.i(this) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                uu5Var.i0(-144841960);
                boolean zI = uu5Var.i(this);
                Object objT2 = uu5Var.T();
                if (zI || objT2 == jy1Var) {
                    objT2 = new ji5(e4aVar, this, null);
                    uu5Var.t0(objT2);
                }
                jn4.h((ut5) objT2, uu5Var, this);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-143455237);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new om5(this, i, b);
        }
    }
}
