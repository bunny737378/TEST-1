package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u9 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ float t;
    public final /* synthetic */ qt5 u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ u9(float f, nu2 nu2Var, gt5 gt5Var, et5 et5Var, e4a e4aVar, e4a e4aVar2) {
        this.t = f;
        this.v = nu2Var;
        this.w = gt5Var;
        this.u = et5Var;
        this.x = e4aVar;
        this.y = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        pr9 pr9Var;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        qt5 qt5Var = this.u;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                pa.c((qb1) obj6, (Long) obj5, this.t, (kb9) obj4, (et5) qt5Var, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                nu2 nu2Var = (nu2) obj6;
                gt5 gt5Var = (gt5) obj5;
                et5 et5Var = (et5) qt5Var;
                e4a e4aVar = (e4a) obj4;
                e4a e4aVar2 = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 2;
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var2 = pr9.q;
                    sr9 sr9VarH0 = leg.H0(ttf.j(leg.J0(ttf.f(pr9Var2, 1.0f), 0.0f, this.t, 0.0f, 0.0f, 13), 56.0f, 0.0f, 2), 4.0f, 0.0f, 2);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
                    m26.g(0, 6, et5Var, uu5Var, null, null);
                    zk4 zk4Var = n86.a;
                    if (((Boolean) uu5Var.k(zk4Var)).booleanValue()) {
                        b3.r(12.0f, -947191629, uu5Var, uu5Var, pr9Var2);
                    } else {
                        uu5Var.i0(701869015);
                    }
                    uu5Var.r(false);
                    r4h.b(ual.d0(R.string.comments, uu5Var), new xj7(1.0f, true), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.g, uu5Var, 1572864, 0, 131004);
                    boolean z = nu2Var.l.b() > 1;
                    boolean z2 = nu2Var.g;
                    cz2 cz2VarN = ul8.N(1122470360, new lt2(z, z2, e4aVar, nu2Var, e4aVar2), uu5Var);
                    if (z || z2) {
                        uu5Var.i0(704055786);
                        pr9Var = pr9Var2;
                        m26.f(leg.J0(pr9Var, 0.0f, 0.0f, ((Boolean) uu5Var.k(zk4Var)).booleanValue() ? 8.0f : 0.0f, 0.0f, 11), cz2VarN, uu5Var, 48, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(704406551);
                        uu5Var.r(false);
                        pr9Var = pr9Var2;
                    }
                    uu5Var.r(true);
                    boolean z3 = uu5Var.k(m26.b) != null;
                    if (!nu2Var.h) {
                        uu5Var.i0(2121100891);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(2119432595);
                        sr9 sr9VarH1 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 8.0f, 1);
                        s1b s1bVarL = leg.L(2, 16.0f);
                        ee0 ee0Var = new ee0(8.0f, true, new ds());
                        boolean zG = uu5Var.g(nu2Var) | uu5Var.g(gt5Var) | uu5Var.h(z3);
                        Object objT = uu5Var.T();
                        if (zG || objT == a13.a) {
                            objT = new qt0(nu2Var, gt5Var, z3, b2);
                            uu5Var.t0(objT);
                        }
                        gk7.d(sr9VarH1, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24966, 0, 1002);
                        uu5Var.r(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                h6e.N((j0g) obj6, (i0g) obj5, (do7) obj4, this.t, (gt5) qt5Var, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ u9(qb1 qb1Var, Long l, float f, kb9 kb9Var, et5 et5Var, sr9 sr9Var, int i) {
        this.v = qb1Var;
        this.w = l;
        this.t = f;
        this.x = kb9Var;
        this.u = et5Var;
        this.y = sr9Var;
    }

    public /* synthetic */ u9(j0g j0gVar, i0g i0gVar, do7 do7Var, float f, gt5 gt5Var, gt5 gt5Var2, int i) {
        this.v = j0gVar;
        this.w = i0gVar;
        this.x = do7Var;
        this.t = f;
        this.u = gt5Var;
        this.y = gt5Var2;
    }
}
