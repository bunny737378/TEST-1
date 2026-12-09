package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sj3 implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ e4a y;
    public final /* synthetic */ Object z;

    public /* synthetic */ sj3(nj3 nj3Var, List list, deb debVar, et5 et5Var, d5g d5gVar, tdb tdbVar, gt5 gt5Var, gt5 gt5Var2, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4) {
        this.z = nj3Var;
        this.A = list;
        this.B = debVar;
        this.t = et5Var;
        this.C = d5gVar;
        this.D = tdbVar;
        this.x = gt5Var;
        this.E = gt5Var2;
        this.u = e4aVar;
        this.v = e4aVar2;
        this.w = e4aVar3;
        this.y = e4aVar4;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        et5 et5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        Object obj4 = this.E;
        Object obj5 = this.D;
        Object obj6 = this.C;
        Object obj7 = this.B;
        Object obj8 = this.A;
        et5 et5Var2 = this.t;
        Object obj9 = this.z;
        switch (b) {
            case 0:
                nj3 nj3Var = (nj3) obj9;
                List list = (List) obj8;
                deb debVar = (deb) obj7;
                d5g d5gVar = (d5g) obj6;
                tdb tdbVar = (tdb) obj5;
                gt5 gt5Var = (gt5) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                rg1 rg1Var = xe8.y;
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarJ0 = leg.J0(hoe.N(ttf.f(pr9Var, 1.0f)), 0.0f, 0.0f, 0.0f, 16.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    boolean z3 = uu5Var.T;
                    za7 za7Var = ci7.l0;
                    if (z3) {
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
                    yy1.r(0, uu5Var);
                    yy1.v(nj3Var, uu5Var, 0);
                    tn1.a(0, uu5Var, v76.w(ttf.h(leg.H0(cg5.d(pr9Var, 16.0f, uu5Var, pr9Var, 1.0f), 20.0f, 0.0f, 2), 0.5f), wl2.c(0.12f, akd.n(uu5Var).q), qt.e));
                    ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
                    if (list.isEmpty()) {
                        uu5Var.i0(-433934494);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-435197248);
                        e4a e4aVar = this.u;
                        String str = (String) e4aVar.getValue();
                        String strD0 = ual.d0(R.string.list_sheet_search_hint, uu5Var);
                        sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2);
                        Object objT = uu5Var.T();
                        if (objT == jy1Var) {
                            objT = new d6(e4aVar, (byte) 27);
                            uu5Var.t0(objT);
                        }
                        gt5 gt5Var2 = (gt5) objT;
                        Object objT2 = uu5Var.T();
                        if (objT2 == jy1Var) {
                            objT2 = new kt2(e4aVar, (byte) 12);
                            uu5Var.t0(objT2);
                        }
                        as4.d(str, gt5Var2, strD0, sr9VarH0, (et5) objT2, uu5Var, 27696);
                        ayc.k(uu5Var, ttf.h(pr9Var, 10.0f));
                        e4a e4aVar2 = this.v;
                        t48 t48Var = (t48) e4aVar2.getValue();
                        Object objT3 = uu5Var.T();
                        if (objT3 == jy1Var) {
                            objT3 = new d6(e4aVar2, (byte) 28);
                            uu5Var.t0(objT3);
                        }
                        gt5 gt5Var3 = (gt5) objT3;
                        int size = debVar.size();
                        e4a e4aVar3 = this.w;
                        String str2 = (String) e4aVar3.getValue();
                        Object objT4 = uu5Var.T();
                        if (objT4 == jy1Var) {
                            objT4 = new d6(e4aVar3, (byte) 29);
                            uu5Var.t0(objT4);
                        }
                        gt5 gt5Var4 = (gt5) objT4;
                        e4a e4aVar4 = this.y;
                        r58 r58Var = (r58) e4aVar4.getValue();
                        Object objT5 = uu5Var.T();
                        if (objT5 == jy1Var) {
                            objT5 = new vj3(e4aVar4, (byte) 0);
                            uu5Var.t0(objT5);
                        }
                        gt5 gt5Var5 = (gt5) objT5;
                        Object objT6 = uu5Var.T();
                        if (objT6 == jy1Var) {
                            objT6 = new wj3(e4aVar, e4aVar2, e4aVar3, e4aVar4, (byte) 0);
                            uu5Var.t0(objT6);
                        }
                        yy1.u(t48Var, gt5Var3, size, str2, gt5Var4, r58Var, gt5Var5, (et5) objT6, null, uu5Var, 14180400);
                        bvc.s(pr9Var, 16.0f, uu5Var, false);
                    }
                    sr9 sr9VarH1 = leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH1);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, xhdVarA);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    r4h.b(ual.d0(R.string.your_lists, uu5Var), new xj7(1.0f, true), wl2.c(0.7f, akd.n(uu5Var).q), null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).i, uu5Var, 1572864, 0, 131000);
                    if (((List) d5gVar.getValue()).size() != list.size()) {
                        uu5Var.i0(929867935);
                        r4h.b(ual.e0(R.string.list_sheet_shown_count, new Object[]{Integer.valueOf(((List) d5gVar.getValue()).size()), Integer.valueOf(list.size())}, uu5Var), null, wl2.c(0.5f, akd.n(uu5Var).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).n, uu5Var, 0, 0, 131066);
                        z = false;
                        uu5Var.r(false);
                    } else {
                        z = false;
                        uu5Var.i0(930169286);
                        uu5Var.r(false);
                    }
                    b3.t(uu5Var, true, pr9Var, 12.0f, uu5Var);
                    if (list.isEmpty()) {
                        uu5Var.i0(-432316666);
                        yy1.s(et5Var2, leg.H0(pr9Var, 20.0f, 0.0f, 2), uu5Var, 48);
                        uu5Var.r(z);
                    } else {
                        uu5Var.i0(-432019252);
                        sr9 sr9VarI = b3.i(1.0f, ttf.j(ttf.f(pr9Var, 1.0f), 240.0f, 0.0f, 2), z);
                        if (((List) d5gVar.getValue()).isEmpty()) {
                            uu5Var.i0(-431810746);
                            wa9 wa9VarC = tn1.c(rg1Var, z);
                            int iHashCode3 = Long.hashCode(uu5Var.U);
                            scb scbVarM3 = uu5Var.m();
                            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarI);
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(za7Var);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(e00Var, uu5Var, wa9VarC);
                            tl8.P(e00Var2, uu5Var, scbVarM3);
                            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                            tl8.P(e00Var4, uu5Var, sr9VarF2);
                            r4h.b(ual.d0(R.string.list_sheet_no_matches, uu5Var), leg.H0(pr9Var, 20.0f, 0.0f, 2), wl2.c(0.6f, akd.n(uu5Var).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 48, 0, 131064);
                            uu5Var.r(true);
                            z2 = false;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-431168736);
                            ee0 ee0Var = new ee0(4.0f, true, new ds());
                            boolean zG = uu5Var.g(d5gVar) | uu5Var.i(tdbVar) | uu5Var.i(debVar);
                            gt5 gt5Var6 = this.x;
                            boolean zG2 = zG | uu5Var.g(gt5Var6) | uu5Var.g(gt5Var);
                            Object objT7 = uu5Var.T();
                            if (zG2 || objT7 == jy1Var) {
                                objT7 = new p9(d5gVar, tdbVar, debVar, gt5Var6, gt5Var, (byte) 5);
                                uu5Var.t0(objT7);
                            }
                            gk7.b(sr9VarI, null, null, ee0Var, null, null, false, null, null, (gt5) objT7, uu5Var, 24576, 0, 1006);
                            z2 = false;
                            uu5Var.r(false);
                        }
                        ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
                        yy1.n(et5Var2, leg.H0(pr9Var, 20.0f, 0.0f, 2), uu5Var, 48);
                        uu5Var.r(z2);
                    }
                    uu5Var.r(true);
                }
                break;
            default:
                pxa pxaVar = (pxa) obj9;
                tj2 tj2Var = (tj2) obj8;
                qnc qncVar = (qnc) obj7;
                hc3 hc3Var = (hc3) obj6;
                e4a e4aVar5 = (e4a) obj5;
                e4a e4aVar6 = (e4a) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    if (pxaVar.u0 == wv0.w) {
                        i = 352996375;
                        i2 = R.string.following_activity;
                    } else {
                        i = 353108409;
                        i2 = R.string.friends_activity;
                    }
                    String strL = cg5.l(uu5Var2, i, i2, uu5Var2, false);
                    jw6 jw6VarB = dq4.g;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Outlined.Group", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVarI = tb2.i(9.0f, 13.75f);
                        q6bVarI.e(-2.34f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
                        q6bVarI.h(2.0f, 19.0f);
                        q6bVarI.g(14.0f);
                        q6bVarI.o(-1.75f);
                        q6bVarI.e(0.0f, -2.33f, -4.66f, -3.5f, -7.0f, -3.5f);
                        q6bVarI.c();
                        q6bVarI.j(4.34f, 17.0f);
                        q6bVarI.e(0.84f, -0.58f, 2.87f, -1.25f, 4.66f, -1.25f);
                        q6bVarI.m(3.82f, 0.67f, 4.66f, 1.25f);
                        tb2.y(q6bVarI, 4.34f, 17.0f, 9.0f, 12.0f);
                        q6bVarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
                        q6bVarI.l(10.93f, 5.0f, 9.0f, 5.0f);
                        q6bVarI.l(5.5f, 6.57f, 5.5f, 8.5f);
                        q6bVarI.l(7.07f, 12.0f, 9.0f, 12.0f);
                        q6bVarI.c();
                        q6bVarI.j(9.0f, 7.0f);
                        q6bVarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
                        q6bVarI.l(9.83f, 10.0f, 9.0f, 10.0f);
                        q6bVarI.m(-1.5f, -0.67f, -1.5f, -1.5f);
                        q6bVarI.l(8.17f, 7.0f, 9.0f, 7.0f);
                        q6bVarI.c();
                        q6bVarI.j(16.04f, 13.81f);
                        q6bVarI.e(1.16f, 0.84f, 1.96f, 1.96f, 1.96f, 3.44f);
                        q6bVarI.h(18.0f, 19.0f);
                        q6bVarI.g(4.0f);
                        q6bVarI.o(-1.75f);
                        q6bVarI.e(0.0f, -2.02f, -3.5f, -3.17f, -5.96f, -3.44f);
                        q6bVarI.c();
                        q6bVarI.j(15.0f, 12.0f);
                        q6bVarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
                        q6bVarI.l(16.93f, 5.0f, 15.0f, 5.0f);
                        q6bVarI.e(-0.54f, 0.0f, -1.04f, 0.13f, -1.5f, 0.35f);
                        q6bVarI.e(0.63f, 0.89f, 1.0f, 1.98f, 1.0f, 3.15f);
                        q6bVarI.m(-0.37f, 2.26f, -1.0f, 3.15f);
                        q6bVarI.e(0.46f, 0.22f, 0.96f, 0.35f, 1.5f, 0.35f);
                        q6bVarI.c();
                        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        dq4.g = jw6VarB;
                    }
                    jw6 jw6Var = jw6VarB;
                    if (pxaVar.s0.isEmpty()) {
                        uu5Var2.i0(353459422);
                        uu5Var2.r(false);
                        et5Var = null;
                    } else {
                        uu5Var2.i0(353358145);
                        boolean zG3 = uu5Var2.g(et5Var2);
                        Object objT8 = uu5Var2.T();
                        if (zG3 || objT8 == jy1Var) {
                            objT8 = new ga(et5Var2, (byte) 24);
                            uu5Var2.t0(objT8);
                        }
                        uu5Var2.r(false);
                        et5Var = (et5) objT8;
                    }
                    e4a e4aVar7 = this.u;
                    Boolean boolValueOf = Boolean.valueOf(!((Set) e4aVar7.getValue()).contains("profile_friend_activity"));
                    boolean zI = uu5Var2.i(tj2Var);
                    Object objT9 = uu5Var2.T();
                    if (zI || objT9 == jy1Var) {
                        objT9 = new wsa(tj2Var, (byte) 9);
                        uu5Var2.t0(objT9);
                    }
                    x0e.b(strL, null, jw6Var, null, et5Var, null, null, boolValueOf, (et5) objT9, 0.0f, uu5Var2, 0, 0, 1258);
                    hz1.h(!((Set) e4aVar7.getValue()).contains("profile_friend_activity"), null, ul8.N(-534059375, new usa(pxaVar, this.v, this.w, this.x, qncVar, hc3Var, this.y, e4aVar5, e4aVar6), uu5Var2), uu5Var2, 384);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ sj3(pxa pxaVar, et5 et5Var, tj2 tj2Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, gt5 gt5Var, qnc qncVar, hc3 hc3Var, e4a e4aVar4, e4a e4aVar5, e4a e4aVar6) {
        this.z = pxaVar;
        this.t = et5Var;
        this.A = tj2Var;
        this.u = e4aVar;
        this.v = e4aVar2;
        this.w = e4aVar3;
        this.x = gt5Var;
        this.B = qncVar;
        this.C = hc3Var;
        this.y = e4aVar4;
        this.D = e4aVar5;
        this.E = e4aVar6;
    }
}
