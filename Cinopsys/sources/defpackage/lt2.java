package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lt2 implements vt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ lt2(kpi kpiVar, wch wchVar, boolean z, boolean z2, gt5 gt5Var) {
        this.v = kpiVar;
        this.w = wchVar;
        this.t = z;
        this.u = z2;
        this.x = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        uu5 uu5Var2;
        byte b = this.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj4 = this.v;
        Object obj5 = this.x;
        boolean z = this.u;
        Object obj6 = this.w;
        boolean z2 = this.t;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                e4a e4aVar = (e4a) obj4;
                final nu2 nu2Var = (nu2) obj5;
                e4a e4aVar2 = (e4a) obj6;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    if (z2) {
                        uu5Var3.i0(-1100807848);
                        Object objT = uu5Var3.T();
                        if (objT == jy1Var) {
                            objT = new kt2(e4aVar, (byte) 2);
                            uu5Var3.t0(objT);
                        }
                        ick.g((et5) objT, null, false, null, null, null, ul8.N(-755321985, new ut5() { // from class: mt2
                            @Override // defpackage.ut5
                            public final Object p(Object obj7, Object obj8) {
                                long j;
                                long j2;
                                byte b4 = b2;
                                woi woiVar2 = woi.a;
                                nu2 nu2Var2 = nu2Var;
                                switch (b4) {
                                    case 0:
                                        uu5 uu5Var4 = (uu5) obj7;
                                        int iIntValue2 = ((Integer) obj8).intValue();
                                        if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            uu5Var4.b0();
                                        } else {
                                            jw6 jw6VarB = cs4.v;
                                            if (jw6VarB == null) {
                                                iw6 iw6Var = new iw6("Outlined.FilterList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                                h1g h1gVar = new h1g(-72057594037927936L);
                                                q6b q6bVar = new q6b();
                                                q6bVar.j(10.0f, 18.0f);
                                                q6bVar.g(4.0f);
                                                q6bVar.o(-2.0f);
                                                q6bVar.g(-4.0f);
                                                q6bVar.o(2.0f);
                                                q6bVar.c();
                                                q6bVar.j(3.0f, 6.0f);
                                                q6bVar.o(2.0f);
                                                q6bVar.g(18.0f);
                                                cg5.x(q6bVar, 21.0f, 6.0f, 3.0f, 6.0f);
                                                cg5.B(q6bVar, 6.0f, 13.0f, 12.0f, -2.0f);
                                                ee6.o(q6bVar, 6.0f, 11.0f, 2.0f);
                                                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                                                jw6VarB = iw6Var.b();
                                                cs4.v = jw6VarB;
                                            }
                                            jw6 jw6Var = jw6VarB;
                                            String strD0 = ual.d0(R.string.comment_source_filter, uu5Var4);
                                            if (nu2Var2.j != br2.q) {
                                                uu5Var4.i0(-463271438);
                                                j = ((pl8) uu5Var4.k(sl8.a)).a.a;
                                                uu5Var4.r(false);
                                            } else {
                                                uu5Var4.i0(-463153328);
                                                j = ((pl8) uu5Var4.k(sl8.a)).a.q;
                                                uu5Var4.r(false);
                                            }
                                            rs6.a(jw6Var, strD0, null, j, uu5Var4, 0, 4);
                                        }
                                        break;
                                    default:
                                        uu5 uu5Var5 = (uu5) obj7;
                                        int iIntValue3 = ((Integer) obj8).intValue();
                                        if (!uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                            uu5Var5.b0();
                                        } else {
                                            jw6 jw6VarN = as4.N();
                                            String strD1 = ual.d0(R.string.comment_language_filter, uu5Var5);
                                            if (nu2Var2.f != null) {
                                                uu5Var5.i0(-1698805943);
                                                j2 = ((pl8) uu5Var5.k(sl8.a)).a.a;
                                                uu5Var5.r(false);
                                            } else {
                                                uu5Var5.i0(-1698687833);
                                                j2 = ((pl8) uu5Var5.k(sl8.a)).a.q;
                                                uu5Var5.r(false);
                                            }
                                            rs6.a(jw6VarN, strD1, null, j2, uu5Var5, 0, 4);
                                        }
                                        break;
                                }
                                return woiVar2;
                            }
                        }, uu5Var3), uu5Var3, 1572870, 62);
                        uu5Var = uu5Var3;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var3;
                        uu5Var.i0(-1100114006);
                        uu5Var.r(false);
                    }
                    if (!z) {
                        uu5Var.i0(-1099371990);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1100049495);
                        Object objT2 = uu5Var.T();
                        if (objT2 == jy1Var) {
                            objT2 = new kt2(e4aVar2, (byte) 3);
                            uu5Var.t0(objT2);
                        }
                        ick.g((et5) objT2, null, false, null, null, null, ul8.N(1967286248, new ut5() { // from class: mt2
                            @Override // defpackage.ut5
                            public final Object p(Object obj7, Object obj8) {
                                long j;
                                long j2;
                                byte b4 = b3;
                                woi woiVar2 = woi.a;
                                nu2 nu2Var2 = nu2Var;
                                switch (b4) {
                                    case 0:
                                        uu5 uu5Var4 = (uu5) obj7;
                                        int iIntValue2 = ((Integer) obj8).intValue();
                                        if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                            uu5Var4.b0();
                                        } else {
                                            jw6 jw6VarB = cs4.v;
                                            if (jw6VarB == null) {
                                                iw6 iw6Var = new iw6("Outlined.FilterList", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                                h1g h1gVar = new h1g(-72057594037927936L);
                                                q6b q6bVar = new q6b();
                                                q6bVar.j(10.0f, 18.0f);
                                                q6bVar.g(4.0f);
                                                q6bVar.o(-2.0f);
                                                q6bVar.g(-4.0f);
                                                q6bVar.o(2.0f);
                                                q6bVar.c();
                                                q6bVar.j(3.0f, 6.0f);
                                                q6bVar.o(2.0f);
                                                q6bVar.g(18.0f);
                                                cg5.x(q6bVar, 21.0f, 6.0f, 3.0f, 6.0f);
                                                cg5.B(q6bVar, 6.0f, 13.0f, 12.0f, -2.0f);
                                                ee6.o(q6bVar, 6.0f, 11.0f, 2.0f);
                                                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                                                jw6VarB = iw6Var.b();
                                                cs4.v = jw6VarB;
                                            }
                                            jw6 jw6Var = jw6VarB;
                                            String strD0 = ual.d0(R.string.comment_source_filter, uu5Var4);
                                            if (nu2Var2.j != br2.q) {
                                                uu5Var4.i0(-463271438);
                                                j = ((pl8) uu5Var4.k(sl8.a)).a.a;
                                                uu5Var4.r(false);
                                            } else {
                                                uu5Var4.i0(-463153328);
                                                j = ((pl8) uu5Var4.k(sl8.a)).a.q;
                                                uu5Var4.r(false);
                                            }
                                            rs6.a(jw6Var, strD0, null, j, uu5Var4, 0, 4);
                                        }
                                        break;
                                    default:
                                        uu5 uu5Var5 = (uu5) obj7;
                                        int iIntValue3 = ((Integer) obj8).intValue();
                                        if (!uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                            uu5Var5.b0();
                                        } else {
                                            jw6 jw6VarN = as4.N();
                                            String strD1 = ual.d0(R.string.comment_language_filter, uu5Var5);
                                            if (nu2Var2.f != null) {
                                                uu5Var5.i0(-1698805943);
                                                j2 = ((pl8) uu5Var5.k(sl8.a)).a.a;
                                                uu5Var5.r(false);
                                            } else {
                                                uu5Var5.i0(-1698687833);
                                                j2 = ((pl8) uu5Var5.k(sl8.a)).a.q;
                                                uu5Var5.r(false);
                                            }
                                            rs6.a(jw6VarN, strD1, null, j2, uu5Var5, 0, 4);
                                        }
                                        break;
                                }
                                return woiVar2;
                            }
                        }, uu5Var), uu5Var, 1572870, 62);
                        uu5Var.r(false);
                    }
                }
                break;
            case 1:
                kpi kpiVar = (kpi) obj4;
                wch wchVar = (wch) obj6;
                gt5 gt5Var = (gt5) obj5;
                rl7 rl7Var = (rl7) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                rl7Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var4.g(rl7Var) ? 4 : 2;
                }
                if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var4.b0();
                } else {
                    jpi.c(kpiVar, null, 0.0f, uu5Var4, 0, 6);
                    h6e.T(wchVar, null, 0.0f, null, uu5Var4, 0, 14);
                    syd.p(0, gt5Var, uu5Var4, syd.F(rl7Var, z2), z);
                }
                break;
            default:
                et5 et5Var = (et5) obj6;
                et5 et5Var2 = (et5) obj5;
                e4a e4aVar3 = (e4a) obj4;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var5.b0();
                } else {
                    if (z2) {
                        uu5Var5.i0(-1025667161);
                        cz2 cz2Var = wpa.r0;
                        boolean zG = uu5Var5.g(et5Var);
                        Object objT3 = uu5Var5.T();
                        if (zG || objT3 == jy1Var) {
                            objT3 = new pa0(et5Var, e4aVar3, (byte) 27);
                            uu5Var5.t0(objT3);
                        }
                        o7g.o(cz2Var, (et5) objT3, null, wpa.s0, null, false, null, null, uu5Var5, 3078, 500);
                        uu5Var2 = uu5Var5;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var5;
                        uu5Var2.i0(-1025179934);
                        uu5Var2.r(false);
                    }
                    if (!z) {
                        uu5Var2.i0(-1024278206);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(521121157);
                        cz2 cz2Var2 = wpa.t0;
                        boolean zG2 = uu5Var2.g(et5Var2);
                        Object objT4 = uu5Var2.T();
                        if (zG2 || objT4 == jy1Var) {
                            objT4 = new pa0(et5Var2, e4aVar3, (byte) 28);
                            uu5Var2.t0(objT4);
                        }
                        o7g.o(cz2Var2, (et5) objT4, null, wpa.u0, null, false, null, null, uu5Var2, 3078, 500);
                        uu5Var2.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lt2(boolean z, et5 et5Var, boolean z2, et5 et5Var2, e4a e4aVar) {
        this.t = z;
        this.w = et5Var;
        this.u = z2;
        this.x = et5Var2;
        this.v = e4aVar;
    }

    public /* synthetic */ lt2(boolean z, boolean z2, e4a e4aVar, nu2 nu2Var, e4a e4aVar2) {
        this.t = z;
        this.u = z2;
        this.v = e4aVar;
        this.x = nu2Var;
        this.w = e4aVar2;
    }
}
