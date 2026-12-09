package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class au2 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ long u;
    public final /* synthetic */ Object v;

    public /* synthetic */ au2(long j, String str, boolean z) {
        this.u = j;
        this.v = str;
        this.t = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        sr9 sr9VarN = pr9.q;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cz1.A(this.t, this.u, (cz2) obj3, (uu5) obj, nal.K(385));
                break;
            case 1:
                ea6 ea6Var = (ea6) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    jhd jhdVar = khd.a;
                    sr9 sr9VarP = ttf.p(sr9VarN, 40.0f);
                    if (z) {
                        uu5Var.i0(778435138);
                        sr9VarN = n86.n(dtk.g(sr9VarN, jhdVar), ea6Var, uu5Var, 384, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(778572809);
                        uu5Var.r(false);
                    }
                    gjg.a(sr9VarP.K(sr9VarN), jhdVar, this.u, 0L, 0.0f, 0.0f, null, dok.H, uu5Var, 12582912, 120);
                }
                break;
            default:
                String str = (String) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    sr9 sr9VarG = dtk.g(ttf.p(sr9VarN, 22.0f), khd.a);
                    dl6 dl6Var = qt.e;
                    long j = this.u;
                    sr9 sr9VarW = v76.w(sr9VarG, j, dl6Var);
                    boolean zG = uu5Var2.g(str);
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        objT = new bj9(str, (byte) 27);
                        uu5Var2.t0(objT);
                    }
                    sr9 sr9VarB = a8e.b(sr9VarW, false, (gt5) objT);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, wa9VarC);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    if (z) {
                        uu5Var2.i0(1780526516);
                        rs6.a(ez1.t(), null, ttf.p(sr9VarN, 14.0f), rn3.I(j) > 0.5f ? -72057594037927936L : -4294967296L, uu5Var2, 432, 0);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1780827030);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ au2(boolean z, long j, cz2 cz2Var, int i) {
        this.t = z;
        this.u = j;
        this.v = cz2Var;
    }

    public /* synthetic */ au2(boolean z, ea6 ea6Var, long j) {
        this.t = z;
        this.v = ea6Var;
        this.u = j;
    }
}
