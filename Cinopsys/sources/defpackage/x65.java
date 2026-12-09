package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x65 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;

    public /* synthetic */ x65(Object obj, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        uu5 uu5Var;
        byte b = this.q;
        byte b2 = 5;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                g75 g75Var = (g75) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var2.b0();
                    return woiVar;
                }
                sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), 200.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                if (z) {
                    i = R.string.no_results_found;
                } else {
                    int iOrdinal = g75Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.no_favourites_yet;
                    } else if (iOrdinal == 1) {
                        i = R.string.no_favourite_movies;
                    } else if (iOrdinal == 2) {
                        i = R.string.no_favourite_shows;
                    } else if (iOrdinal == 3) {
                        i = R.string.no_favourite_seasons;
                    } else if (iOrdinal == 4) {
                        i = R.string.no_favourite_episodes;
                    } else {
                        if (iOrdinal != 5) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.no_favourite_people;
                    }
                }
                String strD0 = ual.d0(i, uu5Var2);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var2, 0, 0, 131066);
                uu5Var2.r(true);
                return woiVar;
            case 1:
                List list = (List) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                rg1 rg1Var = xe8.y;
                ((do2) obj).getClass();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                    int iHashCode2 = Long.hashCode(uu5Var3.U);
                    scb scbVarM2 = uu5Var3.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarH0);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var3, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var3, scbVarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var3, numValueOf);
                    tl8.K(uu5Var3);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var3, sr9VarF1);
                    String strD1 = ual.d0(R.string.release_dates, uu5Var3);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var2)).b.g, uu5Var3, 1572864, 0, 131006);
                    ayc.k(uu5Var3, ttf.h(pr9Var, 16.0f));
                    if (z) {
                        uu5Var3.i0(790574637);
                        sr9 sr9VarH2 = ttf.h(ttf.f(pr9Var, 1.0f), 200.0f);
                        wa9 wa9VarC2 = tn1.c(rg1Var, false);
                        int iHashCode3 = Long.hashCode(uu5Var3.U);
                        scb scbVarM3 = uu5Var3.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarH2);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, wa9VarC2);
                        tl8.P(e00Var2, uu5Var3, scbVarM3);
                        tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF2);
                        r4c.a(ttf.p(pr9Var, 32.0f), 0L, 0.0f, 0L, 0, 0.0f, uu5Var3, 0, 62);
                        uu5Var = uu5Var3;
                        uu5Var.r(true);
                        uu5Var.r(false);
                    } else if (list.isEmpty()) {
                        uu5Var3.i0(791004824);
                        sr9 sr9VarH3 = ttf.h(ttf.f(pr9Var, 1.0f), 200.0f);
                        wa9 wa9VarC3 = tn1.c(rg1Var, false);
                        int iHashCode4 = Long.hashCode(uu5Var3.U);
                        scb scbVarM4 = uu5Var3.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarH3);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, wa9VarC3);
                        tl8.P(e00Var2, uu5Var3, scbVarM4);
                        tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF3);
                        r4h.b(ual.d0(R.string.no_release_dates_available, uu5Var3), null, wl2.c(0.5f, ((pl8) uu5Var3.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var2)).b.k, uu5Var3, 0, 0, 131066);
                        uu5Var = uu5Var3;
                        uu5Var.r(true);
                        uu5Var.r(false);
                    } else {
                        uu5Var3.i0(791613602);
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        s1b s1bVarM = leg.M(0.0f, 0.0f, 0.0f, 32.0f, 7);
                        ee0 ee0Var = new ee0(8.0f, true, new ds());
                        boolean zI = uu5Var3.i(list);
                        Object objT = uu5Var3.T();
                        if (zI || objT == a13.a) {
                            objT = new wt0(list, (byte) 5);
                            uu5Var3.t0(objT);
                        }
                        gk7.b(sr9VarF, null, s1bVarM, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var3, 24966, 0, 1002);
                        uu5Var = uu5Var3;
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 2:
                lib libVarI = ((sa9) obj2).I(((g63) obj3).a);
                return ((ab9) obj).a0(libVarI.q, libVarI.t, np4.q, new qt0((c4b) obj4, z, libVarI, b2));
            case 3:
                zz zzVar = (zz) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var4, 48);
                    int iHashCode5 = Long.hashCode(uu5Var4.U);
                    scb scbVarM5 = uu5Var4.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var4, pr9Var);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, xhdVarA);
                    tl8.P(akd.x, uu5Var4, scbVarM5);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF4);
                    rs6.a(z ? fcb.G() : ez1.t(), null, ttf.p(pr9Var, 14.0f), ((wl2) zzVar.getValue()).a, uu5Var4, 432, 0);
                    ayc.k(uu5Var4, ttf.t(pr9Var, 4.0f));
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                pw7 pw7Var = (pw7) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(pr9.q, 56.0f, 0.0f, 16.0f, 8.0f, 2);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
                    int iHashCode6 = Long.hashCode(uu5Var5.U);
                    scb scbVarM6 = uu5Var5.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var5, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, bo2VarA2);
                    tl8.P(akd.x, uu5Var5, scbVarM6);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode6));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF5);
                    uu5Var5.i0(515951846);
                    ListIterator listIterator = pw7Var.listIterator(0);
                    while (true) {
                        ow7 ow7Var = (ow7) listIterator;
                        if (ow7Var.hasNext()) {
                            a7e.F((pc5) ow7Var.next(), z, uu5Var5, 0);
                        } else {
                            uu5Var5.r(false);
                            uu5Var5.r(true);
                        }
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                pc5 pc5Var = (pc5) obj4;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    bd5 bd5Var = pc5Var.b;
                    if (bd5Var == null) {
                        uu5Var6.i0(1268601747);
                        uu5Var6.r(false);
                    } else {
                        uu5Var6.i0(1268601748);
                        a7e.x(ual.d0(R.string.settings_filter_movies, uu5Var6), bd5Var.a, bd5Var.b, null, uu5Var6, 0, 8);
                        uu5Var6.r(false);
                    }
                    String strD2 = ual.d0(R.string.settings_filter_shows, uu5Var6);
                    bd5 bd5Var2 = pc5Var.c;
                    a7e.x(strD2, bd5Var2.a, bd5Var2.b, null, uu5Var6, 0, 8);
                    if (z) {
                        uu5Var6.i0(1269039623);
                        String strD3 = ual.d0(R.string.settings_filter_anime, uu5Var6);
                        bd5 bd5Var3 = pc5Var.d;
                        a7e.x(strD3, bd5Var3.a, bd5Var3.b, null, uu5Var6, 0, 8);
                        uu5Var6.r(false);
                    } else {
                        uu5Var6.i0(1269258731);
                        uu5Var6.r(false);
                    }
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                aqc aqcVar = (aqc) obj4;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    wj7.q(this.t, aqcVar.a, aqcVar.b, aqcVar.c, uu5Var7, 0);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            default:
                kuf.a.c((hqc) obj, null, this.t, (guf) obj4, null, null, 0.0f, 0.0f, (uu5) obj2, (((Integer) obj3).intValue() & 14) | 100663296);
                return woiVar;
        }
    }

    public /* synthetic */ x65(boolean z, Object obj, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
    }
}
