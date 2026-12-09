package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dr3 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ long t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ dr3(int i, long j, jw6 jw6Var, String str) {
        this.v = jw6Var;
        this.w = str;
        this.t = j;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.u;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ((gr3) obj4).b(this.u, (sr9) obj3, this.t, (uu5) obj, nal.K(3121));
                break;
            case 1:
                jw6 jw6Var = (jw6) obj4;
                String str = (String) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    wa9 wa9VarC = tn1.c(xe8.u, false);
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
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    uu5Var.i0(1357029996);
                    rs6.a(jw6Var, null, tl8.F(pr9Var, 0.0f, 1.0f), wl2.c(0.4f, -72057594037927936L), uu5Var, 432, 0);
                    uu5Var.r(false);
                    rs6.a(jw6Var, str, null, this.t, uu5Var, 0, 4);
                    if (i > 0) {
                        uu5Var.i0(1357441056);
                        String strValueOf = String.valueOf(i);
                        zk4 zk4Var = sl8.a;
                        t5h t5hVarA = t5h.a(((pl8) uu5Var.k(zk4Var)).b.o, 0L, qt.D(10), null, null, 0L, null, 0L, null, null, 0, 16777213);
                        long j = ((pl8) uu5Var.k(zk4Var)).a.b;
                        sr9 sr9VarH0 = leg.H0(v76.w(ttf.a(tl8.F(yn1.a.a(pr9Var, xe8.w), 4.0f, -4.0f), 16.0f, 16.0f), ((pl8) uu5Var.k(zk4Var)).a.a, khd.a), 4.0f, 0.0f, 2);
                        Object objT = uu5Var.T();
                        if (objT == a13.a) {
                            objT = new nwb((byte) 14);
                            uu5Var.t0(objT);
                        }
                        r4h.b(strValueOf, a8e.a(sr9VarH0, (gt5) objT), j, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 0, 0, 130040);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1358429398);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                fcb.m(this.t, (t5h) obj4, (ut5) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ dr3(long j, t5h t5hVar, ut5 ut5Var, int i) {
        this.t = j;
        this.v = t5hVar;
        this.w = ut5Var;
        this.u = i;
    }

    public /* synthetic */ dr3(gr3 gr3Var, int i, sr9 sr9Var, long j, int i2) {
        this.v = gr3Var;
        this.u = i;
        this.w = sr9Var;
        this.t = j;
    }
}
