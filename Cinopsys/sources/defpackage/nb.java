package defpackage;

import android.content.Context;
import android.icu.text.CompactDecimalFormat;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nb implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ nb(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object a(Object obj, Object obj2, Object obj3) {
        pw7 pw7Var = (pw7) this.t;
        CompactDecimalFormat compactDecimalFormat = (CompactDecimalFormat) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((wi5) obj).getClass();
        int i = 0;
        int i2 = 1;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            ListIterator listIterator = pw7Var.listIterator(0);
            uu5 uu5Var2 = uu5Var;
            while (true) {
                ow7 ow7Var = (ow7) listIterator;
                if (!ow7Var.hasNext()) {
                    break;
                }
                k3b k3bVar = (k3b) ow7Var.next();
                int iIntValue2 = ((Number) k3bVar.q).intValue();
                int iIntValue3 = ((Number) k3bVar.t).intValue();
                sr9 sr9VarV = ttf.v(leg.H0(pr9.q, 0.0f, 8.0f, i2), 80.0f, 0.0f, 2);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, i);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarV);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, bo2VarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                String str = compactDecimalFormat.format(iIntValue3);
                str.getClass();
                egc egcVar = sl8.a;
                boolean z = i2;
                uu5 uu5Var3 = uu5Var2;
                r4h.b(str, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(egcVar)).b.h, uu5Var3, 0, 0, 131070);
                r4h.b(ual.d0(iIntValue2, uu5Var3), null, ((pl8) uu5Var3.k(egcVar)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(egcVar)).b.o, uu5Var3, 0, 0, 131066);
                uu5 uu5Var4 = uu5Var3;
                uu5Var4.r(z);
                compactDecimalFormat = compactDecimalFormat;
                i2 = z ? 1 : 0;
                i = i;
                listIterator = listIterator;
                uu5Var2 = uu5Var4;
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        e4a e4aVar = (e4a) this.t;
        ea4 ea4Var = (ea4) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        byte b = 1;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            s4c s4cVar = ((u94) e4aVar.getValue()).B;
            boolean zG = uu5Var.g(e4aVar) | uu5Var.i(ea4Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new d94(ea4Var, e4aVar, b);
                uu5Var.t0(objT);
            }
            aab.p(s4cVar, (et5) objT, null, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        String str = (String) this.t;
        ev6 ev6Var = (ev6) this.u;
        String str2 = (String) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(str2) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            fcb.k(str2, 88.0f, null, c17.a(str), ev6Var, uu5Var, (iIntValue & 14) | 48, 4);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        String str = (String) this.t;
        ut5 ut5Var = (ut5) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((u20) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pg1 pg1Var = xe8.H;
            sr9 sr9VarF0 = leg.F0(pr9.q, 32.0f);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, 0, 0, 130042);
            if (ut5Var == null) {
                uu5Var.i0(993079013);
            } else {
                uu5Var.i0(1278960796);
                ut5Var.p(uu5Var, 0);
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        int i;
        rxc rxcVar = (rxc) this.t;
        gt5 gt5Var = (gt5) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            for (rxc rxcVar2 : rxc.w) {
                int iOrdinal = rxcVar2.ordinal();
                if (iOrdinal == 0) {
                    i = R.string.chart_view_both;
                } else if (iOrdinal == 1) {
                    i = R.string.chart_view_grid;
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    i = R.string.chart_view_graph;
                }
                String strD0 = ual.d0(i, uu5Var);
                boolean z = rxcVar2 == rxcVar;
                boolean zG = uu5Var.g(gt5Var) | uu5Var.e(rxcVar2.ordinal());
                Object objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    objT = new m12(gt5Var, rxcVar2, (byte) 21);
                    uu5Var.t0(objT);
                }
                p7e.b(strD0, z, (et5) objT, null, false, null, null, null, uu5Var, 0, 248);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        jw6 jw6Var = (jw6) this.t;
        cy4 cy4Var = (cy4) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yhd) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            rs6.a(jw6Var, null, ttf.p(pr9Var, 20.0f), 0L, uu5Var, 48, 8);
            ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
            r4h.b(cy4Var.h, null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        ued uedVar = (ued) this.t;
        String[] strArr = (String[]) this.u;
        int iIntValue = ((Integer) obj).intValue();
        uu5 uu5Var = (uu5) obj2;
        int iIntValue2 = ((Integer) obj3).intValue();
        if ((iIntValue2 & 6) == 0) {
            iIntValue2 |= uu5Var.e(iIntValue) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
            ted.b(uedVar, strArr[iIntValue % strArr.length], null, null, 0, false, 0, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        zw5 zw5Var = (zw5) this.t;
        et5 et5Var = (et5) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((qo7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 8.0f, 1);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            if (zw5Var.f) {
                uu5Var.i0(-1010639743);
                rpe.y(et5Var, null, false, null, null, null, lyb.t, uu5Var, 805306368, 510);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1010516115);
                r4c.a(ttf.p(pr9Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var, 384, 58);
                uu5Var = uu5Var;
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object s(Object obj, Object obj2, Object obj3) {
        ea6 ea6Var = (ea6) this.t;
        wt5 wt5Var = (wt5) this.u;
        q1b q1bVar = (q1b) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        q1bVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(q1bVar) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            sr9 sr9VarL = n86.l(ttf.d(pr9.q, 1.0f), ea6Var, 0.0f, uu5Var);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarL);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            wt5Var.n(do2.a, new cf4(q1bVar.d()), uu5Var, 390);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object t(Object obj, Object obj2, Object obj3) {
        List list = (List) this.t;
        yz yzVar = (yz) this.u;
        ao1 ao1Var = (ao1) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ao1Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(ao1Var) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            float fC = (((((((ao1Var.c() - 32.0f) + 0.0f) / 3.0f) + 0.0f) * 1.5f) + 0.0f + 8.0f + 0.0f) * 4.0f) + 0.0f;
            boolean zI = uu5Var.i(yzVar) | uu5Var.d(fC);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new fw7(yzVar, fC, (byte) 0);
                uu5Var.t0(objT);
            }
            hw7.e(list, ick.Z(pr9.q, (gt5) objT), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        List<k3b> list;
        String str;
        uu5 uu5Var;
        String str2;
        String strV;
        switch (this.q) {
            case 0:
                cqc cqcVar = (cqc) this.t;
                nb1 nb1Var = (nb1) this.u;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                jy1 jy1Var = a13.a;
                ((u20) obj).getClass();
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    pr9 pr9Var = pr9.q;
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    za7 za7Var = ci7.l0;
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    float fB = ((w04) uu5Var2.k(x13.e)).b();
                    boolean z = !((hc2) uu5Var2.k(p6h.g)).l;
                    long jB = ((lp7) ((c9k) uu5Var2.k(x13.q))).b();
                    Object[] objArr = {cqcVar.b, Integer.valueOf(cqcVar.a), Float.valueOf(fB), Boolean.valueOf(z), new a57(jB)};
                    boolean zG = uu5Var2.g(cqcVar) | uu5Var2.d(fB) | uu5Var2.h(z) | uu5Var2.f(jB);
                    Object objT = uu5Var2.T();
                    if (zG || objT == jy1Var) {
                        sb sbVar = new sb(cqcVar, fB, z, jB, null);
                        uu5Var2.t0(sbVar);
                        objT = sbVar;
                    }
                    jn4.l(objArr, (ut5) objT, uu5Var2);
                    s1b s1bVarL = leg.L(2, 16.0f);
                    ee0 ee0Var = new ee0(8.0f, true, new ds());
                    qg1 qg1Var = xe8.D;
                    boolean zG2 = uu5Var2.g(cqcVar) | uu5Var2.g(nb1Var);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new z(cqcVar, nb1Var, (byte) 5);
                        uu5Var2.t0(objT2);
                    }
                    gk7.d(null, null, s1bVarL, ee0Var, qg1Var, null, false, null, null, (gt5) objT2, uu5Var2, 221568, 0, 971);
                    bvc.s(pr9Var, 20.0f, uu5Var2, true);
                } else {
                    uu5Var2.b0();
                }
                return woi.a;
            case 1:
                eh7 eh7Var = (eh7) this.t;
                cz2 cz2Var = (cz2) this.u;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ick.c(x13.j.a(eh7Var), cz2Var, uu5Var3, 8);
                } else {
                    uu5Var3.b0();
                }
                return woi.a;
            case 2:
                fn fnVar = (fn) this.t;
                List list2 = (List) this.u;
                ujc ujcVar = (ujc) obj;
                ((Integer) obj2).getClass();
                JSONObject jSONObject = (JSONObject) obj3;
                jSONObject.getClass();
                synchronized (fnVar) {
                    list = (List) fnVar.b.remove(list2);
                }
                if (list != null) {
                    for (k3b k3bVar : list) {
                        gt5 gt5Var = (gt5) k3bVar.q;
                        gt5 gt5Var2 = (gt5) k3bVar.t;
                        if (ujcVar != null) {
                            gt5Var2.j(ujcVar);
                        } else {
                            gt5Var.j(jSONObject);
                        }
                    }
                }
                return woi.a;
            case 3:
                ome omeVar = (ome) this.t;
                gt5 gt5Var3 = (gt5) this.u;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    for (kf0 kf0Var : kf0.v) {
                        int iOrdinal = kf0Var.ordinal();
                        if (iOrdinal == 0) {
                            str = omeVar.v;
                        } else if (iOrdinal == 1) {
                            str = omeVar.w;
                        } else {
                            if (iOrdinal != 2) {
                                qp3.c();
                                return null;
                            }
                            str = omeVar.x;
                        }
                        boolean z2 = str != null;
                        boolean zG3 = uu5Var4.g(gt5Var3) | uu5Var4.e(kf0Var.ordinal());
                        Object objT3 = uu5Var4.T();
                        if (zG3 || objT3 == a13.a) {
                            objT3 = new e5(gt5Var3, kf0Var, (byte) 15);
                            uu5Var4.t0(objT3);
                        }
                        h7e.g(z2, (et5) objT3, null, false, 0, null, null, ul8.N(-1854166985, new f6(kf0Var, (byte) 6), uu5Var4), uu5Var4, 100663296, 252);
                    }
                } else {
                    uu5Var4.b0();
                }
                return woi.a;
            case 4:
                e4a e4aVar = (e4a) this.t;
                tme tmeVar = (tme) this.u;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    boolean zG4 = uu5Var5.g(e4aVar) | uu5Var5.i(tmeVar);
                    Object objT4 = uu5Var5.T();
                    if (zG4 || objT4 == a13.a) {
                        objT4 = new qg0(tmeVar, e4aVar, (byte) 0);
                        uu5Var5.t0(objT4);
                    }
                    rpe.y((et5) objT4, null, false, null, null, null, pyk.h, uu5Var5, 805306368, 510);
                } else {
                    uu5Var5.b0();
                }
                return woi.a;
            case 5:
                wl2 wl2Var = (wl2) this.t;
                String str3 = (String) this.u;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    r4h.b(str3, null, 0L, null, 0L, null, wl2Var == null ? po5.y : po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(sl8.a)).b.m, uu5Var6, 0, 0, 131006);
                } else {
                    uu5Var6.b0();
                }
                return woi.a;
            case 6:
                String str4 = (String) this.t;
                cn2 cn2Var = (cn2) this.u;
                ut5 ut5Var = (ut5) obj;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ut5Var.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= uu5Var7.i(ut5Var) ? 4 : 2;
                }
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    rg1 rg1Var = xe8.x;
                    pr9 pr9Var2 = pr9.q;
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode2 = Long.hashCode(uu5Var7.U);
                    scb scbVarM2 = uu5Var7.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var7, pr9Var2);
                    u03.d.getClass();
                    et5 et5Var = ci7.l0;
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(et5Var);
                    } else {
                        uu5Var7.w0();
                    }
                    tl8.P(akd.y, uu5Var7, wa9VarC);
                    tl8.P(akd.x, uu5Var7, scbVarM2);
                    tl8.P(akd.z, uu5Var7, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var7);
                    tl8.P(akd.w, uu5Var7, sr9VarF1);
                    if (str4.length() == 0) {
                        uu5Var7.i0(-92708946);
                        r4h.b(ual.d0(R.string.share_card_screen_background_search, uu5Var7), null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var7.k(sl8.a)).b.k, uu5Var7, 0, 24960, 110586);
                        uu5 uu5Var8 = uu5Var7;
                        uu5Var8.r(false);
                        uu5Var = uu5Var8;
                    } else {
                        uu5 uu5Var9 = uu5Var7;
                        uu5Var9.i0(-92343084);
                        uu5Var9.r(false);
                        uu5Var = uu5Var9;
                    }
                    ut5Var.p(uu5Var, Integer.valueOf(iIntValue6 & 14));
                    uu5Var.r(true);
                } else {
                    uu5Var7.b0();
                }
                return woi.a;
            case 7:
                ti8 ti8Var = (ti8) this.t;
                Context context = (Context) this.u;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var10.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    boolean zI = uu5Var10.i(ti8Var) | uu5Var10.i(context);
                    Object objT5 = uu5Var10.T();
                    if (zI || objT5 == a13.a) {
                        objT5 = new s31(ti8Var, context, (byte) 1);
                        uu5Var10.t0(objT5);
                    }
                    ick.g((et5) objT5, null, false, null, null, null, d77.m, uu5Var10, 1572864, 62);
                } else {
                    uu5Var10.b0();
                }
                return woi.a;
            case 8:
                cz2 cz2Var2 = (cz2) this.t;
                di0 di0Var = (di0) this.u;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((ued) obj).getClass();
                if (uu5Var11.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    cz2Var2.g(di0Var, uu5Var11, 0);
                } else {
                    uu5Var11.b0();
                }
                return woi.a;
            case 9:
                sr9 sr9Var = (sr9) this.t;
                vt5 vt5Var = (vt5) this.u;
                ued uedVar = (ued) obj;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                uedVar.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= uu5Var12.g(uedVar) ? 4 : 2;
                }
                if (uu5Var12.Y(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    int i = iIntValue9 & 14;
                    gfd gfdVarC = hfd.c(hfd.b(uedVar, uu5Var12));
                    w04 w04Var = (w04) uu5Var12.k(x13.e);
                    e6h e6hVar = gfdVarC.a;
                    e6hVar.getClass();
                    bo2 bo2VarA2 = zn2.a(new ee0(w04Var.N(e6hVar.a), true, new ds()), xe8.G, uu5Var12, 0);
                    int iHashCode3 = Long.hashCode(uu5Var12.U);
                    scb scbVarM3 = uu5Var12.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var12, sr9Var);
                    u03.d.getClass();
                    za7 za7Var2 = ci7.l0;
                    uu5Var12.m0();
                    if (uu5Var12.T) {
                        uu5Var12.l(za7Var2);
                    } else {
                        uu5Var12.w0();
                    }
                    tl8.P(akd.y, uu5Var12, bo2VarA2);
                    tl8.P(akd.x, uu5Var12, scbVarM3);
                    tl8.P(akd.z, uu5Var12, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var12);
                    tl8.P(akd.w, uu5Var12, sr9VarF2);
                    vt5Var.g(uedVar, uu5Var12, Integer.valueOf(i));
                    uu5Var12.r(true);
                } else {
                    uu5Var12.b0();
                }
                return woi.a;
            case 10:
                mj1 mj1Var = (mj1) this.t;
                et5 et5Var2 = (et5) this.u;
                yhd yhdVar = (yhd) obj;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                yhdVar.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= uu5Var13.g(yhdVar) ? 4 : 2;
                }
                if (uu5Var13.Y(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    rpe.o(0, uu5Var13, mj1Var.b);
                    pr9 pr9Var3 = pr9.q;
                    ayc.k(uu5Var13, ttf.t(pr9Var3, 12.0f));
                    sr9 sr9VarB = yhdVar.b(1.0f, pr9Var3, true);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var13, 0);
                    int iHashCode4 = Long.hashCode(uu5Var13.U);
                    scb scbVarM4 = uu5Var13.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var13, sr9VarB);
                    u03.d.getClass();
                    za7 za7Var3 = ci7.l0;
                    uu5Var13.m0();
                    if (uu5Var13.T) {
                        uu5Var13.l(za7Var3);
                    } else {
                        uu5Var13.w0();
                    }
                    tl8.P(akd.y, uu5Var13, bo2VarA3);
                    tl8.P(akd.x, uu5Var13, scbVarM4);
                    tl8.P(akd.z, uu5Var13, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var13);
                    tl8.P(akd.w, uu5Var13, sr9VarF3);
                    r4h.b(mj1Var.b, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var13.k(sl8.a)).b.j, uu5Var13, 1572864, 24960, 110526);
                    rpe.p(mj1Var.c, ual.e0(R.string.blocked_ago, new Object[]{rpe.C(mj1Var.e, uu5Var13)}, uu5Var13), uu5Var13, 0);
                    uu5Var13.r(true);
                    rpe.y(et5Var2, null, false, null, null, null, dok.x, uu5Var13, 805306368, 510);
                } else {
                    uu5Var13.b0();
                }
                return woi.a;
            case 11:
                zb6 zb6Var = (zb6) this.t;
                et5 et5Var3 = (et5) this.u;
                yhd yhdVar2 = (yhd) obj;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                yhdVar2.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= uu5Var14.g(yhdVar2) ? 4 : 2;
                }
                if (uu5Var14.Y(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    pr9 pr9Var4 = pr9.q;
                    sr9 sr9VarB2 = yhdVar2.b(1.0f, pr9Var4, true);
                    be0 be0Var = jn4.c;
                    pg1 pg1Var = xe8.G;
                    bo2 bo2VarA4 = zn2.a(be0Var, pg1Var, uu5Var14, 0);
                    int iHashCode5 = Long.hashCode(uu5Var14.U);
                    scb scbVarM5 = uu5Var14.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var14, sr9VarB2);
                    u03.d.getClass();
                    za7 za7Var4 = ci7.l0;
                    uu5Var14.m0();
                    if (uu5Var14.T) {
                        uu5Var14.l(za7Var4);
                    } else {
                        uu5Var14.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var14, bo2VarA4);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var14, scbVarM5);
                    Integer numValueOf = Integer.valueOf(iHashCode5);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var14, numValueOf);
                    tl8.K(uu5Var14);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var14, sr9VarF4);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var14, 48);
                    int iHashCode6 = Long.hashCode(uu5Var14.U);
                    scb scbVarM6 = uu5Var14.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var14, pr9Var4);
                    uu5Var14.m0();
                    if (uu5Var14.T) {
                        uu5Var14.l(za7Var4);
                    } else {
                        uu5Var14.w0();
                    }
                    tl8.P(e00Var, uu5Var14, xhdVarA);
                    tl8.P(e00Var2, uu5Var14, scbVarM6);
                    tb2.x(iHashCode6, uu5Var14, e00Var3, uu5Var14);
                    tl8.P(e00Var4, uu5Var14, sr9VarF5);
                    rpe.o(0, uu5Var14, zb6Var.c);
                    xj7 xj7VarH = fk2.h(pr9Var4, 12.0f, uu5Var14, 1.0f, true);
                    bo2 bo2VarA5 = zn2.a(be0Var, pg1Var, uu5Var14, 0);
                    int iHashCode7 = Long.hashCode(uu5Var14.U);
                    scb scbVarM7 = uu5Var14.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var14, xj7VarH);
                    uu5Var14.m0();
                    if (uu5Var14.T) {
                        uu5Var14.l(za7Var4);
                    } else {
                        uu5Var14.w0();
                    }
                    tl8.P(e00Var, uu5Var14, bo2VarA5);
                    tl8.P(e00Var2, uu5Var14, scbVarM7);
                    tb2.x(iHashCode7, uu5Var14, e00Var3, uu5Var14);
                    tl8.P(e00Var4, uu5Var14, sr9VarF6);
                    String strL = zb6Var.c;
                    if (strL == null) {
                        strL = cg5.l(uu5Var14, -156508477, R.string.anonymous, uu5Var14, false);
                    } else {
                        uu5Var14.i0(-156509159);
                        uu5Var14.r(false);
                    }
                    String str5 = strL;
                    zk4 zk4Var = sl8.a;
                    r4h.b(str5, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var14.k(zk4Var)).b.j, uu5Var14, 1572864, 24960, 110526);
                    String str6 = zb6Var.b;
                    String str7 = zb6Var.e;
                    if (str7 == null) {
                        str7 = "";
                    }
                    rpe.p(str6, str7, uu5Var14, 0);
                    uu5Var14.r(true);
                    rpe.y(et5Var3, null, false, null, null, null, dok.y, uu5Var14, 805306368, 510);
                    uu5Var14.r(true);
                    if (xcg.X0(zb6Var.d)) {
                        uu5Var14.i0(1855132199);
                        uu5Var14.r(false);
                    } else {
                        uu5Var14.i0(1854906891);
                        r4h.b(zb6Var.d, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var14.k(zk4Var)).b.k, uu5Var14, 0, 24960, 110590);
                        uu5Var14.r(false);
                    }
                    r4h.b(ual.e0(R.string.hidden_ago, new Object[]{rpe.C(zb6Var.f, uu5Var14)}, uu5Var14), leg.J0(pr9Var4, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var14.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var14.k(zk4Var)).b.o, uu5Var14, 48, 0, 131064);
                    uu5Var14.r(true);
                } else {
                    uu5Var14.b0();
                }
                return woi.a;
            case 12:
                gt5 gt5Var4 = (gt5) this.t;
                final ut5 ut5Var2 = (ut5) this.u;
                ab9 ab9Var = (ab9) obj;
                sa9 sa9Var = (sa9) obj2;
                final g63 g63Var = (g63) obj3;
                ab9Var.getClass();
                sa9Var.getClass();
                final float fFloatValue = ((Number) gt5Var4.j(ab9Var)).floatValue();
                int iR = ul8.R(fFloatValue);
                final int i2 = iR < 1 ? 1 : iR;
                final int iN0 = ab9Var.N0(dm1.c);
                if (!((i2 >= 0) & (iN0 >= 0))) {
                    l17.a("width(" + i2 + ") and height(" + iN0 + ") must be >= 0");
                }
                final lib libVarI = sa9Var.I(h63.h(i2, i2, iN0, iN0));
                return ab9Var.a0(g63.h(g63Var.a), g63.g(g63Var.a), np4.q, new gt5() { // from class: rl1
                    @Override // defpackage.gt5
                    public final Object j(Object obj4) {
                        kib kibVar = (kib) obj4;
                        kibVar.getClass();
                        kib.m(kibVar, libVarI, ul8.R(((Number) ut5Var2.p(kibVar, Float.valueOf(fFloatValue))).floatValue() - (i2 / 2.0f)), (g63.g(g63Var.a) - iN0) / 2);
                        return woi.a;
                    }
                });
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                m7a m7aVar = (m7a) this.t;
                nf0 nf0Var = (nf0) this.u;
                dw6 dw6Var = (dw6) obj;
                dw6Var.getClass();
                m7aVar.f(new yt6(nf0Var.a, nf0Var.b, dw6Var, ((Integer) obj2).intValue(), nf0Var.d, (String) null, (String) obj3, 32));
                return woi.a;
            case 14:
                m7a m7aVar2 = (m7a) this.t;
                wzd wzdVar = (wzd) this.u;
                String str8 = (String) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                int iIntValue13 = ((Integer) obj3).intValue();
                str8.getClass();
                m7aVar2.f(new ot4(str8, iIntValue12, iIntValue13, ((tyd) wzdVar.A.q.getValue()).j));
                return woi.a;
            case 15:
                m7a m7aVar3 = (m7a) this.t;
                bze bzeVar = (bze) this.u;
                String str9 = (String) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                int iIntValue15 = ((Integer) obj3).intValue();
                str9.getClass();
                cte cteVar = ((nxe) bzeVar.X.q.getValue()).d;
                m7aVar3.f(new ot4(str9, iIntValue14, iIntValue15, cteVar != null ? cteVar.b : null));
                return woi.a;
            case 16:
                ry1 ry1Var = (ry1) this.t;
                et5 et5Var4 = (et5) this.u;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                String strL2 = "";
                ((u20) obj).getClass();
                if (uu5Var15.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    pr9 pr9Var5 = pr9.q;
                    bo2 bo2VarA6 = zn2.a(jn4.c, xe8.G, uu5Var15, 0);
                    int iHashCode8 = Long.hashCode(uu5Var15.U);
                    scb scbVarM8 = uu5Var15.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var15, pr9Var5);
                    u03.d.getClass();
                    za7 za7Var5 = ci7.l0;
                    uu5Var15.m0();
                    if (uu5Var15.T) {
                        uu5Var15.l(za7Var5);
                    } else {
                        uu5Var15.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var15, bo2VarA6);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var15, scbVarM8);
                    Integer numValueOf2 = Integer.valueOf(iHashCode8);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var15, numValueOf2);
                    tl8.K(uu5Var15);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var15, sr9VarF7);
                    zk4 zk4Var2 = sl8.a;
                    jz1.l(null, 2.0f, wl2.c(0.5f, ((pl8) uu5Var15.k(zk4Var2)).a.a), uu5Var15, 48, 1);
                    sr9 sr9VarG0 = leg.G0(v76.w(ttf.f(pr9Var5, 1.0f), wl2.c(0.15f, ((pl8) uu5Var15.k(zk4Var2)).a.c), qt.e), 16.0f, 6.0f);
                    xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var15, 48);
                    int iHashCode9 = Long.hashCode(uu5Var15.U);
                    scb scbVarM9 = uu5Var15.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var15, sr9VarG0);
                    uu5Var15.m0();
                    if (uu5Var15.T) {
                        uu5Var15.l(za7Var5);
                    } else {
                        uu5Var15.w0();
                    }
                    tl8.P(e00Var5, uu5Var15, xhdVarA2);
                    tl8.P(e00Var6, uu5Var15, scbVarM9);
                    tb2.x(iHashCode9, uu5Var15, e00Var7, uu5Var15);
                    tl8.P(e00Var8, uu5Var15, sr9VarF8);
                    if (ry1Var instanceof ip2) {
                        uu5Var15.i0(711188405);
                        oei oeiVar = ((ip2) ry1Var).i.m;
                        if (oeiVar != null && (str2 = oeiVar.a) != null) {
                            strL2 = str2;
                        }
                        strL2 = ual.e0(R.string.replying_to, new Object[]{strL2}, uu5Var15);
                        uu5Var15.r(false);
                    } else if (ry1Var instanceof gp2) {
                        strL2 = cg5.l(uu5Var15, -392691809, R.string.editing_comment, uu5Var15, false);
                    } else {
                        uu5Var15.i0(711534983);
                        uu5Var15.r(false);
                    }
                    r4h.b(strL2, new xj7(1.0f, true), ((hc2) uu5Var15.k(p6h.g)).i, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var15.k(zk4Var2)).b.o, uu5Var15, 1572864, 0, 131000);
                    ick.g(et5Var4, ttf.p(pr9Var5, 40.0f), false, null, null, null, ihk.h, uu5Var15, 1572864, 60);
                    uu5Var15.r(true);
                    uu5Var15.r(true);
                } else {
                    uu5Var15.b0();
                }
                return woi.a;
            case 17:
                gt5 gt5Var5 = (gt5) this.t;
                y93 y93Var = (y93) this.u;
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                if (uu5Var16.Y(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    Object objT6 = uu5Var16.T();
                    if (objT6 == a13.a) {
                        objT6 = new aa3();
                        uu5Var16.t0(objT6);
                    }
                    aa3 aa3Var = (aa3) objT6;
                    aa3Var.a.clear();
                    gt5Var5.j(aa3Var);
                    aa3Var.a(y93Var, uu5Var16, 0);
                } else {
                    uu5Var16.b0();
                }
                return woi.a;
            case 18:
                return a(obj, obj2, obj3);
            case 19:
                rc5 rc5Var = (rc5) this.t;
                et5 et5Var5 = (et5) this.u;
                uu5 uu5Var17 = (uu5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var17.Y(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    int iB = ((k0) rc5Var.b).b();
                    if (iB == 0) {
                        strV = cg5.l(uu5Var17, 335754703, R.string.filter_networks, uu5Var17, false);
                    } else {
                        uu5Var17.i0(335841317);
                        strV = ual.V(R.plurals.networks_filter_plural, iB, new Object[]{Integer.valueOf(iB)}, uu5Var17);
                        uu5Var17.r(false);
                    }
                    t94.c(0, 4, et5Var5, uu5Var17, null, strV, iB > 0);
                } else {
                    uu5Var17.b0();
                }
                return woi.a;
            case 20:
                return c(obj, obj2, obj3);
            case 21:
                return e(obj, obj2, obj3);
            case 22:
                return f(obj, obj2, obj3);
            case 23:
                return h(obj, obj2, obj3);
            case 24:
                return k(obj, obj2, obj3);
            case 25:
                return l(obj, obj2, obj3);
            case 26:
                return m(obj, obj2, obj3);
            case 27:
                return s(obj, obj2, obj3);
            case 28:
                return t(obj, obj2, obj3);
            default:
                et5 et5Var6 = (et5) this.t;
                rg1 rg1Var2 = (rg1) this.u;
                uu5 uu5Var18 = (uu5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var18.Y(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    Object objT7 = uu5Var18.T();
                    if (objT7 == a13.a) {
                        objT7 = tb2.h(uu5Var18);
                    }
                    c3a c3aVar = (c3a) objT7;
                    pr9 pr9Var6 = pr9.q;
                    sr9 sr9VarP = ayc.p(ttf.p(pr9Var6, 48.0f), c3aVar, null, false, null, new hgd(0), et5Var6, 12);
                    wa9 wa9VarC2 = tn1.c(rg1Var2, false);
                    int iHashCode10 = Long.hashCode(uu5Var18.U);
                    scb scbVarM10 = uu5Var18.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var18, sr9VarP);
                    u03.d.getClass();
                    za7 za7Var6 = ci7.l0;
                    uu5Var18.m0();
                    if (uu5Var18.T) {
                        uu5Var18.l(za7Var6);
                    } else {
                        uu5Var18.w0();
                    }
                    tl8.P(akd.y, uu5Var18, wa9VarC2);
                    tl8.P(akd.x, uu5Var18, scbVarM10);
                    tl8.P(akd.z, uu5Var18, Integer.valueOf(iHashCode10));
                    tl8.K(uu5Var18);
                    tl8.P(akd.w, uu5Var18, sr9VarF9);
                    gjg.a(pz6.a(ttf.p(leg.F0(pr9Var6, 4.0f), 24.0f), c3aVar, sfd.a(false, 20.0f, 0L, null, 252)), khd.a, ((pl8) uu5Var18.k(sl8.a)).a.w, 0L, 0.0f, 0.0f, null, dok.L, uu5Var18, 12582912, 120);
                    uu5Var18.r(true);
                } else {
                    uu5Var18.b0();
                }
                return woi.a;
        }
    }
}
