package defpackage;

import com.cinopsys.movieshows.R;
import java.net.SocketTimeoutException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zz2 implements vt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ zz2(byte b) {
        this.q = b;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        int i;
        g75 g75Var = (g75) obj;
        uu5 uu5Var = (uu5) obj2;
        ((Integer) obj3).getClass();
        g75Var.getClass();
        uu5Var.i0(1408365698);
        int iOrdinal = g75Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.filter_all_items;
        } else if (iOrdinal == 1) {
            i = R.string.filter_movies_items;
        } else if (iOrdinal == 2) {
            i = R.string.filter_shows_items;
        } else if (iOrdinal == 3) {
            i = R.string.filter_seasons_items;
        } else if (iOrdinal == 4) {
            i = R.string.filter_episodes_items;
        } else {
            if (iOrdinal != 5) {
                qp3.c();
                return null;
            }
            i = R.string.search_type_people;
        }
        String strD0 = ual.d0(i, uu5Var);
        uu5Var.r(false);
        return strD0;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        byte b = this.q;
        np4 np4Var = np4.q;
        za7 za7Var = ci7.l0;
        float f = 1.0f;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.retry, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, 0, 0, 262142);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    sr9 sr9VarF0 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF0);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9VarC);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF1);
                    r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var3, 390, 58);
                    uu5Var3.r(true);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                wxf wxfVar = (wxf) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var4.g(wxfVar) ? 4 : 2;
                }
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    h7e.x(wxfVar, null, null, 0L, 0L, 0L, 0L, 0L, uu5Var4, iIntValue4 & 14);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    sr9 sr9VarF2 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode2 = Long.hashCode(uu5Var5.U);
                    scb scbVarM2 = uu5Var5.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var5, sr9VarF2);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, wa9VarC2);
                    tl8.P(akd.x, uu5Var5, scbVarM2);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF3);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var5, 0, 63);
                    uu5Var5.r(true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                qg1 qg1Var = xe8.D;
                pg1 pg1Var = xe8.G;
                ((do2) obj).getClass();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    s8g.b(96.0f, 6, uu5Var6);
                    sr9 sr9VarH0 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
                    float f2 = s8g.c;
                    bo2 bo2VarA = zn2.a(new ee0(f2, true, new ds()), pg1Var, uu5Var6, 6);
                    int iHashCode3 = Long.hashCode(uu5Var6.U);
                    scb scbVarM3 = uu5Var6.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var6, sr9VarH0);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(e00Var4, uu5Var6, bo2VarA);
                    tl8.P(e00Var3, uu5Var6, scbVarM3);
                    tb2.x(iHashCode3, uu5Var6, e00Var2, uu5Var6);
                    tl8.P(e00Var, uu5Var6, sr9VarF4);
                    uu5Var6.i0(-1136461380);
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(new ee0(f2, true, new ds()), qg1Var, uu5Var6, 6);
                    int iHashCode4 = Long.hashCode(uu5Var6.U);
                    scb scbVarM4 = uu5Var6.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var6, sr9VarF);
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(e00Var4, uu5Var6, xhdVarA);
                    tl8.P(e00Var3, uu5Var6, scbVarM4);
                    tb2.x(iHashCode4, uu5Var6, e00Var2, uu5Var6);
                    tl8.P(e00Var, uu5Var6, sr9VarF5);
                    uu5Var6.i0(-1148493122);
                    for (int i3 = 0; i3 < 7; i3++) {
                        s8g.a(d26.f(0.6666667f, new xj7(1.0f, true), false), s8g.b, uu5Var6, 48, 0);
                    }
                    uu5Var6.r(false);
                    uu5Var6.r(true);
                    uu5Var6.r(false);
                    uu5Var6.r(true);
                    sr9 sr9VarH1 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
                    bo2 bo2VarA2 = zn2.a(new ee0(4.0f, true, new ds()), pg1Var, uu5Var6, 0);
                    int iHashCode5 = Long.hashCode(uu5Var6.U);
                    scb scbVarM5 = uu5Var6.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var6, sr9VarH1);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(e00Var4, uu5Var6, bo2VarA2);
                    tl8.P(e00Var3, uu5Var6, scbVarM5);
                    tb2.x(iHashCode5, uu5Var6, e00Var2, uu5Var6);
                    tl8.P(e00Var, uu5Var6, sr9VarF6);
                    s8g.a(ttf.h(ttf.f(pr9Var, 0.6f), 24.0f), null, uu5Var6, 6, 2);
                    s8g.a(ttf.h(ttf.f(pr9Var, 0.25f), 14.0f), null, uu5Var6, 6, 2);
                    uu5Var6.r(true);
                    s8g.a(ttf.h(ttf.f(leg.H0(pr9Var, 16.0f, 0.0f, 2), 1.0f), 8.0f), khd.a, uu5Var6, 0, 0);
                    sr9 sr9VarH2 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
                    xhd xhdVarA2 = uhd.a(new ee0(16.0f, true, new ds()), qg1Var, uu5Var6, 0);
                    int iHashCode6 = Long.hashCode(uu5Var6.U);
                    scb scbVarM6 = uu5Var6.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var6, sr9VarH2);
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(e00Var4, uu5Var6, xhdVarA2);
                    tl8.P(e00Var3, uu5Var6, scbVarM6);
                    tb2.x(iHashCode6, uu5Var6, e00Var2, uu5Var6);
                    tl8.P(e00Var, uu5Var6, sr9VarF7);
                    uu5Var6.i0(-855910677);
                    int i4 = 0;
                    int i5 = 2;
                    while (i4 < i5) {
                        xj7 xj7Var = new xj7(f, true);
                        bo2 bo2VarA3 = zn2.a(new ee0(4.0f, true, new ds()), pg1Var, uu5Var6, 0);
                        int iHashCode7 = Long.hashCode(uu5Var6.U);
                        scb scbVarM7 = uu5Var6.m();
                        sr9 sr9VarF8 = v7h.f0(uu5Var6, xj7Var);
                        u03.d.getClass();
                        uu5Var6.m0();
                        if (uu5Var6.T) {
                            uu5Var6.l(za7Var);
                        } else {
                            uu5Var6.w0();
                        }
                        tl8.P(e00Var4, uu5Var6, bo2VarA3);
                        tl8.P(e00Var3, uu5Var6, scbVarM7);
                        tb2.x(iHashCode7, uu5Var6, e00Var2, uu5Var6);
                        tl8.P(e00Var, uu5Var6, sr9VarF8);
                        s8g.a(ttf.h(ttf.f(pr9Var, 0.5f), 12.0f), null, uu5Var6, 6, 2);
                        s8g.a(ttf.h(ttf.f(pr9Var, 0.8f), 28.0f), null, uu5Var6, 6, 2);
                        s8g.a(ttf.h(ttf.f(pr9Var, 0.6f), 12.0f), null, uu5Var6, 6, 2);
                        uu5Var6.r(true);
                        i4++;
                        i5 = 2;
                        f = 1.0f;
                    }
                    uu5Var6.r(false);
                    uu5Var6.r(true);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    s8g.b(120.0f, 6, uu5Var7);
                    s8g.a(ttf.h(ttf.f(leg.H0(pr9Var, 16.0f, 0.0f, 2), 0.7f), 24.0f), null, uu5Var7, 0, 2);
                    s8g.a(ttf.h(ttf.f(leg.H0(pr9Var, 16.0f, 0.0f, 2), 1.0f), 120.0f), s8g.b, uu5Var7, 48, 0);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    s8g.b(64.0f, 6, uu5Var8);
                    sr9 sr9VarH3 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
                    xhd xhdVarA3 = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var8, 0);
                    int iHashCode8 = Long.hashCode(uu5Var8.U);
                    scb scbVarM8 = uu5Var8.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var8, sr9VarH3);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, xhdVarA3);
                    tl8.P(akd.x, uu5Var8, scbVarM8);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode8));
                    tl8.K(uu5Var8);
                    tl8.P(akd.w, uu5Var8, sr9VarF9);
                    uu5Var8.i0(184315996);
                    for (int i6 = 0; i6 < 2; i6++) {
                        s8g.a(ttf.h(new xj7(1.0f, true), 72.0f), s8g.b, uu5Var8, 48, 0);
                    }
                    uu5Var8.r(false);
                    uu5Var8.r(true);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.streaming_services_empty_retry, uu5Var9), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var9, 0, 0, 262142);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.streaming_services_my_services, uu5Var10), leg.H0(pr9Var, 0.0f, 12.0f, 1), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var10.k(sl8.a)).b.h, uu5Var10, 0, 0, 131068);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.streaming_services_all, uu5Var11), leg.H0(pr9Var, 0.0f, 12.0f, 1), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var11.k(sl8.a)).b.h, uu5Var11, 0, 0, 131068);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.support_screen_restore, uu5Var12), null, ((pl8) uu5Var12.k(sl8.a)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var12, 0, 0, 262138);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 12:
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    String strD0 = ual.d0(R.string.privacy_policy, uu5Var13);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var13.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var13.k(zk4Var)).b.l, uu5Var13, 0, 0, 131066);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    String strD1 = ual.d0(R.string.terms_and_conditions, uu5Var14);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, null, ((pl8) uu5Var14.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var14.k(zk4Var2)).b.l, uu5Var14, 0, 0, 131066);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 14:
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.support_sheet_subscribe_manage, uu5Var15), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var15, 0, 0, 262142);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 15:
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.support_screen_lifetime_label, uu5Var16), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var16.k(sl8.a)).b.h, uu5Var16, 1572864, 0, 131006);
                    mhg.s(0, uu5Var16, null, ual.d0(R.string.support_screen_lifetime_badge, uu5Var16));
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
            case 16:
                uu5 uu5Var17 = (uu5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var17.Y(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.retry, uu5Var17), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var17, 0, 0, 262142);
                } else {
                    uu5Var17.b0();
                }
                return woiVar;
            case 17:
                uu5 uu5Var18 = (uu5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var18.Y(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.retry, uu5Var18), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var18, 0, 0, 262142);
                } else {
                    uu5Var18.b0();
                }
                return woiVar;
            case 18:
                uu5 uu5Var19 = (uu5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var19.Y(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    sr9 sr9VarF10 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC3 = tn1.c(xe8.y, false);
                    int iHashCode9 = Long.hashCode(uu5Var19.U);
                    scb scbVarM9 = uu5Var19.m();
                    sr9 sr9VarF11 = v7h.f0(uu5Var19, sr9VarF10);
                    u03.d.getClass();
                    uu5Var19.m0();
                    if (uu5Var19.T) {
                        uu5Var19.l(za7Var);
                    } else {
                        uu5Var19.w0();
                    }
                    tl8.P(akd.y, uu5Var19, wa9VarC3);
                    tl8.P(akd.x, uu5Var19, scbVarM9);
                    tl8.P(akd.z, uu5Var19, Integer.valueOf(iHashCode9));
                    tl8.K(uu5Var19);
                    tl8.P(akd.w, uu5Var19, sr9VarF11);
                    r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var19, 390, 58);
                    uu5Var19.r(true);
                } else {
                    uu5Var19.b0();
                }
                return woiVar;
            case 19:
                uu5 uu5Var20 = (uu5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var20.Y(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.add_to_history_button, uu5Var20), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var20.k(sl8.a)).b.m, uu5Var20, 1572864, 0, 131006);
                } else {
                    uu5Var20.b0();
                }
                return woiVar;
            case 20:
                uu5 uu5Var21 = (uu5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var21.Y(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.ok, uu5Var21), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var21, 0, 0, 262142);
                } else {
                    uu5Var21.b0();
                }
                return woiVar;
            case 21:
                uu5 uu5Var22 = (uu5) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var22.Y(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.cancel, uu5Var22), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var22, 0, 0, 262142);
                } else {
                    uu5Var22.b0();
                }
                return woiVar;
            case 22:
                uu5 uu5Var23 = (uu5) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var23.Y(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.ok, uu5Var23), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var23, 0, 0, 262142);
                } else {
                    uu5Var23.b0();
                }
                return woiVar;
            case 23:
                uu5 uu5Var24 = (uu5) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var24.Y(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.cancel, uu5Var24), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var24, 0, 0, 262142);
                } else {
                    uu5Var24.b0();
                }
                return woiVar;
            case 24:
                ab9 ab9Var = (ab9) obj;
                sa9 sa9Var = (sa9) obj2;
                ab9Var.getClass();
                sa9Var.getClass();
                int iN0 = ab9Var.N0(32.0f);
                lib libVarI = sa9Var.I(h63.j(iN0, 0, 2, ((g63) obj3).a));
                return ab9Var.a0(libVarI.q - iN0, libVarI.t, np4Var, new l5(libVarI, iN0, (byte) 5));
            case 25:
                ab9 ab9Var2 = (ab9) obj;
                sa9 sa9Var2 = (sa9) obj2;
                ab9Var2.getClass();
                sa9Var2.getClass();
                lib libVarI2 = sa9Var2.I(((g63) obj3).a);
                int iN1 = ab9Var2.N0(20.0f);
                int i7 = libVarI2.q;
                int i8 = libVarI2.t - iN1;
                return ab9Var2.a0(i7, i8 >= 0 ? i8 : 0, np4Var, new l5(libVarI2, iN1, (byte) 6));
            case 26:
                z9h z9hVar = (z9h) obj;
                uu5 uu5Var25 = (uu5) obj2;
                ((Integer) obj3).getClass();
                z9hVar.getClass();
                uu5Var25.i0(-1189214654);
                int iOrdinal = z9hVar.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.stats_tab_all_time;
                } else if (iOrdinal == 1) {
                    i = R.string.stats_tab_monthly;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    i = R.string.stats_tab_yearly;
                }
                String strD2 = ual.d0(i, uu5Var25);
                uu5Var25.r(false);
                return strD2;
            case 27:
                lv1 lv1Var = (lv1) obj;
                uu5 uu5Var26 = (uu5) obj2;
                ((Integer) obj3).getClass();
                lv1Var.getClass();
                uu5Var26.i0(-264756589);
                int iOrdinal2 = lv1Var.ordinal();
                if (iOrdinal2 == 0) {
                    i2 = R.string.released;
                } else if (iOrdinal2 == 1) {
                    i2 = R.string.upcoming;
                } else {
                    if (iOrdinal2 != 2) {
                        qp3.c();
                        return null;
                    }
                    i2 = R.string.premieres;
                }
                String strD3 = ual.d0(i2, uu5Var26);
                uu5Var26.r(false);
                return strD3;
            case 28:
                return a(obj, obj2, obj3);
            default:
                Throwable th = (Throwable) obj3;
                ((gq6) obj).getClass();
                ((ip6) obj2).getClass();
                th.getClass();
                al0 al0Var = rp6.a;
                Throwable thP = lt4.P(th);
                return Boolean.valueOf(((thP instanceof sp6) || (thP instanceof p43) || (thP instanceof SocketTimeoutException) || (th instanceof CancellationException)) ? false : true);
        }
    }
}
