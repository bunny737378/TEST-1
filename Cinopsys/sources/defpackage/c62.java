package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c62 implements vt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ et5 w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ String y;

    public /* synthetic */ c62(String str, String str2, String str3, et5 et5Var, boolean z, et5 et5Var2) {
        this.t = str;
        this.u = str2;
        this.y = str3;
        this.w = et5Var;
        this.v = z;
        this.x = et5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        ?? r13;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        String str = this.y;
        boolean z = this.v;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    pg1 pg1Var = xe8.G;
                    be0 be0Var = jn4.c;
                    bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 48);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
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
                    sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var), true);
                    bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarC0);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, bo2VarA2);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    r4h.b(ual.d0(R.string.check_in_conflict_title, uu5Var), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).g, uu5Var, 1572864, 0, 131006);
                    ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
                    r4h.b(ual.e0(R.string.check_in_conflict_message, new Object[]{this.u}, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 0, 0, 131066);
                    if (xcg.X0(str)) {
                        r13 = 0;
                        uu5Var.i0(850572938);
                        uu5Var.r(false);
                    } else {
                        bvc.p(8.0f, 850209680, uu5Var, uu5Var, pr9Var);
                        r4h.b(ual.e0(R.string.check_in_expires_at, new Object[]{str}, uu5Var), null, wl2.c(0.7f, akd.n(uu5Var).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
                        r13 = 0;
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    String str2 = this.t;
                    if (str2 != null) {
                        bvc.p(16.0f, 1288707120, uu5Var, uu5Var, pr9Var);
                        yy1.d(r13, uu5Var, null, str2);
                        uu5Var.r(r13);
                    } else {
                        uu5Var.i0(1288833972);
                        uu5Var.r(r13);
                    }
                    sr9 sr9VarD = cg5.d(pr9Var, 24.0f, uu5Var, pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
                    int iHashCode3 = Long.hashCode(uu5Var.U);
                    scb scbVarM3 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarD);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, xhdVarA);
                    tl8.P(e00Var2, uu5Var, scbVarM3);
                    tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF2);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarJ = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
                    boolean z2 = !z;
                    z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar = qr1.a;
                    rpe.j(this.w, sr9VarJ, z2, z3gVar, qr1.b(qf2.g(akd.n(uu5Var).r, uu5Var), akd.n(uu5Var).q, 0L, 0L, uu5Var, 12), null, null, null, null, ihk.g, uu5Var, 805306368, 480);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    rpe.j(this.x, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), z2, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var).a, akd.n(uu5Var).b, 0L, 0L, uu5Var, 12), null, null, null, null, ul8.N(1620129251, new u10((byte) 4, z), uu5Var), uu5Var, 805306368, 480);
                    uu5Var.r(true);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarJ1 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    pg1 pg1Var2 = xe8.G;
                    be0 be0Var2 = jn4.c;
                    bo2 bo2VarA3 = zn2.a(be0Var2, pg1Var2, uu5Var2, 48);
                    int iHashCode4 = Long.hashCode(uu5Var2.U);
                    scb scbVarM4 = uu5Var2.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarJ1);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var2, bo2VarA3);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var2, scbVarM4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var2, numValueOf2);
                    tl8.K(uu5Var2);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var2, sr9VarF3);
                    sr9 sr9VarC1 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var2), true);
                    bo2 bo2VarA4 = zn2.a(be0Var2, pg1Var2, uu5Var2, 0);
                    int iHashCode5 = Long.hashCode(uu5Var2.U);
                    scb scbVarM5 = uu5Var2.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarC1);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var5, uu5Var2, bo2VarA4);
                    tl8.P(e00Var6, uu5Var2, scbVarM5);
                    tb2.x(iHashCode5, uu5Var2, e00Var7, uu5Var2);
                    tl8.P(e00Var8, uu5Var2, sr9VarF4);
                    r4h.b(this.t, null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var2).g, uu5Var2, 1572864, 0, 129982);
                    ayc.k(uu5Var2, ttf.h(pr9Var, 8.0f));
                    r4h.b(this.u, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var2).k, uu5Var2, 0, 0, 130042);
                    b3.t(uu5Var2, true, pr9Var, 24.0f, uu5Var2);
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA2 = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var2, 6);
                    int iHashCode6 = Long.hashCode(uu5Var2.U);
                    scb scbVarM6 = uu5Var2.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarF);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var5, uu5Var2, xhdVarA2);
                    tl8.P(e00Var6, uu5Var2, scbVarM6);
                    tb2.x(iHashCode6, uu5Var2, e00Var7, uu5Var2);
                    tl8.P(e00Var8, uu5Var2, sr9VarF5);
                    boolean z3 = !z;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarJ2 = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
                    z3g z3gVar2 = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar2 = qr1.a;
                    rpe.j(this.w, sr9VarJ2, z3, z3gVar2, qr1.b(qf2.g(akd.n(uu5Var2).r, uu5Var2), akd.n(uu5Var2).q, 0L, 0L, uu5Var2, 12), null, null, null, null, d77.x, uu5Var2, 805306368, 480);
                    et5 et5VarZ = qgl.Z(17, this.x, uu5Var2, 0);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    rpe.j(et5VarZ, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), z3, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var2).a, akd.n(uu5Var2).b, 0L, 0L, uu5Var2, 12), null, null, null, null, ul8.N(843392722, new k43((byte) 0, str, z), uu5Var2), uu5Var2, 805306368, 480);
                    uu5Var2.r(true);
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woi.a;
    }

    public /* synthetic */ c62(String str, String str2, boolean z, et5 et5Var, et5 et5Var2, String str3) {
        this.t = str;
        this.u = str2;
        this.v = z;
        this.w = et5Var;
        this.x = et5Var2;
        this.y = str3;
    }
}
