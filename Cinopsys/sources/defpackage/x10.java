package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x10 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;

    public /* synthetic */ x10(byte b, int i, boolean z) {
        this.q = b;
        this.t = z;
    }

    private final Object a(Object obj, Object obj2) {
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            if (this.t) {
                uu5Var.i0(-1505948410);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1506302058);
                rs6.a(hoe.H(), null, h8e.k(tl8.G(pr9Var, 0.0f, 1.0f, 1), 0.3f), -72057594037927936L, uu5Var, 3504, 0);
                uu5Var.r(false);
            }
            rs6.a(hoe.H(), ual.d0(R.string.back, uu5Var), null, ((pl8) uu5Var.k(sl8.a)).a.o, uu5Var, 0, 4);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2) {
        jw6 jw6VarE;
        int i;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            if (this.t) {
                jw6VarE = hoe.I();
                i = R.string.sort_seasons_descending;
            } else {
                jw6VarE = k2g.E();
                i = R.string.sort_seasons_ascending;
            }
            rs6.a(jw6VarE, ual.d0(i, uu5Var), ttf.p(pr9.q, 18.0f), wl2.c(0.6f, ((pl8) uu5Var.k(sl8.a)).a.q), uu5Var, 384, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2) {
        long j;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            jw6 jw6VarO = dq4.o();
            String strD0 = ual.d0(R.string.smart_list_filter_title, uu5Var);
            if (this.t) {
                uu5Var.i0(-108004459);
                j = ((pl8) uu5Var.k(sl8.a)).a.a;
            } else {
                uu5Var.i0(-108003467);
                j = ((wl2) uu5Var.k(a73.a)).a;
            }
            uu5Var.r(false);
            rs6.a(jw6VarO, strD0, null, j, uu5Var, 0, 4);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        jw6 jw6VarB;
        long jC;
        jw6 jw6VarV;
        int i;
        long j;
        jw6 jw6VarE;
        int i2;
        jw6 jw6VarI0;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        sr9 sr9VarP = pr9.q;
        boolean z = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    v76.d(Boolean.valueOf(z), null, ayc.o0(200, 0, null, 6), "rewatchIconCrossfade", d77.h, uu5Var, 28032, 2);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    if (z) {
                        jw6VarB = nal.o();
                    } else {
                        jw6VarB = k2g.i;
                        if (jw6VarB == null) {
                            iw6 iw6Var = new iw6("Outlined.BookmarkBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            h1g h1gVar = new h1g(-72057594037927936L);
                            q6b q6bVarE = cg5.e(17.0f, 3.0f, 7.0f, 3.0f);
                            q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            q6bVarE.o(16.0f);
                            q6bVarE.i(7.0f, -3.0f);
                            q6bVarE.i(7.0f, 3.0f);
                            q6bVarE.h(19.0f, 5.0f);
                            q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                            q6bVarE.c();
                            q6bVarE.j(17.0f, 18.0f);
                            q6bVarE.i(-5.0f, -2.18f);
                            q6bVarE.h(7.0f, 18.0f);
                            tb2.C(q6bVarE, 7.0f, 5.0f, 10.0f, 13.0f);
                            iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                            jw6VarB = iw6Var.b();
                            k2g.i = jw6VarB;
                        }
                    }
                    m20.b(jw6VarB, ((wl2) uu5Var2.k(a73.a)).a, null, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else if (z) {
                    uu5Var3.i0(-1254439427);
                    m26.d(ual.d0(R.string.backups_title, uu5Var3), leg.J0(pr9.q, 8.0f, 0.0f, 0.0f, 0.0f, 14), t5h.a(((pl8) uu5Var3.k(sl8.a)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), null, uu5Var3, 48, 8);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1254064823);
                    r4h.b(ual.d0(R.string.backups_title, uu5Var3), null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.g, uu5Var3, 1572864, 0, 131006);
                    uu5Var3.r(false);
                }
                return woiVar;
            case 3:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    jw6 jw6VarF = wj7.F();
                    String strD0 = ual.d0(R.string.more_options, uu5Var4);
                    if (z) {
                        sr9VarP = ttf.p(sr9VarP, 18.0f);
                    }
                    rs6.a(jw6VarF, strD0, sr9VarP, ((pl8) uu5Var4.k(sl8.a)).a.s, uu5Var4, 0, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    jw6 jw6VarB2 = z6e.a;
                    if (jw6VarB2 == null) {
                        iw6 iw6Var2 = new iw6("AutoMirrored.Filled.Send", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new x6b(2.01f, 21.0f));
                        arrayList.add(new w6b(23.0f, 12.0f));
                        arrayList.add(new w6b(2.01f, 3.0f));
                        arrayList.add(new w6b(2.0f, 10.0f));
                        arrayList.add(new e7b(15.0f, 2.0f));
                        arrayList.add(new e7b(-15.0f, 2.0f));
                        arrayList.add(t6b.c);
                        iw6.a(iw6Var2, arrayList, 0, h1gVar2);
                        jw6VarB2 = iw6Var2.b();
                        z6e.a = jw6VarB2;
                    }
                    String strD1 = ual.d0(R.string.post, uu5Var5);
                    sr9 sr9VarP2 = ttf.p(sr9VarP, 18.0f);
                    if (z) {
                        uu5Var5.i0(-1083739791);
                        jC = ((pl8) uu5Var5.k(sl8.a)).a.b;
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(-1083627106);
                        jC = wl2.c(0.5f, ((pl8) uu5Var5.k(sl8.a)).a.b);
                        uu5Var5.r(false);
                    }
                    rs6.a(jw6VarB2, strD1, sr9VarP2, jC, uu5Var5, 0, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.b0();
                } else if (z) {
                    uu5Var6.i0(-1988419740);
                    m26.d(ual.d0(R.string.content_types_title, uu5Var6), leg.J0(pr9.q, 8.0f, 0.0f, 0.0f, 0.0f, 14), t5h.a(((pl8) uu5Var6.k(sl8.a)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), null, uu5Var6, 48, 8);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(-1988012648);
                    r4h.b(ual.d0(R.string.content_types_title, uu5Var6), null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(sl8.a)).b.g, uu5Var6, 1572864, 0, 131006);
                    uu5Var6.r(false);
                }
                return woiVar;
            case 6:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var7.b0();
                } else if (z) {
                    uu5Var7.i0(762142903);
                    m26.d(ual.d0(R.string.calendar, uu5Var7), leg.J0(pr9.q, 8.0f, 0.0f, 0.0f, 0.0f, 14), t5h.a((t5h) uu5Var7.k(r4h.a), 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211), null, uu5Var7, 48, 8);
                    uu5Var7.r(false);
                } else {
                    uu5Var7.i0(762566890);
                    r4h.b(ual.d0(R.string.calendar, uu5Var7), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var7, 1572864, 0, 262078);
                    uu5Var7.r(false);
                }
                return woiVar;
            case 7:
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var8.b0();
                } else if (z) {
                    uu5Var8.i0(92645988);
                    rs6.a(ez1.t(), null, null, ((hc2) uu5Var8.k(p6h.g)).i, uu5Var8, 48, 4);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.i0(92776808);
                    ayc.k(uu5Var8, ttf.p(sr9VarP, 24.0f));
                    uu5Var8.r(false);
                }
                return woiVar;
            case 8:
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uu5Var9.b0();
                } else if (z) {
                    uu5Var9.i0(19181900);
                    m26.d(ual.d0(R.string.follow_requests, uu5Var9), leg.J0(pr9.q, 8.0f, 0.0f, 0.0f, 0.0f, 14), null, null, uu5Var9, 48, 12);
                    uu5Var9.r(false);
                } else {
                    uu5Var9.i0(19419701);
                    r4h.b(ual.d0(R.string.follow_requests, uu5Var9), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var9, 0, 0, 262142);
                    uu5Var9.r(false);
                }
                return woiVar;
            case 9:
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    r4h.b(ual.d0(z ? R.string.list_progress_hide : R.string.list_progress_show, uu5Var10), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var10, 0, 0, 262142);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    if (z) {
                        jw6VarV = zsk.I();
                        i = R.string.memories_reel_play;
                    } else {
                        jw6VarV = p7b.V();
                        i = R.string.memories_reel_pause;
                    }
                    rs6.a(jw6VarV, ual.d0(i, uu5Var11), ttf.p(sr9VarP, 16.0f), ((pl8) uu5Var11.k(sl8.a)).a.s, uu5Var11, 384, 0);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                ((Integer) obj2).getClass();
                xg7.e(nal.K(1), (uu5) obj, z);
                return woiVar;
            case 12:
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    r4h.b(ual.d0(z ? R.string.profile_unblock : R.string.profile_block, uu5Var12), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var12, 0, 0, 262142);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                n7b.g(nal.K(1), (uu5) obj, z);
                return woiVar;
            case 14:
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var13.U);
                    scb scbVarM = uu5Var13.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var13, sr9VarP);
                    u03.d.getClass();
                    uu5Var13.m0();
                    if (uu5Var13.T) {
                        uu5Var13.l(za7Var);
                    } else {
                        uu5Var13.w0();
                    }
                    tl8.P(akd.y, uu5Var13, wa9VarC);
                    tl8.P(akd.x, uu5Var13, scbVarM);
                    tl8.P(akd.z, uu5Var13, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var13);
                    tl8.P(akd.w, uu5Var13, sr9VarF0);
                    uu5Var13.i0(1103733254);
                    rs6.a(ual.K(), null, tl8.F(sr9VarP, 0.0f, 1.0f), wl2.c(0.4f, -72057594037927936L), uu5Var13, 432, 0);
                    uu5Var13.r(false);
                    jw6 jw6VarK = ual.K();
                    String strD2 = ual.d0(R.string.calendar_filters, uu5Var13);
                    zk4 zk4Var = sl8.a;
                    rs6.a(jw6VarK, strD2, null, ((pl8) uu5Var13.k(zk4Var)).a.s, uu5Var13, 0, 4);
                    if (z) {
                        uu5Var13.i0(1104250520);
                        tn1.a(0, uu5Var13, v76.w(ttf.p(yn1.a.a(sr9VarP, xe8.w), 8.0f), ((pl8) uu5Var13.k(zk4Var)).a.a, khd.a));
                        uu5Var13.r(false);
                    } else {
                        uu5Var13.i0(1104503263);
                        uu5Var13.r(false);
                    }
                    uu5Var13.r(true);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 15:
                uu5 uu5Var14 = (uu5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (!uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    uu5Var14.b0();
                } else if (z) {
                    uu5Var14.i0(-773600008);
                    m26.d(ual.d0(R.string.ratings, uu5Var14), leg.J0(pr9.q, 8.0f, 0.0f, 0.0f, 0.0f, 14), null, null, uu5Var14, 48, 12);
                    uu5Var14.r(false);
                } else {
                    uu5Var14.i0(-773387658);
                    r4h.b(ual.d0(R.string.ratings, uu5Var14), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var14, 0, 0, 262142);
                    uu5Var14.r(false);
                }
                return woiVar;
            case 16:
                uu5 uu5Var15 = (uu5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    wa9 wa9VarC2 = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var15.U);
                    scb scbVarM2 = uu5Var15.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var15, sr9VarP);
                    u03.d.getClass();
                    uu5Var15.m0();
                    if (uu5Var15.T) {
                        uu5Var15.l(za7Var);
                    } else {
                        uu5Var15.w0();
                    }
                    tl8.P(akd.y, uu5Var15, wa9VarC2);
                    tl8.P(akd.x, uu5Var15, scbVarM2);
                    tl8.P(akd.z, uu5Var15, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var15);
                    tl8.P(akd.w, uu5Var15, sr9VarF1);
                    if (z) {
                        uu5Var15.i0(1028754312);
                        uu5Var15.r(false);
                    } else {
                        uu5Var15.i0(1028262280);
                        rs6.a(hoe.H(), null, h8e.k(tl8.G(sr9VarP, 0.0f, 1.0f, 1), 0.3f), -72057594037927936L, uu5Var15, 3504, 0);
                        uu5Var15.r(false);
                    }
                    rs6.a(hoe.H(), ual.d0(R.string.back, uu5Var15), null, ((pl8) uu5Var15.k(sl8.a)).a.o, uu5Var15, 0, 4);
                    uu5Var15.r(true);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 17:
                uu5 uu5Var16 = (uu5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (!uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    uu5Var16.b0();
                } else if (z) {
                    uu5Var16.i0(-188797132);
                    m26.d(ual.d0(R.string.reorder_actions_title, uu5Var16), leg.J0(pr9.q, 8.0f, 0.0f, 0.0f, 0.0f, 14), t5h.a(((pl8) uu5Var16.k(sl8.a)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), null, uu5Var16, 48, 8);
                    uu5Var16.r(false);
                } else {
                    uu5Var16.i0(-188415584);
                    r4h.b(ual.d0(R.string.reorder_actions_title, uu5Var16), null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var16.k(sl8.a)).b.g, uu5Var16, 1572864, 0, 131006);
                    uu5Var16.r(false);
                }
                return woiVar;
            case 18:
                uu5 uu5Var17 = (uu5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (uu5Var17.Y(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    jw6 jw6VarO = dq4.o();
                    String strD3 = ual.d0(R.string.smart_list_filter_title, uu5Var17);
                    if (z) {
                        uu5Var17.i0(1493215541);
                        j = ((pl8) uu5Var17.k(sl8.a)).a.a;
                    } else {
                        uu5Var17.i0(1493216533);
                        j = ((wl2) uu5Var17.k(a73.a)).a;
                    }
                    uu5Var17.r(false);
                    rs6.a(jw6VarO, strD3, null, j, uu5Var17, 0, 4);
                } else {
                    uu5Var17.b0();
                }
                return woiVar;
            case 19:
                uu5 uu5Var18 = (uu5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (uu5Var18.Y(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    if (z) {
                        jw6VarE = hoe.I();
                        i2 = R.string.sort_episodes_descending;
                    } else {
                        jw6VarE = k2g.E();
                        i2 = R.string.sort_episodes_ascending;
                    }
                    rs6.a(jw6VarE, ual.d0(i2, uu5Var18), ttf.p(sr9VarP, 18.0f), wl2.c(0.6f, ((pl8) uu5Var18.k(sl8.a)).a.q), uu5Var18, 384, 0);
                } else {
                    uu5Var18.b0();
                }
                return woiVar;
            case 20:
                uu5 uu5Var19 = (uu5) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                if (uu5Var19.Y(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    if (z) {
                        jw6VarI0 = jz1.c;
                        if (jw6VarI0 == null) {
                            iw6 iw6Var3 = new iw6("Outlined.Deselect", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            h1g h1gVar3 = new h1g(-72057594037927936L);
                            q6b q6bVar = new q6b();
                            q6bVar.j(3.0f, 13.0f);
                            q6bVar.g(2.0f);
                            q6bVar.o(-2.0f);
                            q6bVar.f(3.0f);
                            q6bVar.n(13.0f);
                            q6bVar.c();
                            q6bVar.j(7.0f, 21.0f);
                            q6bVar.g(2.0f);
                            q6bVar.o(-2.0f);
                            q6bVar.f(7.0f);
                            q6bVar.n(21.0f);
                            q6bVar.c();
                            cg5.B(q6bVar, 13.0f, 3.0f, -2.0f, 2.0f);
                            q6bVar.g(2.0f);
                            q6bVar.n(3.0f);
                            q6bVar.c();
                            q6bVar.j(19.0f, 3.0f);
                            q6bVar.o(2.0f);
                            q6bVar.g(2.0f);
                            q6bVar.d(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
                            q6bVar.c();
                            q6bVar.j(5.0f, 21.0f);
                            q6bVar.o(-2.0f);
                            q6bVar.f(3.0f);
                            q6bVar.d(3.0f, 20.1f, 3.9f, 21.0f, 5.0f, 21.0f);
                            q6bVar.c();
                            q6bVar.j(3.0f, 17.0f);
                            q6bVar.g(2.0f);
                            q6bVar.o(-2.0f);
                            q6bVar.f(3.0f);
                            q6bVar.n(17.0f);
                            q6bVar.c();
                            q6bVar.j(11.0f, 21.0f);
                            q6bVar.g(2.0f);
                            q6bVar.o(-2.0f);
                            q6bVar.g(-2.0f);
                            q6bVar.n(21.0f);
                            q6bVar.c();
                            cg5.B(q6bVar, 19.0f, 13.0f, 2.0f, -2.0f);
                            q6bVar.g(-2.0f);
                            q6bVar.n(13.0f);
                            q6bVar.c();
                            q6bVar.j(19.0f, 9.0f);
                            q6bVar.g(2.0f);
                            q6bVar.n(7.0f);
                            q6bVar.g(-2.0f);
                            q6bVar.n(9.0f);
                            q6bVar.c();
                            q6bVar.j(15.0f, 5.0f);
                            q6bVar.g(2.0f);
                            q6bVar.n(3.0f);
                            q6bVar.g(-2.0f);
                            q6bVar.n(5.0f);
                            q6bVar.c();
                            q6bVar.j(7.83f, 5.0f);
                            q6bVar.h(7.0f, 4.17f);
                            q6bVar.n(3.0f);
                            q6bVar.g(2.0f);
                            q6bVar.o(2.0f);
                            q6bVar.f(7.83f);
                            q6bVar.c();
                            q6bVar.j(19.83f, 17.0f);
                            q6bVar.h(19.0f, 16.17f);
                            q6bVar.n(15.0f);
                            q6bVar.g(2.0f);
                            q6bVar.o(2.0f);
                            q6bVar.f(19.83f);
                            q6bVar.c();
                            q6bVar.j(21.19f, 21.19f);
                            q6bVar.h(2.81f, 2.81f);
                            q6bVar.h(1.39f, 4.22f);
                            q6bVar.h(4.17f, 7.0f);
                            q6bVar.f(3.0f);
                            q6bVar.o(2.0f);
                            q6bVar.g(2.0f);
                            q6bVar.n(7.83f);
                            q6bVar.i(2.0f, 2.0f);
                            q6bVar.n(17.0f);
                            q6bVar.g(7.17f);
                            q6bVar.i(2.0f, 2.0f);
                            q6bVar.f(15.0f);
                            q6bVar.o(2.0f);
                            q6bVar.g(2.0f);
                            q6bVar.o(-1.17f);
                            bvc.t(q6bVar, 2.78f, 2.78f, 21.19f, 21.19f);
                            q6bVar.j(9.0f, 15.0f);
                            q6bVar.o(-3.17f);
                            q6bVar.h(12.17f, 15.0f);
                            q6bVar.f(9.0f);
                            q6bVar.c();
                            q6bVar.j(15.0f, 12.17f);
                            q6bVar.n(9.0f);
                            q6bVar.g(-3.17f);
                            q6bVar.i(-2.0f, -2.0f);
                            q6bVar.f(17.0f);
                            q6bVar.o(7.17f);
                            q6bVar.h(15.0f, 12.17f);
                            q6bVar.c();
                            iw6.a(iw6Var3, q6bVar.a, 0, h1gVar3);
                            jw6VarI0 = iw6Var3.b();
                            jz1.c = jw6VarI0;
                        }
                    } else {
                        jw6VarI0 = h6e.i0();
                    }
                    rs6.a(jw6VarI0, ual.d0(z ? R.string.cd_deselect_all : R.string.cd_select_all, uu5Var19), null, 0L, uu5Var19, 0, 12);
                } else {
                    uu5Var19.b0();
                }
                return woiVar;
            case 21:
                ((Integer) obj2).getClass();
                o2e.l(nal.K(1), (uu5) obj, z);
                return woiVar;
            case 22:
                uu5 uu5Var20 = (uu5) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                if (uu5Var20.Y(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    x5e.a.b(3072, null, uu5Var20, z);
                } else {
                    uu5Var20.b0();
                }
                return woiVar;
            case 23:
                return a(obj, obj2);
            case 24:
                uu5 uu5Var21 = (uu5) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                if (uu5Var21.Y(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    hoe.s(this.t, null, null, false, null, uu5Var21, 48, 124);
                } else {
                    uu5Var21.b0();
                }
                return woiVar;
            case 25:
                return c(obj, obj2);
            case 26:
                return e(obj, obj2);
            case 27:
                uu5 uu5Var22 = (uu5) obj;
                int iIntValue22 = ((Integer) obj2).intValue();
                if (uu5Var22.Y(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    qkg.l(0, uu5Var22, z);
                } else {
                    uu5Var22.b0();
                }
                return woiVar;
            case 28:
                ((Integer) obj2).getClass();
                qkg.l(nal.K(1), (uu5) obj, z);
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                qkg.d(nal.K(1), (uu5) obj, z);
                return woiVar;
        }
    }

    public /* synthetic */ x10(byte b, boolean z) {
        this.q = b;
        this.t = z;
    }
}
