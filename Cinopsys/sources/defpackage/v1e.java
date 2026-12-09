package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v1e implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ c1e u;
    public final /* synthetic */ ol2 v;
    public final /* synthetic */ i1g w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ et5 y;

    public /* synthetic */ v1e(mx6 mx6Var, c1e c1eVar, ol2 ol2Var, i1g i1gVar, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = c1eVar;
        this.v = ol2Var;
        this.w = i1gVar;
        this.x = gt5Var;
        this.y = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        i1g i1gVar;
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
                    p7e.a(null, ul8.N(1392172505, new v1e(this.t, this.u, this.v, this.w, this.x, this.y, (byte) 1), uu5Var), uu5Var, 48, 1);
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
                    for (ol2 ol2Var : this.t) {
                        if (ol2Var == this.v) {
                            i1gVar = this.w;
                            z = true;
                        } else {
                            i1gVar = i1g.t;
                            z = false;
                        }
                        i1g i1gVar2 = i1gVar;
                        gt5 gt5Var = this.x;
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(ol2Var.ordinal());
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new d8c(gt5Var, ol2Var, (byte) 25);
                            uu5Var2.t0(objT);
                        }
                        o2e.d(ol2Var, this.u, z, i1gVar2, (et5) objT, this.y, uu5Var2, 0);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
