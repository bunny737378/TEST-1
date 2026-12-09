package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w31 implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ w31(qx3 qx3Var, List list, b8d b8dVar, e4a e4aVar, ArrayList arrayList, hc3 hc3Var, String str, cyf cyfVar) {
        this.q = (byte) 6;
        this.u = qx3Var;
        this.v = list;
        this.w = b8dVar;
        this.t = e4aVar;
        this.x = arrayList;
        this.y = hc3Var;
        this.z = str;
        this.A = cyfVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        f75 f75Var;
        boolean z2;
        Object obj5;
        int i;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.t;
        Object obj10 = this.x;
        Object obj11 = this.w;
        Object obj12 = this.v;
        Object obj13 = this.u;
        switch (b) {
            case 0:
                lqd lqdVar = (lqd) obj13;
                e4a e4aVar = (e4a) obj9;
                kie kieVar = (kie) obj11;
                Context context = (Context) obj10;
                ti8 ti8Var = (ti8) obj8;
                b41 b41Var = (b41) obj7;
                et5 et5Var = (et5) obj6;
                e4a e4aVar2 = (e4a) obj12;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.d(cf4Var.q) ? 32 : 16;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    sr9 sr9VarH0 = leg.H0(bf3.c0(ttf.d(pr9Var, 1.0f), lqdVar, true), 16.0f, 0.0f, 2);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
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
                    ayc.k(uu5Var, ttf.h(pr9Var, 4.0f + cf4Var.q + 0.0f));
                    m71 m71Var = (m71) e4aVar.getValue();
                    boolean zG = uu5Var.g(e4aVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new d6(e4aVar, (byte) 9);
                        uu5Var.t0(objT);
                    }
                    mbc.d(m71.v, m71Var, (gt5) objT, new j5((byte) 4), ttf.f(pr9Var, 1.0f), 0, 0.0f, 0.0f, 0.0f, uu5Var, 100687872, 736);
                    ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
                    int iOrdinal = ((m71) e4aVar.getValue()).ordinal();
                    if (iOrdinal == 0) {
                        uu5Var.i0(1424146985);
                        lhe lheVar = (lhe) e4aVar2.getValue();
                        boolean zI = uu5Var.i(kieVar);
                        Object objT2 = uu5Var.T();
                        if (zI || objT2 == jy1Var) {
                            objT2 = new q31(kieVar, (byte) 1);
                            uu5Var.t0(objT2);
                        }
                        gt5 gt5Var = (gt5) objT2;
                        boolean zI2 = uu5Var.i(context);
                        Object objT3 = uu5Var.T();
                        if (zI2 || objT3 == jy1Var) {
                            objT3 = new r31(context, (byte) 0);
                            uu5Var.t0(objT3);
                        }
                        gt5 gt5Var2 = (gt5) objT3;
                        boolean zI3 = uu5Var.i(kieVar);
                        Object objT4 = uu5Var.T();
                        if (zI3 || objT4 == jy1Var) {
                            objT4 = new q31(kieVar, (byte) 2);
                            uu5Var.t0(objT4);
                        }
                        gt5 gt5Var3 = (gt5) objT4;
                        boolean zI4 = uu5Var.i(kieVar);
                        Object objT5 = uu5Var.T();
                        if (zI4 || objT5 == jy1Var) {
                            objT5 = new o31(kieVar, (byte) 4);
                            uu5Var.t0(objT5);
                        }
                        et5 et5Var2 = (et5) objT5;
                        boolean zI5 = uu5Var.i(ti8Var) | uu5Var.i(context);
                        Object objT6 = uu5Var.T();
                        if (zI5 || objT6 == jy1Var) {
                            z = false;
                            objT6 = new s31(ti8Var, context, false ? 1 : 0);
                            uu5Var.t0(objT6);
                        } else {
                            z = false;
                        }
                        dbg.k(lheVar, gt5Var, gt5Var2, gt5Var3, et5Var2, (et5) objT6, uu5Var, 0);
                        uu5Var.r(z);
                    } else {
                        if (iOrdinal != 1) {
                            throw q8k.g(1424145589, uu5Var, false);
                        }
                        uu5Var.i0(1424164113);
                        hz1.o(b41Var, et5Var, uu5Var, 0);
                        uu5Var.r(false);
                    }
                    bvc.s(pr9Var, 24.0f, uu5Var, true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                f75 f75VarA = null;
                h75 h75Var = (h75) obj13;
                ea6 ea6Var = (ea6) obj12;
                gt5 gt5Var4 = (gt5) obj11;
                ut5 ut5Var = (ut5) obj10;
                ut5 ut5Var2 = (ut5) obj8;
                gt5 gt5Var5 = (gt5) obj7;
                gt5 gt5Var6 = (gt5) obj6;
                e4a e4aVar3 = (e4a) obj9;
                int iIntValue2 = ((Integer) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var2.e(iIntValue2) ? 32 : 16;
                }
                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    g75 g75Var = (g75) ql2.N0(iIntValue2, (mx6) e4aVar3.getValue());
                    if (g75Var != null) {
                        h75Var.getClass();
                        String str = h75Var.z;
                        f75 f75Var2 = (f75) h75Var.a.get(g75Var);
                        if (f75Var2 != null) {
                            String string = h75Var.c() ? xcg.y1(str).toString() : "";
                            mx6 mx6Var = f75Var2.a;
                            if (string.length() == 0 || mx6Var == null) {
                                f75Var = f75Var2;
                            } else {
                                ArrayList arrayList = new ArrayList();
                                for (Object obj14 : mx6Var) {
                                    if (xcg.K0(((w35) obj14).d, string, true)) {
                                        arrayList.add(obj14);
                                    }
                                }
                                f75VarA = f75.a(f75Var2, ayc.h0(arrayList), false, null, false, false, 30);
                                f75Var = f75VarA;
                            }
                        } else {
                            f75Var = f75VarA;
                        }
                        cs4.h(g75Var, f75Var, h75Var.c() && !xcg.X0(str), g75Var == h75Var.c, new k3b(h75Var.d, h75Var.e), ea6Var, gt5Var4, ut5Var, ut5Var2, gt5Var5, gt5Var6, uu5Var2, 0);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                String str2 = (String) obj13;
                gt5 gt5Var7 = (gt5) obj9;
                e1g e1gVar = (e1g) obj12;
                et5 et5Var3 = (et5) obj6;
                et5 et5Var4 = (et5) obj11;
                ck5 ck5Var = (ck5) obj10;
                String str3 = (String) obj8;
                gt5 gt5Var8 = (gt5) obj7;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= uu5Var3.h(zBooleanValue) ? 32 : 16;
                }
                int i2 = iIntValue4;
                if (!uu5Var3.Y(i2 & 1, (i2 & 145) != 144)) {
                    uu5Var3.b0();
                    return woiVar;
                }
                if (zBooleanValue) {
                    uu5Var3.i0(-1246424903);
                    boolean zG2 = uu5Var3.g(e1gVar) | uu5Var3.g(et5Var3) | uu5Var3.g(et5Var4);
                    Object objT7 = uu5Var3.T();
                    if (zG2 || objT7 == jy1Var) {
                        z2 = false;
                        y4a y4aVar = new y4a(e1gVar, et5Var3, et5Var4, (byte) 0);
                        uu5Var3.t0(y4aVar);
                        obj5 = y4aVar;
                    } else {
                        z2 = false;
                        obj5 = objT7;
                    }
                    n7b.G(str2, gt5Var7, (et5) obj5, ck5Var, ual.d0(R.string.my_comments_search_hint, uu5Var3), 40.0f, ttf.f(pr9Var, 1.0f), uu5Var3, 1575936);
                    uu5Var3.r(z2);
                    return woiVar;
                }
                uu5Var3.i0(-1245807662);
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                qg1 qg1Var = xe8.E;
                xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var3, 48);
                int iHashCode2 = Long.hashCode(uu5Var3.U);
                scb scbVarM2 = uu5Var3.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarF);
                u03.d.getClass();
                uu5Var3.m0();
                boolean z3 = uu5Var3.T;
                za7 za7Var = ci7.l0;
                if (z3) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var3, xhdVarA);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var3, scbVarM2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var3, numValueOf);
                tl8.K(uu5Var3);
                e00 e00Var4 = akd.w;
                sr9 sr9VarF2 = zr4.F(bvc.h(uu5Var3, sr9VarF1, e00Var4, 1.0f, true), uu5Var3);
                xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var3, 54);
                int iHashCode3 = Long.hashCode(uu5Var3.U);
                scb scbVarM3 = uu5Var3.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarF2);
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(za7Var);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(e00Var, uu5Var3, xhdVarA2);
                tl8.P(e00Var2, uu5Var3, scbVarM3);
                tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                tl8.P(e00Var4, uu5Var3, sr9VarF3);
                boolean z4 = uu5Var3.k(m26.b) != null;
                uu5Var3.i0(583420396);
                for (k3b k3bVar : b5a.a) {
                    String str4 = (String) k3bVar.q;
                    String strD0 = ual.d0(((Number) k3bVar.t).intValue(), uu5Var3);
                    boolean zI6 = e77.i(str3, str4);
                    boolean zG3 = uu5Var3.g(gt5Var8) | uu5Var3.g(str4);
                    Object objT8 = uu5Var3.T();
                    Object obj15 = objT8;
                    if (zG3 || objT8 == jy1Var) {
                        hn4 hn4Var = new hn4((byte) 2, gt5Var8, str4);
                        uu5Var3.t0(hn4Var);
                        obj15 = hn4Var;
                    }
                    et5 et5Var5 = (et5) obj15;
                    if (z4) {
                        uu5Var3.i0(1301017413);
                        as4.e(strD0, zI6, et5Var5, null, false, null, uu5Var3, 0, 56);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1301160168);
                        q6e.e(strD0, zI6, et5Var5, false, null, uu5Var3, 0, 24);
                        uu5Var3.r(false);
                    }
                }
                uu5Var3.r(false);
                uu5Var3.r(true);
                m26.f(null, ul8.N(-2102601378, new k21(et5Var4, (byte) 6), uu5Var3), uu5Var3, 48, 1);
                uu5Var3.r(true);
                uu5Var3.r(false);
                return woiVar;
            case 3:
                rja rjaVar = (rja) obj13;
                ti8 ti8Var2 = (ti8) obj8;
                et5 et5Var6 = (et5) obj6;
                et5 et5Var7 = (et5) obj12;
                Context context2 = (Context) obj10;
                gce gceVar = (gce) obj11;
                do7 do7Var = (do7) obj7;
                e4a e4aVar4 = (e4a) obj9;
                cf4 cf4Var2 = (cf4) obj2;
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= uu5Var4.d(cf4Var2.q) ? 32 : 16;
                }
                if (uu5Var4.Y(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    List list = eja.a;
                    mja mjaVar = (mja) e4aVar4.getValue();
                    boolean zI7 = uu5Var4.i(rjaVar) | uu5Var4.i(ti8Var2);
                    Object objT9 = uu5Var4.T();
                    if (zI7 || objT9 == jy1Var) {
                        objT9 = new fu6(rjaVar, ti8Var2, (byte) 23);
                        uu5Var4.t0(objT9);
                    }
                    gt5 gt5Var9 = (gt5) objT9;
                    boolean zI8 = uu5Var4.i(rjaVar);
                    Object objT10 = uu5Var4.T();
                    if (zI8 || objT10 == jy1Var) {
                        objT10 = new ija(rjaVar, (byte) 1);
                        uu5Var4.t0(objT10);
                    }
                    gt5 gt5Var10 = (gt5) objT10;
                    boolean zI9 = uu5Var4.i(rjaVar);
                    Object objT11 = uu5Var4.T();
                    if (zI9 || objT11 == jy1Var) {
                        objT11 = new ija(rjaVar, (byte) 2);
                        uu5Var4.t0(objT11);
                    }
                    gt5 gt5Var11 = (gt5) objT11;
                    boolean zI10 = uu5Var4.i(rjaVar);
                    Object objT12 = uu5Var4.T();
                    if (zI10 || objT12 == jy1Var) {
                        objT12 = new ija(rjaVar, (byte) 3);
                        uu5Var4.t0(objT12);
                    }
                    gt5 gt5Var12 = (gt5) objT12;
                    boolean zI11 = uu5Var4.i(rjaVar);
                    Object objT13 = uu5Var4.T();
                    if (zI11 || objT13 == jy1Var) {
                        objT13 = new ija(rjaVar, (byte) 4);
                        uu5Var4.t0(objT13);
                    }
                    gt5 gt5Var13 = (gt5) objT13;
                    boolean zI12 = uu5Var4.i(rjaVar);
                    Object objT14 = uu5Var4.T();
                    if (zI12 || objT14 == jy1Var) {
                        objT14 = new ija(rjaVar, (byte) 5);
                        uu5Var4.t0(objT14);
                    }
                    gt5 gt5Var14 = (gt5) objT14;
                    boolean zI13 = uu5Var4.i(rjaVar);
                    Object objT15 = uu5Var4.T();
                    if (zI13 || objT15 == jy1Var) {
                        objT15 = new ija(rjaVar, (byte) 6);
                        uu5Var4.t0(objT15);
                    }
                    gt5 gt5Var15 = (gt5) objT15;
                    boolean zI14 = uu5Var4.i(rjaVar);
                    Object objT16 = uu5Var4.T();
                    if (zI14 || objT16 == jy1Var) {
                        objT16 = new ija(rjaVar, (byte) 7);
                        uu5Var4.t0(objT16);
                    }
                    gt5 gt5Var16 = (gt5) objT16;
                    boolean zI15 = uu5Var4.i(rjaVar);
                    Object objT17 = uu5Var4.T();
                    if (zI15 || objT17 == jy1Var) {
                        objT17 = new ija(rjaVar, (byte) 8);
                        uu5Var4.t0(objT17);
                    }
                    gt5 gt5Var17 = (gt5) objT17;
                    boolean zI16 = uu5Var4.i(rjaVar);
                    Object objT18 = uu5Var4.T();
                    if (zI16 || objT18 == jy1Var) {
                        objT18 = new ija(rjaVar, (byte) 9);
                        uu5Var4.t0(objT18);
                    }
                    gt5 gt5Var18 = (gt5) objT18;
                    boolean zI17 = uu5Var4.i(context2);
                    Object objT19 = uu5Var4.T();
                    if (zI17 || objT19 == jy1Var) {
                        objT19 = new zf2(context2, (byte) 2);
                        uu5Var4.t0(objT19);
                    }
                    h7e.p(list, new dja(mjaVar, gt5Var9, gt5Var10, gt5Var11, gt5Var12, gt5Var13, gt5Var14, gt5Var15, gt5Var16, gt5Var17, gt5Var18, et5Var6, et5Var7, (et5) objT19), gceVar, null, null, do7Var, cf4Var2.q, null, lyb.y, uu5Var4, 100663360 | ((iIntValue5 << 15) & 3670016), 152);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                igb igbVar = (igb) obj13;
                do7 do7Var2 = (do7) obj12;
                ea6 ea6Var2 = (ea6) obj11;
                gt5 gt5Var19 = (gt5) obj10;
                gt5 gt5Var20 = (gt5) obj8;
                gt5 gt5Var21 = (gt5) obj7;
                gt5 gt5Var22 = (gt5) obj6;
                e4a e4aVar5 = (e4a) obj9;
                k3b k3bVar2 = (k3b) obj2;
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                k3bVar2.getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= (iIntValue6 & 64) == 0 ? uu5Var5.g(k3bVar2) : uu5Var5.i(k3bVar2) ? 32 : 16;
                }
                if (uu5Var5.Y(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    boolean zBooleanValue2 = ((Boolean) k3bVar2.q).booleanValue();
                    yd9 yd9Var = (yd9) k3bVar2.t;
                    if (zBooleanValue2) {
                        uu5Var5.i0(-595849130);
                        vbb.n(0, uu5Var5);
                        uu5Var5.r(false);
                    } else if (yd9Var != null) {
                        uu5Var5.i0(-595847446);
                        String strT = ck7.T(yd9Var, uu5Var5);
                        boolean zI18 = uu5Var5.i(igbVar);
                        Object objT20 = uu5Var5.T();
                        if (zI18 || objT20 == jy1Var) {
                            objT20 = new kfb(igbVar, (byte) 3);
                            uu5Var5.t0(objT20);
                        }
                        vbb.e(strT, (et5) objT20, uu5Var5, 0);
                        uu5Var5.r(false);
                    } else if (((bgb) e4aVar5.getValue()).c != null) {
                        uu5Var5.i0(-1291189383);
                        bgb bgbVar = (bgb) e4aVar5.getValue();
                        boolean zI19 = uu5Var5.i(igbVar);
                        Object objT21 = uu5Var5.T();
                        if (zI19 || objT21 == jy1Var) {
                            wfb wfbVar = new wfb(1, igbVar, igb.class, "onAction", "onAction(Lcom/cinopsys/movieshows/ui/screens/detail/person/PersonDetailAction;)V", 0, (byte) 0);
                            uu5Var5.t0(wfbVar);
                            objT21 = wfbVar;
                        }
                        vbb.p(bgbVar, do7Var2, ea6Var2, (gt5) ((fu5) objT21), gt5Var19, gt5Var20, gt5Var21, gt5Var22, uu5Var5, 0);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(-1290682502);
                        uu5Var5.r(false);
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                ik4 ik4Var = (ik4) obj13;
                gt5 gt5Var23 = (gt5) obj9;
                e1g e1gVar2 = (e1g) obj12;
                et5 et5Var8 = (et5) obj6;
                et5 et5Var9 = (et5) obj11;
                ck5 ck5Var2 = (ck5) obj10;
                cz2 cz2Var = (cz2) obj8;
                et5 et5Var10 = (et5) obj7;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue7 & 48) == 0) {
                    iIntValue7 |= uu5Var6.h(zBooleanValue3) ? 32 : 16;
                }
                if (!uu5Var6.Y(iIntValue7 & 1, (iIntValue7 & 145) != 144)) {
                    uu5Var6.b0();
                } else if (zBooleanValue3) {
                    uu5Var6.i0(227694236);
                    String str5 = ik4Var.c;
                    boolean zG4 = uu5Var6.g(e1gVar2) | uu5Var6.g(et5Var8) | uu5Var6.g(et5Var9);
                    Object objT22 = uu5Var6.T();
                    if (zG4 || objT22 == jy1Var) {
                        objT22 = new y4a(e1gVar2, et5Var8, et5Var9, (byte) 2);
                        uu5Var6.t0(objT22);
                    }
                    n7b.G(str5, gt5Var23, (et5) objT22, ck5Var2, ual.d0(R.string.search_titles_placeholder, uu5Var6), 40.0f, ttf.f(pr9Var, 1.0f), uu5Var6, 1772544);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.i0(228306083);
                    sr9 sr9VarF4 = ttf.f(pr9Var, 1.0f);
                    qg1 qg1Var2 = xe8.E;
                    ce0 ce0Var = jn4.a;
                    xhd xhdVarA3 = uhd.a(ce0Var, qg1Var2, uu5Var6, 48);
                    int iHashCode4 = Long.hashCode(uu5Var6.U);
                    scb scbVarM4 = uu5Var6.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var6, sr9VarF4);
                    u03.d.getClass();
                    uu5Var6.m0();
                    boolean z5 = uu5Var6.T;
                    za7 za7Var2 = ci7.l0;
                    if (z5) {
                        uu5Var6.l(za7Var2);
                    } else {
                        uu5Var6.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var6, xhdVarA3);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var6, scbVarM4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var6, numValueOf2);
                    tl8.K(uu5Var6);
                    e00 e00Var8 = akd.w;
                    sr9 sr9VarJ0 = leg.J0(bvc.h(uu5Var6, sr9VarF5, e00Var8, 1.0f, true), 0.0f, 0.0f, 12.0f, 0.0f, 11);
                    xhd xhdVarA4 = uhd.a(ce0Var, qg1Var2, uu5Var6, 48);
                    int iHashCode5 = Long.hashCode(uu5Var6.U);
                    scb scbVarM5 = uu5Var6.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var6, sr9VarJ0);
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var2);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(e00Var5, uu5Var6, xhdVarA4);
                    tl8.P(e00Var6, uu5Var6, scbVarM5);
                    tb2.x(iHashCode5, uu5Var6, e00Var7, uu5Var6);
                    tl8.P(e00Var8, uu5Var6, sr9VarF6);
                    rk4 rk4Var = ik4Var.a;
                    rk4Var.getClass();
                    int iOrdinal2 = rk4Var.ordinal();
                    if (iOrdinal2 == 0) {
                        i = R.string.sort_title;
                    } else {
                        if (iOrdinal2 != 1) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.sort_dropped_date;
                    }
                    aab.P(ual.d0(i, uu5Var6), Boolean.valueOf(ik4Var.b == i1g.q), et5Var10, null, uu5Var6, 0);
                    uu5Var6.r(true);
                    aab.R(cz2Var, et5Var9, null, uu5Var6, 0, 4);
                    uu5Var6.r(true);
                    uu5Var6.r(false);
                }
                return woiVar;
            case 6:
                qx3 qx3Var = (qx3) obj13;
                List list2 = (List) obj12;
                b8d b8dVar = (b8d) obj11;
                e4a e4aVar6 = (e4a) obj9;
                ArrayList arrayList2 = (ArrayList) obj10;
                hc3 hc3Var = (hc3) obj8;
                String str6 = (String) obj7;
                cyf cyfVar = (cyf) obj6;
                do2 do2Var = (do2) obj;
                cf4 cf4Var3 = (cf4) obj2;
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                do2Var.getClass();
                int i3 = (iIntValue8 & 6) == 0 ? (uu5Var7.g(do2Var) ? 4 : 2) | iIntValue8 : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i3 |= uu5Var7.d(cf4Var3.q) ? 32 : 16;
                }
                if (uu5Var7.Y(i3 & 1, (i3 & 147) != 146)) {
                    sr9 sr9VarF7 = ttf.f(do2Var.b(1.0f, pr9Var, true), 1.0f);
                    boolean zI20 = uu5Var7.i(list2);
                    Object objT23 = uu5Var7.T();
                    if (zI20 || objT23 == jy1Var) {
                        objT23 = new wt0(list2, (byte) 6);
                        uu5Var7.t0(objT23);
                    }
                    e77.d(qx3Var, sr9VarF7, null, null, 1, 0.0f, null, null, false, (gt5) objT23, null, null, null, null, ul8.N(-1506861999, new w31(list2, arrayList2, cf4Var3, b8dVar, e4aVar6, hc3Var, str6, cyfVar), uu5Var7), uu5Var7, 24576, 196608, 31724);
                    boolean zI21 = uu5Var7.i(list2) | uu5Var7.g(qx3Var) | uu5Var7.g(e4aVar6) | uu5Var7.i(b8dVar);
                    Object objT24 = uu5Var7.T();
                    if (zI21 || objT24 == jy1Var) {
                        t01 t01Var = new t01((Object) list2, (Object) qx3Var, (Object) b8dVar, e4aVar6, (byte) 15);
                        uu5Var7.t0(t01Var);
                        objT24 = t01Var;
                    }
                    rpe.y((et5) objT24, hoe.R(leg.F0(ttf.f(pr9Var, 1.0f), 16.0f)), false, null, null, null, ihk.D, uu5Var7, 805306368, 508);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            default:
                List list3 = (List) obj13;
                ArrayList arrayList3 = (ArrayList) obj12;
                cf4 cf4Var4 = (cf4) obj11;
                final b8d b8dVar2 = (b8d) obj10;
                final e4a e4aVar7 = (e4a) obj9;
                final hc3 hc3Var2 = (hc3) obj8;
                final String str7 = (String) obj7;
                final cyf cyfVar2 = (cyf) obj6;
                int iIntValue9 = ((Integer) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue10 & 48) == 0) {
                    iIntValue10 |= uu5Var8.e(iIntValue9) ? 32 : 16;
                }
                int i4 = iIntValue10;
                if (uu5Var8.Y(i4 & 1, (i4 & 145) != 144)) {
                    final kcc kccVar = (kcc) ql2.N0(iIntValue9, list3);
                    if (kccVar != null) {
                        do7 do7Var3 = (do7) arrayList3.get(iIntValue9);
                        et5 et5VarB = f8d.b(uu5Var8);
                        float f = cf4Var4.q;
                        float f2 = cf4Var4.q;
                        s1b s1bVarM = leg.M(0.0f, f, 0.0f, 0.0f, 13);
                        boolean zG5 = uu5Var8.g(et5VarB) | uu5Var8.i(b8dVar2) | uu5Var8.e(kccVar.ordinal());
                        Object objT25 = uu5Var8.T();
                        Object obj16 = objT25;
                        if (zG5 || objT25 == jy1Var) {
                            u7d u7dVar = new u7d(et5VarB, b8dVar2, kccVar, null);
                            uu5Var8.t0(u7dVar);
                            obj16 = u7dVar;
                        }
                        final h9d h9dVarG0 = q7b.g0(do7Var3, s1bVarM, (wt5) obj16, uu5Var8, 12);
                        int iOrdinal3 = kccVar.ordinal();
                        if (iOrdinal3 == 0) {
                            uu5Var8.i0(73003627);
                            final mx6 mx6Var2 = ((w7d) e4aVar7.getValue()).b;
                            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                            s1b s1bVarM2 = leg.M(16.0f, f2, 16.0f, 0.0f, 8);
                            boolean zG6 = uu5Var8.g(mx6Var2) | uu5Var8.g(h9dVarG0) | uu5Var8.g(e4aVar7) | uu5Var8.e(kccVar.ordinal()) | uu5Var8.i(hc3Var2) | uu5Var8.g(str7) | uu5Var8.i(b8dVar2);
                            Object objT26 = uu5Var8.T();
                            if (zG6 || objT26 == jy1Var) {
                                final byte b2 = 0;
                                objT26 = new gt5() { // from class: q7d
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj17) {
                                        byte b3 = b2;
                                        woi woiVar2 = woi.a;
                                        switch (b3) {
                                            case 0:
                                                mn7 mn7Var = (mn7) obj17;
                                                mn7Var.getClass();
                                                adb adbVar = new adb((byte) 19);
                                                mx6 mx6Var3 = mx6Var2;
                                                mn7Var.u0(((k0) mx6Var3).b(), new dbc(adbVar, mx6Var3, (byte) 20), new sac(mx6Var3, (byte) 17), new cz2(2039820996, true, new v7d(mx6Var3, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 0)));
                                                break;
                                            case 1:
                                                mn7 mn7Var2 = (mn7) obj17;
                                                mn7Var2.getClass();
                                                adb adbVar2 = new adb((byte) 17);
                                                mx6 mx6Var4 = mx6Var2;
                                                mn7Var2.u0(((k0) mx6Var4).b(), new dbc(adbVar2, mx6Var4, (byte) 21), new sac(mx6Var4, (byte) 18), new cz2(2039820996, true, new v7d(mx6Var4, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 1)));
                                                break;
                                            default:
                                                mn7 mn7Var3 = (mn7) obj17;
                                                mn7Var3.getClass();
                                                adb adbVar3 = new adb((byte) 18);
                                                mx6 mx6Var5 = mx6Var2;
                                                mn7Var3.u0(((k0) mx6Var5).b(), new dbc(adbVar3, mx6Var5, (byte) 22), new sac(mx6Var5, (byte) 19), new cz2(2039820996, true, new v7d(mx6Var5, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 2)));
                                                break;
                                        }
                                        return woiVar2;
                                    }
                                };
                                uu5Var8.t0(objT26);
                            }
                            gk7.b(sr9VarD, do7Var3, s1bVarM2, null, null, null, false, null, null, (gt5) objT26, uu5Var8, 6, 0, 1016);
                            uu5Var8.r(false);
                        } else if (iOrdinal3 == 1) {
                            uu5Var8.i0(74989425);
                            final mx6 mx6Var3 = ((w7d) e4aVar7.getValue()).c;
                            sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                            s1b s1bVarM3 = leg.M(16.0f, f2, 16.0f, 0.0f, 8);
                            boolean zG7 = uu5Var8.g(mx6Var3) | uu5Var8.g(h9dVarG0) | uu5Var8.g(e4aVar7) | uu5Var8.e(kccVar.ordinal()) | uu5Var8.i(hc3Var2) | uu5Var8.g(str7) | uu5Var8.i(b8dVar2);
                            Object objT27 = uu5Var8.T();
                            if (zG7 || objT27 == jy1Var) {
                                final byte b3 = 1;
                                objT27 = new gt5() { // from class: q7d
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj17) {
                                        byte b4 = b3;
                                        woi woiVar2 = woi.a;
                                        switch (b4) {
                                            case 0:
                                                mn7 mn7Var = (mn7) obj17;
                                                mn7Var.getClass();
                                                adb adbVar = new adb((byte) 19);
                                                mx6 mx6Var4 = mx6Var3;
                                                mn7Var.u0(((k0) mx6Var4).b(), new dbc(adbVar, mx6Var4, (byte) 20), new sac(mx6Var4, (byte) 17), new cz2(2039820996, true, new v7d(mx6Var4, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 0)));
                                                break;
                                            case 1:
                                                mn7 mn7Var2 = (mn7) obj17;
                                                mn7Var2.getClass();
                                                adb adbVar2 = new adb((byte) 17);
                                                mx6 mx6Var5 = mx6Var3;
                                                mn7Var2.u0(((k0) mx6Var5).b(), new dbc(adbVar2, mx6Var5, (byte) 21), new sac(mx6Var5, (byte) 18), new cz2(2039820996, true, new v7d(mx6Var5, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 1)));
                                                break;
                                            default:
                                                mn7 mn7Var3 = (mn7) obj17;
                                                mn7Var3.getClass();
                                                adb adbVar3 = new adb((byte) 18);
                                                mx6 mx6Var6 = mx6Var3;
                                                mn7Var3.u0(((k0) mx6Var6).b(), new dbc(adbVar3, mx6Var6, (byte) 22), new sac(mx6Var6, (byte) 19), new cz2(2039820996, true, new v7d(mx6Var6, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 2)));
                                                break;
                                        }
                                        return woiVar2;
                                    }
                                };
                                uu5Var8.t0(objT27);
                            }
                            gk7.b(sr9VarD2, do7Var3, s1bVarM3, null, null, null, false, null, null, (gt5) objT27, uu5Var8, 6, 0, 1016);
                            uu5Var8.r(false);
                        } else {
                            if (iOrdinal3 != 2) {
                                throw q8k.g(-690379462, uu5Var8, false);
                            }
                            uu5Var8.i0(76969581);
                            final mx6 mx6Var4 = ((w7d) e4aVar7.getValue()).d;
                            sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                            s1b s1bVarM4 = leg.M(16.0f, f2, 16.0f, 0.0f, 8);
                            boolean zG8 = uu5Var8.g(mx6Var4) | uu5Var8.g(h9dVarG0) | uu5Var8.g(e4aVar7) | uu5Var8.e(kccVar.ordinal()) | uu5Var8.i(hc3Var2) | uu5Var8.g(str7) | uu5Var8.i(b8dVar2);
                            Object objT28 = uu5Var8.T();
                            if (zG8 || objT28 == jy1Var) {
                                final byte b4 = 2;
                                objT28 = new gt5() { // from class: q7d
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj17) {
                                        byte b5 = b4;
                                        woi woiVar2 = woi.a;
                                        switch (b5) {
                                            case 0:
                                                mn7 mn7Var = (mn7) obj17;
                                                mn7Var.getClass();
                                                adb adbVar = new adb((byte) 19);
                                                mx6 mx6Var5 = mx6Var4;
                                                mn7Var.u0(((k0) mx6Var5).b(), new dbc(adbVar, mx6Var5, (byte) 20), new sac(mx6Var5, (byte) 17), new cz2(2039820996, true, new v7d(mx6Var5, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 0)));
                                                break;
                                            case 1:
                                                mn7 mn7Var2 = (mn7) obj17;
                                                mn7Var2.getClass();
                                                adb adbVar2 = new adb((byte) 17);
                                                mx6 mx6Var6 = mx6Var4;
                                                mn7Var2.u0(((k0) mx6Var6).b(), new dbc(adbVar2, mx6Var6, (byte) 21), new sac(mx6Var6, (byte) 18), new cz2(2039820996, true, new v7d(mx6Var6, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 1)));
                                                break;
                                            default:
                                                mn7 mn7Var3 = (mn7) obj17;
                                                mn7Var3.getClass();
                                                adb adbVar3 = new adb((byte) 18);
                                                mx6 mx6Var7 = mx6Var4;
                                                mn7Var3.u0(((k0) mx6Var7).b(), new dbc(adbVar3, mx6Var7, (byte) 22), new sac(mx6Var7, (byte) 19), new cz2(2039820996, true, new v7d(mx6Var7, h9dVarG0, b8dVar2, e4aVar7, kccVar, hc3Var2, str7, cyfVar2, (byte) 2)));
                                                break;
                                        }
                                        return woiVar2;
                                    }
                                };
                                uu5Var8.t0(objT28);
                            }
                            gk7.b(sr9VarD3, do7Var3, s1bVarM4, null, null, null, false, null, null, (gt5) objT28, uu5Var8, 6, 0, 1016);
                            uu5Var8.r(false);
                        }
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ w31(rja rjaVar, ti8 ti8Var, et5 et5Var, et5 et5Var2, Context context, gce gceVar, do7 do7Var, e4a e4aVar) {
        this.q = (byte) 3;
        this.u = rjaVar;
        this.y = ti8Var;
        this.A = et5Var;
        this.v = et5Var2;
        this.x = context;
        this.w = gceVar;
        this.z = do7Var;
        this.t = e4aVar;
    }

    public /* synthetic */ w31(lqd lqdVar, e4a e4aVar, kie kieVar, Context context, ti8 ti8Var, b41 b41Var, et5 et5Var, e4a e4aVar2) {
        this.q = (byte) 0;
        this.u = lqdVar;
        this.t = e4aVar;
        this.w = kieVar;
        this.x = context;
        this.y = ti8Var;
        this.z = b41Var;
        this.A = et5Var;
        this.v = e4aVar2;
    }

    public /* synthetic */ w31(Object obj, gt5 gt5Var, e1g e1gVar, et5 et5Var, et5 et5Var2, ck5 ck5Var, Object obj2, qt5 qt5Var, byte b) {
        this.q = b;
        this.u = obj;
        this.t = gt5Var;
        this.v = e1gVar;
        this.A = et5Var;
        this.w = et5Var2;
        this.x = ck5Var;
        this.y = obj2;
        this.z = qt5Var;
    }

    public /* synthetic */ w31(Object obj, Object obj2, Object obj3, qt5 qt5Var, qt5 qt5Var2, gt5 gt5Var, gt5 gt5Var2, e4a e4aVar, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = qt5Var;
        this.y = qt5Var2;
        this.z = gt5Var;
        this.A = gt5Var2;
        this.t = e4aVar;
    }

    public /* synthetic */ w31(List list, ArrayList arrayList, cf4 cf4Var, b8d b8dVar, e4a e4aVar, hc3 hc3Var, String str, cyf cyfVar) {
        this.q = (byte) 7;
        this.u = list;
        this.v = arrayList;
        this.w = cf4Var;
        this.x = b8dVar;
        this.t = e4aVar;
        this.y = hc3Var;
        this.z = str;
        this.A = cyfVar;
    }
}
