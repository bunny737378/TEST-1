package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kti implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Object w;

    public /* synthetic */ kti(int i, String str, boolean z, boolean z2) {
        this.q = (byte) 3;
        this.t = z;
        this.u = i;
        this.v = z2;
        this.w = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        long jE;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                rqh.d(this.u, nal.K(1), (et5) obj3, (uu5) obj, this.t, this.v);
                break;
            case 1:
                ((Integer) obj2).getClass();
                rqh.d(this.u, nal.K(1), (et5) obj3, (uu5) obj, this.t, this.v);
                break;
            case 2:
                ((Integer) obj2).getClass();
                rqh.h(this.u, nal.K(1), (et5) obj3, (uu5) obj, this.t, this.v);
                break;
            default:
                String str = (String) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarH0 = leg.H0(ttf.d(pr9Var, 1.0f), 12.0f, 0.0f, 2);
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
                    if (this.t) {
                        uu5Var.i0(-443549018);
                        r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var, 384, 58);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-443360042);
                        h3b h3bVarO = ck7.O(this.u, 0, uu5Var);
                        sr9 sr9VarP = ttf.p(pr9Var, 24.0f);
                        if (this.v) {
                            uu5Var.i0(955537455);
                            jE = ((wl2) uu5Var.k(a73.a)).a;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(955538067);
                            uu5Var.r(false);
                            jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
                        }
                        rs6.b(h3bVarO, null, sr9VarP, jE, uu5Var, 56);
                        uu5Var.r(false);
                    }
                    ayc.k(uu5Var, ttf.t(pr9Var, 10.0f));
                    boolean zG = uu5Var.g(str);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zG || objT == jy1Var) {
                        objT = new b4b(1.0f);
                        uu5Var.t0(objT);
                    }
                    b4b b4bVar = (b4b) objT;
                    t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.m;
                    long j = t5hVar.a.c;
                    float fH = b4bVar.h();
                    qt.f(j);
                    t5h t5hVarA = t5h.a(t5hVar, 0L, qt.M(e6h.c(j) * fH, 1095216660480L & j), null, null, 0L, null, 0L, null, null, 0, 16777213);
                    po5 po5Var = po5.y;
                    boolean zG2 = uu5Var.g(b4bVar);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new ew4(b4bVar, (byte) 5);
                        uu5Var.t0(objT2);
                    }
                    r4h.b(str, null, 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 1, 0, (gt5) objT2, t5hVarA, uu5Var, 1572864, 27648, 40894);
                    uu5Var.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ kti(boolean z, int i, boolean z2, et5 et5Var, int i2, byte b) {
        this.q = b;
        this.t = z;
        this.u = i;
        this.v = z2;
        this.w = et5Var;
    }

    public /* synthetic */ kti(boolean z, boolean z2, int i, et5 et5Var, int i2) {
        this.q = (byte) 2;
        this.t = z;
        this.v = z2;
        this.u = i;
        this.w = et5Var;
    }
}
