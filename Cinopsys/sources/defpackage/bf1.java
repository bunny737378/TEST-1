package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bf1 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ bf1(y3h y3hVar, sr9 sr9Var, boolean z, uq3 uq3Var, t5h t5hVar, xd7 xd7Var, f2h f2hVar, c3a c3aVar, xo1 xo1Var, xq3 xq3Var, yua yuaVar, lqd lqdVar, int i) {
        this.u = y3hVar;
        this.v = sr9Var;
        this.t = z;
        this.w = uq3Var;
        this.x = t5hVar;
        this.y = xd7Var;
        this.z = f2hVar;
        this.A = c3aVar;
        this.B = xo1Var;
        this.C = xq3Var;
        this.D = yuaVar;
        this.E = lqdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.E;
        Object obj4 = this.D;
        Object obj5 = this.C;
        Object obj6 = this.B;
        Object obj7 = this.A;
        Object obj8 = this.z;
        Object obj9 = this.y;
        Object obj10 = this.x;
        Object obj11 = this.w;
        Object obj12 = this.v;
        Object obj13 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dbg.f((y3h) obj13, (sr9) obj12, this.t, (uq3) obj11, (t5h) obj10, (xd7) obj9, (f2h) obj8, (c3a) obj7, (xo1) obj6, (xq3) obj5, (yua) obj4, (lqd) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                z9h z9hVar = (z9h) obj13;
                y9h y9hVar = (y9h) obj12;
                zd9 zd9Var = (zd9) obj11;
                do7 do7Var = (do7) obj10;
                et5 et5Var = (et5) obj9;
                gt5 gt5Var = (gt5) obj8;
                et5 et5Var2 = (et5) obj7;
                yj2 yj2Var = (yj2) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                w04 w04Var = (w04) obj4;
                gt5 gt5Var3 = (gt5) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    boolean z2 = uu5Var.T;
                    za7 za7Var = ci7.l0;
                    if (z2) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var, numValueOf);
                    tl8.K(uu5Var);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var, sr9VarF0);
                    WeakHashMap weakHashMap = mak.w;
                    ayc.k(uu5Var, rpe.h0(e9e.j(uu5Var).f));
                    c44.e(z9hVar, y9hVar, zd9Var, do7Var, et5Var, gt5Var, et5Var2, uu5Var, 0);
                    sr9 sr9VarJ = qt.J(dtk.h(pr9Var), new t6((Object) yj2Var, (byte) 10));
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, wa9VarC);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    mbc.d(z9h.w, z9hVar, gt5Var3, new zz2((byte) 26), null, 0, 0.0f, 0.0f, 0.0f, uu5Var, 0, 1008);
                    uu5Var.r(true);
                    if (this.t) {
                        uu5Var.i0(1630093262);
                        boolean zG = uu5Var.g(gt5Var2) | uu5Var.g(w04Var);
                        Object objT = uu5Var.T();
                        if (zG || objT == a13.a) {
                            objT = new zh1(gt5Var2, w04Var, (byte) 14);
                            uu5Var.t0(objT);
                        }
                        z = false;
                        c44.i(0, uu5Var, d77.k(pr9Var, (gt5) objT));
                    } else {
                        z = false;
                        uu5Var.i0(-1006630899);
                    }
                    uu5Var.r(z);
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                c44.g((z9h) obj13, (y9h) obj12, (zd9) obj11, this.t, (yj2) obj10, (ea6) obj9, (do7) obj8, (gt5) obj7, (et5) obj6, (gt5) obj5, (et5) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bf1(z9h z9hVar, y9h y9hVar, zd9 zd9Var, do7 do7Var, et5 et5Var, gt5 gt5Var, et5 et5Var2, yj2 yj2Var, boolean z, gt5 gt5Var2, w04 w04Var, gt5 gt5Var3) {
        this.u = z9hVar;
        this.v = y9hVar;
        this.w = zd9Var;
        this.x = do7Var;
        this.y = et5Var;
        this.z = gt5Var;
        this.A = et5Var2;
        this.B = yj2Var;
        this.t = z;
        this.C = gt5Var2;
        this.D = w04Var;
        this.E = gt5Var3;
    }

    public /* synthetic */ bf1(z9h z9hVar, y9h y9hVar, zd9 zd9Var, boolean z, yj2 yj2Var, ea6 ea6Var, do7 do7Var, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, et5 et5Var2, gt5 gt5Var3, int i) {
        this.u = z9hVar;
        this.v = y9hVar;
        this.w = zd9Var;
        this.t = z;
        this.x = yj2Var;
        this.y = ea6Var;
        this.z = do7Var;
        this.A = gt5Var;
        this.B = et5Var;
        this.C = gt5Var2;
        this.D = et5Var2;
        this.E = gt5Var3;
    }
}
