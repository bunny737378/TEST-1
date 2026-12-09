package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rpa implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ long v;
    public final /* synthetic */ Object w;

    public /* synthetic */ rpa(int i, long j, String str, boolean z) {
        this.t = z;
        this.v = j;
        this.u = i;
        this.w = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        int i = this.u;
        Object obj3 = this.w;
        boolean z = this.t;
        switch (b) {
            case 0:
                String str = (String) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new c7a((byte) 19);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarG0 = leg.G0(a8e.a(pr9Var, (gt5) objT), 12.0f, 5.0f);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    long j = this.v;
                    if (z) {
                        uu5Var.i0(-1868237440);
                        r4c.a(ttf.p(pr9Var, 16.0f), j, 2.0f, 0L, 0, 0.0f, uu5Var, 390, 56);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1868023664);
                        rs6.b(ck7.O(i, 0, uu5Var), null, ttf.p(pr9Var, 16.0f), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), uu5Var, 3512);
                        uu5Var.r(false);
                    }
                    ayc.k(uu5Var, ttf.t(pr9Var, 5.0f));
                    r4h.b(str, null, j, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.n, uu5Var, 0, 0, 131066);
                    uu5Var.r(true);
                }
                break;
            default:
                go goVar = (go) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    String strV = oah.v(z ? 1 : 0, i, uu5Var2, goVar.q.q);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    boolean zG = uu5Var2.g(strV);
                    Object objT2 = uu5Var2.T();
                    Object obj4 = objT2;
                    if (zG || objT2 == jy1Var) {
                        b5f b5fVar = new b5f(strV, (byte) 21);
                        uu5Var2.t0(b5fVar);
                        obj4 = b5fVar;
                    }
                    r4h.b(sv1.a(i, null, 14), a8e.b(pr9Var, false, (gt5) obj4), this.v, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, 0, 0, 262136);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rpa(int i, go goVar, int i2, long j) {
        this.t = i;
        this.w = goVar;
        this.u = i2;
        this.v = j;
    }
}
