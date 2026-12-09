package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rj1 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ rj1(fge fgeVar, dr6 dr6Var, gce gceVar, qfe qfeVar, do7 do7Var) {
        this.q = (byte) 10;
        this.x = fgeVar;
        this.u = dr6Var;
        this.v = gceVar;
        this.w = qfeVar;
        this.t = do7Var;
    }

    private final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        ArrayList arrayList = (ArrayList) this.x;
        cf4 cf4Var = (cf4) this.t;
        ega egaVar = (ega) this.u;
        gt5 gt5Var = (gt5) this.v;
        e4a e4aVar = (e4a) this.w;
        int iIntValue = ((Integer) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Integer) obj4).intValue();
        ((l2b) obj).getClass();
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
            mx6 mx6Var = ((zfa) e4aVar.getValue()).b;
            wh9 wh9Var = (wh9) ((k3b) yfa.a.get(iIntValue)).q;
            do7 do7Var = (do7) arrayList.get(iIntValue);
            float f = cf4Var.q;
            boolean zI = uu5Var.i(egaVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                wc9 wc9Var = new wc9(1, egaVar, ega.class, "openEditor", "openEditor(Lcom/cinopsys/movieshows/ui/screens/profile/notes/NoteDisplayItem;)V", 0, (byte) 16);
                uu5Var.t0(wc9Var);
                objT = wc9Var;
            }
            gt5 gt5Var2 = (gt5) ((fu5) objT);
            boolean zG = uu5Var.g(gt5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new u65(gt5Var, (byte) 9);
                uu5Var.t0(objT2);
            }
            gt5 gt5Var3 = (gt5) objT2;
            boolean zI2 = uu5Var.i(egaVar);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == jy1Var) {
                wc9 wc9Var2 = new wc9(1, egaVar, ega.class, "requestDelete", "requestDelete(Lcom/cinopsys/movieshows/ui/screens/profile/notes/NoteDisplayItem;)V", 0, (byte) 17);
                uu5Var.t0(wc9Var2);
                objT3 = wc9Var2;
            }
            yfa.b(mx6Var, wh9Var, do7Var, f, gt5Var2, gt5Var3, (gt5) ((fu5) objT3), uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        et5 et5Var = (et5) this.x;
        eu0 eu0Var = (eu0) this.t;
        String str = (String) this.u;
        String str2 = (String) this.v;
        ev6 ev6Var = (ev6) this.w;
        xn1 xn1Var = (xn1) obj;
        cf4 cf4Var = (cf4) obj2;
        uu5 uu5Var = (uu5) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        xn1Var.getClass();
        if ((iIntValue & 6) == 0) {
            i = (uu5Var.g(xn1Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= uu5Var.d(cf4Var.q) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = q6e.T(ttf.d(pr9Var, 1.0f), 24.0f, khd.a, 0L, 0L, 28);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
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
            fcb.k(str, cf4Var.q, null, str2, ev6Var, uu5Var, i & 112, 4);
            uu5Var.r(true);
            if (et5Var != null) {
                uu5Var.i0(1367694594);
                boolean z = eu0Var.a() && ((Number) eu0Var.b.d()).floatValue() > 0.9f;
                wr4 wr4VarH = qr4.h(ayc.e0(0.5f, 500.0f, null, 4), 0.0f, 6);
                h15 h15VarI = qr4.i(ayc.e0(0.0f, 800.0f, null, 5), 0.0f, 6);
                sr9 sr9VarA = xn1Var.a(pr9Var, xe8.C);
                float f = (-((((cf4Var.q * 0.14644662f) + 0.0f) - 22.0f) + 0.0f)) + 0.0f;
                ul8.d(z, tl8.F(sr9VarA, f, f), wr4VarH, h15VarI, null, ul8.N(-665390804, new k21(et5Var, (byte) 8), uu5Var), uu5Var, 200064, 16);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1368228259);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        fge fgeVar = (fge) this.x;
        dr6 dr6Var = (dr6) this.u;
        gce gceVar = (gce) this.v;
        qfe qfeVar = (qfe) this.w;
        do7 do7Var = (do7) this.t;
        cf4 cf4Var = (cf4) obj2;
        uu5 uu5Var = (uu5) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        ((do2) obj).getClass();
        if ((iIntValue & 48) == 0) {
            iIntValue |= uu5Var.d(cf4Var.q) ? 32 : 16;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
            h7e.p((List) jk8.R(fgeVar, ege.c), dr6Var, gceVar, null, qfeVar, do7Var, cf4Var.q, null, d77.d0, uu5Var, 100663296 | ((iIntValue << 15) & 3670016), 136);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        q6h q6hVar = (q6h) this.x;
        Map map = (Map) this.t;
        o7h o7hVar = (o7h) this.u;
        hc3 hc3Var = (hc3) this.v;
        gt5 gt5Var = (gt5) this.w;
        et5 et5Var = (et5) obj2;
        uu5 uu5Var = (uu5) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        ((do2) obj).getClass();
        et5Var.getClass();
        int i = 32;
        if ((iIntValue & 48) == 0) {
            iIntValue |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
            for (q6h q6hVar2 : q6h.z) {
                String strI0 = a7e.I0(q6hVar2, uu5Var);
                boolean z = q6hVar == q6hVar2;
                boolean zI = uu5Var.i(map) | uu5Var.e(q6hVar2.ordinal());
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (zI || objT == jy1Var) {
                    objT = new hyd(map, q6hVar2, (byte) 3);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarS = ayc.S(pr9.q, (gt5) objT);
                boolean zI2 = uu5Var.i(map) | uu5Var.e(q6hVar2.ordinal()) | uu5Var.i(o7hVar) | uu5Var.e(q6hVar.ordinal()) | uu5Var.i(hc3Var) | uu5Var.g(gt5Var) | ((iIntValue & 112) == i);
                Object objT2 = uu5Var.T();
                if (zI2 || objT2 == jy1Var) {
                    nkc nkcVar = new nkc(map, q6hVar2, o7hVar, q6hVar, hc3Var, gt5Var, et5Var, (byte) 2);
                    uu5Var.t0(nkcVar);
                    objT2 = nkcVar;
                }
                a7e.T(0, 8, (et5) objT2, uu5Var, sr9VarS, strI0, null, z);
                i = i;
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        ome omeVar = (ome) this.x;
        tme tmeVar = (tme) this.t;
        et5 et5Var = (et5) this.u;
        et5 et5Var2 = (et5) this.v;
        e4a e4aVar = (e4a) this.w;
        boe boeVar = (boe) obj2;
        uu5 uu5Var = (uu5) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        ((m00) obj).getClass();
        boeVar.getClass();
        if ((iIntValue & 48) == 0) {
            iIntValue |= uu5Var.e(boeVar.ordinal()) ? 32 : 16;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
            sr9 sr9VarH0 = leg.H0(bf3.c0(ttf.f(pr9.q, 1.0f), bf3.a0(uu5Var), true), 0.0f, 12.0f, 1);
            bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var, 6);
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
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            int iOrdinal = boeVar.ordinal();
            if (iOrdinal == 0) {
                uu5Var.i0(1823251616);
                a7e.l0(omeVar, tmeVar, uu5Var, 0);
                uu5Var.r(false);
            } else if (iOrdinal == 1) {
                uu5Var.i0(1823253894);
                if (omeVar.a) {
                    uu5Var.i0(686311554);
                    a7e.r0(omeVar, tmeVar, et5Var, uu5Var, 0);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(686408305);
                    a7e.N(omeVar, tmeVar, uu5Var, 0);
                    uu5Var.r(false);
                }
                uu5Var.r(false);
            } else {
                if (iOrdinal != 2) {
                    throw q8k.g(1823250548, uu5Var, false);
                }
                uu5Var.i0(1823261322);
                if (omeVar.a) {
                    uu5Var.i0(686541636);
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new ixa(e4aVar, (byte) 29);
                        uu5Var.t0(objT);
                    }
                    o7g.d(omeVar, (gt5) objT, uu5Var, 48);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(686636651);
                    o7g.i(omeVar, tmeVar, et5Var2, uu5Var, 0);
                    uu5Var.r(false);
                }
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:340:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:342:0x0c35  */
    /* JADX WARN: Code duplicated, block: B:344:0x0c3a  */
    /* JADX WARN: Code duplicated, block: B:348:0x0c74  */
    /* JADX WARN: Code duplicated, block: B:65:0x026d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0272  */
    /* JADX WARN: Code duplicated, block: B:69:0x0276  */
    /* JADX WARN: Code duplicated, block: B:70:0x0279  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        do7 do7Var;
        boolean zH;
        Object objT;
        jy1 jy1Var;
        cf4 cf4Var;
        boolean z;
        String str;
        String str2;
        String str3;
        int i;
        int i2;
        uub uubVar;
        d17 d17Var;
        tke tkeVar;
        nz1 nz1Var;
        float f;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        jy1 jy1Var2 = a13.a;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj5 = this.w;
        Object obj6 = this.v;
        Object obj7 = this.u;
        Object obj8 = this.t;
        Object obj9 = this.x;
        switch (b) {
            case 0:
                qx3 qx3Var = (qx3) obj9;
                do7 do7Var2 = (do7) obj8;
                do7 do7Var3 = (do7) obj7;
                yj1 yj1Var = (yj1) obj6;
                e4a e4aVar = (e4a) obj5;
                cf4 cf4Var2 = (cf4) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.d(cf4Var2.q) ? 32 : 16;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    e77.d(qx3Var, ttf.d(pr9Var, 1.0f), null, null, 0, 0.0f, null, null, false, null, null, null, null, null, ul8.N(-1327918897, new rj1((Object) cf4Var2, (Object) do7Var2, (Object) do7Var3, (Object) yj1Var, (Object) e4aVar, (byte) 1), uu5Var), uu5Var, 48, 196608, 32764);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                cf4 cf4Var3 = (cf4) obj9;
                do7 do7Var4 = (do7) obj8;
                do7 do7Var5 = (do7) obj7;
                yj1 yj1Var2 = (yj1) obj6;
                e4a e4aVar2 = (e4a) obj5;
                int iIntValue2 = ((Integer) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var2.e(iIntValue2) ? 32 : 16;
                }
                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    boolean z2 = iIntValue2 == 1;
                    if (((vj1) e4aVar2.getValue()).c) {
                        vj1 vj1Var = (vj1) e4aVar2.getValue();
                        if ((z2 ? vj1Var.b : vj1Var.a).isEmpty()) {
                            uu5Var2.i0(912095875);
                            sr9 sr9VarF0 = leg.F0(leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, cf4Var3.q, 0.0f, 0.0f, 13), 32.0f);
                            wa9 wa9VarC = tn1.c(xe8.y, false);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
                            tl8.P(akd.w, uu5Var2, sr9VarF1);
                            String strD0 = ual.d0(z2 ? R.string.hidden_comments_empty : R.string.blocked_users_empty, uu5Var2);
                            zk4 zk4Var = sl8.a;
                            r4h.b(strD0, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, 0, 0, 130042);
                            uu5Var2.r(true);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(912670119);
                            if (z2) {
                                do7Var = do7Var4;
                            } else {
                                do7Var = do7Var5;
                            }
                            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                            s1b s1bVar = new s1b(16.0f, cf4Var3.q + 8.0f + 0.0f, 16.0f, 24.0f);
                            ee0 ee0Var = new ee0(8.0f, true, new ds());
                            zH = uu5Var2.h(z2) | uu5Var2.g(e4aVar2) | uu5Var2.i(yj1Var2);
                            objT = uu5Var2.T();
                            if (zH || objT == jy1Var2) {
                                objT = new qt0(z2, (Object) e4aVar2, (Object) yj1Var2, (byte) 1);
                                uu5Var2.t0(objT);
                            }
                            gk7.b(sr9VarD, do7Var, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var2, 24582, 0, 1000);
                            uu5Var2.r(false);
                        }
                    } else {
                        uu5Var2.i0(912670119);
                        if (z2) {
                            do7Var = do7Var4;
                        } else {
                            do7Var = do7Var5;
                        }
                        sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                        s1b s1bVar2 = new s1b(16.0f, cf4Var3.q + 8.0f + 0.0f, 16.0f, 24.0f);
                        ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                        zH = uu5Var2.h(z2) | uu5Var2.g(e4aVar2) | uu5Var2.i(yj1Var2);
                        objT = uu5Var2.T();
                        if (zH) {
                            objT = new qt0(z2, (Object) e4aVar2, (Object) yj1Var2, (byte) 1);
                            uu5Var2.t0(objT);
                        } else {
                            objT = new qt0(z2, (Object) e4aVar2, (Object) yj1Var2, (byte) 1);
                            uu5Var2.t0(objT);
                        }
                        gk7.b(sr9VarD2, do7Var, s1bVar2, ee0Var2, null, null, false, null, null, (gt5) objT, uu5Var2, 24582, 0, 1000);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                List list = (List) obj9;
                ml7 ml7Var = (ml7) obj8;
                gt5 gt5Var = (gt5) obj7;
                e4a e4aVar3 = (e4a) obj5;
                e4a e4aVar4 = (e4a) obj6;
                cf4 cf4Var4 = (cf4) obj2;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                rg1 rg1Var = xe8.y;
                ((do2) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= uu5Var3.d(cf4Var4.q) ? 32 : 16;
                }
                if (!uu5Var3.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    uu5Var3.b0();
                } else if (((q12) e4aVar3.getValue()).d) {
                    uu5Var3.i0(-1300907254);
                    sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC2 = tn1.c(rg1Var, false);
                    int iHashCode2 = Long.hashCode(uu5Var3.U);
                    scb scbVarM2 = uu5Var3.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarD3);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var4, uu5Var3, wa9VarC2);
                    tl8.P(e00Var3, uu5Var3, scbVarM2);
                    tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
                    tl8.P(e00Var, uu5Var3, sr9VarF2);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var3, 0, 63);
                    uu5Var3.r(true);
                    uu5Var3.r(false);
                } else if (((q12) e4aVar3.getValue()).e) {
                    uu5Var3.i0(-1300637182);
                    sr9 sr9VarF3 = leg.F0(ttf.d(pr9Var, 1.0f), 32.0f);
                    wa9 wa9VarC3 = tn1.c(rg1Var, false);
                    int iHashCode3 = Long.hashCode(uu5Var3.U);
                    scb scbVarM3 = uu5Var3.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarF3);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var4, uu5Var3, wa9VarC3);
                    tl8.P(e00Var3, uu5Var3, scbVarM3);
                    tb2.x(iHashCode3, uu5Var3, e00Var2, uu5Var3);
                    tl8.P(e00Var, uu5Var3, sr9VarF4);
                    String strD1 = ual.d0(R.string.no_cast_available, uu5Var3);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, null, wl2.c(0.6f, ((pl8) uu5Var3.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var2)).b.k, uu5Var3, 0, 0, 131066);
                    uu5Var3.r(true);
                    uu5Var3.r(false);
                } else if (xcg.X0(((q12) e4aVar3.getValue()).c) || !list.isEmpty()) {
                    uu5Var3.i0(-1299506333);
                    Object objT2 = uu5Var3.T();
                    if (objT2 == jy1Var2) {
                        objT2 = new d6(e4aVar4, (byte) 15);
                        uu5Var3.t0(objT2);
                    }
                    cz1.a(list, ml7Var, gt5Var, (gt5) objT2, cf4Var4.q, uu5Var3, ((iIntValue4 << 9) & 57344) | 3072);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-1300043997);
                    sr9 sr9VarF5 = leg.F0(ttf.d(pr9Var, 1.0f), 32.0f);
                    wa9 wa9VarC4 = tn1.c(rg1Var, false);
                    int iHashCode4 = Long.hashCode(uu5Var3.U);
                    scb scbVarM4 = uu5Var3.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var3, sr9VarF5);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(e00Var4, uu5Var3, wa9VarC4);
                    tl8.P(e00Var3, uu5Var3, scbVarM4);
                    tb2.x(iHashCode4, uu5Var3, e00Var2, uu5Var3);
                    tl8.P(e00Var, uu5Var3, sr9VarF6);
                    String strD2 = ual.d0(R.string.no_results_found, uu5Var3);
                    zk4 zk4Var3 = sl8.a;
                    r4h.b(strD2, null, wl2.c(0.6f, ((pl8) uu5Var3.k(zk4Var3)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var3)).b.k, uu5Var3, 0, 0, 131066);
                    uu5Var3.r(true);
                    uu5Var3.r(false);
                }
                return woiVar;
            case 3:
                String str4 = (String) obj9;
                et5 et5Var = (et5) obj8;
                e4a e4aVar5 = (e4a) obj5;
                vu6 vu6Var = (vu6) obj7;
                b4b b4bVar = (b4b) obj6;
                int iIntValue5 = ((Integer) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= uu5Var4.e(iIntValue5) ? 32 : 16;
                }
                if (uu5Var4.Y(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    String str5 = (String) ((k3b) ((List) e4aVar5.getValue()).get(iIntValue5)).q;
                    String strB0 = edg.B0(str5, "/w780/", "/original/", false);
                    if (iIntValue5 != vu6Var.h) {
                        str4 = null;
                    }
                    String str6 = str4;
                    Object objT3 = uu5Var4.T();
                    if (objT3 == jy1Var2) {
                        objT3 = new ew4(b4bVar, (byte) 4);
                        uu5Var4.t0(objT3);
                    }
                    as4.r(strB0, str5, str6, et5Var, (gt5) objT3, ttf.d(pr9Var, 1.0f), uu5Var4, 221184);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                mx6 mx6Var = (mx6) obj8;
                v30 v30Var = (v30) obj7;
                qx3 qx3Var2 = (qx3) obj9;
                au6 au6Var = (au6) obj6;
                hc3 hc3Var = (hc3) obj5;
                int iIntValue7 = ((Integer) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue8 & 48) == 0) {
                    iIntValue8 |= uu5Var5.e(iIntValue7) ? 32 : 16;
                }
                if (uu5Var5.Y(iIntValue8 & 1, (iIntValue8 & 145) != 144)) {
                    int iB = iIntValue7 % ((k0) mx6Var).b();
                    kj9 kj9Var = (kj9) mx6Var.get(iB);
                    int i3 = iIntValue8 & 112;
                    boolean zG = uu5Var5.g(qx3Var2) | (i3 == 32);
                    Object objT4 = uu5Var5.T();
                    if (zG || objT4 == jy1Var2) {
                        objT4 = new ni9(qx3Var2, iIntValue7, (byte) 0);
                        uu5Var5.t0(objT4);
                    }
                    et5 et5Var2 = (et5) objT4;
                    boolean zG2 = (i3 == 32) | uu5Var5.g(qx3Var2) | uu5Var5.g(au6Var) | uu5Var5.e(iB) | uu5Var5.i(hc3Var);
                    Object objT5 = uu5Var5.T();
                    if (zG2 || objT5 == jy1Var2) {
                        objT5 = new nf2(iIntValue7, qx3Var2, au6Var, iB, hc3Var);
                        uu5Var5.t0(objT5);
                    }
                    gk7.l(kj9Var, v30Var, et5Var2, (et5) objT5, uu5Var5, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                qx3 qx3Var3 = (qx3) obj9;
                ArrayList arrayList = (ArrayList) obj8;
                f5a f5aVar = (f5a) obj7;
                e4a e4aVar6 = (e4a) obj5;
                gt5 gt5Var2 = (gt5) obj6;
                cf4 cf4Var5 = (cf4) obj2;
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue9 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue9 & 48) == 0) {
                    iIntValue9 |= uu5Var6.d(cf4Var5.q) ? 32 : 16;
                }
                if (uu5Var6.Y(iIntValue9 & 1, (iIntValue9 & 145) != 144)) {
                    sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                    Object objT6 = uu5Var6.T();
                    if (objT6 == jy1Var2) {
                        objT6 = new md9((byte) 25);
                        uu5Var6.t0(objT6);
                    }
                    e77.d(qx3Var3, sr9VarD4, null, null, 1, 0.0f, null, null, false, (gt5) objT6, null, null, null, null, ul8.N(1274655386, new rj1((byte) 6, e4aVar6, (Object) arrayList, (Object) cf4Var5, (Object) f5aVar, (Object) gt5Var2), uu5Var6), uu5Var6, 24624, 196614, 31724);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                e00 e00Var5 = akd.w;
                e00 e00Var6 = akd.z;
                e00 e00Var7 = akd.x;
                e00 e00Var8 = akd.y;
                ArrayList arrayList2 = (ArrayList) obj9;
                cf4 cf4Var6 = (cf4) obj8;
                f5a f5aVar2 = (f5a) obj7;
                e4a e4aVar7 = (e4a) obj5;
                gt5 gt5Var3 = (gt5) obj6;
                int iIntValue10 = ((Integer) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                rg1 rg1Var2 = xe8.y;
                ((l2b) obj).getClass();
                if ((iIntValue11 & 48) == 0) {
                    iIntValue11 |= uu5Var7.e(iIntValue10) ? 32 : 16;
                }
                int i4 = iIntValue11;
                if (uu5Var7.Y(i4 & 1, (i4 & 145) != 144)) {
                    jp2 jp2Var = (jp2) b5a.c.get(iIntValue10);
                    boolean zE = uu5Var7.e(jp2Var.ordinal()) | uu5Var7.g(((c5a) e4aVar7.getValue()).a) | uu5Var7.g(((c5a) e4aVar7.getValue()).c) | uu5Var7.g(((c5a) e4aVar7.getValue()).g);
                    Object objT7 = uu5Var7.T();
                    if (zE || objT7 == jy1Var2) {
                        c5a c5aVar = (c5a) e4aVar7.getValue();
                        String str7 = c5aVar.g;
                        mx6 mx6Var2 = c5aVar.a;
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = mx6Var2.iterator();
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            Object next = it2.next();
                            jy1 jy1Var3 = jy1Var2;
                            qti qtiVar = (qti) next;
                            cf4 cf4Var7 = cf4Var6;
                            String str8 = c5aVar.c;
                            c5a c5aVar2 = c5aVar;
                            if (str8 == null || e77.i(qtiVar.j, str8)) {
                                int iOrdinal = jp2Var.ordinal();
                                if (iOrdinal == 0) {
                                    z = true;
                                } else if (iOrdinal == 1) {
                                    z = qtiVar.e;
                                } else {
                                    if (iOrdinal != 2) {
                                        qp3.c();
                                        return null;
                                    }
                                    if (qtiVar.e) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                                if (z && (xcg.X0(str7) || xcg.K0(qtiVar.c, str7, true) || (((str = qtiVar.l) != null && xcg.K0(str, str7, true)) || (((str2 = qtiVar.q) != null && xcg.K0(str2, str7, true)) || ((str3 = qtiVar.t) != null && xcg.K0(str3, str7, true)))))) {
                                    arrayList3.add(next);
                                }
                            }
                            it = it2;
                            c5aVar = c5aVar2;
                            cf4Var6 = cf4Var7;
                            jy1Var2 = jy1Var3;
                        }
                        jy1Var = jy1Var2;
                        cf4Var = cf4Var6;
                        objT7 = ayc.h0(arrayList3);
                        uu5Var7.t0(objT7);
                    } else {
                        jy1Var = jy1Var2;
                        cf4Var = cf4Var6;
                    }
                    Object obj10 = (mx6) objT7;
                    if (((c5a) e4aVar7.getValue()).b) {
                        uu5Var7.i0(878155622);
                        sr9 sr9VarD5 = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC5 = tn1.c(rg1Var2, false);
                        int iHashCode5 = Long.hashCode(uu5Var7.U);
                        scb scbVarM5 = uu5Var7.m();
                        sr9 sr9VarF7 = v7h.f0(uu5Var7, sr9VarD5);
                        u03.d.getClass();
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            uu5Var7.l(za7Var);
                        } else {
                            uu5Var7.w0();
                        }
                        tl8.P(e00Var8, uu5Var7, wa9VarC5);
                        tl8.P(e00Var7, uu5Var7, scbVarM5);
                        tb2.x(iHashCode5, uu5Var7, e00Var6, uu5Var7);
                        tl8.P(e00Var5, uu5Var7, sr9VarF7);
                        r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var7, 0, 63);
                        uu5Var7.r(true);
                        uu5Var7.r(false);
                    } else if (((k0) obj10).isEmpty()) {
                        uu5Var7.i0(878161791);
                        sr9 sr9VarD6 = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC6 = tn1.c(rg1Var2, false);
                        int iHashCode6 = Long.hashCode(uu5Var7.U);
                        scb scbVarM6 = uu5Var7.m();
                        sr9 sr9VarF8 = v7h.f0(uu5Var7, sr9VarD6);
                        u03.d.getClass();
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            uu5Var7.l(za7Var);
                        } else {
                            uu5Var7.w0();
                        }
                        tl8.P(e00Var8, uu5Var7, wa9VarC6);
                        tl8.P(e00Var7, uu5Var7, scbVarM6);
                        tb2.x(iHashCode6, uu5Var7, e00Var6, uu5Var7);
                        tl8.P(e00Var5, uu5Var7, sr9VarF8);
                        String strD3 = ual.d0(R.string.no_own_comments_yet, uu5Var7);
                        zk4 zk4Var4 = sl8.a;
                        r4h.b(strD3, leg.H0(pr9Var, 32.0f, 0.0f, 2), ((pl8) uu5Var7.k(zk4Var4)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(zk4Var4)).b.j, uu5Var7, 48, 0, 131064);
                        uu5Var7.r(true);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(1453717698);
                        do7 do7Var6 = (do7) arrayList2.get(iIntValue10);
                        sr9 sr9VarD7 = ttf.d(pr9Var, 1.0f);
                        s1b s1bVar3 = new s1b(16.0f, cf4Var.q + 8.0f + 0.0f, 16.0f, 8.0f);
                        ee0 ee0Var3 = new ee0(12.0f, true, new ds());
                        boolean zG3 = uu5Var7.g(obj10) | uu5Var7.g(e4aVar7) | uu5Var7.g(gt5Var3) | uu5Var7.i(f5aVar2);
                        Object objT8 = uu5Var7.T();
                        if (zG3 || objT8 == jy1Var) {
                            objT8 = new mf((byte) 22, gt5Var3, obj10, (Object) f5aVar2, (Object) e4aVar7);
                            uu5Var7.t0(objT8);
                        }
                        gk7.b(sr9VarD7, do7Var6, s1bVar3, ee0Var3, null, null, false, null, null, (gt5) objT8, uu5Var7, 24582, 0, 1000);
                        uu5Var7.r(false);
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                qx3 qx3Var4 = (qx3) obj9;
                e4a e4aVar8 = (e4a) obj5;
                ArrayList arrayList4 = (ArrayList) obj8;
                ega egaVar = (ega) obj7;
                gt5 gt5Var4 = (gt5) obj6;
                cf4 cf4Var8 = (cf4) obj2;
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue12 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue12 & 48) == 0) {
                    iIntValue12 |= uu5Var8.d(cf4Var8.q) ? 32 : 16;
                }
                if (!uu5Var8.Y(iIntValue12 & 1, (iIntValue12 & 145) != 144)) {
                    uu5Var8.b0();
                } else if (((zfa) e4aVar8.getValue()).c) {
                    uu5Var8.i0(1099138472);
                    sr9 sr9VarD8 = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC7 = tn1.c(xe8.y, false);
                    int iHashCode7 = Long.hashCode(uu5Var8.U);
                    scb scbVarM7 = uu5Var8.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var8, sr9VarD8);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, wa9VarC7);
                    tl8.P(akd.x, uu5Var8, scbVarM7);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode7));
                    tl8.K(uu5Var8);
                    tl8.P(akd.w, uu5Var8, sr9VarF9);
                    r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var8, 0, 63);
                    uu5Var8.r(true);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.i0(1099328316);
                    e77.d(qx3Var4, ttf.d(pr9Var, 1.0f), null, null, 0, 0.0f, null, null, !((zfa) e4aVar8.getValue()).e, null, null, null, null, null, ul8.N(213522618, new rj1((Object) arrayList4, (Object) cf4Var8, (Object) egaVar, (Object) gt5Var4, (Object) e4aVar8, (byte) 8), uu5Var8), uu5Var8, 48, 196608, 32508);
                    uu5Var8.r(false);
                }
                return woiVar;
            case 8:
                return a(obj, obj2, obj3, obj4);
            case 9:
                return c(obj, obj2, obj3, obj4);
            case 10:
                return e(obj, obj2, obj3, obj4);
            case 11:
                return f(obj, obj2, obj3, obj4);
            case 12:
                return h(obj, obj2, obj3, obj4);
            default:
                lke lkeVar = (lke) obj9;
                nz1 nz1Var2 = lkeVar.b;
                fz1 fz1Var = (fz1) obj8;
                d17 d17Var2 = (d17) obj7;
                tke tkeVar2 = (tke) obj6;
                kn5 kn5Var = (kn5) obj5;
                uub uubVar2 = (uub) obj;
                v3g v3gVar = (v3g) obj2;
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue13 = ((Integer) obj4).intValue();
                uubVar2.getClass();
                boolean z3 = uubVar2.d;
                v3gVar.getClass();
                int i5 = v3gVar.a;
                if ((iIntValue13 & 6) == 0) {
                    i = iIntValue13 | ((iIntValue13 & 8) == 0 ? uu5Var9.g(uubVar2) : uu5Var9.i(uubVar2) ? 4 : 2);
                } else {
                    i = iIntValue13;
                }
                if ((iIntValue13 & 48) == 0) {
                    i |= (iIntValue13 & 64) == 0 ? uu5Var9.g(v3gVar) : uu5Var9.i(v3gVar) ? 32 : 16;
                }
                int i6 = i;
                if (!uu5Var9.Y(i6 & 1, (i6 & 147) != 146)) {
                    uu5Var9.b0();
                    return woiVar;
                }
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var9, 0);
                int iHashCode8 = Long.hashCode(uu5Var9.U);
                scb scbVarM8 = uu5Var9.m();
                sr9 sr9VarF10 = v7h.f0(uu5Var9, pr9Var);
                u03.d.getClass();
                uu5Var9.m0();
                if (uu5Var9.T) {
                    uu5Var9.l(za7Var);
                } else {
                    uu5Var9.w0();
                }
                e00 e00Var9 = akd.y;
                tl8.P(e00Var9, uu5Var9, bo2VarA);
                e00 e00Var10 = akd.x;
                tl8.P(e00Var10, uu5Var9, scbVarM8);
                Integer numValueOf = Integer.valueOf(iHashCode8);
                e00 e00Var11 = akd.z;
                tl8.P(e00Var11, uu5Var9, numValueOf);
                tl8.K(uu5Var9);
                e00 e00Var12 = akd.w;
                tl8.P(e00Var12, uu5Var9, sr9VarF10);
                xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.D, uu5Var9, 6);
                int iHashCode9 = Long.hashCode(uu5Var9.U);
                scb scbVarM9 = uu5Var9.m();
                sr9 sr9VarF11 = v7h.f0(uu5Var9, pr9Var);
                uu5Var9.m0();
                if (uu5Var9.T) {
                    uu5Var9.l(za7Var);
                } else {
                    uu5Var9.w0();
                }
                tl8.P(e00Var9, uu5Var9, xhdVarA);
                tl8.P(e00Var10, uu5Var9, scbVarM9);
                tb2.x(iHashCode9, uu5Var9, e00Var11, uu5Var9);
                tl8.P(e00Var12, uu5Var9, sr9VarF11);
                leg.I(tkeVar2.a, new rbk(ym.a), fke.o(new t5h(d17Var2.a, 0L, null, null, kn5Var, fke.r(tkeVar2.a, -0.02d), 0L, 0, 0, 0L, null, null, 0, 16777054), 60.0f, 72.0f, po5.A), null, 0, false, 0, 0, null, uu5Var9, 0, 1016);
                String str9 = tkeVar2.b;
                rbk rbkVar = new rbk(ym.a);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                leg.I(str9, rbkVar.K(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), fke.o(new t5h(d17Var2.b, 0L, null, null, kn5Var, 0L, 0L, 6, 0, 0L, null, null, 0, 16744414), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var9, 0, 1016);
                uu5Var9.r(true);
                if (z3) {
                    i2 = 24;
                } else {
                    List list2 = g9h.a;
                    i2 = i5 + 48;
                }
                ayc.k(uu5Var9, ttf.h(pr9Var, i2));
                cz2 cz2VarO = g9h.o(lkeVar);
                long j = lkeVar.C;
                g9h.k(lkeVar, fz1Var, d17Var2, null, true, cz2VarO, uu5Var9, 27648, 0);
                ayc.k(uu5Var9, ttf.h(pr9Var, i2 + v3gVar.b));
                c2i.d(tkeVar2, fz1Var, d17Var2, uu5Var9, 0);
                if (lkeVar.a != bz1.v) {
                    uubVar = uubVar2;
                    if (!uubVar.a && (tkeVar2.e != null || tkeVar2.f != null)) {
                        uu5Var9.i0(-251730710);
                        d17Var = d17Var2;
                        tkeVar = tkeVar2;
                        nz1Var = nz1Var2;
                        c2i.b(tkeVar, nz1Var, j << 32, d17Var, i5 + 48, uu5Var9, 0);
                        uu5Var9.r(false);
                    }
                    long j2 = j << 32;
                    int i7 = i5 + 48;
                    if (z3) {
                        f = 90.0f;
                    } else if (uubVar.c) {
                        f = 150.0f;
                    } else {
                        f = 210.0f;
                    }
                    c2i.a(tkeVar, nz1Var, j2, d17Var, i7, f, uu5Var9, 0);
                    uu5Var9.r(true);
                    return woiVar;
                }
                uubVar = uubVar2;
                d17Var = d17Var2;
                tkeVar = tkeVar2;
                nz1Var = nz1Var2;
                uu5Var9.i0(-251625961);
                uu5Var9.r(false);
                long j3 = j << 32;
                int i8 = i5 + 48;
                if (z3) {
                    f = 90.0f;
                } else if (uubVar.c) {
                    f = 150.0f;
                } else {
                    f = 210.0f;
                }
                c2i.a(tkeVar, nz1Var, j3, d17Var, i8, f, uu5Var9, 0);
                uu5Var9.r(true);
                return woiVar;
        }
    }

    public /* synthetic */ rj1(qx3 qx3Var, e4a e4aVar, ArrayList arrayList, ega egaVar, gt5 gt5Var) {
        this.q = (byte) 7;
        this.x = qx3Var;
        this.w = e4aVar;
        this.t = arrayList;
        this.u = egaVar;
        this.v = gt5Var;
    }

    public /* synthetic */ rj1(mx6 mx6Var, v30 v30Var, qx3 qx3Var, au6 au6Var, hc3 hc3Var) {
        this.q = (byte) 4;
        this.t = mx6Var;
        this.u = v30Var;
        this.x = qx3Var;
        this.v = au6Var;
        this.w = hc3Var;
    }

    public /* synthetic */ rj1(byte b, e4a e4aVar, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.x = obj;
        this.t = obj2;
        this.u = obj3;
        this.w = e4aVar;
        this.v = obj4;
    }

    public /* synthetic */ rj1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.x = obj;
        this.t = obj2;
        this.u = obj3;
        this.v = obj4;
        this.w = obj5;
    }

    public /* synthetic */ rj1(String str, et5 et5Var, e4a e4aVar, vu6 vu6Var, b4b b4bVar) {
        this.q = (byte) 3;
        this.x = str;
        this.t = et5Var;
        this.w = e4aVar;
        this.u = vu6Var;
        this.v = b4bVar;
    }
}
