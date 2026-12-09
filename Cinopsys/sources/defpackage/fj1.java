package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fj1 {
    public final long a;
    public final long b;
    public final long c;
    public final gt5 d;

    public fj1() {
        long jD = qt.D(6);
        long jD2 = qt.D(3);
        long jD3 = qt.D(6);
        tw twVar = tw.z;
        this.a = jD;
        this.b = jD2;
        this.c = jD3;
        this.d = twVar;
    }

    public final void a(ued uedVar, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(2046098125);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(this) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            w04 w04Var = (w04) uu5Var.k(x13.e);
            long j = ((wl2) this.d.j(new wl2(ted.c(uedVar, uu5Var)))).a;
            long j2 = this.a;
            boolean zF = uu5Var.f(j2);
            long j3 = this.c;
            boolean zF2 = zF | uu5Var.f(j3);
            long j4 = this.b;
            boolean zF3 = zF2 | uu5Var.f(j4) | uu5Var.f(j);
            Object objT = uu5Var.T();
            if (zF3 || objT == a13.a) {
                objT = v76.w(ttf.t(leg.J0(pr9.q, w04Var.N(j2), 0.0f, w04Var.N(j3), 0.0f, 10), w04Var.N(j4)), j, khd.a(50));
                uu5Var.t0(objT);
            }
            tn1.a(0, uu5Var, (sr9) objT);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) this, (Object) uedVar, i, (byte) 1);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fj1)) {
            return false;
        }
        fj1 fj1Var = (fj1) obj;
        return e6h.a(this.a, fj1Var.a) && e6h.a(this.b, fj1Var.b) && e6h.a(this.c, fj1Var.c) && this.d.equals(fj1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        String strE = e6h.e(this.a);
        String strE2 = e6h.e(this.b);
        String strE3 = e6h.e(this.c);
        StringBuilder sbT = tb2.t("BarGutter(startMargin=", strE, ", barWidth=", strE2, ", endMargin=");
        sbT.append(strE3);
        sbT.append(", color=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
