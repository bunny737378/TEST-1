package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ag0 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public ag0(x73 x73Var, e4a e4aVar, p93 p93Var, hc3 hc3Var, String str, cyf cyfVar) {
        this.q = (byte) 1;
        this.u = x73Var;
        this.v = e4aVar;
        this.w = p93Var;
        this.x = hc3Var;
        this.t = str;
        this.y = cyfVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        l76 l76Var;
        ejh ejhVar;
        ejh ejhVar2;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        uu5 uu5Var;
        qrc qrcVar;
        int i7;
        et5 et5Var;
        ne6 ne6Var;
        int i8;
        int i9;
        fed fedVar;
        int i10;
        byte b = this.q;
        byte b2 = 3;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj5 = this.u;
        Object obj6 = this.x;
        Object obj7 = this.t;
        Object obj8 = this.w;
        Object obj9 = this.y;
        Object obj10 = this.v;
        byte b3 = 1;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                mg0 mg0Var = (mg0) obj6;
                String str = (String) obj7;
                dw6 dw6Var = (dw6) obj10;
                l76 l76Var2 = (l76) obj8;
                if ((iIntValue2 & 6) == 0) {
                    i = (uu5Var2.g(qk7Var) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var2.e(iIntValue) ? 32 : 16;
                }
                if (uu5Var2.Y(i & 1, (i & 147) != 146)) {
                    ejh ejhVar3 = (ejh) ((List) obj5).get(iIntValue);
                    uu5Var2.i0(-57849050);
                    dw6 dw6Var2 = (dw6) obj10;
                    boolean z2 = str != null && e77.i(ejhVar3.a("original"), str);
                    boolean zI = uu5Var2.i(l76Var2) | uu5Var2.i(mg0Var) | uu5Var2.i(ejhVar3) | uu5Var2.e(dw6Var.ordinal());
                    Object objT = uu5Var2.T();
                    if (zI || objT == jy1Var) {
                        objT = new yf0(l76Var2, mg0Var, ejhVar3, dw6Var, (byte) 0);
                        l76Var = l76Var2;
                        ejhVar = ejhVar3;
                        uu5Var2.t0(objT);
                    } else {
                        ejhVar = ejhVar3;
                        l76Var = l76Var2;
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zI2 = uu5Var2.i(l76Var) | uu5Var2.g((vt5) obj9) | uu5Var2.e(dw6Var.ordinal()) | ((((i & 112) ^ 48) > 32 && uu5Var2.e(iIntValue)) || (i & 48) == 32) | uu5Var2.i(ejhVar);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        ejh ejhVar4 = ejhVar;
                        objT2 = new zf0((l76) obj8, (vt5) obj9, (dw6) obj10, iIntValue, ejhVar4);
                        ejhVar2 = ejhVar4;
                        uu5Var2.t0(objT2);
                    } else {
                        ejhVar2 = ejhVar;
                    }
                    k2g.e(ejhVar2, dw6Var2, z2, et5Var2, (et5) objT2, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 1:
                x73 x73Var = (x73) obj5;
                l8d l8dVar = (l8d) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                l8dVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    i2 = iIntValue3 | (uu5Var3.g(l8dVar) ? 4 : 2);
                } else {
                    i2 = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i2 |= uu5Var3.h(zBooleanValue) ? 32 : 16;
                }
                if (uu5Var3.Y(i2 & 1, (i2 & 147) != 146)) {
                    f8d.a(zBooleanValue, ttf.f(pr9Var, 1.0f), ul8.N(-70374726, new i93(x73Var, ((l93) ((e4a) obj10).getValue()).b.contains(x73Var), (p93) obj8, (e4a) obj10, (hc3) obj6, (String) obj7, l8dVar, (cyf) obj9), uu5Var3), uu5Var3, ((i2 >> 3) & 14) | 432);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 2:
                rl7 rl7Var = (rl7) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue5 = ((Number) obj4).intValue();
                wt5 wt5Var = (wt5) obj8;
                ut5 ut5Var = (ut5) obj7;
                ea4 ea4Var = (ea4) obj10;
                if ((iIntValue5 & 6) == 0) {
                    i3 = (uu5Var4.g(rl7Var) ? 4 : 2) | iIntValue5;
                } else {
                    i3 = iIntValue5;
                }
                if ((iIntValue5 & 48) == 0) {
                    i3 |= uu5Var4.e(iIntValue4) ? 32 : 16;
                }
                if (uu5Var4.Y(i3 & 1, (i3 & 147) != 146)) {
                    ev1 ev1Var = (ev1) ((mx6) obj5).get(iIntValue4);
                    uu5Var4.i0(-1371356912);
                    if (ev1Var.h == null) {
                        uu5Var4.i0(-1371400499);
                        String str2 = ev1Var.a;
                        boolean zI3 = uu5Var4.i(ea4Var) | uu5Var4.g(ev1Var);
                        Object objT3 = uu5Var4.T();
                        if (zI3 || objT3 == jy1Var) {
                            z = false;
                            objT3 = new m94(ea4Var, ev1Var, null, (byte) 0);
                            uu5Var4.t0(objT3);
                        } else {
                            z = false;
                        }
                        jn4.h((ut5) objT3, uu5Var4, str2);
                        uu5Var4.r(z);
                    } else {
                        uu5Var4.i0(-1370727799);
                        uu5Var4.r(false);
                    }
                    sr9 sr9VarB = et9.b(rl7Var, true);
                    wv0 wv0Var = ((u94) ((e4a) obj6).getValue()).E;
                    if (wv0Var == wv0.w) {
                        wv0Var = wv0.u;
                    }
                    wv0 wv0Var2 = wv0Var;
                    boolean zG = uu5Var4.g(ut5Var) | uu5Var4.g(ev1Var);
                    Object objT4 = uu5Var4.T();
                    if (zG || objT4 == jy1Var) {
                        objT4 = new n94(ut5Var, ev1Var, (byte) 0);
                        uu5Var4.t0(objT4);
                    }
                    gt5 gt5Var = (gt5) objT4;
                    boolean zG2 = uu5Var4.g(wt5Var);
                    Object objT5 = uu5Var4.T();
                    if (zG2 || objT5 == jy1Var) {
                        objT5 = new o94(wt5Var, (byte) 0);
                        uu5Var4.t0(objT5);
                    }
                    gt5 gt5Var2 = (gt5) objT5;
                    boolean zG3 = uu5Var4.g(ev1Var);
                    Object objT6 = uu5Var4.T();
                    if (zG3 || objT6 == jy1Var) {
                        objT6 = new g6(ev1Var, (e4a) obj9, (byte) 22);
                        uu5Var4.t0(objT6);
                    }
                    u6e.e(ev1Var, gt5Var, gt5Var2, (gt5) objT6, sr9VarB, false, wv0Var2, false, uu5Var4, 12582912, 32);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 3:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue6 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue7 = ((Number) obj4).intValue();
                ut5 ut5Var2 = (ut5) obj8;
                a6a a6aVar = (a6a) obj7;
                ea4 ea4Var2 = (ea4) obj10;
                if ((iIntValue7 & 6) == 0) {
                    i4 = (uu5Var5.g(rl7Var2) ? 4 : 2) | iIntValue7;
                } else {
                    i4 = iIntValue7;
                }
                if ((iIntValue7 & 48) == 0) {
                    i4 |= uu5Var5.e(iIntValue6) ? 32 : 16;
                }
                if (uu5Var5.Y(i4 & 1, (i4 & 147) != 146)) {
                    cw1 cw1Var = (cw1) ((mx6) obj5).get(iIntValue6);
                    uu5Var5.i0(-196284314);
                    if (cw1Var.h == null) {
                        uu5Var5.i0(-196401433);
                        String str3 = cw1Var.a;
                        boolean zI4 = uu5Var5.i(ea4Var2) | uu5Var5.g(cw1Var);
                        Object objT7 = uu5Var5.T();
                        if (zI4 || objT7 == jy1Var) {
                            objT7 = new p94(ea4Var2, cw1Var, null, (byte) 0);
                            uu5Var5.t0(objT7);
                        }
                        jn4.h((ut5) objT7, uu5Var5, str3);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(-195734499);
                        uu5Var5.r(false);
                    }
                    sr9 sr9VarB2 = et9.b(rl7Var2, true);
                    q0a q0aVar = new q0a(cw1Var.a, cw1Var.b, cw1Var.c, cw1Var.d, cw1Var.f, cw1Var.h, cw1Var.i, cw1Var.k, cw1Var.l, cw1Var.m, cw1Var.n, cw1Var.o, cw1Var.p, true);
                    wv0 wv0Var3 = ((u94) ((e4a) obj6).getValue()).E;
                    if (wv0Var3 == wv0.w) {
                        wv0Var3 = wv0.u;
                    }
                    wv0 wv0Var4 = wv0Var3;
                    boolean zI5 = uu5Var5.i(a6aVar) | uu5Var5.g(cw1Var) | uu5Var5.g(ut5Var2);
                    Object objT8 = uu5Var5.T();
                    if (zI5 || objT8 == jy1Var) {
                        objT8 = new q94(a6aVar, cw1Var, ut5Var2, (byte) 0);
                        uu5Var5.t0(objT8);
                    }
                    et5 et5Var3 = (et5) objT8;
                    boolean zG4 = uu5Var5.g(cw1Var);
                    Object objT9 = uu5Var5.T();
                    if (zG4 || objT9 == jy1Var) {
                        objT9 = new r94(cw1Var, (e4a) obj9, (byte) 0);
                        uu5Var5.t0(objT9);
                    }
                    ck7.m(q0aVar, et5Var3, sr9VarB2, (et5) objT9, false, false, null, wv0Var4, false, null, uu5Var5, 24576, 864);
                    uu5Var5.r(false);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 4:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue8 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue9 = ((Number) obj4).intValue();
                gt5 gt5Var3 = (gt5) obj9;
                gt5 gt5Var4 = (gt5) obj6;
                e4a e4aVar = (e4a) obj8;
                e4a e4aVar2 = (e4a) obj7;
                et5 et5Var4 = (et5) obj10;
                if ((iIntValue9 & 6) == 0) {
                    i5 = (uu5Var6.g(rl7Var3) ? 4 : 2) | iIntValue9;
                } else {
                    i5 = iIntValue9;
                }
                if ((iIntValue9 & 48) == 0) {
                    i5 |= uu5Var6.e(iIntValue8) ? 32 : 16;
                }
                if (uu5Var6.Y(i5 & 1, (i5 & 147) != 146)) {
                    bea beaVar = (bea) ((List) obj5).get(iIntValue8);
                    uu5Var6.i0(1077881842);
                    boolean zG5 = uu5Var6.g(et5Var4);
                    Object objT10 = uu5Var6.T();
                    if (zG5 || objT10 == jy1Var) {
                        objT10 = new u60(et5Var4, (byte) 1);
                        uu5Var6.t0(objT10);
                    }
                    et5 et5Var5 = (et5) objT10;
                    boolean zG6 = uu5Var6.g(beaVar) | uu5Var6.g(e4aVar2) | uu5Var6.g(e4aVar);
                    Object objT11 = uu5Var6.T();
                    if (zG6 || objT11 == jy1Var) {
                        objT11 = new ah0(beaVar, e4aVar2, e4aVar);
                        uu5Var6.t0(objT11);
                    }
                    et5 et5Var6 = (et5) objT11;
                    boolean zG7 = uu5Var6.g(gt5Var4) | uu5Var6.g(beaVar);
                    Object objT12 = uu5Var6.T();
                    if (zG7 || objT12 == jy1Var) {
                        objT12 = new wfa(gt5Var4, beaVar, (byte) 4);
                        uu5Var6.t0(objT12);
                    }
                    et5 et5Var7 = (et5) objT12;
                    boolean zG8 = uu5Var6.g(gt5Var3) | uu5Var6.g(beaVar);
                    Object objT13 = uu5Var6.T();
                    if (zG8 || objT13 == jy1Var) {
                        objT13 = new wfa(gt5Var3, beaVar, (byte) 5);
                        uu5Var6.t0(objT13);
                    }
                    k2a.g(beaVar, et5Var5, et5Var6, null, false, et5Var7, (et5) objT13, uu5Var6, 0, 24);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 5:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue10 = ((Number) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue11 = ((Number) obj4).intValue();
                wt5 wt5Var2 = (wt5) obj6;
                vt5 vt5Var = (vt5) obj9;
                ut5 ut5Var3 = (ut5) obj8;
                ut5 ut5Var4 = (ut5) obj7;
                a6a a6aVar2 = (a6a) obj10;
                if ((iIntValue11 & 6) == 0) {
                    i6 = iIntValue11 | (uu5Var7.g(rl7Var4) ? 4 : 2);
                } else {
                    i6 = iIntValue11;
                }
                if ((iIntValue11 & 48) == 0) {
                    i6 |= uu5Var7.e(iIntValue10) ? 32 : 16;
                }
                int i11 = i6;
                if (uu5Var7.Y(i11 & 1, (i11 & 147) != 146)) {
                    src srcVar = (src) ((List) obj5).get(iIntValue10);
                    uu5Var7.i0(1330078025);
                    cz2 cz2VarN = ul8.N(-1609869291, new gu2(srcVar, b2), uu5Var7);
                    if (srcVar instanceof orc) {
                        uu5Var7.i0(-649828578);
                        orc orcVar = (orc) srcVar;
                        String str4 = orcVar.d;
                        String str5 = orcVar.f;
                        boolean zI6 = uu5Var7.i(a6aVar2) | uu5Var7.g(srcVar) | uu5Var7.g(ut5Var4);
                        Object objT14 = uu5Var7.T();
                        if (zI6 || objT14 == jy1Var) {
                            objT14 = new ah0(a6aVar2, orcVar, ut5Var4, (byte) 17);
                            uu5Var7.t0(objT14);
                        }
                        hd9.d(str4, str5, (et5) objT14, ttf.t(pr9Var, 100.0f), null, 0.0f, 0.0f, null, orcVar.c, true, wh9.t, orcVar.i, cz2VarN, null, uu5Var7, 3072, 1600512, 135152);
                        uu5Var = uu5Var7;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var7;
                        if (srcVar instanceof qrc) {
                            uu5Var.i0(-649793635);
                            qrc qrcVar2 = (qrc) srcVar;
                            String str6 = qrcVar2.d;
                            String str7 = qrcVar2.f;
                            boolean zI7 = uu5Var.i(a6aVar2) | uu5Var.g(srcVar) | uu5Var.g(ut5Var4) | uu5Var.g(ut5Var3);
                            Object objT15 = uu5Var.T();
                            if (zI7 || objT15 == jy1Var) {
                                objT15 = new yf0(a6aVar2, qrcVar2, ut5Var4, ut5Var3, (byte) 2);
                                qrcVar = qrcVar2;
                                uu5Var.t0(objT15);
                            } else {
                                qrcVar = qrcVar2;
                            }
                            hd9.d(str6, str7, (et5) objT15, ttf.t(pr9Var, 100.0f), null, 0.0f, 0.0f, null, qrcVar.c, false, wh9.u, qrcVar.i, cz2VarN, null, uu5Var, 3072, 1600512, 135152);
                            uu5Var.r(false);
                        } else if (srcVar instanceof prc) {
                            uu5Var.i0(-649750851);
                            prc prcVar = (prc) srcVar;
                            String str8 = prcVar.l;
                            String str9 = prcVar.f;
                            boolean zG9 = uu5Var.g(vt5Var) | uu5Var.g(srcVar);
                            Object objT16 = uu5Var.T();
                            if (zG9 || objT16 == jy1Var) {
                                objT16 = new zh(vt5Var, prcVar, (byte) 23);
                                uu5Var.t0(objT16);
                            }
                            hd9.d(str8, str9, (et5) objT16, ttf.t(pr9Var, 100.0f), null, 0.0f, 0.0f, null, null, false, wh9.u, prcVar.i, cz2VarN, ul8.N(-635617355, new gu2(prcVar, b3), uu5Var), uu5Var, 3072, 14180352, 16368);
                            uu5Var.r(false);
                        } else {
                            if (!(srcVar instanceof nrc)) {
                                throw q8k.g(-649827756, uu5Var, false);
                            }
                            uu5Var.i0(-649733282);
                            nrc nrcVar = (nrc) srcVar;
                            String str10 = nrcVar.o;
                            String str11 = nrcVar.h;
                            boolean zG10 = uu5Var.g(wt5Var2) | uu5Var.g(srcVar);
                            Object objT17 = uu5Var.T();
                            if (zG10 || objT17 == jy1Var) {
                                objT17 = new zh(wt5Var2, nrcVar, (byte) 24);
                                uu5Var.t0(objT17);
                            }
                            hd9.d(str10, str11, (et5) objT17, ttf.t(pr9Var, 100.0f), null, 0.0f, 0.0f, null, null, false, wh9.u, nrcVar.l, cz2VarN, ul8.N(-1107614764, new gu2(nrcVar, (byte) 2), uu5Var), uu5Var, 3072, 14180352, 16368);
                            uu5Var.r(false);
                        }
                    }
                    uu5Var.r(false);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 6:
                rl7 rl7Var5 = (rl7) obj;
                int iIntValue12 = ((Number) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue13 = ((Number) obj4).intValue();
                gt5 gt5Var5 = (gt5) obj10;
                if ((iIntValue13 & 6) == 0) {
                    i7 = (uu5Var8.g(rl7Var5) ? 4 : 2) | iIntValue13;
                } else {
                    i7 = iIntValue13;
                }
                if ((iIntValue13 & 48) == 0) {
                    i7 |= uu5Var8.e(iIntValue12) ? 32 : 16;
                }
                if (uu5Var8.Y(i7 & 1, (i7 & 147) != 146)) {
                    ne6 ne6Var2 = (ne6) ((List) obj5).get(iIntValue12);
                    uu5Var8.i0(-469093696);
                    boolean zI8 = e77.i(ne6Var2.d, "movie");
                    if (gt5Var5 == null) {
                        uu5Var8.i0(-466558053);
                        uu5Var8.r(false);
                        et5Var = null;
                    } else {
                        uu5Var8.i0(-466558052);
                        boolean zG11 = uu5Var8.g(gt5Var5) | uu5Var8.i(ne6Var2);
                        Object objT18 = uu5Var8.T();
                        if (zG11 || objT18 == jy1Var) {
                            objT18 = new zh(gt5Var5, ne6Var2, (byte) 26);
                            uu5Var8.t0(objT18);
                        }
                        et5Var = (et5) objT18;
                        uu5Var8.r(false);
                    }
                    boolean zH = uu5Var8.h(zI8) | uu5Var8.i((a6a) obj6) | uu5Var8.i(ne6Var2) | uu5Var8.g((ut5) obj9) | uu5Var8.e(((v30) obj7).ordinal()) | uu5Var8.g((wt5) obj8);
                    Object objT19 = uu5Var8.T();
                    if (zH || objT19 == jy1Var) {
                        objT19 = new dzb(zI8, (a6a) obj6, ne6Var2, (ut5) obj9, (v30) obj7, (wt5) obj8);
                        ne6Var = ne6Var2;
                        uu5Var8.t0(objT19);
                    } else {
                        ne6Var = ne6Var2;
                    }
                    n7b.k(ne6Var, (et5) objT19, et5Var, (v30) obj7, null, uu5Var8, 0);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 7:
                rl7 rl7Var6 = (rl7) obj;
                int iIntValue14 = ((Number) obj2).intValue();
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue15 = ((Number) obj4).intValue();
                gt5 gt5Var6 = (gt5) obj6;
                vt5 vt5Var2 = (vt5) obj9;
                ut5 ut5Var5 = (ut5) obj8;
                a6a a6aVar3 = (a6a) obj7;
                if ((iIntValue15 & 6) == 0) {
                    i8 = (uu5Var9.g(rl7Var6) ? 4 : 2) | iIntValue15;
                } else {
                    i8 = iIntValue15;
                }
                if ((iIntValue15 & 48) == 0) {
                    i8 |= uu5Var9.e(iIntValue14) ? 32 : 16;
                }
                if (uu5Var9.Y(i8 & 1, (i8 & 147) != 146)) {
                    lk4 lk4Var = (lk4) ((List) obj5).get(iIntValue14);
                    uu5Var9.i0(-1380607222);
                    wv0 wv0Var5 = ((lcc) obj10).z0;
                    sr9 sr9VarB3 = et9.b(rl7Var6, true);
                    boolean zI9 = uu5Var9.i(a6aVar3) | uu5Var9.g(lk4Var) | uu5Var9.g(ut5Var5);
                    Object objT20 = uu5Var9.T();
                    if (zI9 || objT20 == jy1Var) {
                        objT20 = new xac(a6aVar3, lk4Var, ut5Var5, (byte) 1);
                        uu5Var9.t0(objT20);
                    }
                    et5 et5Var8 = (et5) objT20;
                    boolean zG12 = uu5Var9.g(vt5Var2) | uu5Var9.g(lk4Var);
                    Object objT21 = uu5Var9.T();
                    if (zG12 || objT21 == jy1Var) {
                        objT21 = new yac(vt5Var2, lk4Var, (byte) 1);
                        uu5Var9.t0(objT21);
                    }
                    et5 et5Var9 = (et5) objT21;
                    boolean zG13 = uu5Var9.g(gt5Var6) | uu5Var9.g(lk4Var);
                    Object objT22 = uu5Var9.T();
                    if (zG13 || objT22 == jy1Var) {
                        objT22 = new zac(gt5Var6, lk4Var, (byte) 1);
                        uu5Var9.t0(objT22);
                    }
                    sy1.k(lk4Var, et5Var8, et5Var9, (et5) objT22, sr9VarB3, wv0Var5, uu5Var9, 0);
                    uu5Var9.r(false);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 8:
                rl7 rl7Var7 = (rl7) obj;
                int iIntValue16 = ((Number) obj2).intValue();
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue17 = ((Number) obj4).intValue();
                a6a a6aVar4 = (a6a) obj9;
                l8g l8gVar = (l8g) obj6;
                et5 et5Var10 = (et5) obj8;
                if ((iIntValue17 & 6) == 0) {
                    i9 = (uu5Var10.g(rl7Var7) ? 4 : 2) | iIntValue17;
                } else {
                    i9 = iIntValue17;
                }
                if ((iIntValue17 & 48) == 0) {
                    i9 |= uu5Var10.e(iIntValue16) ? 32 : 16;
                }
                if (uu5Var10.Y(i9 & 1, (i9 & 147) != 146)) {
                    fed fedVar2 = (fed) ((List) obj5).get(iIntValue16);
                    uu5Var10.i0(-409339721);
                    t8g t8gVar = (t8g) obj10;
                    gt5 gt5Var7 = (gt5) obj7;
                    boolean zG14 = uu5Var10.g(et5Var10) | uu5Var10.g(l8gVar) | uu5Var10.i(a6aVar4) | uu5Var10.i(fedVar2);
                    Object objT23 = uu5Var10.T();
                    if (zG14 || objT23 == jy1Var) {
                        objT23 = new yf0(et5Var10, l8gVar, a6aVar4, fedVar2, (byte) 3);
                        fedVar = fedVar2;
                        uu5Var10.t0(objT23);
                    } else {
                        fedVar = fedVar2;
                    }
                    vbb.I(fedVar, t8gVar, gt5Var7, (et5) objT23, uu5Var10, 0);
                    jz1.l(null, 0.0f, ((pl8) uu5Var10.k(sl8.a)).a.B, uu5Var10, 0, 3);
                    uu5Var10.r(false);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            default:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue18 = ((Number) obj2).intValue();
                uu5 uu5Var11 = (uu5) obj3;
                int iIntValue19 = ((Number) obj4).intValue();
                gt5 gt5Var8 = (gt5) obj9;
                gt5 gt5Var9 = (gt5) obj6;
                gt5 gt5Var10 = (gt5) obj8;
                gt5 gt5Var11 = (gt5) obj7;
                a6a a6aVar5 = (a6a) obj10;
                if ((iIntValue19 & 6) == 0) {
                    i10 = iIntValue19 | (uu5Var11.g(qk7Var2) ? 4 : 2);
                } else {
                    i10 = iIntValue19;
                }
                if ((iIntValue19 & 48) == 0) {
                    i10 |= uu5Var11.e(iIntValue18) ? 32 : 16;
                }
                if (uu5Var11.Y(i10 & 1, (i10 & 147) != 146)) {
                    vwf vwfVar = (vwf) ((List) obj5).get(iIntValue18);
                    uu5Var11.i0(-1965607941);
                    if (vwfVar instanceof twf) {
                        uu5Var11.i0(-201952961);
                        twf twfVar = (twf) vwfVar;
                        l1i l1iVar = twfVar.a;
                        String str12 = l1iVar.a;
                        bzh bzhVar = l1iVar.u;
                        String strB = bzhVar != null ? bzhVar.b() : null;
                        Integer num = l1iVar.b;
                        String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
                        String strValueOf2 = String.valueOf(l1iVar.c.a);
                        boolean zI10 = uu5Var11.i(a6aVar5) | uu5Var11.i(vwfVar) | uu5Var11.g(gt5Var11);
                        Object objT24 = uu5Var11.T();
                        if (zI10 || objT24 == jy1Var) {
                            objT24 = new ah0(a6aVar5, twfVar, gt5Var11, (byte) 21);
                            uu5Var11.t0(objT24);
                        }
                        et5 et5Var11 = (et5) objT24;
                        boolean zG15 = uu5Var11.g(gt5Var10) | uu5Var11.i(vwfVar);
                        Object objT25 = uu5Var11.T();
                        if (zG15 || objT25 == jy1Var) {
                            objT25 = new rkc(gt5Var10, twfVar, (byte) 9);
                            uu5Var11.t0(objT25);
                        }
                        h6e.K(str12, strB, strValueOf, strValueOf2, true, et5Var11, (et5) objT25, et9.a(qk7Var2, true), uu5Var11, 24576, 0);
                        uu5Var11.r(false);
                    } else {
                        if (!(vwfVar instanceof uwf)) {
                            throw q8k.g(-201954040, uu5Var11, false);
                        }
                        uu5Var11.i0(-201932106);
                        uwf uwfVar = (uwf) vwfVar;
                        hai haiVar = uwfVar.a;
                        String str13 = haiVar.a;
                        bzh bzhVar2 = haiVar.u;
                        String strB2 = bzhVar2 != null ? bzhVar2.b() : null;
                        Integer num2 = haiVar.b;
                        String strValueOf3 = num2 != null ? String.valueOf(num2.intValue()) : null;
                        String strValueOf4 = String.valueOf(haiVar.c.a);
                        boolean zI11 = uu5Var11.i(a6aVar5) | uu5Var11.i(vwfVar) | uu5Var11.g(gt5Var9);
                        Object objT26 = uu5Var11.T();
                        if (zI11 || objT26 == jy1Var) {
                            objT26 = new ah0(a6aVar5, uwfVar, gt5Var9, (byte) 22);
                            uu5Var11.t0(objT26);
                        }
                        et5 et5Var12 = (et5) objT26;
                        boolean zG16 = uu5Var11.g(gt5Var8) | uu5Var11.i(vwfVar);
                        Object objT27 = uu5Var11.T();
                        if (zG16 || objT27 == jy1Var) {
                            objT27 = new rkc(gt5Var8, uwfVar, (byte) 10);
                            uu5Var11.t0(objT27);
                        }
                        h6e.K(str13, strB2, strValueOf3, strValueOf4, false, et5Var12, (et5) objT27, et9.a(qk7Var2, true), uu5Var11, 24576, 0);
                        uu5Var11.r(false);
                    }
                    uu5Var11.r(false);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ ag0(List list, Object obj, Object obj2, ut5 ut5Var, vt5 vt5Var, qt5 qt5Var, byte b) {
        this.q = b;
        this.u = list;
        this.v = obj;
        this.t = obj2;
        this.w = ut5Var;
        this.y = vt5Var;
        this.x = qt5Var;
    }

    public /* synthetic */ ag0(List list, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.u = list;
        this.v = obj;
        this.t = obj2;
        this.w = obj3;
        this.x = obj4;
        this.y = obj5;
    }
}
