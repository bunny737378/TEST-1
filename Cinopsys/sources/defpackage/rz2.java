package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rz2 implements vt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ rz2(byte b) {
        this.q = b;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        mge mgeVar = (mge) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        mgeVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar) ? 4 : 2;
        }
        byte b = 0;
        boolean z = true;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            q6h q6hVar = mgeVar.a.j;
            if ((iIntValue & 14) != 4 && ((iIntValue & 8) == 0 || !uu5Var.i(mgeVar))) {
                z = false;
            }
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new wz2(mgeVar, b);
                uu5Var.t0(objT);
            }
            a7e.q0(q6hVar, (gt5) objT, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        mge mgeVar = (mge) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        mgeVar.getClass();
        lhe lheVar = mgeVar.a;
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar) ? 4 : 2;
        }
        boolean z = true;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            int i = iIntValue;
            i4 i4Var = lheVar.k;
            int i2 = i & 14;
            boolean z2 = i2 == 4 || ((i & 8) != 0 && uu5Var.i(mgeVar));
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new wz2(mgeVar, (byte) 29);
                uu5Var.t0(objT);
            }
            gt5 gt5Var = (gt5) objT;
            boolean z3 = lheVar.l;
            wv0 wv0Var = lheVar.d0;
            v2 v2Var = lheVar.n;
            tdb tdbVar = lheVar.m;
            boolean z4 = i2 == 4 || ((i & 8) != 0 && uu5Var.i(mgeVar));
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new yz2(mgeVar, (byte) 0);
                uu5Var.t0(objT2);
            }
            gt5 gt5Var2 = (gt5) objT2;
            boolean z5 = i2 == 4 || ((i & 8) != 0 && uu5Var.i(mgeVar));
            Object objT3 = uu5Var.T();
            if (z5 || objT3 == jy1Var) {
                objT3 = new f6(mgeVar, (byte) 15);
                uu5Var.t0(objT3);
            }
            ut5 ut5Var = (ut5) objT3;
            if (i2 != 4 && ((i & 8) == 0 || !uu5Var.i(mgeVar))) {
                z = false;
            }
            Object objT4 = uu5Var.T();
            if (z || objT4 == jy1Var) {
                objT4 = new xz2(mgeVar, (byte) 3);
                uu5Var.t0(objT4);
            }
            a7e.a(i4Var, gt5Var, z3, wv0Var, v2Var, tdbVar, gt5Var2, ut5Var, (et5) objT4, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        int i;
        int i2;
        mge mgeVar = (mge) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        mgeVar.getClass();
        lhe lheVar = mgeVar.a;
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar) ? 4 : 2;
        }
        boolean z = false;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            jw6 jw6VarB = dq4.c;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarJ = b3.j(12.0f, 21.35f, -1.45f, -1.32f);
                q6bVarJ.d(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
                q6bVarJ.d(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
                q6bVarJ.e(1.74f, 0.0f, 3.41f, 0.81f, 4.5f, 2.09f);
                q6bVarJ.d(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
                q6bVarJ.d(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
                q6bVarJ.e(0.0f, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
                q6bVarJ.h(12.0f, 21.35f);
                q6bVarJ.c();
                iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                dq4.c = jw6VarB;
            }
            boolean z2 = lheVar.n0;
            boolean z3 = lheVar.m0;
            if (z2) {
                i = R.string.settings_active_supporter;
            } else {
                i = z3 ? R.string.settings_support_development_thanks_title : R.string.settings_support_development;
            }
            String strD0 = ual.d0(i, uu5Var);
            if (lheVar.n0) {
                i2 = R.string.settings_active_supporter_desc;
            } else {
                i2 = z3 ? R.string.settings_support_development_thanks : R.string.settings_support_development_desc;
            }
            String strD1 = ual.d0(i2, uu5Var);
            if ((iIntValue & 14) == 4 || ((iIntValue & 8) != 0 && uu5Var.i(mgeVar))) {
                z = true;
            }
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xz2(mgeVar, (byte) 1);
                uu5Var.t0(objT);
            }
            s6e.a(jw6VarB, strD0, strD1, (et5) objT, 0L, false, false, false, uu5Var, 0, 240);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    private final Object f(Object obj, Object obj2, Object obj3) {
        String strE0;
        int i;
        int i2;
        mge mgeVar = (mge) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        mgeVar.getClass();
        lhe lheVar = mgeVar.a;
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? uu5Var.g(mgeVar) : uu5Var.i(mgeVar) ? 4 : 2;
        }
        boolean z = true;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            jw6 jw6VarH = q6e.H();
            String strD0 = ual.d0(R.string.settings_force_sync, uu5Var);
            String str = lheVar.g0;
            int i3 = lheVar.e0;
            if (str != null) {
                uu5Var.i0(-1822343728);
                String str2 = lheVar.g0;
                str2.getClass();
                fce fceVar = lge.a;
                switch (str2) {
                    case "error_wetrakr_episode_date_unknown":
                        i = -356587449;
                        i2 = R.string.sync_error_wetrakr_episode_date_unknown;
                        break;
                    case "error_list_not_created":
                        i = -356594277;
                        i2 = R.string.sync_error_list_not_created;
                        break;
                    case "error_wetrakr_plan_limit":
                        i = -356580931;
                        i2 = R.string.sync_error_wetrakr_plan_limit;
                        break;
                    case "error_waiting_for_list_creation":
                        i = -356590917;
                        i2 = R.string.sync_error_waiting_for_list;
                        break;
                    case "error_wetrakr_waiting_for_play":
                        i = -356573949;
                        i2 = R.string.sync_error_wetrakr_waiting_for_play;
                        break;
                    case "error_wetrakr_waiting_for_tree":
                        i = -356577533;
                        i2 = R.string.sync_error_wetrakr_waiting_for_tree;
                        break;
                    case "error_wetrakr_refused":
                        i = -356584038;
                        i2 = R.string.sync_error_wetrakr_refused;
                        break;
                    default:
                        i = -356571630;
                        i2 = R.string.sync_error_generic;
                        break;
                }
                strE0 = ual.e0(R.string.settings_sync_blocked, new Object[]{cg5.l(uu5Var, i, i2, uu5Var, false), Integer.valueOf(lheVar.h0)}, uu5Var);
                uu5Var.r(false);
            } else if (i3 > 0) {
                uu5Var.i0(-1822333908);
                strE0 = ual.V(R.plurals.pending_items_plural, i3, new Object[]{Integer.valueOf(i3)}, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1822326030);
                strE0 = ual.e0(R.string.settings_force_sync_desc, new Object[]{mgeVar.d}, uu5Var);
                uu5Var.r(false);
            }
            if ((iIntValue & 14) != 4 && ((iIntValue & 8) == 0 || !uu5Var.i(mgeVar))) {
                z = false;
            }
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xz2(mgeVar, (byte) 4);
                uu5Var.t0(objT);
            }
            boolean z2 = lheVar.f0;
            s6e.a(jw6VarH, strD0, strE0, (et5) objT, 0L, !z2, z2, false, uu5Var, 0, 144);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        String strL;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        boolean z = false;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    r4h.b(ual.d0(R.string.go_back, uu5Var), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 0, 0, 262142);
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
                ((yhd) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.list_filter_clear, uu5Var3), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var3, 0, 0, 262142);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    jw6 jw6VarT = ez1.t();
                    zk4 zk4Var = sl8.a;
                    rs6.a(jw6VarT, null, leg.F0(v76.w(ttf.p(pr9Var, 20.0f), ((pl8) uu5Var4.k(zk4Var)).a.a, khd.a), 4.0f), ((pl8) uu5Var4.k(zk4Var)).a.b, uu5Var4, 48, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    sr9 sr9VarF0 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var5, sr9VarF0);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, wa9VarC);
                    tl8.P(akd.x, uu5Var5, scbVarM);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF1);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var5, 0, 63);
                    uu5Var5.r(true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    String strD0 = ual.d0(R.string.remove_rating, uu5Var6);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD0, null, ((pl8) uu5Var6.k(zk4Var2)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(zk4Var2)).b.n, uu5Var6, 0, 0, 131066);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.ratings, uu5Var7), leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(sl8.a)).b.g, uu5Var7, 1572912, 0, 131004);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.cancel, uu5Var8), null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var8.k(sl8.a)).b.m, uu5Var8, 1572864, 0, 131006);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.close, uu5Var9), null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(sl8.a)).b.m, uu5Var9, 1572864, 0, 131006);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.cancel, uu5Var10), null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var10.k(sl8.a)).b.m, uu5Var10, 1572864, 0, 131006);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.reset_to_default, uu5Var11), null, ((hc2) uu5Var11.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var11.k(sl8.a)).b.m, uu5Var11, 0, 0, 131066);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.reset_to_default, uu5Var12), null, ((hc2) uu5Var12.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var12.k(sl8.a)).b.m, uu5Var12, 0, 0, 131066);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 12:
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.reset_to_default, uu5Var13), null, ((hc2) uu5Var13.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var13.k(sl8.a)).b.m, uu5Var13, 0, 0, 131066);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.reset_to_default, uu5Var14), null, ((hc2) uu5Var14.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var14.k(sl8.a)).b.m, uu5Var14, 0, 0, 131066);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 14:
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.reset_to_default, uu5Var15), null, ((hc2) uu5Var15.k(p6h.g)).i, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var15.k(sl8.a)).b.m, uu5Var15, 0, 0, 131066);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 15:
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    sr9 sr9VarF2 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode2 = Long.hashCode(uu5Var16.U);
                    scb scbVarM2 = uu5Var16.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var16, sr9VarF2);
                    u03.d.getClass();
                    uu5Var16.m0();
                    if (uu5Var16.T) {
                        uu5Var16.l(za7Var);
                    } else {
                        uu5Var16.w0();
                    }
                    tl8.P(akd.y, uu5Var16, wa9VarC2);
                    tl8.P(akd.x, uu5Var16, scbVarM2);
                    tl8.P(akd.z, uu5Var16, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var16);
                    tl8.P(akd.w, uu5Var16, sr9VarF3);
                    r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var16, 390, 58);
                    uu5Var16.r(true);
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
                    r4h.b(ual.d0(R.string.clear_all, uu5Var18), null, ((pl8) uu5Var18.k(sl8.a)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var18, 0, 0, 262138);
                } else {
                    uu5Var18.b0();
                }
                return woiVar;
            case 18:
                uu5 uu5Var19 = (uu5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var19.Y(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    sr9 sr9VarF4 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC3 = tn1.c(xe8.y, false);
                    int iHashCode3 = Long.hashCode(uu5Var19.U);
                    scb scbVarM3 = uu5Var19.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var19, sr9VarF4);
                    u03.d.getClass();
                    uu5Var19.m0();
                    if (uu5Var19.T) {
                        uu5Var19.l(za7Var);
                    } else {
                        uu5Var19.w0();
                    }
                    tl8.P(akd.y, uu5Var19, wa9VarC3);
                    tl8.P(akd.x, uu5Var19, scbVarM3);
                    tl8.P(akd.z, uu5Var19, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var19);
                    tl8.P(akd.w, uu5Var19, sr9VarF5);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var19, 0, 63);
                    uu5Var19.r(true);
                } else {
                    uu5Var19.b0();
                }
                return woiVar;
            case 19:
                uu5 uu5Var20 = (uu5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var20.Y(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    sr9 sr9VarF6 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC4 = tn1.c(xe8.y, false);
                    int iHashCode4 = Long.hashCode(uu5Var20.U);
                    scb scbVarM4 = uu5Var20.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var20, sr9VarF6);
                    u03.d.getClass();
                    uu5Var20.m0();
                    if (uu5Var20.T) {
                        uu5Var20.l(za7Var);
                    } else {
                        uu5Var20.w0();
                    }
                    tl8.P(akd.y, uu5Var20, wa9VarC4);
                    tl8.P(akd.x, uu5Var20, scbVarM4);
                    tl8.P(akd.z, uu5Var20, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var20);
                    tl8.P(akd.w, uu5Var20, sr9VarF7);
                    r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var20, 390, 58);
                    uu5Var20.r(true);
                } else {
                    uu5Var20.b0();
                }
                return woiVar;
            case 20:
                uu5 uu5Var21 = (uu5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var21.Y(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    sr9 sr9VarF8 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                    wa9 wa9VarC5 = tn1.c(xe8.y, false);
                    int iHashCode5 = Long.hashCode(uu5Var21.U);
                    scb scbVarM5 = uu5Var21.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var21, sr9VarF8);
                    u03.d.getClass();
                    uu5Var21.m0();
                    if (uu5Var21.T) {
                        uu5Var21.l(za7Var);
                    } else {
                        uu5Var21.w0();
                    }
                    tl8.P(akd.y, uu5Var21, wa9VarC5);
                    tl8.P(akd.x, uu5Var21, scbVarM5);
                    tl8.P(akd.z, uu5Var21, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var21);
                    tl8.P(akd.w, uu5Var21, sr9VarF9);
                    r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var21, 390, 58);
                    uu5Var21.r(true);
                } else {
                    uu5Var21.b0();
                }
                return woiVar;
            case 21:
                uu5 uu5Var22 = (uu5) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var22.Y(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.not_now, uu5Var22), null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var22.k(sl8.a)).b.m, uu5Var22, 1572864, 0, 131006);
                } else {
                    uu5Var22.b0();
                }
                return woiVar;
            case 22:
                uu5 uu5Var23 = (uu5) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var23.Y(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    r4h.b(ual.d0(R.string.session_expired_reconnect, uu5Var23), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var23.k(sl8.a)).b.m, uu5Var23, 1572864, 0, 131006);
                } else {
                    uu5Var23.b0();
                }
                return woiVar;
            case 23:
                uu5 uu5Var24 = (uu5) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((dr6) obj).getClass();
                if (!uu5Var24.Y(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    uu5Var24.b0();
                }
                return woiVar;
            case 24:
                return a(obj, obj2, obj3);
            case 25:
                uu5 uu5Var25 = (uu5) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((mge) obj).getClass();
                if (!uu5Var25.Y(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    uu5Var25.b0();
                }
                return woiVar;
            case 26:
                return c(obj, obj2, obj3);
            case 27:
                return e(obj, obj2, obj3);
            case 28:
                return f(obj, obj2, obj3);
            default:
                mge mgeVar = (mge) obj;
                uu5 uu5Var26 = (uu5) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                mgeVar.getClass();
                if ((iIntValue26 & 6) == 0) {
                    iIntValue26 |= (iIntValue26 & 8) == 0 ? uu5Var26.g(mgeVar) : uu5Var26.i(mgeVar) ? 4 : 2;
                }
                if (uu5Var26.Y(iIntValue26 & 1, (iIntValue26 & 19) != 18)) {
                    q95 q95Var = mgeVar.a.v;
                    String str = q95Var.b;
                    ea8 ea8Var = q95Var.c;
                    if (str == null || ea8Var == null) {
                        strL = cg5.l(uu5Var26, -2045218654, R.string.settings_festive_desc, uu5Var26, false);
                    } else {
                        uu5Var26.i0(-2045348110);
                        gu3 gu3Var = gu3.a;
                        strL = ual.e0(R.string.settings_festive_desc_active, new Object[]{str, gu3.h(ea8Var, gu3.H())}, uu5Var26);
                        uu5Var26.r(false);
                    }
                    jw6 jw6VarB = yy1.a;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Outlined.Celebration", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVarJ = b3.j(2.0f, 22.0f, 14.0f, -5.0f);
                        cg5.x(q6bVarJ, 7.0f, 8.0f, 2.0f, 22.0f);
                        q6bVarJ.j(12.35f, 16.18f);
                        q6bVarJ.h(5.3f, 18.7f);
                        bvc.t(q6bVarJ, 2.52f, -7.05f, 12.35f, 16.18f);
                        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        q6b q6bVarJ2 = b3.j(14.53f, 12.53f, 5.59f, -5.59f);
                        q6bVarJ2.e(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
                        q6bVarJ2.i(0.59f, 0.59f);
                        q6bVarJ2.i(1.06f, -1.06f);
                        q6bVarJ2.i(-0.59f, -0.59f);
                        q6bVarJ2.e(-1.07f, -1.07f, -2.82f, -1.07f, -3.89f, 0.0f);
                        bvc.t(q6bVarJ2, -5.59f, 5.59f, 14.53f, 12.53f);
                        iw6.a(iw6Var, q6bVarJ2.a, 0, h1gVar2);
                        h1g h1gVar3 = new h1g(-72057594037927936L);
                        q6b q6bVarE = cg5.e(10.06f, 6.88f, 9.47f, 7.47f);
                        q6bVarE.i(1.06f, 1.06f);
                        q6bVarE.i(0.59f, -0.59f);
                        q6bVarE.e(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
                        q6bVarE.i(-0.59f, -0.59f);
                        q6bVarE.h(9.47f, 4.53f);
                        q6bVarE.i(0.59f, 0.59f);
                        q6bVarE.d(10.54f, 5.6f, 10.54f, 6.4f, 10.06f, 6.88f);
                        q6bVarE.c();
                        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar3);
                        h1g h1gVar4 = new h1g(-72057594037927936L);
                        q6b q6bVarJ3 = b3.j(17.06f, 11.88f, -1.59f, 1.59f);
                        q6bVarJ3.i(1.06f, 1.06f);
                        q6bVarJ3.i(1.59f, -1.59f);
                        q6bVarJ3.e(0.49f, -0.49f, 1.28f, -0.49f, 1.77f, 0.0f);
                        q6bVarJ3.i(1.61f, 1.61f);
                        q6bVarJ3.i(1.06f, -1.06f);
                        q6bVarJ3.i(-1.61f, -1.61f);
                        q6bVarJ3.d(19.87f, 10.81f, 18.13f, 10.81f, 17.06f, 11.88f);
                        q6bVarJ3.c();
                        iw6.a(iw6Var, q6bVarJ3.a, 0, h1gVar4);
                        h1g h1gVar5 = new h1g(-72057594037927936L);
                        q6b q6bVarJ4 = b3.j(15.06f, 5.88f, -3.59f, 3.59f);
                        q6bVarJ4.i(1.06f, 1.06f);
                        q6bVarJ4.i(3.59f, -3.59f);
                        q6bVarJ4.e(1.07f, -1.07f, 1.07f, -2.82f, 0.0f, -3.89f);
                        q6bVarJ4.i(-1.59f, -1.59f);
                        q6bVarJ4.i(-1.06f, 1.06f);
                        q6bVarJ4.i(1.59f, 1.59f);
                        q6bVarJ4.d(15.54f, 4.6f, 15.54f, 5.4f, 15.06f, 5.88f);
                        q6bVarJ4.c();
                        iw6.a(iw6Var, q6bVarJ4.a, 0, h1gVar5);
                        jw6VarB = iw6Var.b();
                        yy1.a = jw6VarB;
                    }
                    String strD1 = ual.d0(R.string.settings_festive_title, uu5Var26);
                    boolean z2 = q95Var.a;
                    if ((iIntValue26 & 14) == 4 || ((iIntValue26 & 8) != 0 && uu5Var26.i(mgeVar))) {
                        z = true;
                    }
                    Object objT = uu5Var26.T();
                    if (z || objT == a13.a) {
                        objT = new wz2(mgeVar, (byte) 28);
                        uu5Var26.t0(objT);
                    }
                    s6e.r(jw6VarB, strD1, strL, z2, (gt5) objT, false, uu5Var26, 0);
                } else {
                    uu5Var26.b0();
                }
                return woiVar;
        }
    }
}
