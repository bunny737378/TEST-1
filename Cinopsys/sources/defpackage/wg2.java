package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wg2 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ wg2(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
        this.t = z;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x03c3  */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        boolean z;
        String str;
        String str2;
        cz2 cz2Var;
        gvb gvbVar;
        String str3;
        uu5 uu5Var2;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj4 = this.x;
        Object obj5 = this.w;
        boolean z2 = this.t;
        Object obj6 = this.v;
        Object obj7 = this.u;
        switch (b) {
            case 0:
                j27 j27Var = (j27) obj7;
                rke rkeVar = (rke) obj6;
                fz1 fz1Var = (fz1) obj5;
                d17 d17Var = (d17) obj4;
                int iIntValue = ((Integer) obj).intValue();
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var3.e(iIntValue) ? 4 : 2;
                }
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    hf5 hf5VarS = j27Var.s(iIntValue);
                    lie lieVarQ = j27Var.Q(iIntValue);
                    if (z2) {
                        uu5Var3.i0(-1731157658);
                        ch2.k(rkeVar, fz1Var, d17Var, hf5VarS, lieVarQ, uu5Var3, 0);
                        uu5Var = uu5Var3;
                        z = false;
                    } else {
                        uu5Var = uu5Var3;
                        z = false;
                        uu5Var.i0(-1731156027);
                        ch2.j(rkeVar, fz1Var, d17Var, hf5VarS, lieVarQ, uu5Var, 0);
                    }
                    uu5Var.r(z);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 1:
                String str4 = (String) obj7;
                et5 et5Var = (et5) obj6;
                et5 et5Var2 = (et5) obj5;
                et5 et5Var3 = (et5) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var4.b0();
                    return woiVar;
                }
                sr9 sr9VarF0 = leg.F0(ttf.x(pr9Var, 3), 24.0f);
                be0 be0Var = jn4.c;
                pg1 pg1Var = xe8.G;
                bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var4, 0);
                int iHashCode = Long.hashCode(uu5Var4.U);
                scb scbVarM = uu5Var4.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarF0);
                u03.d.getClass();
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var4, bo2VarA);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var4, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var4, numValueOf);
                tl8.K(uu5Var4);
                e00 e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var4, sr9VarF1);
                sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var4), true);
                bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var4, 0);
                int iHashCode2 = Long.hashCode(uu5Var4.U);
                scb scbVarM2 = uu5Var4.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarC0);
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var, uu5Var4, bo2VarA2);
                tl8.P(e00Var2, uu5Var4, scbVarM2);
                tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
                tl8.P(e00Var4, uu5Var4, sr9VarF2);
                String strE0 = ual.e0(R.string.cross_backend_sheet_title, new Object[]{str4}, uu5Var4);
                zk4 zk4Var = sl8.a;
                r4h.b(strE0, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(zk4Var)).b.h, uu5Var4, 0, 0, 131070);
                ayc.k(uu5Var4, ttf.h(pr9Var, 8.0f));
                r4h.b(ual.e0(R.string.cross_backend_sheet_prompt, new Object[]{str4}, uu5Var4), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(zk4Var)).b.k, uu5Var4, 0, 0, 131070);
                b3.t(uu5Var4, true, pr9Var, 24.0f, uu5Var4);
                xe8 xe8Var = jn4.g;
                qg1 qg1Var = xe8.E;
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var4, 54);
                int iHashCode3 = Long.hashCode(uu5Var4.U);
                scb scbVarM3 = uu5Var4.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var4, sr9VarF);
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var, uu5Var4, xhdVarA);
                tl8.P(e00Var2, uu5Var4, scbVarM3);
                tb2.x(iHashCode3, uu5Var4, e00Var3, uu5Var4);
                tl8.P(e00Var4, uu5Var4, sr9VarF3);
                rpe.y(et5Var, null, false, null, null, null, ihk.j, uu5Var4, 805306368, 510);
                bo2 bo2VarA3 = zn2.a(be0Var, xe8.I, uu5Var4, 48);
                int iHashCode4 = Long.hashCode(uu5Var4.U);
                scb scbVarM4 = uu5Var4.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var4, pr9Var);
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var, uu5Var4, bo2VarA3);
                tl8.P(e00Var2, uu5Var4, scbVarM4);
                tb2.x(iHashCode4, uu5Var4, e00Var3, uu5Var4);
                tl8.P(e00Var4, uu5Var4, sr9VarF4);
                if (z2) {
                    uu5Var4.i0(-1317899105);
                    rpe.j(et5Var2, null, false, null, null, null, null, null, null, ihk.k, uu5Var4, 805306368, 510);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.i0(-1317717476);
                    uu5Var4.r(false);
                }
                rpe.y(et5Var3, null, false, null, null, null, ihk.l, uu5Var4, 805306368, 510);
                lra.x(uu5Var4, true, true, true);
                return woiVar;
            case 2:
                cy4 cy4Var = (cy4) obj7;
                et5 et5Var4 = (et5) obj6;
                et5 et5Var5 = (et5) obj5;
                jw6 jw6Var = (jw6) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 32.0f, 0.0f, 2);
                    pg1 pg1Var2 = xe8.H;
                    bo2 bo2VarA4 = zn2.a(jn4.e, pg1Var2, uu5Var5, 54);
                    int iHashCode5 = Long.hashCode(uu5Var5.U);
                    scb scbVarM5 = uu5Var5.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var5, sr9VarH0);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var5, bo2VarA4);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var5, scbVarM5);
                    Integer numValueOf2 = Integer.valueOf(iHashCode5);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var5, numValueOf2);
                    tl8.K(uu5Var5);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var5, sr9VarF5);
                    dr4.a(cy4Var.a, cy4Var.b, null, uu5Var5, 0);
                    ayc.k(uu5Var5, ttf.h(pr9Var, 32.0f));
                    r4h.b(cy4Var.c, null, akd.n(uu5Var5).q, null, 0L, null, po5.z, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var5).f, uu5Var5, 1572864, 0, 129978);
                    uu5 uu5Var6 = uu5Var5;
                    ayc.k(uu5Var6, ttf.h(pr9Var, 12.0f));
                    if (cy4Var.d.length() > 0) {
                        uu5Var6.i0(1798394204);
                        r4h.b(cy4Var.d, h8e.k(pr9Var, 0.85f), akd.n(uu5Var6).s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var6).j, uu5Var6, 48, 0, 130040);
                        uu5Var6 = uu5Var6;
                        bvc.s(pr9Var, 8.0f, uu5Var6, false);
                    } else {
                        uu5Var6.i0(1798812239);
                        uu5Var6.r(false);
                    }
                    uu5 uu5Var7 = uu5Var6;
                    r4h.b(cy4Var.e, h8e.k(pr9Var, 0.65f), akd.n(uu5Var6).s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, akd.o(uu5Var6).k, uu5Var7, 48, 0, 130040);
                    ayc.k(uu5Var7, ttf.h(pr9Var, 40.0f));
                    bo2 bo2VarA5 = zn2.a(new ee0(12.0f, true, new ds()), pg1Var2, uu5Var7, 54);
                    int iHashCode6 = Long.hashCode(uu5Var7.U);
                    scb scbVarM6 = uu5Var7.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var7, pr9Var);
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(za7Var);
                    } else {
                        uu5Var7.w0();
                    }
                    tl8.P(e00Var5, uu5Var7, bo2VarA5);
                    tl8.P(e00Var6, uu5Var7, scbVarM6);
                    tb2.x(iHashCode6, uu5Var7, e00Var7, uu5Var7);
                    tl8.P(e00Var8, uu5Var7, sr9VarF6);
                    sr9 sr9VarJ = ttf.j(ttf.f(pr9Var, 0.7f), 48.0f, 0.0f, 2);
                    z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                    s1b s1bVar = qr1.a;
                    rpe.j(et5Var4, sr9VarJ, false, z3gVar, qr1.b(akd.n(uu5Var7).a, 0L, 0L, 0L, uu5Var7, 14), null, null, null, null, ul8.N(-1137929715, new t6((Object) cy4Var, (byte) 15), uu5Var7), uu5Var7, 805306368, 484);
                    if (!z2 || et5Var5 == null) {
                        uu5Var7.i0(1469400613);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(1468413666);
                        rpe.u(et5Var5, ttf.j(ttf.f(pr9Var, 0.7f), 48.0f, 0.0f, 2), false, new z3g(12.0f, 12.0f, 12.0f, 12.0f), null, null, null, null, ul8.N(-425609136, new nb(jw6Var, cy4Var, (byte) 24), uu5Var7), uu5Var7, 805306368, 500);
                        uu5Var7.r(false);
                    }
                    uu5Var7.r(true);
                    uu5Var7.r(true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 3:
                e4a e4aVar = (e4a) obj7;
                gt5 gt5Var = (gt5) obj6;
                et5 et5Var6 = (et5) obj5;
                List list = (List) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var8.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA6 = zn2.a(jn4.c, xe8.G, uu5Var8, 0);
                    int iHashCode7 = Long.hashCode(uu5Var8.U);
                    scb scbVarM7 = uu5Var8.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var8, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    e00 e00Var9 = akd.y;
                    tl8.P(e00Var9, uu5Var8, bo2VarA6);
                    e00 e00Var10 = akd.x;
                    tl8.P(e00Var10, uu5Var8, scbVarM7);
                    Integer numValueOf3 = Integer.valueOf(iHashCode7);
                    e00 e00Var11 = akd.z;
                    tl8.P(e00Var11, uu5Var8, numValueOf3);
                    tl8.K(uu5Var8);
                    e00 e00Var12 = akd.w;
                    tl8.P(e00Var12, uu5Var8, sr9VarF7);
                    String strD0 = ual.d0(R.string.filter_networks, uu5Var8);
                    String strD1 = ual.d0(R.string.clear_all, uu5Var8);
                    boolean z3 = !((Set) e4aVar.getValue()).isEmpty();
                    boolean zG = uu5Var8.g(e4aVar);
                    Object objT = uu5Var8.T();
                    if (zG || objT == jy1Var) {
                        objT = new l94(e4aVar, (byte) 24);
                        uu5Var8.t0(objT);
                    }
                    qf2.d(0, 2, (et5) objT, uu5Var8, null, strD0, strD1, z3);
                    if (z2) {
                        uu5Var8.i0(-195120441);
                        sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 100.0f);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode8 = Long.hashCode(uu5Var8.U);
                        scb scbVarM8 = uu5Var8.m();
                        sr9 sr9VarF8 = v7h.f0(uu5Var8, sr9VarH);
                        uu5Var8.m0();
                        if (uu5Var8.T) {
                            uu5Var8.l(za7Var);
                        } else {
                            uu5Var8.w0();
                        }
                        tl8.P(e00Var9, uu5Var8, wa9VarC);
                        tl8.P(e00Var10, uu5Var8, scbVarM8);
                        tb2.x(iHashCode8, uu5Var8, e00Var11, uu5Var8);
                        tl8.P(e00Var12, uu5Var8, sr9VarF8);
                        r4c.a(null, ((pl8) uu5Var8.k(sl8.a)).a.a, 0.0f, 0L, 0, 0.0f, uu5Var8, 0, 61);
                        uu5Var8.r(true);
                        uu5Var8.r(false);
                    } else {
                        uu5Var8.i0(-194748968);
                        dq4.a(bf3.c0(b3.i(1.0f, ttf.j(ttf.f(pr9Var, 1.0f), 0.0f, 400.0f, 1), false), bf3.a0(uu5Var8), true), new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1976888830, new qd(list, e4aVar, (byte) 1), uu5Var8), uu5Var8, 1573296, 56);
                        uu5Var8.r(false);
                    }
                    boolean zG2 = uu5Var8.g(gt5Var) | uu5Var8.g(e4aVar) | uu5Var8.g(et5Var6);
                    Object objT2 = uu5Var8.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new ic5((byte) 2, et5Var6, gt5Var, e4aVar);
                        uu5Var8.t0(objT2);
                    }
                    qf2.c((et5) objT2, uu5Var8, 0);
                    uu5Var8.r(true);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 4:
                mx6<ha4> mx6Var = (mx6) obj7;
                String str5 = (String) obj6;
                String str6 = (String) obj5;
                e4a e4aVar2 = (e4a) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var9.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    for (ha4 ha4Var : mx6Var) {
                        ta2 ta2VarT = dr4.t(ha4Var.a, (List) e4aVar2.getValue());
                        String str7 = ha4Var.b;
                        boolean z4 = ta2VarT == ta2.t;
                        boolean z5 = ta2VarT == ta2.u;
                        int iOrdinal = ta2VarT.ordinal();
                        if (iOrdinal == 0) {
                            str = null;
                        } else if (iOrdinal == 1) {
                            str = str5;
                        } else {
                            if (iOrdinal != 2) {
                                qp3.c();
                                return null;
                            }
                            str = str6;
                        }
                        boolean zG3 = uu5Var9.g(e4aVar2) | uu5Var9.i(ha4Var) | uu5Var9.h(z2);
                        Object objT3 = uu5Var9.T();
                        if (zG3 || objT3 == jy1Var) {
                            objT3 = new w10(ha4Var, z2, e4aVar2, (byte) 4);
                            uu5Var9.t0(objT3);
                        }
                        q6e.e(str7, z4, (et5) objT3, z5, str, uu5Var9, 0, 0);
                    }
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 5:
                fta ftaVar = (fta) obj7;
                et5 et5Var7 = (et5) obj6;
                et5 et5Var8 = (et5) obj5;
                et5 et5Var9 = (et5) obj4;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var10.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    sui suiVar = ftaVar.j;
                    if (suiVar == null || (str2 = suiVar.b) == null) {
                        str2 = "User";
                    }
                    if (suiVar == null || !suiVar.f) {
                        uu5Var10.i0(400515204);
                        uu5Var10.r(false);
                        cz2Var = null;
                    } else {
                        uu5Var10.i0(-264176225);
                        cz2 cz2VarN = ul8.N(583833795, new om5(ftaVar, (byte) 13), uu5Var10);
                        uu5Var10.r(false);
                        cz2Var = cz2VarN;
                    }
                    String str8 = suiVar != null ? suiVar.a : null;
                    if ((!ftaVar.T || ftaVar.B <= 0) && ((!ftaVar.U || ftaVar.C <= 0) && (!ftaVar.V || ftaVar.D <= 0))) {
                        uu5Var10.i0(401695437);
                        uu5Var10.r(false);
                        gvbVar = null;
                    } else {
                        uu5Var10.i0(400909215);
                        int i = ftaVar.B;
                        int i2 = ftaVar.C;
                        int i3 = ftaVar.D;
                        Object objT4 = uu5Var10.T();
                        if (objT4 == jy1Var) {
                            objT4 = new gq9((byte) 10);
                            uu5Var10.t0(objT4);
                        }
                        gvb gvbVar2 = new gvb(i, i2, i3, 0, et5Var7, et5Var8, et5Var9, (et5) objT4, ftaVar.T, ftaVar.U, ftaVar.V);
                        uu5Var10.r(false);
                        gvbVar = gvbVar2;
                    }
                    String str9 = suiVar != null ? suiVar.g : null;
                    if (suiVar == null) {
                        str3 = null;
                    } else {
                        String strJ = suiVar.j;
                        if (strJ == null) {
                            String str10 = suiVar.k;
                            if (str10 != null) {
                                strJ = uh7.J(str10);
                            } else {
                                str3 = null;
                            }
                        }
                        str3 = strJ;
                    }
                    p7b.l(str2, str8, gvbVar, str9, str3, null, null, cz2Var, null, uu5Var10, 0, 352);
                    if (suiVar == null || !z2) {
                        suiVar = null;
                    }
                    if (suiVar == null) {
                        uu5Var10.i0(401999050);
                    } else {
                        uu5Var10.i0(401999051);
                        uh7.v(suiVar, null, false, uu5Var10, 384);
                    }
                    uu5Var10.r(false);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 6:
                String str11 = (String) obj7;
                s0e s0eVar = (s0e) obj6;
                et5 et5Var10 = (et5) obj5;
                e4a e4aVar3 = (e4a) obj4;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var11.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var11, 48);
                    int iHashCode9 = Long.hashCode(uu5Var11.U);
                    scb scbVarM9 = uu5Var11.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var11, pr9Var);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, xhdVarA2);
                    tl8.P(akd.x, uu5Var11, scbVarM9);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode9));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF9);
                    if (str11.length() > 0) {
                        uu5Var11.i0(299435223);
                        String strE1 = ual.e0(R.string.time_remaining, new Object[]{str11}, uu5Var11);
                        zk4 zk4Var2 = sl8.a;
                        r4h.b(strE1, null, wl2.c(0.6f, ((pl8) uu5Var11.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var11.k(zk4Var2)).b.l, uu5Var11, 0, 0, 131066);
                        uu5Var2 = uu5Var11;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var11;
                        uu5Var2.i0(299715432);
                        uu5Var2.r(false);
                    }
                    boolean zI = uu5Var2.i(s0eVar);
                    Object objT5 = uu5Var2.T();
                    if (zI || objT5 == jy1Var) {
                        objT5 = new qie(s0eVar, (byte) 4);
                        uu5Var2.t0(objT5);
                    }
                    ick.g((et5) objT5, ttf.p(pr9Var, 32.0f), false, null, null, null, ul8.N(1943166360, new iu(e4aVar3, (byte) 5), uu5Var2), uu5Var2, 1572912, 60);
                    ick.g(et5Var10, ttf.p(pr9Var, 32.0f), false, null, null, null, ul8.N(1479669071, new x10((byte) 25, z2), uu5Var2), uu5Var2, 1572912, 60);
                    uu5Var2.r(true);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 7:
                mx6 mx6Var2 = (mx6) obj7;
                mx6 mx6Var3 = (mx6) obj6;
                t8g t8gVar = (t8g) obj5;
                gt5 gt5Var2 = (gt5) obj4;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var12.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    if (!z2) {
                        mx6Var2 = mx6Var3;
                    }
                    s6e.h(mx6Var2, t8gVar, gt5Var2, uu5Var12, 0);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 8:
                mx6 mx6Var4 = (mx6) obj7;
                t8g t8gVar2 = (t8g) obj6;
                Integer num = (Integer) obj5;
                mx6 mx6Var5 = (mx6) obj4;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var13.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    if (z2) {
                        uu5Var13.i0(941538334);
                        z6e.k(mx6Var4, t8gVar2, uu5Var13, 0);
                    } else {
                        uu5Var13.i0(-877058691);
                    }
                    uu5Var13.r(false);
                    if (num != null) {
                        uu5Var13.i0(-877024095);
                        z6e.H(mx6Var5, num.intValue(), t8gVar2, uu5Var13, 0);
                        uu5Var13.r(false);
                    } else {
                        uu5Var13.i0(-876966435);
                        uu5Var13.r(false);
                    }
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            default:
                a58 a58Var = (a58) obj7;
                l7k l7kVar = (l7k) obj6;
                Context context = (Context) obj5;
                k8k k8kVar = (k8k) obj4;
                co2 co2Var = (co2) obj;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                co2Var.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= (iIntValue11 & 8) == 0 ? uu5Var14.g(co2Var) : uu5Var14.i(co2Var) ? 4 : 2;
                }
                if (uu5Var14.Y(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    vbb.L(wj7.Z(a7e.V0(a7e.L0(tx5.a), 36.0f), 12.0f, 0.0f), 1, ul8.N(-44866387, new dne(a58Var, context, k8kVar, (byte) 15), uu5Var14), uu5Var14, 3072, 2);
                    boolean zIsEmpty = a58Var.e.isEmpty();
                    e74 e74Var = e74.a;
                    if (zIsEmpty) {
                        uu5Var14.i0(1838316622);
                        k2g.k(a7e.L0(new nb6(e74Var)), tm.e, ul8.N(-621689544, new d9h(a58Var, k8kVar, (byte) 13), uu5Var14), uu5Var14, 384, 0);
                        uu5Var14.r(false);
                    } else {
                        uu5Var14.i0(1838527081);
                        vx5 vx5VarL0 = a7e.L0(new nb6(e74Var));
                        boolean zI2 = uu5Var14.i(a58Var) | uu5Var14.i(l7kVar) | uu5Var14.h(z2);
                        Object objT6 = uu5Var14.T();
                        if (zI2 || objT6 == jy1Var) {
                            objT6 = new qt0((Object) a58Var, (Object) l7kVar, z2, (byte) 10);
                            uu5Var14.t0(objT6);
                        }
                        ck7.b(vx5VarL0, (gt5) objT6, uu5Var14, 0);
                        uu5Var14.r(false);
                    }
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ wg2(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = obj3;
        this.x = obj4;
    }

    public /* synthetic */ wg2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
    }

    public /* synthetic */ wg2(boolean z, mx6 mx6Var, Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = z;
        this.u = mx6Var;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
    }
}
