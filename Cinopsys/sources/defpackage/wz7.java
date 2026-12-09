package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wz7 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ c18 u;
    public final /* synthetic */ b18 v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ et5 x;

    public /* synthetic */ wz7(mx6 mx6Var, c18 c18Var, b18 b18Var, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = c18Var;
        this.v = b18Var;
        this.w = gt5Var;
        this.x = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        b18 b18Var;
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9.q, 1.0f), bf3.a0(uu5Var), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
                    p7e.a(null, ul8.N(289584205, new wz7(this.t, this.u, this.v, this.w, this.x, (byte) 1), uu5Var), uu5Var, 48, 1);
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
                    for (c18 c18Var : this.t) {
                        if (c18Var == this.u) {
                            b18Var = this.v;
                            z = true;
                        } else {
                            b18Var = b18.t;
                            z = false;
                        }
                        b18 b18Var2 = b18Var;
                        gt5 gt5Var = this.w;
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(c18Var.ordinal());
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new ik5(gt5Var, c18Var, (byte) 18);
                            uu5Var2.t0(objT);
                        }
                        a18.H(c18Var, z, b18Var2, (et5) objT, this.x, uu5Var2, 0);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
