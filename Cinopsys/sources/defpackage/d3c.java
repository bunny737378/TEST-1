package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ uxf t;
    public final /* synthetic */ i1g u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ et5 w;

    public /* synthetic */ d3c(uxf uxfVar, i1g i1gVar, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = uxfVar;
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
                    p7e.a(null, ul8.N(386703485, new d3c(this.t, this.u, this.v, this.w, (byte) 1), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                    return woiVar;
                }
                for (uxf uxfVar : uxf.u) {
                    uxfVar.getClass();
                    int iOrdinal = uxfVar.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.sort_rank;
                    } else if (iOrdinal == 1) {
                        i = R.string.sort_title;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.sort_updated_at;
                    }
                    String strD0 = ual.d0(i, uu5Var2);
                    if (uxfVar == this.t) {
                        i1gVar = this.u;
                        z = true;
                    } else {
                        i1gVar = i1g.t;
                        z = false;
                    }
                    gt5 gt5Var = this.v;
                    boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(uxfVar.ordinal());
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        objT = new ly9((Object) gt5Var, (Object) uxfVar, (byte) 22);
                        uu5Var2.t0(objT);
                    }
                    uu5 uu5Var3 = uu5Var2;
                    p7b.C(strD0, z, i1gVar, (et5) objT, this.w, null, false, null, uu5Var3, 0);
                    uu5Var2 = uu5Var3;
                }
                return woiVar;
        }
    }
}
