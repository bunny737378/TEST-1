package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b6 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ b6(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        za7 za7Var;
        int i;
        int i2;
        int i3;
        int i4;
        uu5 uu5Var;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        byte b2 = 3;
        byte b3 = 6;
        byte b4 = 2;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj5 = this.u;
        Object obj6 = this.t;
        byte b5 = 1;
        switch (b) {
            case 0:
                do7 do7Var = (do7) obj6;
                e4a e4aVar = (e4a) obj5;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var2.d(cf4Var.q) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var2.b0();
                } else if (((j6) e4aVar.getValue()).b && ((j6) e4aVar.getValue()).a.isEmpty()) {
                    uu5Var2.i0(358553352);
                    sr9 sr9VarF0 = leg.F0(leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, cf4Var.q, 0.0f, 0.0f, 13), 32.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    String strD0 = ual.d0(R.string.usage_unavailable, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 0, 0, 130042);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(359036394);
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    s1b s1bVar = new s1b(16.0f, cf4Var.q + 8.0f + 0.0f, 16.0f, 24.0f);
                    ee0 ee0Var = new ee0(8.0f, true, new ds());
                    boolean zG = uu5Var2.g(e4aVar);
                    Object objT = uu5Var2.T();
                    if (zG || objT == jy1Var) {
                        objT = new d6(e4aVar, (byte) 0);
                        uu5Var2.t0(objT);
                    }
                    gk7.b(sr9VarD, do7Var, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var2, 24582, 0, 1000);
                    uu5Var2.r(false);
                }
                return woiVar;
            case 1:
                ued uedVar = (ued) obj6;
                hoe hoeVar = (hoe) obj5;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((w04) obj).getClass();
                ((String) obj2).getClass();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                    gq4.u(uedVar, ((vh0) hoeVar).F, uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 2:
                sr9 sr9Var = (sr9) obj6;
                e4a e4aVar2 = (e4a) obj5;
                dw4 dw4Var = (dw4) obj2;
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                dw4Var.getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var4.e(dw4Var.ordinal()) ? 32 : 16;
                }
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    int iOrdinal = dw4Var.ordinal();
                    if (iOrdinal == 0) {
                        uu5Var4.i0(1273606657);
                        qw4.b(0, uu5Var4, sr9Var);
                        uu5Var4.r(false);
                    } else if (iOrdinal == 1) {
                        uu5Var4.i0(1273609771);
                        boolean zG2 = uu5Var4.g(e4aVar2);
                        Object objT2 = uu5Var4.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new l94(e4aVar2, (byte) 17);
                            uu5Var4.t0(objT2);
                        }
                        qw4.c((et5) objT2, sr9Var, uu5Var4, 0);
                        uu5Var4.r(false);
                    } else {
                        if (iOrdinal != 2) {
                            throw q8k.g(1273604940, uu5Var4, false);
                        }
                        uu5Var4.i0(1273613672);
                        ayc.k(uu5Var4, ttf.f(pr9Var, 1.0f));
                        uu5Var4.r(false);
                    }
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 3:
                ued uedVar2 = (ued) obj6;
                gt5[] gt5VarArr = (gt5[]) obj5;
                int iIntValue4 = ((Integer) obj).intValue();
                Integer num = (Integer) obj2;
                int iIntValue5 = num.intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                int i5 = (iIntValue6 & 6) == 0 ? iIntValue6 | (uu5Var5.e(iIntValue4) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i5 |= uu5Var5.e(iIntValue5) ? 32 : 16;
                }
                int i6 = i5;
                if (uu5Var5.Y(i6 & 1, (i6 & 147) != 146)) {
                    ted.b(uedVar2, (String) gt5VarArr[iIntValue4 % gt5VarArr.length].j(num), null, null, 0, false, 0, uu5Var5, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 4:
                v2 v2Var = (v2) obj6;
                ut5 ut5Var = (ut5) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= uu5Var6.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var6.Y(iIntValue7 & 1, (iIntValue7 & 145) != 144)) {
                    uu5Var6.b0();
                } else if (zBooleanValue) {
                    uu5Var6.i0(-1093820010);
                    wj7.b(0, uu5Var6);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(-1093736527);
                    ee0 ee0Var2 = new ee0(12.0f, true, new ds());
                    boolean zI = uu5Var6.i(v2Var) | uu5Var6.g(ut5Var);
                    Object objT3 = uu5Var6.T();
                    if (zI || objT3 == jy1Var) {
                        objT3 = new fu6((Object) v2Var, (Object) ut5Var, (byte) 18);
                        uu5Var6.t0(objT3);
                    }
                    gk7.d(null, null, null, ee0Var2, null, null, false, null, null, (gt5) objT3, uu5Var6, 24576, 0, 1007);
                    uu5Var6.r(false);
                }
                return woiVar;
            case 5:
                Map map = (Map) obj6;
                ArrayList arrayList = (ArrayList) obj5;
                Integer num2 = (Integer) obj2;
                int iIntValue8 = num2.intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue9 = ((Integer) obj4).intValue();
                ((rl7) obj).getClass();
                if ((iIntValue9 & 48) == 0) {
                    iIntValue9 |= uu5Var7.e(iIntValue8) ? 32 : 16;
                }
                if (uu5Var7.Y(iIntValue9 & 1, (iIntValue9 & 145) != 144)) {
                    ut5 ut5Var2 = (ut5) map.get(num2);
                    if (ut5Var2 != null) {
                        uu5Var7.i0(-686673818);
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarH = ttf.h(ttf.t(pr9Var2, 110.0f), 165.0f);
                        rg1 rg1Var = xe8.u;
                        wa9 wa9VarC2 = tn1.c(rg1Var, false);
                        int iHashCode2 = Long.hashCode(uu5Var7.U);
                        scb scbVarM2 = uu5Var7.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var7, sr9VarH);
                        u03.d.getClass();
                        uu5Var7.m0();
                        boolean z = uu5Var7.T;
                        za7 za7Var2 = ci7.l0;
                        if (z) {
                            uu5Var7.l(za7Var2);
                        } else {
                            uu5Var7.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var7, wa9VarC2);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var7, scbVarM2);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var7, numValueOf);
                        tl8.K(uu5Var7);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var7, sr9VarF2);
                        ck7.o(0, uu5Var7, (String) arrayList.get(iIntValue8));
                        sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
                        wa9 wa9VarC3 = tn1.c(xe8.w, false);
                        int iHashCode3 = Long.hashCode(uu5Var7.U);
                        scb scbVarM3 = uu5Var7.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var7, sr9VarD2);
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            za7Var = za7Var2;
                            uu5Var7.l(za7Var);
                        } else {
                            za7Var = za7Var2;
                            uu5Var7.w0();
                        }
                        tl8.P(e00Var, uu5Var7, wa9VarC3);
                        tl8.P(e00Var2, uu5Var7, scbVarM3);
                        tb2.x(iHashCode3, uu5Var7, e00Var3, uu5Var7);
                        tl8.P(e00Var4, uu5Var7, sr9VarF3);
                        sr9 sr9VarG = tl8.G(leg.J0(pr9Var2, 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, 1);
                        wa9 wa9VarC4 = tn1.c(rg1Var, false);
                        int iHashCode4 = Long.hashCode(uu5Var7.U);
                        scb scbVarM4 = uu5Var7.m();
                        sr9 sr9VarF4 = v7h.f0(uu5Var7, sr9VarG);
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            uu5Var7.l(za7Var);
                        } else {
                            uu5Var7.w0();
                        }
                        tl8.P(e00Var, uu5Var7, wa9VarC4);
                        tl8.P(e00Var2, uu5Var7, scbVarM4);
                        tb2.x(iHashCode4, uu5Var7, e00Var3, uu5Var7);
                        tl8.P(e00Var4, uu5Var7, sr9VarF4);
                        ut5Var2.p(uu5Var7, 0);
                        uu5Var7.r(true);
                        uu5Var7.r(true);
                        uu5Var7.r(true);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(-686065970);
                        ck7.o(0, uu5Var7, (String) arrayList.get(iIntValue8));
                        uu5Var7.r(false);
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 6:
                ws3 ws3Var = (ws3) obj6;
                gt5 gt5Var = (gt5) obj5;
                et5 et5Var = (et5) obj2;
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var.getClass();
                if ((iIntValue10 & 48) == 0) {
                    iIntValue10 |= uu5Var8.i(et5Var) ? 32 : 16;
                }
                if (uu5Var8.Y(iIntValue10 & 1, (iIntValue10 & 145) != 144)) {
                    for (ws3 ws3Var2 : ws3.x) {
                        String strD1 = a7e.D0(ws3Var2, uu5Var8);
                        int iOrdinal2 = ws3Var2.ordinal();
                        if (iOrdinal2 == 0) {
                            i = 1528885896;
                            i2 = R.string.settings_watch_date_current_time_desc;
                        } else if (iOrdinal2 == 1) {
                            i = 1528889123;
                            i2 = R.string.settings_watch_date_release_desc;
                        } else {
                            if (iOrdinal2 != 2) {
                                throw q8k.g(1528884534, uu5Var8, false);
                            }
                            i = 1528892127;
                            i2 = R.string.settings_watch_date_ask_desc;
                        }
                        String strL = cg5.l(uu5Var8, i, i2, uu5Var8, false);
                        boolean z2 = ws3Var == ws3Var2;
                        boolean zG3 = uu5Var8.g(gt5Var) | uu5Var8.e(ws3Var2.ordinal()) | ((iIntValue10 & 112) == 32);
                        Object objT4 = uu5Var8.T();
                        if (zG3 || objT4 == jy1Var) {
                            objT4 = new etd((Object) gt5Var, (Object) ws3Var2, et5Var, (byte) 7);
                            uu5Var8.t0(objT4);
                        }
                        a7e.T(0, 16, (et5) objT4, uu5Var8, null, strD1, strL, z2);
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 7:
                v4c v4cVar = (v4c) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                et5 et5Var2 = (et5) obj2;
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var2.getClass();
                if ((iIntValue11 & 48) == 0) {
                    iIntValue11 |= uu5Var9.i(et5Var2) ? 32 : 16;
                }
                if (uu5Var9.Y(iIntValue11 & 1, (iIntValue11 & 145) != 144)) {
                    for (v4c v4cVar2 : v4c.w) {
                        String strH0 = a7e.H0(v4cVar2, uu5Var9);
                        boolean z3 = v4cVar == v4cVar2;
                        int iOrdinal3 = v4cVar2.ordinal();
                        if (iOrdinal3 == 0) {
                            i3 = -1385096060;
                            i4 = R.string.settings_track_progress_last_watched_summary;
                        } else {
                            if (iOrdinal3 != 1) {
                                throw q8k.g(-1385097744, uu5Var9, false);
                            }
                            i3 = -1385092290;
                            i4 = R.string.settings_track_progress_oldest_summary;
                        }
                        String strL2 = cg5.l(uu5Var9, i3, i4, uu5Var9, false);
                        boolean zG4 = uu5Var9.g(gt5Var2) | uu5Var9.e(v4cVar2.ordinal()) | ((iIntValue11 & 112) == 32);
                        Object objT5 = uu5Var9.T();
                        if (zG4 || objT5 == jy1Var) {
                            objT5 = new etd((Object) gt5Var2, (Object) v4cVar2, et5Var2, b2);
                            uu5Var9.t0(objT5);
                        }
                        a7e.T(0, 16, (et5) objT5, uu5Var9, null, strH0, strL2, z3);
                    }
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 8:
                kb0 kb0Var = (kb0) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                et5 et5Var3 = (et5) obj2;
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue12 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var3.getClass();
                if ((iIntValue12 & 48) == 0) {
                    iIntValue12 |= uu5Var10.i(et5Var3) ? 32 : 16;
                }
                if (uu5Var10.Y(iIntValue12 & 1, (iIntValue12 & 145) != 144)) {
                    for (kb0 kb0Var2 : kb0.z) {
                        String strC0 = a7e.C0(kb0Var2, uu5Var10);
                        boolean z4 = kb0Var == kb0Var2;
                        boolean zG5 = uu5Var10.g(gt5Var3) | uu5Var10.e(kb0Var2.ordinal()) | ((iIntValue12 & 112) == 32);
                        Object objT6 = uu5Var10.T();
                        if (zG5 || objT6 == jy1Var) {
                            objT6 = new etd((Object) gt5Var3, (Object) kb0Var2, et5Var3, b3);
                            uu5Var10.t0(objT6);
                        }
                        a7e.T(0, 24, (et5) objT6, uu5Var10, null, strC0, null, z4);
                    }
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 9:
                j7a j7aVar = (j7a) obj6;
                gt5 gt5Var4 = (gt5) obj5;
                et5 et5Var4 = (et5) obj2;
                uu5 uu5Var11 = (uu5) obj3;
                int iIntValue13 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var4.getClass();
                if ((iIntValue13 & 48) == 0) {
                    iIntValue13 |= uu5Var11.i(et5Var4) ? 32 : 16;
                }
                if (uu5Var11.Y(iIntValue13 & 1, (iIntValue13 & 145) != 144)) {
                    for (j7a j7aVar2 : j7a.x) {
                        String strG0 = a7e.G0(j7aVar2, uu5Var11);
                        boolean z5 = j7aVar == j7aVar2;
                        boolean zG6 = uu5Var11.g(gt5Var4) | uu5Var11.e(j7aVar2.ordinal()) | ((iIntValue13 & 112) == 32);
                        Object objT7 = uu5Var11.T();
                        if (zG6 || objT7 == jy1Var) {
                            objT7 = new etd((Object) gt5Var4, (Object) j7aVar2, et5Var4, b4);
                            uu5Var11.t0(objT7);
                        }
                        a7e.T(0, 24, (et5) objT7, uu5Var11, null, strG0, null, z5);
                    }
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 10:
                lw3 lw3Var = (lw3) obj6;
                gt5 gt5Var5 = (gt5) obj5;
                et5 et5Var5 = (et5) obj2;
                uu5 uu5Var12 = (uu5) obj3;
                int iIntValue14 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var5.getClass();
                if ((iIntValue14 & 48) == 0) {
                    iIntValue14 |= uu5Var12.i(et5Var5) ? 32 : 16;
                }
                if (uu5Var12.Y(iIntValue14 & 1, (iIntValue14 & 145) != 144)) {
                    for (lw3 lw3Var2 : lw3.v) {
                        String strE0 = a7e.E0(lw3Var2, uu5Var12);
                        boolean z6 = lw3Var == lw3Var2;
                        boolean zG7 = uu5Var12.g(gt5Var5) | uu5Var12.e(lw3Var2.ordinal()) | ((iIntValue14 & 112) == 32);
                        Object objT8 = uu5Var12.T();
                        if (zG7 || objT8 == jy1Var) {
                            objT8 = new etd((Object) gt5Var5, (Object) lw3Var2, et5Var5, (byte) 5);
                            uu5Var12.t0(objT8);
                        }
                        a7e.T(0, 24, (et5) objT8, uu5Var12, null, strE0, null, z6);
                    }
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 11:
                nx4 nx4Var = (nx4) obj6;
                gt5 gt5Var6 = (gt5) obj5;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var13 = (uu5) obj3;
                int iIntValue15 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue15 & 48) == 0) {
                    iIntValue15 |= uu5Var13.h(zBooleanValue2) ? 32 : 16;
                }
                if (!uu5Var13.Y(iIntValue15 & 1, (iIntValue15 & 145) != 144)) {
                    uu5Var13.b0();
                } else if (zBooleanValue2) {
                    uu5Var13.i0(-1495939957);
                    tn1.a(0, uu5Var13, v76.w(b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(ttf.f(pr9Var, 1.0f), 76.0f)), wl2.c(0.5f, ((pl8) uu5Var13.k(sl8.a)).a.r), qt.e));
                    uu5Var13.r(false);
                } else {
                    uu5Var13.i0(-1495583736);
                    if (nx4Var == null) {
                        uu5Var13.i0(-1495583737);
                        uu5Var13.r(false);
                        uu5Var = uu5Var13;
                    } else {
                        uu5Var13.i0(-1495583736);
                        String strD2 = ual.d0(R.string.next_episode, uu5Var13);
                        boolean zG8 = uu5Var13.g(gt5Var6) | uu5Var13.i(nx4Var);
                        Object objT9 = uu5Var13.T();
                        if (zG8 || objT9 == jy1Var) {
                            objT9 = new qxd(gt5Var6, nx4Var, (byte) 3);
                            uu5Var13.t0(objT9);
                        }
                        c6e.a(strD2, nx4Var, (et5) objT9, ttf.f(pr9Var, 1.0f), uu5Var13, 3072);
                        uu5Var = uu5Var13;
                        uu5Var.r(false);
                    }
                    uu5Var.r(false);
                }
                return woiVar;
            case 12:
                List list = (List) obj6;
                l8g l8gVar = (l8g) obj5;
                int iIntValue16 = ((Integer) obj).intValue();
                sr9 sr9Var2 = (sr9) obj2;
                uu5 uu5Var14 = (uu5) obj3;
                int iIntValue17 = ((Integer) obj4).intValue();
                sr9Var2.getClass();
                int i7 = (iIntValue17 & 6) == 0 ? iIntValue17 | (uu5Var14.e(iIntValue16) ? 4 : 2) : iIntValue17;
                if ((iIntValue17 & 48) == 0) {
                    i7 |= uu5Var14.g(sr9Var2) ? 32 : 16;
                }
                int i8 = i7;
                if (uu5Var14.Y(i8 & 1, (i8 & 147) != 146)) {
                    a7e.J((mgb) list.get(iIntValue16), l8gVar, sr9Var2, uu5Var14, (i8 << 3) & 896);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                t8g t8gVar = (t8g) obj6;
                gt5 gt5Var7 = (gt5) obj5;
                e9g e9gVar = (e9g) obj;
                sr9 sr9Var3 = (sr9) obj2;
                uu5 uu5Var15 = (uu5) obj3;
                int iIntValue18 = ((Integer) obj4).intValue();
                e9gVar.getClass();
                sr9Var3.getClass();
                int i9 = (iIntValue18 & 6) == 0 ? iIntValue18 | (uu5Var15.g(e9gVar) ? 4 : 2) : iIntValue18;
                if ((iIntValue18 & 48) == 0) {
                    i9 |= uu5Var15.g(sr9Var3) ? 32 : 16;
                }
                int i10 = i9;
                if (uu5Var15.Y(i10 & 1, (i10 & 147) != 146)) {
                    h9g.l(e9gVar, t8gVar, gt5Var7, sr9Var3, uu5Var15, ((i10 << 6) & 7168) | (i10 & 14), 0);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            default:
                v2 v2Var2 = (v2) obj6;
                gt5 gt5Var8 = (gt5) obj5;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var16 = (uu5) obj3;
                int iIntValue19 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue19 & 48) == 0) {
                    iIntValue19 |= uu5Var16.h(zBooleanValue3) ? 32 : 16;
                }
                if (!uu5Var16.Y(iIntValue19 & 1, (iIntValue19 & 145) != 144)) {
                    uu5Var16.b0();
                } else if (zBooleanValue3) {
                    uu5Var16.i0(-1569502252);
                    ee0 ee0Var3 = new ee0(12.0f, true, new ds());
                    Object objT10 = uu5Var16.T();
                    if (objT10 == jy1Var) {
                        objT10 = new ryi(b5);
                        uu5Var16.t0(objT10);
                    }
                    gk7.d(null, null, null, ee0Var3, null, null, false, null, null, (gt5) objT10, uu5Var16, 12582912, 6, 879);
                    uu5Var16.r(false);
                } else {
                    uu5Var16.i0(-1569231095);
                    ee0 ee0Var4 = new ee0(12.0f, true, new ds());
                    boolean zI2 = uu5Var16.i(v2Var2) | uu5Var16.g(gt5Var8);
                    Object objT11 = uu5Var16.T();
                    if (zI2 || objT11 == jy1Var) {
                        objT11 = new xw5(v2Var2, gt5Var8, b5);
                        uu5Var16.t0(objT11);
                    }
                    gk7.d(null, null, null, ee0Var4, null, null, false, null, null, (gt5) objT11, uu5Var16, 0, 0, 1007);
                    uu5Var16.r(false);
                }
                return woiVar;
        }
    }
}
