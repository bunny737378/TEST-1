package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vf implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ long t;
    public final /* synthetic */ sr9 u;
    public final /* synthetic */ float v;
    public final /* synthetic */ long w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ qt5 y;
    public final /* synthetic */ Object z;

    public /* synthetic */ vf(long j, gt5 gt5Var, t5h t5hVar, sr9 sr9Var, float f, long j2, boolean z, int i) {
        this.t = j;
        this.y = gt5Var;
        this.z = t5hVar;
        this.u = sr9Var;
        this.v = f;
        this.w = j2;
        this.x = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        qt5 qt5Var = this.y;
        switch (b) {
            case 0:
                et5 et5Var = (et5) qt5Var;
                String str = (String) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarH = ttf.h(ttf.t(this.u, this.v), dg.i);
                    boolean zG = uu5Var.g(et5Var);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zG || objT == jy1Var) {
                        objT = new qf(et5Var, (byte) 4);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarH2 = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ick.Z(sr9VarH, (gt5) objT));
                    zk4 zk4Var = sl8.a;
                    sr9 sr9VarH0 = leg.H0(v76.w(sr9VarH2, ((pl8) uu5Var.k(zk4Var)).a.p, qt.e), dg.k, 0.0f, 2);
                    xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
                    u03.d.getClass();
                    uu5Var.m0();
                    boolean z = uu5Var.T;
                    za7 za7Var = ci7.l0;
                    if (z) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var, xhdVarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var, numValueOf);
                    tl8.K(uu5Var);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var, sr9VarF0);
                    xj7 xj7Var = new xj7(1.0f, true);
                    bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var, 6);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, bo2VarA);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    r4h.b(ual.e0(R.string.backend_copy_activity, new Object[]{str}, uu5Var), null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 1572864, 24576, 114622);
                    r4h.b(ual.e0(R.string.backend_copy_activity_desc, new Object[]{str}, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 24576, 114682);
                    uu5Var.r(true);
                    sr9 sr9VarQ = ttf.q(pr9.q, dg.j, 26.0f);
                    boolean zG2 = uu5Var.g(et5Var);
                    long j = this.t;
                    boolean zF = zG2 | uu5Var.f(j);
                    long j2 = this.w;
                    boolean zF2 = zF | uu5Var.f(j2);
                    boolean z2 = this.x;
                    boolean zH = zF2 | uu5Var.h(z2);
                    Object objT2 = uu5Var.T();
                    if (zH || objT2 == jy1Var) {
                        objT2 = new yf(et5Var, j, j2, z2, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    tn1.a(0, uu5Var, bv3.r(sr9VarQ, (gt5) objT2));
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                sy1.e(this.t, (gt5) qt5Var, (t5h) obj3, this.u, this.v, this.w, this.x, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vf(sr9 sr9Var, float f, et5 et5Var, long j, long j2, boolean z, String str) {
        this.u = sr9Var;
        this.v = f;
        this.y = et5Var;
        this.t = j;
        this.w = j2;
        this.x = z;
        this.z = str;
    }
}
