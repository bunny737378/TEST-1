package defpackage;

import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ob implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ ob(wv0 wv0Var, boolean z, MainActivity mainActivity, String str, cyf cyfVar) {
        this.q = (byte) 15;
        this.v = wv0Var;
        this.t = z;
        this.u = mainActivity;
        this.w = str;
        this.x = cyfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    private final Object a(Object obj, Object obj2) {
        ?? r7;
        pr9 pr9Var;
        String str;
        jw6 jw6VarG;
        e00 e00Var;
        uu5 uu5Var;
        String strC;
        bea beaVar = (bea) this.v;
        et5 et5Var = (et5) this.u;
        et5 et5Var2 = (et5) this.w;
        et5 et5Var3 = (et5) this.x;
        uu5 uu5Var2 = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            boolean z = this.t;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = leg.F0(z ? pr9Var2 : ttf.c(pr9Var2, 1.0f), 14.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var2, bo2VarA);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var2, sr9VarF1);
            r4h.b(beaVar.i, z ? pr9Var2 : new xj7(1.0f, true), akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 2, false, z ? 4 : 3, 0, null, akd.o(uu5Var2).k, uu5Var2, 0, 384, 110584);
            uu5 uu5Var3 = uu5Var2;
            ayc.k(uu5Var3, ttf.h(pr9Var2, 10.0f));
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var2);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var2, uu5Var3, xhdVarA);
            tl8.P(e00Var3, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var4, uu5Var3);
            tl8.P(e00Var5, uu5Var3, sr9VarF2);
            sr9 sr9VarQ = ayc.q(v76.w(dtk.g(ttf.p(pr9Var2, 28.0f), khd.a), akd.n(uu5Var3).r, qt.e), false, null, null, et5Var, 15);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarQ);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var2, uu5Var3, wa9VarC);
            tl8.P(e00Var3, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var4, uu5Var3);
            tl8.P(e00Var5, uu5Var3, sr9VarF3);
            if (beaVar.h != null) {
                uu5Var3.i0(-119568176);
                pr9Var = pr9Var2;
                r7 = 0;
                str = null;
                qgl.a(beaVar.h, null, yn1.a.b(pr9Var), s73.a, uu5Var3, 1572912, 1976);
                uu5Var3.r(false);
                e00Var = e00Var2;
                uu5Var = uu5Var3;
            } else {
                r7 = 0;
                pr9Var = pr9Var2;
                str = null;
                uu5Var3.i0(-119267941);
                switch (beaVar.b.ordinal()) {
                    case 0:
                        jw6VarG = wj7.G();
                        break;
                    case 1:
                    case 2:
                    case 3:
                        jw6VarG = rqh.z();
                        break;
                    case 4:
                    case 5:
                        jw6VarG = wj7.G();
                        break;
                    case 6:
                        jw6VarG = p7b.W();
                        break;
                    default:
                        qp3.c();
                        return null;
                }
                e00Var = e00Var2;
                rs6.a(jw6VarG, null, ttf.p(pr9Var, 18.0f), akd.n(uu5Var3).s, uu5Var3, 48, 0);
                uu5 uu5Var4 = uu5Var3;
                uu5Var4.r(false);
                uu5Var = uu5Var4;
            }
            uu5Var.r(true);
            ayc.k(uu5Var, ttf.t(pr9Var, 10.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, r7);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var3, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var4, uu5Var);
            tl8.P(e00Var5, uu5Var, sr9VarF4);
            String strG = k2a.G(beaVar, uu5Var);
            if (strG == null) {
                uu5Var.i0(1661546507);
                uu5Var.r(r7);
                strC = str;
            } else {
                uu5Var.i0(1661546508);
                strC = k2a.C(beaVar, uu5Var) + " · " + strG;
                uu5Var.r(r7);
            }
            if (strC == null) {
                uu5Var.i0(-362041538);
                strC = k2a.C(beaVar, uu5Var);
            } else {
                uu5Var.i0(-362044297);
            }
            uu5Var.r(r7);
            String str2 = strC;
            uu5 uu5Var5 = uu5Var;
            r4h.b(str2, ayc.q(b3.g(8.0f, 8.0f, 8.0f, 8.0f, pr9Var), false, null, null, et5Var, 15), akd.n(uu5Var).s, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).m, uu5Var5, 1572864, 24960, 110520);
            gu3 gu3Var = gu3.a;
            String strL = gu3.L(Long.valueOf(beaVar.j));
            if (strL == null) {
                strL = "";
            }
            String strM = gu3.m(strL);
            r4h.b(strM == null ? "" : strM, null, akd.n(uu5Var5).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).o, uu5Var5, 0, 0, 131066);
            uu5Var5.r(true);
            jz1.a(384, et5Var2, et5Var3, uu5Var5, true);
            uu5Var5.r(true);
            uu5Var5.r(true);
        } else {
            uu5Var2.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2) {
        u6d u6dVar = (u6d) this.v;
        sr9 sr9Var = (sr9) this.w;
        et5 et5Var = (et5) this.u;
        e4a e4aVar = (e4a) this.x;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            cz2 cz2VarN = ul8.N(-663288113, new gu(this.t, sr9Var, (byte) 3), uu5Var);
            cz2 cz2VarN2 = ul8.N(1958089297, new a6(et5Var, (byte) 21), uu5Var);
            s1b s1bVar = nqh.a;
            zk4 zk4Var = sl8.a;
            v60.b(cz2VarN, null, cz2VarN2, null, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(zk4Var)).a.n, uu5Var, 62), uu5Var), null, uu5Var, 390, 442);
            String strD0 = ual.d0(R.string.reorder_detail_sections_hint, uu5Var);
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.l;
            long jC = wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q);
            pr9 pr9Var = pr9.q;
            r4h.b(strD0, leg.H0(pr9Var, 16.0f, 0.0f, 2), jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 48, 0, 131064);
            ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
            List listO = bn1.O(Boolean.FALSE, Boolean.TRUE);
            Boolean boolValueOf = Boolean.valueOf(((s6d) e4aVar.getValue()).a);
            boolean zI = uu5Var.i(u6dVar);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                wfb wfbVar = new wfb(1, u6dVar, u6d.class, "selectMediaType", "selectMediaType(Z)V", 0, (byte) 8);
                uu5Var.t0(wfbVar);
                objT = wfbVar;
            }
            pyk.f(listO, boolValueOf, (gt5) ((fu5) objT), new np6((byte) 18), leg.H0(pr9Var, 16.0f, 0.0f, 2), uu5Var, 24582);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        int iK = nal.K(1);
        c6e.m((d0e) this.v, (h0e) this.x, this.t, (et5) this.u, (et5) this.w, (uu5) obj, iK);
        return woi.a;
    }

    private final Object f(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        int iK = nal.K(1);
        a7e.L((lgb) this.v, this.t, (xs9) this.w, (et5) this.u, (t8g) this.x, (uu5) obj, iK);
        return woi.a;
    }

    private final Object h(Object obj, Object obj2) {
        cz2 cz2Var = (cz2) this.v;
        kie kieVar = (kie) this.u;
        wv0 wv0Var = (wv0) this.w;
        rkg rkgVar = (rkg) this.x;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            if (this.t) {
                bvc.r(uu5Var, -1538430073, 0, cz2Var, uu5Var);
            } else {
                uu5Var.i0(-1538429501);
                qkg.f(kieVar, wv0Var, rkgVar, uu5Var, 0);
            }
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:37:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0200  */
    private final Object k(Object obj, Object obj2) {
        jy1 jy1Var;
        jy1 jy1Var2;
        boolean z;
        boolean zG;
        Object objT;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        et5 et5Var = (et5) this.u;
        cn2 cn2Var = (cn2) this.v;
        List list = (List) this.x;
        et5 et5Var2 = (et5) this.w;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(tl8.G(leg.H0(pr9Var, 12.0f, 0.0f, 2), 0.0f, jlg.e, 1), 1.0f);
            boolean zG2 = uu5Var.g(et5Var);
            Object objT2 = uu5Var.T();
            jy1 jy1Var3 = a13.a;
            if (zG2 || objT2 == jy1Var3) {
                objT2 = new i4c(et5Var, (byte) 16);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarG0 = leg.G0(v76.w(dtk.g(ick.Z(sr9VarD, (gt5) objT2), khd.c(20.0f, 20.0f)), cn2Var.p, qt.e), 16.0f, jlg.g);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            Iterator itP = b3.p(uu5Var, sr9VarF0, e00Var, -2026056687, list);
            int i = 0;
            while (itP.hasNext()) {
                Object next = itP.next();
                int i2 = i + 1;
                if (i < 0) {
                    bn1.b0();
                    throw null;
                }
                iji ijiVar = (iji) next;
                jw6 jw6Var = (jw6) ijiVar.q;
                String str = (String) ijiVar.t;
                float fFloatValue = ((Number) ijiVar.u).floatValue();
                sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), jlg.f);
                Iterator it = itP;
                jy1 jy1Var4 = jy1Var3;
                xhd xhdVarA = uhd.a(new ee0(14.0f, true, new ds()), xe8.E, uu5Var, 54);
                pr9 pr9Var2 = pr9Var;
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarH);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                long j = cn2Var.s;
                sr9 sr9VarP = ttf.p(pr9Var2, 20.0f);
                boolean zE = uu5Var.e(i) | uu5Var.g(et5Var2) | uu5Var.d(fFloatValue);
                Object objT3 = uu5Var.T();
                if (zE) {
                    jy1Var = jy1Var4;
                } else {
                    jy1Var = jy1Var4;
                    if (objT3 == jy1Var) {
                    }
                    jy1Var2 = jy1Var;
                    za7 za7Var2 = za7Var;
                    e00 e00Var5 = e00Var;
                    rs6.a(jw6Var, null, ick.Z(sr9VarP, (gt5) objT3), j, uu5Var, 48, 0);
                    uu5 uu5Var2 = uu5Var;
                    r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.k, uu5Var2, 0, 24960, 110588);
                    uu5Var = uu5Var2;
                    if (i < 2) {
                        uu5Var.i0(299922655);
                        zG = uu5Var.g(et5Var2) | uu5Var.d(fFloatValue);
                        objT = uu5Var.T();
                        jy1Var3 = jy1Var2;
                        if (zG || objT == jy1Var3) {
                            objT = new qa((Object) et5Var2, fFloatValue, (byte) 4);
                            uu5Var.t0(objT);
                        }
                        z = false;
                        jlg.b(0, (et5) objT, uu5Var, this.t);
                    } else {
                        jy1Var3 = jy1Var2;
                        z = false;
                        uu5Var.i0(707726336);
                    }
                    uu5Var.r(z);
                    uu5Var.r(true);
                    za7Var = za7Var2;
                    i = i2;
                    itP = it;
                    pr9Var = pr9Var2;
                    e00Var = e00Var5;
                }
                objT3 = new j9c(fFloatValue, i, et5Var2);
                uu5Var.t0(objT3);
                jy1Var2 = jy1Var;
                za7 za7Var3 = za7Var;
                e00 e00Var6 = e00Var;
                rs6.a(jw6Var, null, ick.Z(sr9VarP, (gt5) objT3), j, uu5Var, 48, 0);
                uu5 uu5Var3 = uu5Var;
                r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.k, uu5Var3, 0, 24960, 110588);
                uu5Var = uu5Var3;
                if (i < 2) {
                    uu5Var.i0(299922655);
                    zG = uu5Var.g(et5Var2) | uu5Var.d(fFloatValue);
                    objT = uu5Var.T();
                    jy1Var3 = jy1Var2;
                    if (zG) {
                        objT = new qa((Object) et5Var2, fFloatValue, (byte) 4);
                        uu5Var.t0(objT);
                    } else {
                        objT = new qa((Object) et5Var2, fFloatValue, (byte) 4);
                        uu5Var.t0(objT);
                    }
                    z = false;
                    jlg.b(0, (et5) objT, uu5Var, this.t);
                } else {
                    jy1Var3 = jy1Var2;
                    z = false;
                    uu5Var.i0(707726336);
                }
                uu5Var.r(z);
                uu5Var.r(true);
                za7Var = za7Var3;
                i = i2;
                itP = it;
                pr9Var = pr9Var2;
                e00Var = e00Var6;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        long j;
        jw6 jw6Var;
        long j2;
        byte b;
        String strL;
        int i2;
        int iG;
        int iG2;
        byte b2 = this.q;
        jy1 jy1Var = a13.a;
        byte b3 = 20;
        byte b4 = 6;
        za7 za7Var = ci7.l0;
        sr9 sr9VarW = pr9.q;
        boolean z = this.t;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        Object obj5 = this.u;
        Object obj6 = this.v;
        switch (b2) {
            case 0:
                ((Integer) obj2).getClass();
                u6e.b((cqc) obj6, this.t, (et5) obj5, (et5) obj4, (nb1) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                ea6 ea6Var = (ea6) obj6;
                do7 do7Var = (do7) obj4;
                e4a e4aVar = (e4a) obj3;
                et5 et5Var = (et5) obj5;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    m26.e(ea6Var, do7Var, ul8.N(-538341869, new wh(z, e4aVar, et5Var), uu5Var), uu5Var, 384);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                k2g.e((ejh) obj6, (dw6) obj3, this.t, (et5) obj5, (et5) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                au0.c(this.t, (bu0) obj6, (et5) obj5, (ut5) obj4, (gt5) obj3, (uu5) obj, nal.K(385));
                return woiVar;
            case 4:
                et5 et5Var2 = (et5) obj5;
                sr9 sr9Var = (sr9) obj6;
                ea6 ea6Var2 = (ea6) obj4;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7g.n(this.t, et5Var2, n86.j(sr9Var, ea6Var2, null, uu5Var2, 0, 2), 1082130432L, null, null, n86.h, 0L, 0.0f, 0.0f, cz2Var, uu5Var2, 918552576, 0, 1072);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 5:
                ((Integer) obj2).getClass();
                ry1.f((jw6) obj6, (String) obj5, this.t, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 6:
                ((Integer) obj2).getClass();
                jz1.h((ArrayList) obj6, (Set) obj5, this.t, (ut5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 7:
                s58 s58Var = (s58) obj6;
                gt5 gt5Var = (gt5) obj5;
                t58 t58Var = (t58) obj4;
                gt5 gt5Var2 = (gt5) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.i0(1877556664);
                    ws4<s58> ws4Var = s58.v;
                    ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
                    for (s58 s58Var2 : ws4Var) {
                        switch (s58Var2.ordinal()) {
                            case 0:
                                i = R.string.list_sort_rank;
                                break;
                            case 1:
                                i = R.string.list_sort_added;
                                break;
                            case 2:
                                i = R.string.list_sort_title;
                                break;
                            case 3:
                                i = R.string.list_sort_released;
                                break;
                            case 4:
                                i = R.string.list_sort_runtime;
                                break;
                            case 5:
                                i = R.string.list_sort_popularity;
                                break;
                            case 6:
                                i = R.string.list_sort_random;
                                break;
                            case 7:
                                i = R.string.list_sort_percentage;
                                break;
                            case 8:
                                i = R.string.list_sort_my_rating;
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        arrayList.add(new k3b(s58Var2, ual.d0(i, uu5Var3)));
                    }
                    uu5Var3.r(false);
                    boolean zG = uu5Var3.g(gt5Var);
                    Object objT = uu5Var3.T();
                    if (zG || objT == jy1Var) {
                        objT = new ln(gt5Var, (byte) 26);
                        uu5Var3.t0(objT);
                    }
                    boolean z2 = this.t;
                    in4.o(arrayList, s58Var, (gt5) objT, null, z2, uu5Var3, 3072, 16);
                    in4.m(bn1.O(new k3b(t58.t, ual.d0(R.string.ascending, uu5Var3)), new k3b(t58.u, ual.d0(R.string.descending, uu5Var3))), t58Var, gt5Var2, null, z2, null, uu5Var3, 0, 40);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 8:
                ((Integer) obj2).getClass();
                yy1.o((wv0) obj6, this.t, (et5) obj5, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 9:
                et5 et5Var3 = (et5) obj5;
                sr9 sr9Var2 = (sr9) obj6;
                jw6 jw6Var2 = (jw6) obj4;
                String str = (String) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                byte b5 = 1;
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    ick.g(et5Var3, sr9Var2, this.t, null, null, null, ul8.N(-1301085432, new hk0(jw6Var2, str, b5), uu5Var4), uu5Var4, 1572864, 56);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 10:
                cz2 cz2Var2 = (cz2) obj6;
                et5 et5Var4 = (et5) obj5;
                e4a e4aVar2 = (e4a) obj4;
                ea4 ea4Var = (ea4) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarW);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, bo2VarA);
                    tl8.P(akd.x, uu5Var5, scbVarM);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF0);
                    cz2 cz2VarN = ul8.N(2024748508, new x10(b4, z), uu5Var5);
                    cz2 cz2VarN2 = ul8.N(-211612518, new o21((byte) 3, et5Var4, z), uu5Var5);
                    cz2 cz2VarN3 = ul8.N(215896913, new t31(z, (Object) e4aVar2, (Object) ea4Var, (byte) 1), uu5Var5);
                    s1b s1bVar = nqh.a;
                    v60.b(cz2VarN, null, cz2VarN2, cz2VarN3, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var5.k(sl8.a)).a.p, uu5Var5, 62), uu5Var5), null, uu5Var5, 3462, 434);
                    if (z) {
                        bvc.r(uu5Var5, -167195380, 6, cz2Var2, uu5Var5);
                    } else {
                        uu5Var5.i0(-888077950);
                    }
                    uu5Var5.r(false);
                    uu5Var5.r(true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 11:
                List list = (List) obj6;
                List list2 = (List) obj5;
                String str2 = (String) obj4;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    if (z) {
                        uu5Var6.i0(-1045715877);
                        j = ((hc2) uu5Var6.k(p6h.g)).k;
                        uu5Var6.r(false);
                    } else {
                        uu5Var6.i0(-1045633603);
                        j = ((pl8) uu5Var6.k(sl8.a)).a.q;
                        uu5Var6.r(false);
                    }
                    sr9 sr9VarG0 = leg.G0(ttf.j(sr9VarW, list != null ? 76.0f : 48.0f, 0.0f, 2), 8.0f, list != null ? 12.0f : 0.0f);
                    bo2 bo2VarA2 = zn2.a(new ee0(6.0f, false, new z4((byte) 10)), xe8.H, uu5Var6, 54);
                    int iHashCode2 = Long.hashCode(uu5Var6.U);
                    scb scbVarM2 = uu5Var6.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarG0);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, bo2VarA2);
                    tl8.P(akd.x, uu5Var6, scbVarM2);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF1);
                    if (list != null) {
                        Iterator it = list2.iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i3 = -1;
                            } else if (!e77.i(((k3b) it.next()).q, obj3)) {
                                i3++;
                            }
                        }
                        jw6Var = (jw6) ql2.N0(i3, list);
                    } else {
                        jw6Var = null;
                    }
                    if (jw6Var == null) {
                        uu5Var6.i0(-927358447);
                        uu5Var6.r(false);
                    } else {
                        uu5Var6.i0(-927358446);
                        if (z) {
                            uu5Var6.i0(908306706);
                            uu5Var6.r(false);
                            j2 = j;
                        } else {
                            uu5Var6.i0(908307963);
                            long j3 = ((pl8) uu5Var6.k(sl8.a)).a.s;
                            uu5Var6.r(false);
                            j2 = j3;
                        }
                        rs6.a(jw6Var, null, ttf.p(sr9VarW, 24.0f), j2, uu5Var6, 48, 0);
                        uu5Var6.r(false);
                    }
                    r4h.b(str2, null, j, null, 0L, null, z ? po5.A : po5.y, 0L, null, new xyg(3), 0L, 0, false, 2, 0, null, ((pl8) uu5Var6.k(sl8.a)).b.m, uu5Var6, 0, 24576, 113594);
                    uu5Var6.r(true);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 12:
                ((Integer) obj2).getClass();
                cs4.o((e75) obj6, this.t, (d75) obj3, (et5) obj5, (et5) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ws4 ws4Var2 = (ws4) obj6;
                ml5 ml5Var = (ml5) obj5;
                qx3 qx3Var = (qx3) obj4;
                e4a e4aVar3 = (e4a) obj3;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    il5 il5Var = ((jl5) e4aVar3.getValue()).e;
                    boolean zI = uu5Var7.i(ml5Var);
                    Object objT2 = uu5Var7.T();
                    if (zI || objT2 == jy1Var) {
                        b = 3;
                        objT2 = new cl5(ml5Var, (byte) 3);
                        uu5Var7.t0(objT2);
                    } else {
                        b = 3;
                    }
                    gt5 gt5Var3 = (gt5) objT2;
                    wb wbVar = new wb(e4aVar3, b);
                    sr9 sr9VarF = ttf.f(sr9VarW, 1.0f);
                    if (z) {
                        uu5Var7.i0(730939440);
                    } else {
                        uu5Var7.i0(730940216);
                        sr9VarW = v76.w(sr9VarW, ((pl8) uu5Var7.k(sl8.a)).a.n, qt.e);
                    }
                    uu5Var7.r(false);
                    mbc.d(ws4Var2, il5Var, gt5Var3, wbVar, leg.J0(sr9VarF.K(sr9VarW), 0.0f, 0.0f, 0.0f, 4.0f, 7), ((c4b) qx3Var.e.u).h(), ((b4b) qx3Var.e.v).h(), 0.0f, 0.0f, uu5Var7, 0, 800);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 14:
                ((Integer) obj2).getClass();
                a18.H((c18) obj6, this.t, (b18) obj3, (et5) obj5, (et5) obj4, (uu5) obj, nal.K(1));
                return woiVar;
            case 15:
                wv0 wv0Var = (wv0) obj6;
                MainActivity mainActivity = (MainActivity) obj5;
                String str3 = (String) obj4;
                cyf cyfVar = (cyf) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                int i4 = MainActivity.M0;
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    boolean zI2 = uu5Var8.i(mainActivity) | uu5Var8.e(wv0Var.ordinal()) | uu5Var8.g(str3);
                    Object objT3 = uu5Var8.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new t01(mainActivity, wv0Var, cyfVar, str3);
                        uu5Var8.t0(objT3);
                    }
                    et5 et5Var5 = (et5) objT3;
                    boolean zI3 = uu5Var8.i(mainActivity) | uu5Var8.e(wv0Var.ordinal());
                    Object objT4 = uu5Var8.T();
                    if (zI3 || objT4 == jy1Var) {
                        objT4 = new ik5(mainActivity, wv0Var, (byte) 24);
                        uu5Var8.t0(objT4);
                    }
                    et5 et5Var6 = (et5) objT4;
                    boolean zI4 = uu5Var8.i(mainActivity);
                    Object objT5 = uu5Var8.T();
                    if (zI4 || objT5 == jy1Var) {
                        objT5 = new nh8(mainActivity, (byte) 4);
                        uu5Var8.t0(objT5);
                    }
                    yy1.o(wv0Var, this.t, et5Var5, et5Var6, (et5) objT5, uu5Var8, 0);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 16:
                ut5 ut5Var = (ut5) obj6;
                xj9 xj9Var = (xj9) obj5;
                cz2 cz2Var3 = (cz2) obj4;
                ut5 ut5Var2 = (ut5) obj3;
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    if (ut5Var != null) {
                        uu5Var9.i0(-864613344);
                        ick.c(lra.j(z ? xj9Var.b : xj9Var.e, a73.a), ul8.N(1241781204, new jf2(ut5Var, (byte) 4), uu5Var9), uu5Var9, 56);
                        uu5Var9.r(false);
                    } else {
                        uu5Var9.i0(-864297175);
                        uu5Var9.r(false);
                    }
                    zk4 zk4Var = a73.a;
                    ick.c(lra.j(z ? xj9Var.a : xj9Var.d, zk4Var), ul8.N(-893579015, new gk9(ut5Var, cz2Var3, ut5Var2), uu5Var9), uu5Var9, 56);
                    if (cz2Var3 != null) {
                        uu5Var9.i0(-863399043);
                        ick.c(lra.j(z ? xj9Var.c : xj9Var.f, zk4Var), ul8.N(-782441013, new gm(cz2Var3, b3), uu5Var9), uu5Var9, 56);
                        uu5Var9.r(false);
                    } else {
                        uu5Var9.i0(-863079991);
                        uu5Var9.r(false);
                    }
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 17:
                String str4 = (String) obj6;
                et5 et5Var7 = (et5) obj5;
                mx6 mx6Var = (mx6) obj4;
                l8a l8aVar = (l8a) obj3;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    cz2 cz2VarN4 = ul8.N(-107347010, new c11((byte) 7, str4, z), uu5Var10);
                    cz2 cz2VarN5 = ul8.N(-1070566916, new a6(et5Var7, (byte) 16), uu5Var10);
                    cz2 cz2VarN6 = ul8.N(2053896819, new t31((Object) mx6Var, z, (Object) l8aVar, (byte) 4), uu5Var10);
                    s1b s1bVar2 = nqh.a;
                    v60.b(cz2VarN4, null, cz2VarN5, cz2VarN6, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var10.k(sl8.a)).a.n, uu5Var10, 62), uu5Var10), null, uu5Var10, 3462, 434);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 18:
                fw0 fw0Var = (fw0) obj6;
                wv0 wv0Var2 = (wv0) obj5;
                yk0 yk0Var = (yk0) obj4;
                qfg qfgVar = (qfg) obj3;
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    sr9 sr9VarG1 = leg.G0(sr9VarW, 10.0f, 8.0f);
                    xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var11, 54);
                    int iHashCode3 = Long.hashCode(uu5Var11.U);
                    scb scbVarM3 = uu5Var11.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var11, sr9VarG1);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, xhdVarA);
                    tl8.P(akd.x, uu5Var11, scbVarM3);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF2);
                    rs6.b(ck7.O(fw0Var.a, 0, uu5Var11), e77.n(wv0Var2, uu5Var11), ttf.p(sr9VarW, 16.0f), e77.G(fw0Var, uu5Var11), uu5Var11, 392);
                    long j4 = ((hc2) uu5Var11.k(p6h.g)).i;
                    long j5 = ((pl8) uu5Var11.k(sl8.a)).a.s;
                    boolean z3 = yk0Var.p;
                    boolean z4 = yk0Var.c;
                    int i5 = yk0Var.l;
                    un9 un9Var = yk0Var.g;
                    un9 un9Var2 = un9.u;
                    if (z3) {
                        uu5Var11.i0(1138557095);
                        r4c.a(ttf.p(sr9VarW, 14.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var11, 390, 58);
                        xg7.J(ual.d0(R.string.saving, uu5Var11), j5, null, false, 0, uu5Var11, 6, 28);
                        uu5Var11.r(false);
                    } else if (un9Var == un9.v) {
                        uu5Var11.i0(-1210190928);
                        xg7.J(ual.d0(R.string.needs_attention_trying_soon, uu5Var11), j5, null, false, 0, uu5Var11, 6, 28);
                        uu5Var11.r(false);
                        j5 = j5;
                    } else if (un9Var == un9.w) {
                        uu5Var11.i0(-1210182505);
                        vm9 vm9Var = yk0Var.t;
                        switch (vm9Var == null ? -1 : fda.a[vm9Var.ordinal()]) {
                            case -1:
                                i2 = R.string.needs_attention_held_other;
                                break;
                            case 0:
                            default:
                                qp3.c();
                                return null;
                            case 1:
                                i2 = R.string.needs_attention_held_marks_watched;
                                break;
                            case 2:
                                i2 = R.string.needs_attention_held_note_cap;
                                break;
                            case 3:
                                i2 = R.string.needs_attention_held_erase_plays;
                                break;
                            case 4:
                                i2 = R.string.needs_attention_held_erase_rating;
                                break;
                            case 5:
                                i2 = R.string.needs_attention_held_status;
                                break;
                            case 6:
                                i2 = R.string.needs_attention_held_not_in_library;
                                break;
                            case 7:
                                i2 = R.string.needs_attention_held_not_watching;
                                break;
                            case 8:
                                i2 = R.string.needs_attention_held_which_play;
                                break;
                            case 9:
                                i2 = R.string.needs_attention_held_play_kept;
                                break;
                        }
                        xg7.J(ual.d0(i2, uu5Var11), j5, null, false, 3, uu5Var11, 196614, 12);
                        j5 = j5;
                        uu5Var11.r(false);
                    } else {
                        j5 = j5;
                        int i6 = R.string.needs_attention_pick_episode;
                        if (un9Var == un9Var2 && !z4 && yk0Var.q != null && yk0Var.s) {
                            uu5Var11.i0(-1210179596);
                            if (i5 > 1) {
                                uu5Var11.i0(-1210178007);
                                strL = ual.V(R.plurals.needs_attention_pick_count, i5, new Object[]{Integer.valueOf(i5)}, uu5Var11);
                                uu5Var11.r(false);
                            } else {
                                strL = cg5.l(uu5Var11, -1210174208, R.string.needs_attention_pick_episode, uu5Var11, false);
                            }
                            xg7.J(strL, j4, po5.z, false, 0, uu5Var11, 3078, 24);
                            uu5Var11.r(false);
                        } else if (yk0Var.a()) {
                            uu5Var11.i0(-1210168987);
                            if (yk0Var.k == null) {
                                i6 = R.string.needs_attention_pick_season;
                            }
                            xg7.J(ual.d0(i6, uu5Var11), j4, po5.z, false, 0, uu5Var11, 3078, 24);
                            uu5Var11.r(false);
                        } else if (xcg.X0(yk0Var.d) || qfgVar == null || qfgVar.equals(ofg.a)) {
                            uu5Var11.i0(-1210158309);
                            if (1.0f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            tn1.a(0, uu5Var11, ere.g(uu5Var11, b3.h(5.0f, 5.0f, 5.0f, 5.0f, ttf.h(new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 14.0f))));
                            uu5Var11.r(false);
                        } else if (xg7.v0(yk0Var, qfgVar)) {
                            uu5Var11.i0(-1210151314);
                            String strD0 = ual.d0(R.string.needs_attention_same_name_year, uu5Var11);
                            float f = r9g.a;
                            xg7.J(strD0, -56138606992949248L, po5.z, false, 0, uu5Var11, 3078, 24);
                            uu5Var11.r(false);
                        } else if (z) {
                            uu5Var11.i0(1140148976);
                            xg7.J(ual.d0(R.string.search_failed, uu5Var11), j5, null, false, 0, uu5Var11, 24582, 20);
                            xg7.J(ual.d0(R.string.retry, uu5Var11), j4, po5.z, false, 0, uu5Var11, 3078, 24);
                            uu5Var11.r(false);
                        } else {
                            uu5Var11.i0(-1210139811);
                            xg7.J(ual.d0(z4 ? R.string.needs_attention_choose_movie : R.string.needs_attention_choose_show, uu5Var11), j4, po5.z, false, 0, uu5Var11, 3078, 24);
                            uu5Var11.r(false);
                        }
                    }
                    if (yk0Var.p || un9Var != un9Var2 || z) {
                        uu5Var11.i0(1140960215);
                        uu5Var11.r(false);
                    } else {
                        uu5Var11.i0(1140684408);
                        rs6.a(cs4.K(), null, ttf.p(sr9VarW, 18.0f), wl2.c(0.5f, j5), uu5Var11, 48, 0);
                        uu5Var11.r(false);
                    }
                    uu5Var11.r(true);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 19:
                ((Integer) obj2).getClass();
                xg7.S((String) obj6, (et5) obj5, (String) obj3, (et5) obj4, this.t, (uu5) obj, nal.K(1));
                return woiVar;
            case 20:
                return a(obj, obj2);
            case 21:
                ((Integer) obj2).getClass();
                lyb.e((rvb) obj6, (ut5) obj5, (ut5) obj4, (gt5) obj3, this.t, (uu5) obj, nal.K(1));
                return woiVar;
            case 22:
                cz2 cz2Var4 = (cz2) obj6;
                et5 et5Var8 = (et5) obj5;
                msc mscVar = (msc) obj4;
                e4a e4aVar4 = (e4a) obj3;
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var12, 0);
                    int iHashCode4 = Long.hashCode(uu5Var12.U);
                    scb scbVarM4 = uu5Var12.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var12, sr9VarW);
                    u03.d.getClass();
                    uu5Var12.m0();
                    if (uu5Var12.T) {
                        uu5Var12.l(za7Var);
                    } else {
                        uu5Var12.w0();
                    }
                    tl8.P(akd.y, uu5Var12, bo2VarA3);
                    tl8.P(akd.x, uu5Var12, scbVarM4);
                    tl8.P(akd.z, uu5Var12, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var12);
                    tl8.P(akd.w, uu5Var12, sr9VarF3);
                    cz2 cz2VarN7 = ul8.N(-1817865002, new x10((byte) 15, z), uu5Var12);
                    cz2 cz2VarN8 = ul8.N(1636864404, new a6(et5Var8, b3), uu5Var12);
                    cz2 cz2VarN9 = ul8.N(765518667, new k08(mscVar, e4aVar4, b3), uu5Var12);
                    s1b s1bVar3 = nqh.a;
                    v60.b(cz2VarN7, null, cz2VarN8, cz2VarN9, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var12.k(sl8.a)).a.n, uu5Var12, 62), uu5Var12), null, uu5Var12, 3462, 434);
                    if (z) {
                        bvc.r(uu5Var12, 458508643, 6, cz2Var4, uu5Var12);
                    } else {
                        uu5Var12.i0(1328874696);
                    }
                    uu5Var12.r(false);
                    uu5Var12.r(true);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 23:
                ((Integer) obj2).getClass();
                q7b.o((tuc) obj6, this.t, (sr9) obj5, (Integer) obj4, (Double) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 24:
                return c(obj, obj2);
            case 25:
                return e(obj, obj2);
            case 26:
                return f(obj, obj2);
            case 27:
                return h(obj, obj2);
            case 28:
                return k(obj, obj2);
            default:
                n1d n1dVar = (n1d) obj6;
                s3h s3hVar = (s3h) obj5;
                y66 y66Var = (y66) obj4;
                n1d n1dVar2 = (n1d) obj3;
                n1dVar.q = rma.i(n1dVar.q, ((rma) obj2).a);
                w4h w4hVar = s3hVar.b;
                egi egiVar = s3hVar.a;
                u4h u4hVarD = w4hVar.d();
                if (u4hVarD != null) {
                    q1a q1aVar = u4hVarD.b;
                    s3hVar.C(y66Var, rma.i(n1dVar2.q, n1dVar.q));
                    boolean z5 = this.t;
                    if (z5) {
                        iG = q1aVar.g(s3hVar.o());
                        long j6 = egiVar.f().v;
                        int i7 = h5h.c;
                        iG2 = (int) (j6 & 4294967295L);
                    } else {
                        long j7 = egiVar.f().v;
                        int i8 = h5h.c;
                        iG = (int) (j7 >> 32);
                        iG2 = q1aVar.g(s3hVar.o());
                    }
                    int i9 = iG;
                    int i10 = iG2;
                    long j8 = egiVar.f().v;
                    long jD = s3hVar.D(egiVar.f(), i9, i10, z5, bgd.A, false, false, new m76(9));
                    if (h5h.d(j8) || !h5h.d(jD)) {
                        egiVar.m(jD);
                    }
                }
                return woiVar;
        }
    }

    public /* synthetic */ ob(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.q = b;
        this.v = obj;
        this.t = z;
        this.u = obj2;
        this.w = obj3;
        this.x = obj4;
    }

    public /* synthetic */ ob(et5 et5Var, cn2 cn2Var, List list, et5 et5Var2, boolean z) {
        this.q = (byte) 28;
        this.u = et5Var;
        this.v = cn2Var;
        this.x = list;
        this.w = et5Var2;
        this.t = z;
    }

    public /* synthetic */ ob(et5 et5Var, sr9 sr9Var, boolean z, jw6 jw6Var, String str) {
        this.q = (byte) 9;
        this.u = et5Var;
        this.v = sr9Var;
        this.t = z;
        this.w = jw6Var;
        this.x = str;
    }

    public /* synthetic */ ob(ea6 ea6Var, do7 do7Var, boolean z, e4a e4aVar, et5 et5Var) {
        this.q = (byte) 1;
        this.v = ea6Var;
        this.w = do7Var;
        this.t = z;
        this.x = e4aVar;
        this.u = et5Var;
    }

    public /* synthetic */ ob(lgb lgbVar, boolean z, xs9 xs9Var, et5 et5Var, t8g t8gVar, int i) {
        this.q = (byte) 26;
        this.v = lgbVar;
        this.t = z;
        this.w = xs9Var;
        this.u = et5Var;
        this.x = t8gVar;
    }

    public /* synthetic */ ob(rvb rvbVar, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, boolean z, int i) {
        this.q = (byte) 21;
        this.v = rvbVar;
        this.u = ut5Var;
        this.w = ut5Var2;
        this.x = gt5Var;
        this.t = z;
    }

    public /* synthetic */ ob(u6d u6dVar, boolean z, sr9 sr9Var, et5 et5Var, e4a e4aVar) {
        this.q = (byte) 24;
        this.v = u6dVar;
        this.t = z;
        this.w = sr9Var;
        this.u = et5Var;
        this.x = e4aVar;
    }

    public /* synthetic */ ob(Enum r1, boolean z, Enum r3, et5 et5Var, et5 et5Var2, int i, byte b) {
        this.q = b;
        this.v = r1;
        this.t = z;
        this.x = r3;
        this.u = et5Var;
        this.w = et5Var2;
    }

    public /* synthetic */ ob(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.q = b;
        this.v = obj;
        this.u = obj2;
        this.w = obj3;
        this.x = obj4;
        this.t = z;
    }

    public /* synthetic */ ob(Object obj, Object obj2, boolean z, et5 et5Var, et5 et5Var2, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.x = obj2;
        this.t = z;
        this.u = et5Var;
        this.w = et5Var2;
    }

    public /* synthetic */ ob(Object obj, Object obj2, boolean z, qt5 qt5Var, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.u = obj2;
        this.t = z;
        this.w = qt5Var;
        this.x = sr9Var;
    }

    public /* synthetic */ ob(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.v = obj;
        this.u = obj2;
        this.t = z;
        this.w = obj3;
        this.x = obj4;
    }

    public /* synthetic */ ob(String str, et5 et5Var, String str2, et5 et5Var2, boolean z, int i) {
        this.q = (byte) 19;
        this.v = str;
        this.u = et5Var;
        this.x = str2;
        this.w = et5Var2;
        this.t = z;
    }

    public /* synthetic */ ob(boolean z, bu0 bu0Var, et5 et5Var, ut5 ut5Var, gt5 gt5Var, int i) {
        this.q = (byte) 3;
        this.t = z;
        this.v = bu0Var;
        this.u = et5Var;
        this.w = ut5Var;
        this.x = gt5Var;
    }

    public /* synthetic */ ob(boolean z, et5 et5Var, sr9 sr9Var, ea6 ea6Var, cz2 cz2Var) {
        this.q = (byte) 4;
        this.t = z;
        this.u = et5Var;
        this.v = sr9Var;
        this.w = ea6Var;
        this.x = cz2Var;
    }

    public /* synthetic */ ob(boolean z, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = z;
        this.v = obj;
        this.u = obj2;
        this.w = obj3;
        this.x = obj4;
    }
}
