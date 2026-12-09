package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ine implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ wv0 t;
    public final /* synthetic */ boolean u;

    public /* synthetic */ ine(wv0 wv0Var, boolean z) {
        this.t = wv0Var;
        this.u = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        boolean z = this.u;
        wv0 wv0Var = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 54);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    if (z) {
                        uu5Var.i0(1721193546);
                        rs6.a(ez1.t(), null, ttf.p(pr9Var, 18.0f), 0L, uu5Var, 48, 8);
                    } else {
                        uu5Var.i0(1817447153);
                    }
                    uu5Var.r(false);
                    r4h.b(xw0.a(wv0Var).b, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, h7e.h0(uu5Var), uu5Var, 0, 24576, 114686);
                    uu5Var.r(true);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    wv0 wv0Var2 = this.t;
                    dg.c(wv0Var2, dg.k(wv0Var2, null), this.u, pr9.q, true, uu5Var2, 27648, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                jlg.h(wv0Var, z, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ine(wv0 wv0Var, boolean z, int i) {
        this.t = wv0Var;
        this.u = z;
    }

    public /* synthetic */ ine(boolean z, wv0 wv0Var) {
        this.u = z;
        this.t = wv0Var;
    }
}
