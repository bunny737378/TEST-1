package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ua2 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ ua2(boolean z, et5 et5Var, et5 et5Var2, byte b) {
        this.q = b;
        this.t = z;
        this.u = et5Var;
        this.v = et5Var2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        uu5 uu5Var;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        et5 et5Var2 = this.u;
        boolean z = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    Object objT = uu5Var2.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tl8.B(Boolean.FALSE);
                        uu5Var2.t0(objT);
                    }
                    e4a e4aVar = (e4a) objT;
                    Object objT2 = uu5Var2.T();
                    if (objT2 == jy1Var) {
                        objT2 = new va2(e4aVar, null, (byte) 0);
                        uu5Var2.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var2, woiVar);
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 24.0f, 0.0f, 2), 0.0f, 4.0f, 0.0f, 28.0f, 5);
                    pg1 pg1Var = xe8.H;
                    be0 be0Var = jn4.c;
                    bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF0);
                    sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var2), true);
                    bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarC0);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, bo2VarA2);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    jw6 jw6VarB = zr4.b;
                    if (jw6VarB != null) {
                        i = 0;
                    } else {
                        iw6 iw6Var = new iw6("Rounded.FolderOpen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(20.0f, 6.0f);
                        q6bVar.g(-8.0f);
                        q6bVar.i(-1.41f, -1.41f);
                        q6bVar.d(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
                        q6bVar.h(4.0f, 4.0f);
                        q6bVar.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        q6bVar.h(2.0f, 18.0f);
                        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        q6bVar.g(16.0f);
                        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVar.h(22.0f, 8.0f);
                        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        lra.y(q6bVar, 19.0f, 18.0f, 5.0f, 18.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                        q6bVar.h(4.0f, 9.0f);
                        q6bVar.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                        q6bVar.g(14.0f);
                        q6bVar.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        q6bVar.o(8.0f);
                        q6bVar.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                        q6bVar.c();
                        i = 0;
                        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        zr4.b = jw6VarB;
                    }
                    u6e.j(jw6VarB, ((Boolean) e4aVar.getValue()).booleanValue(), uu5Var2, i);
                    ayc.k(uu5Var2, ttf.h(pr9Var, 12.0f));
                    u6e.u(160, 432, pyk.m, uu5Var2, ((Boolean) e4aVar.getValue()).booleanValue());
                    ayc.k(uu5Var2, ttf.h(pr9Var, 6.0f));
                    u6e.u(240, 432, pyk.n, uu5Var2, ((Boolean) e4aVar.getValue()).booleanValue());
                    b3.t(uu5Var2, true, pr9Var, 22.0f, uu5Var2);
                    u6e.u(340, 432, ul8.N(-87345851, new g5(et5Var2, et5Var, e4aVar), uu5Var2), uu5Var2, ((Boolean) e4aVar.getValue()).booleanValue());
                    if (z) {
                        bvc.p(12.0f, 226864844, uu5Var2, uu5Var2, pr9Var);
                        String strD0 = ual.d0(R.string.backup_prompt_folder_error, uu5Var2);
                        zk4 zk4Var = sl8.a;
                        r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, 0, 0, 130042);
                        uu5Var = uu5Var2;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var2;
                        uu5Var.i0(227238673);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                }
                break;
            case 1:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    if (z) {
                        uu5Var3.i0(-1737640023);
                        qf2.b(0, et5Var2, uu5Var3, qqh.f(), ual.d0(R.string.filter_my_services_chip, uu5Var3));
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(-1737295024);
                        uu5Var3.r(false);
                    }
                    qf2.b(0, et5Var, uu5Var3, sy1.S(), ual.d0(R.string.filter_edit_my_services, uu5Var3));
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var4.b0();
                } else {
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                    int iHashCode3 = Long.hashCode(uu5Var4.U);
                    scb scbVarM3 = uu5Var4.m();
                    pr9 pr9Var2 = pr9.q;
                    sr9 sr9VarF2 = v7h.f0(uu5Var4, pr9Var2);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA3);
                    tl8.P(akd.x, uu5Var4, scbVarM3);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF2);
                    dbb.o(0, uu5Var4, ual.d0(R.string.filter_providers, uu5Var4));
                    dq4.a(leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 12.0f, 7), new ee0(8.0f, true, new ds()), null, null, 0, 0, ul8.N(1748579122, new ua2(z, et5Var2, et5Var, b2), uu5Var4), uu5Var4, 1572918, 60);
                    uu5Var4.r(true);
                }
                break;
        }
        return woiVar;
    }
}
