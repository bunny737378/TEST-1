package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ v2 t;
    public final /* synthetic */ tdb u;
    public final /* synthetic */ deb v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ z3c(v2 v2Var, tdb tdbVar, deb debVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = v2Var;
        this.u = tdbVar;
        this.v = debVar;
        this.w = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
                    dbb.o(0, uu5Var, ual.d0(R.string.filter_genres, uu5Var));
                    dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(2008406641, new z3c(this.t, this.u, this.v, this.w, (byte) 1), uu5Var), uu5Var, 1573296, 57);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (String str : this.t) {
                        String str2 = (String) this.u.get(str);
                        String str3 = str2 == null ? str : str2;
                        boolean zContains = this.v.contains(str);
                        gt5 gt5Var = this.w;
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.g(str);
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new hn4((byte) 5, gt5Var, str);
                            uu5Var2.t0(objT);
                        }
                        q6e.e(str3, zContains, (et5) objT, false, null, uu5Var2, 0, 24);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
