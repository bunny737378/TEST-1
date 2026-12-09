package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o17 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ o17(byte b, long j, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.t = j;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                n17 n17Var = (n17) obj6;
                w04 w04Var = (w04) obj5;
                e4a e4aVar = (e4a) obj4;
                String str = (String) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                str.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(str) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    long j = this.t;
                    boolean zF = uu5Var.f(j);
                    Object objT = uu5Var.T();
                    if (zF || objT == a13.a) {
                        objT = new p17(j, e4aVar);
                        uu5Var.t0(objT);
                    }
                    wa9 wa9Var = (wa9) objT;
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9Var);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    n17Var.b.n(w04Var, str, uu5Var, Integer.valueOf((iIntValue << 3) & 112));
                    uu5Var.r(true);
                }
                break;
            default:
                jw6 jw6Var = (jw6) obj6;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    qg1 qg1Var = xe8.E;
                    sr9 sr9VarF1 = leg.F0(pr9Var, 20.0f);
                    xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, xhdVarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF2);
                    rg1 rg1Var = xe8.y;
                    sr9 sr9VarG = dtk.g(ttf.p(pr9Var, 44.0f), khd.a);
                    long j2 = this.t;
                    sr9 sr9VarW = v76.w(sr9VarG, wl2.c(0.12f, j2), qt.e);
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarW);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC);
                    tl8.P(e00Var2, uu5Var2, scbVarM3);
                    tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF3);
                    rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), j2, uu5Var2, 432, 0);
                    uu5Var2.r(true);
                    ayc.k(uu5Var2, ttf.t(pr9Var, 16.0f));
                    xj7 xj7Var = new xj7(1.0f, true);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode4 = Long.hashCode(uu5Var2.U);
                    scb scbVarM4 = uu5Var2.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7Var);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, bo2VarA);
                    tl8.P(e00Var2, uu5Var2, scbVarM4);
                    tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF4);
                    zk4 zk4Var = sl8.a;
                    r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var2, 1572864, 0, 131002);
                    ayc.k(uu5Var2, ttf.h(pr9Var, 2.0f));
                    r4h.b(str3, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, 0, 0, 131066);
                    uu5Var2.r(true);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
