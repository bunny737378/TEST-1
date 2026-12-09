package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n65 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e75 t;
    public final /* synthetic */ d75 u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ et5 w;

    public /* synthetic */ n65(e75 e75Var, d75 d75Var, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = e75Var;
        this.u = d75Var;
        this.v = gt5Var;
        this.w = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        d75 d75Var;
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.sort_by, uu5Var), null, false);
                    p7e.a(null, ul8.N(1644530364, new n65(this.t, this.u, this.v, this.w, (byte) 1), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (e75 e75Var : e75.u) {
                        if (e75Var == this.t) {
                            d75Var = this.u;
                            z = true;
                        } else {
                            d75Var = d75.t;
                            z = false;
                        }
                        d75 d75Var2 = d75Var;
                        gt5 gt5Var = this.v;
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(e75Var.ordinal());
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new m12(gt5Var, e75Var, (byte) 25);
                            uu5Var2.t0(objT);
                        }
                        cs4.o(e75Var, z, d75Var2, (et5) objT, this.w, uu5Var2, 0);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
