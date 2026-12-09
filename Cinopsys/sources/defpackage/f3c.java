package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f3c implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kv1 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ f3c(kv1 kv1Var, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = kv1Var;
        this.u = gt5Var;
        this.v = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        gt5 gt5Var = this.u;
        kv1 kv1Var = this.t;
        byte b2 = 16;
        byte b3 = 0;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                    return woiVar;
                }
                for (kv1 kv1Var2 : kv1.v) {
                    kv1Var2.getClass();
                    int iOrdinal = kv1Var2.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.filter_all;
                    } else if (iOrdinal == 1) {
                        i = R.string.premieres;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.calendar_finales;
                    }
                    String strD0 = ual.d0(i, uu5Var);
                    boolean z = kv1Var2 == kv1Var;
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.e(kv1Var2.ordinal()) | uu5Var.g(et5Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new zi9(gt5Var, kv1Var2, et5Var, b2);
                        uu5Var.t0(objT);
                    }
                    uu5 uu5Var2 = uu5Var;
                    p7e.b(strD0, z, (et5) objT, null, false, null, null, null, uu5Var2, 0, 248);
                    uu5Var = uu5Var2;
                }
                return woiVar;
            default:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(ci7.l0);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, bo2VarA);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    qf2.d(0, 30, null, uu5Var3, null, ual.d0(R.string.calendar_filter_episode_types, uu5Var3), null, false);
                    p7e.a(null, ul8.N(122808073, new f3c(kv1Var, gt5Var, et5Var, b3), uu5Var3), uu5Var3, 48, 1);
                    uu5Var3.r(true);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
        }
    }
}
