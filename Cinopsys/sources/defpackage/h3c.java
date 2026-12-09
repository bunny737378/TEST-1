package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rk4 t;
    public final /* synthetic */ i1g u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ et5 w;

    public /* synthetic */ h3c(rk4 rk4Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = rk4Var;
        this.u = i1gVar;
        this.v = gt5Var;
        this.w = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        i1g i1gVar;
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                    return woiVar;
                }
                for (rk4 rk4Var : rk4.u) {
                    rk4Var.getClass();
                    int iOrdinal = rk4Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.sort_title;
                    } else {
                        if (iOrdinal != 1) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.sort_dropped_date;
                    }
                    String strD0 = ual.d0(i, uu5Var);
                    if (rk4Var == this.t) {
                        i1gVar = this.u;
                        z = true;
                    } else {
                        i1gVar = i1g.t;
                        z = false;
                    }
                    gt5 gt5Var = this.v;
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.e(rk4Var.ordinal());
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new ly9((Object) gt5Var, (Object) rk4Var, (byte) 21);
                        uu5Var.t0(objT);
                    }
                    p7b.C(strD0, z, i1gVar, (et5) objT, this.w, null, false, null, uu5Var, 0);
                }
                return woiVar;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    qf2.d(0, 30, null, uu5Var2, null, ual.d0(R.string.sort_by, uu5Var2), null, false);
                    p7e.a(null, ul8.N(-94031443, new h3c(this.t, this.u, this.v, this.w, (byte) 0), uu5Var2), uu5Var2, 48, 1);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
        }
    }
}
