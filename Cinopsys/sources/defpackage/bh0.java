package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class bh0 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ bh0(mx6 mx6Var, ea4 ea4Var, Object obj, qt5 qt5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = ea4Var;
        this.v = obj;
        this.x = qt5Var;
        this.w = e4aVar;
    }

    private final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            int iIntValue3 = ((Number) this.t.get(iIntValue)).intValue();
            uu5Var.i0(-1676067730);
            o7g.u((yv1) ((ArrayList) this.u).get(iIntValue3), (int[]) ((List) this.v).get(iIntValue3), (t8g) this.w, true, 38.0f, ttf.f(pr9.q, 1.0f), false, (ea8) this.x, null, uu5Var, 224256, 320);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r35v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v27, types: [mp4] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v40, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v60 */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        Object obj5;
        ?? r6;
        boolean z2;
        Object obj6;
        boolean z3;
        Object obj7;
        ?? arrayList;
        boolean z4;
        et5 et5Var;
        mui muiVar;
        boolean z5;
        Object obj8;
        et5 et5Var2;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        List list = this.t;
        Object obj9 = this.x;
        Object obj10 = this.v;
        Object obj11 = this.u;
        Object obj12 = this.w;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                tme tmeVar = (tme) obj9;
                e4a e4aVar = (e4a) obj12;
                kf0 kf0Var = (kf0) obj11;
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (uu5Var.Y(i & 1, (i & 147) != 146)) {
                    hf0 hf0Var = (hf0) list.get(iIntValue);
                    uu5Var.i0(-1541025908);
                    String str = o7g.l0(kf0Var, uu5Var) + " " + (iIntValue + 1);
                    float f = kf0Var == kf0.q ? 0.6666667f : 1.7777778f;
                    boolean z6 = kf0Var == kf0.t;
                    boolean zI = e77.i(hf0Var.b, (String) obj10);
                    boolean zG = uu5Var.g(e4aVar) | uu5Var.i(tmeVar) | uu5Var.g(hf0Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        z = false;
                        ah0 ah0Var = new ah0(hf0Var, tmeVar, e4aVar, false ? 1 : 0);
                        uu5Var.t0(ah0Var);
                        obj5 = ah0Var;
                    } else {
                        z = false;
                        obj5 = objT;
                    }
                    o7g.w(hf0Var, str, f, z6, zI, (et5) obj5, uu5Var, 0);
                    uu5Var.r(z);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                rl7 rl7Var = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                gt5 gt5Var = (gt5) obj9;
                gt5 gt5Var2 = (gt5) obj12;
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    za8 za8Var = (za8) list.get(iIntValue3);
                    uu5Var2.i0(2063260155);
                    List list2 = (List) ((tdb) obj11).get(za8Var.b);
                    if (list2 == null) {
                        list2 = mp4.q;
                    }
                    List list3 = list2;
                    boolean zContains = ((deb) obj10).contains(za8Var.b);
                    boolean zG2 = uu5Var2.g(gt5Var2) | uu5Var2.i(za8Var);
                    Object objT2 = uu5Var2.T();
                    Object obj13 = objT2;
                    if (zG2 || objT2 == jy1Var) {
                        xj3 xj3Var = new xj3(gt5Var2, za8Var, (byte) 0);
                        uu5Var2.t0(xj3Var);
                        obj13 = xj3Var;
                    }
                    et5 et5Var3 = (et5) obj13;
                    boolean zG3 = uu5Var2.g(gt5Var) | uu5Var2.i(za8Var);
                    Object objT3 = uu5Var2.T();
                    Object obj14 = objT3;
                    if (zG3 || objT3 == jy1Var) {
                        xj3 xj3Var2 = new xj3(gt5Var, za8Var, (byte) 1);
                        uu5Var2.t0(xj3Var2);
                        obj14 = xj3Var2;
                    }
                    yy1.w(za8Var, list3, zContains, et5Var3, (et5) obj14, null, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                wt5 wt5Var = (wt5) obj9;
                ea4 ea4Var = (ea4) obj11;
                int i3 = (iIntValue6 & 6) == 0 ? (uu5Var3.g(qk7Var2) ? 4 : 2) | iIntValue6 : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                if (uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    ev1 ev1Var = (ev1) ((mx6) list).get(iIntValue5);
                    uu5Var3.i0(-491453290);
                    if (ev1Var.h == null) {
                        uu5Var3.i0(-491478308);
                        String str2 = ev1Var.a;
                        boolean zI2 = uu5Var3.i(ea4Var) | uu5Var3.g(ev1Var);
                        Object objT4 = uu5Var3.T();
                        if (zI2 || objT4 == jy1Var) {
                            z2 = true;
                            m94 m94Var = new m94(ea4Var, ev1Var, null, true ? 1 : 0);
                            uu5Var3.t0(m94Var);
                            obj6 = m94Var;
                        } else {
                            z2 = true;
                            obj6 = objT4;
                        }
                        jn4.h((ut5) obj6, uu5Var3, str2);
                        uu5Var3.r(false);
                        r6 = z2;
                    } else {
                        r6 = 1;
                        uu5Var3.i0(-490805608);
                        uu5Var3.r(false);
                    }
                    sr9 sr9VarA = et9.a(qk7Var2, r6);
                    ut5 ut5Var = (ut5) obj10;
                    boolean zG4 = uu5Var3.g(wt5Var);
                    Object objT5 = uu5Var3.T();
                    Object obj15 = objT5;
                    if (zG4 || objT5 == jy1Var) {
                        o94 o94Var = new o94(wt5Var, r6);
                        uu5Var3.t0(o94Var);
                        obj15 = o94Var;
                    }
                    gt5 gt5Var3 = (gt5) obj15;
                    Object objT6 = uu5Var3.T();
                    Object obj16 = objT6;
                    if (objT6 == jy1Var) {
                        uw uwVar = new uw((e4a) obj12, (byte) 4);
                        uu5Var3.t0(uwVar);
                        obj16 = uwVar;
                    }
                    f4c.a(ev1Var, ut5Var, gt5Var3, (gt5) obj16, sr9VarA, false, false, uu5Var3, 1575936, 32);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                qk7 qk7Var3 = (qk7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                ut5 ut5Var2 = (ut5) obj9;
                a6a a6aVar = (a6a) obj10;
                ea4 ea4Var2 = (ea4) obj11;
                int i4 = (iIntValue8 & 6) == 0 ? (uu5Var4.g(qk7Var3) ? 4 : 2) | iIntValue8 : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                if (uu5Var4.Y(i4 & 1, (i4 & 147) != 146)) {
                    cw1 cw1Var = (cw1) ((mx6) list).get(iIntValue7);
                    uu5Var4.i0(-2053084932);
                    if (cw1Var.h == null) {
                        uu5Var4.i0(-2053188938);
                        String str3 = cw1Var.a;
                        boolean zI3 = uu5Var4.i(ea4Var2) | uu5Var4.g(cw1Var);
                        Object objT7 = uu5Var4.T();
                        if (zI3 || objT7 == jy1Var) {
                            z3 = true;
                            p94 p94Var = new p94(ea4Var2, cw1Var, null, true ? 1 : 0);
                            uu5Var4.t0(p94Var);
                            obj7 = p94Var;
                        } else {
                            z3 = true;
                            obj7 = objT7;
                        }
                        jn4.h((ut5) obj7, uu5Var4, str3);
                        uu5Var4.r(false);
                    } else {
                        z3 = true;
                        uu5Var4.i0(-2052522004);
                        uu5Var4.r(false);
                    }
                    sr9 sr9VarA2 = et9.a(qk7Var3, z3);
                    q0a q0aVar = new q0a(cw1Var.a, cw1Var.b, cw1Var.c, cw1Var.d, cw1Var.f, cw1Var.h, cw1Var.i, cw1Var.k, cw1Var.l, cw1Var.m, cw1Var.n, cw1Var.o, cw1Var.p, true);
                    Integer num = cw1Var.d;
                    String strValueOf = num != null ? String.valueOf(num.intValue()) : null;
                    boolean zI4 = uu5Var4.i(a6aVar) | uu5Var4.g(cw1Var) | uu5Var4.g(ut5Var2);
                    Object objT8 = uu5Var4.T();
                    Object obj17 = objT8;
                    if (zI4 || objT8 == jy1Var) {
                        q94 q94Var = new q94(a6aVar, cw1Var, ut5Var2, (byte) 1);
                        uu5Var4.t0(q94Var);
                        obj17 = q94Var;
                    }
                    et5 et5Var4 = (et5) obj17;
                    boolean zG5 = uu5Var4.g(cw1Var);
                    Object objT9 = uu5Var4.T();
                    Object obj18 = objT9;
                    if (zG5 || objT9 == jy1Var) {
                        r94 r94Var = new r94(cw1Var, (e4a) obj12, (byte) 1);
                        uu5Var4.t0(r94Var);
                        obj18 = r94Var;
                    }
                    f4c.e(q0aVar, et5Var4, sr9VarA2, (et5) obj18, false, false, strValueOf, null, uu5Var4, 0, 176);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                int i5 = (iIntValue10 & 6) == 0 ? (uu5Var5.g(rl7Var2) ? 4 : 2) | iIntValue10 : iIntValue10;
                if ((iIntValue10 & 48) == 0) {
                    i5 |= uu5Var5.e(iIntValue9) ? 32 : 16;
                }
                if (uu5Var5.Y(i5 & 1, (i5 & 147) != 146)) {
                    sk5 sk5Var = (sk5) ((mx6) list).get(iIntValue9);
                    uu5Var5.i0(-2056528938);
                    sr9 sr9VarB = et9.b(rl7Var2, true);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarB);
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
                    tl8.P(akd.w, uu5Var5, sr9VarF0);
                    ul8.d(true, null, null, qr4.m(null, 15).a(qr4.g(null, 0.0f, 3)), null, ul8.N(587432007, new fl5(sk5Var, (gt5) obj11, (sx6) obj10, (gt5) obj12, (gt5) obj9), uu5Var5), uu5Var5, 199686, 22);
                    uu5Var5.r(true);
                    uu5Var5.r(false);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                qk7 qk7Var4 = (qk7) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                a6a a6aVar2 = (a6a) obj9;
                l8g l8gVar = (l8g) obj12;
                et5 et5Var5 = (et5) obj10;
                int i6 = (iIntValue12 & 6) == 0 ? (uu5Var6.g(qk7Var4) ? 4 : 2) | iIntValue12 : iIntValue12;
                if ((iIntValue12 & 48) == 0) {
                    i6 |= uu5Var6.e(iIntValue11) ? 32 : 16;
                }
                if (uu5Var6.Y(i6 & 1, (i6 & 147) != 146)) {
                    e9g e9gVar = (e9g) ((v2) list).get(iIntValue11);
                    uu5Var6.i0(-1804233713);
                    t8g t8gVar = (t8g) obj11;
                    boolean zG6 = uu5Var6.g(et5Var5) | uu5Var6.g(l8gVar) | uu5Var6.i(a6aVar2);
                    Object objT10 = uu5Var6.T();
                    if (zG6 || objT10 == jy1Var) {
                        objT10 = new zf1(et5Var5, l8gVar, a6aVar2, (byte) 2);
                        uu5Var6.t0(objT10);
                    }
                    h9g.l(e9gVar, t8gVar, (gt5) objT10, null, uu5Var6, 0, 8);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue13 = ((Number) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue14 = ((Number) obj4).intValue();
                gt5 gt5Var4 = (gt5) obj12;
                int i7 = (iIntValue14 & 6) == 0 ? (uu5Var7.g(rl7Var3) ? 4 : 2) | iIntValue14 : iIntValue14;
                if ((iIntValue14 & 48) == 0) {
                    i7 |= uu5Var7.e(iIntValue13) ? 32 : 16;
                }
                if (uu5Var7.Y(i7 & 1, (i7 & 147) != 146)) {
                    za8 za8Var2 = (za8) list.get(iIntValue13);
                    uu5Var7.i0(57952151);
                    List<pb8> list4 = (List) ((Map) obj11).get(za8Var2.b);
                    if (list4 != null) {
                        arrayList = new ArrayList(rl2.t0(list4, 10));
                        for (pb8 pb8Var : list4) {
                            arrayList.add(new rqb(pb8Var.c, pb8Var.r, pb8Var.f, pb8Var.d));
                        }
                    } else {
                        arrayList = mp4.q;
                    }
                    ?? r35 = arrayList;
                    String str4 = za8Var2.e;
                    boolean zI5 = e77.i(za8Var2.g, "private");
                    String strH = ez1.H(za8Var2.m, 0, uu5Var7);
                    n58 n58VarJ = gk7.J(za8Var2, (Map) obj10);
                    qw7 qw7Var = new qw7(str4, r35, zI5, null, strH, null, null, 0, null, (n58VarJ == null || !za8Var2.t) ? null : n58VarJ, 980);
                    boolean zG7 = uu5Var7.g(gt5Var4) | uu5Var7.i(za8Var2);
                    Object objT11 = uu5Var7.T();
                    Object obj19 = objT11;
                    if (zG7 || objT11 == jy1Var) {
                        xj3 xj3Var3 = new xj3(gt5Var4, za8Var2, (byte) 3);
                        uu5Var7.t0(xj3Var3);
                        obj19 = xj3Var3;
                    }
                    et5 et5Var6 = (et5) obj19;
                    sr9 sr9VarT = ttf.t(pr9Var, 160.0f);
                    gt5 gt5Var5 = (gt5) obj9;
                    if (gt5Var5 == null || za8Var2.p) {
                        gt5Var5 = null;
                    }
                    if (gt5Var5 == null) {
                        uu5Var7.i0(58760877);
                        z4 = false;
                        uu5Var7.r(false);
                        et5Var = null;
                    } else {
                        uu5Var7.i0(58760878);
                        boolean zG8 = uu5Var7.g(gt5Var5) | uu5Var7.i(za8Var2);
                        Object objT12 = uu5Var7.T();
                        Object obj20 = objT12;
                        if (zG8 || objT12 == jy1Var) {
                            xj3 xj3Var4 = new xj3(gt5Var5, za8Var2, (byte) 4);
                            uu5Var7.t0(xj3Var4);
                            obj20 = xj3Var4;
                        }
                        z4 = false;
                        uu5Var7.r(false);
                        et5Var = (et5) obj20;
                    }
                    yg7.e(392, 0, et5Var6, et5Var, uu5Var7, qw7Var, sr9VarT);
                    uu5Var7.r(z4);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue15 = ((Number) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue16 = ((Number) obj4).intValue();
                int i8 = (iIntValue16 & 6) == 0 ? (uu5Var8.g(rl7Var4) ? 4 : 2) | iIntValue16 : iIntValue16;
                if ((iIntValue16 & 48) == 0) {
                    i8 |= uu5Var8.e(iIntValue15) ? 32 : 16;
                }
                if (uu5Var8.Y(i8 & 1, (i8 & 147) != 146)) {
                    mui muiVar2 = (mui) list.get(iIntValue15);
                    uu5Var8.i0(-428856588);
                    boolean zI6 = uu5Var8.i(muiVar2) | uu5Var8.i((a6a) obj10) | uu5Var8.g((ut5) obj12) | uu5Var8.g((wt5) obj11) | uu5Var8.g((ut5) obj9);
                    Object objT13 = uu5Var8.T();
                    if (zI6 || objT13 == jy1Var) {
                        muiVar = muiVar2;
                        objT13 = new es5(muiVar, (wt5) obj11, (ut5) obj12, (a6a) obj10, (ut5) obj9);
                        uu5Var8.t0(objT13);
                    } else {
                        muiVar = muiVar2;
                    }
                    uu5Var8.i0(-426622699);
                    uu5Var8.r(false);
                    n7b.h(muiVar, (et5) objT13, null, null, uu5Var8, 0);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                qk7 qk7Var5 = (qk7) obj;
                int iIntValue17 = ((Number) obj2).intValue();
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue18 = ((Number) obj4).intValue();
                gt5 gt5Var6 = (gt5) obj9;
                vt5 vt5Var = (vt5) obj12;
                ut5 ut5Var3 = (ut5) obj10;
                a6a a6aVar3 = (a6a) obj11;
                int i9 = (iIntValue18 & 6) == 0 ? (uu5Var9.g(qk7Var5) ? 4 : 2) | iIntValue18 : iIntValue18;
                if ((iIntValue18 & 48) == 0) {
                    i9 |= uu5Var9.e(iIntValue17) ? 32 : 16;
                }
                if (uu5Var9.Y(i9 & 1, (i9 & 147) != 146)) {
                    lk4 lk4Var = (lk4) list.get(iIntValue17);
                    uu5Var9.i0(-1539368460);
                    boolean zI7 = uu5Var9.i(a6aVar3) | uu5Var9.g(lk4Var) | uu5Var9.g(ut5Var3);
                    Object objT14 = uu5Var9.T();
                    Object obj21 = objT14;
                    if (zI7 || objT14 == jy1Var) {
                        xac xacVar = new xac(a6aVar3, lk4Var, ut5Var3, (byte) 0);
                        uu5Var9.t0(xacVar);
                        obj21 = xacVar;
                    }
                    et5 et5Var7 = (et5) obj21;
                    boolean zG9 = uu5Var9.g(vt5Var) | uu5Var9.g(lk4Var);
                    Object objT15 = uu5Var9.T();
                    Object obj22 = objT15;
                    if (zG9 || objT15 == jy1Var) {
                        yac yacVar = new yac(vt5Var, lk4Var, (byte) 0);
                        uu5Var9.t0(yacVar);
                        obj22 = yacVar;
                    }
                    et5 et5Var8 = (et5) obj22;
                    boolean zG10 = uu5Var9.g(gt5Var6) | uu5Var9.g(lk4Var);
                    Object objT16 = uu5Var9.T();
                    if (zG10 || objT16 == jy1Var) {
                        z5 = false;
                        zac zacVar = new zac(gt5Var6, lk4Var, (byte) 0);
                        uu5Var9.t0(zacVar);
                        obj8 = zacVar;
                    } else {
                        z5 = false;
                        obj8 = objT16;
                    }
                    f4c.b(lk4Var, et5Var7, et5Var8, (et5) obj8, et9.a(qk7Var5, true), uu5Var9, 0);
                    uu5Var9.r(z5);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                rl7 rl7Var5 = (rl7) obj;
                int iIntValue19 = ((Number) obj2).intValue();
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue20 = ((Number) obj4).intValue();
                ut5 ut5Var4 = (ut5) obj9;
                ut5 ut5Var5 = (ut5) obj12;
                a6a a6aVar4 = (a6a) obj10;
                int i10 = (iIntValue20 & 6) == 0 ? (uu5Var10.g(rl7Var5) ? 4 : 2) | iIntValue20 : iIntValue20;
                if ((iIntValue20 & 48) == 0) {
                    i10 |= uu5Var10.e(iIntValue19) ? 32 : 16;
                }
                if (uu5Var10.Y(i10 & 1, (i10 & 147) != 146)) {
                    pk4 pk4Var = (pk4) list.get(iIntValue19);
                    uu5Var10.i0(629196018);
                    m0f m0fVar = new m0f(pk4Var.a, pk4Var.b, pk4Var.c, pk4Var.d, null, pk4Var.f, null, pk4Var.h, pk4Var.o, null, null, null, null, pk4Var.i, pk4Var.j, pk4Var.k, 0, pk4Var.l, pk4Var.m, pk4Var.n, pk4Var.q, pk4Var.r, null, false, false, 130095184);
                    String str5 = pk4Var.p;
                    wv0 wv0Var = ((lcc) obj11).z0;
                    sr9 sr9VarB2 = et9.b(rl7Var5, true);
                    boolean zI8 = uu5Var10.i(a6aVar4) | uu5Var10.g(pk4Var) | uu5Var10.g(ut5Var5);
                    Object objT17 = uu5Var10.T();
                    Object obj23 = objT17;
                    if (zI8 || objT17 == jy1Var) {
                        vac vacVar = new vac(a6aVar4, pk4Var, ut5Var5, (byte) 1);
                        uu5Var10.t0(vacVar);
                        obj23 = vacVar;
                    }
                    et5 et5Var9 = (et5) obj23;
                    boolean zG11 = uu5Var10.g(ut5Var4) | uu5Var10.g(pk4Var);
                    Object objT18 = uu5Var10.T();
                    Object obj24 = objT18;
                    if (zG11 || objT18 == jy1Var) {
                        wac wacVar = new wac(ut5Var4, pk4Var, (byte) 1);
                        uu5Var10.t0(wacVar);
                        obj24 = wacVar;
                    }
                    s6e.j(m0fVar, et5Var9, sr9VarB2, (et5) obj24, false, str5, wv0Var, false, null, uu5Var10, 24576, 384);
                    uu5Var10.r(false);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 10:
                rl7 rl7Var6 = (rl7) obj;
                int iIntValue21 = ((Number) obj2).intValue();
                uu5 uu5Var11 = (uu5) obj3;
                int iIntValue22 = ((Number) obj4).intValue();
                gt5 gt5Var7 = (gt5) obj11;
                j0g j0gVar = (j0g) obj10;
                gt5 gt5Var8 = (gt5) obj12;
                int i11 = (iIntValue22 & 6) == 0 ? iIntValue22 | (uu5Var11.g(rl7Var6) ? 4 : 2) : iIntValue22;
                if ((iIntValue22 & 48) == 0) {
                    i11 |= uu5Var11.e(iIntValue21) ? 32 : 16;
                }
                int i12 = i11;
                if (uu5Var11.Y(i12 & 1, (i12 & 147) != 146)) {
                    sui suiVar = (sui) list.get(iIntValue21);
                    uu5Var11.i0(-1143573097);
                    sr9 sr9VarB3 = et9.b(rl7Var6, true);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var11, 0);
                    int iHashCode2 = Long.hashCode(uu5Var11.U);
                    scb scbVarM2 = uu5Var11.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var11, sr9VarB3);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, bo2VarA);
                    tl8.P(akd.x, uu5Var11, scbVarM2);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF1);
                    boolean zG12 = uu5Var11.g(gt5Var7) | uu5Var11.i(suiVar);
                    Object objT19 = uu5Var11.T();
                    Object obj25 = objT19;
                    if (zG12 || objT19 == jy1Var) {
                        g0g g0gVar = new g0g(gt5Var7, suiVar, (byte) 0);
                        uu5Var11.t0(g0gVar);
                        obj25 = g0gVar;
                    }
                    et5 et5Var10 = (et5) obj25;
                    String str6 = suiVar.d;
                    j0gVar.getClass();
                    str6.getClass();
                    rl5 rl5Var = (rl5) j0gVar.d.get(str6);
                    if (rl5Var == null) {
                        rl5Var = j0gVar.c.contains(str6) ? nl5.a : pl5.a;
                    }
                    rl5 rl5Var2 = rl5Var;
                    boolean zG13 = uu5Var11.g(gt5Var8) | uu5Var11.i(suiVar);
                    Object objT20 = uu5Var11.T();
                    Object obj26 = objT20;
                    if (zG13 || objT20 == jy1Var) {
                        g0g g0gVar2 = new g0g(gt5Var8, suiVar, (byte) 1);
                        uu5Var11.t0(g0gVar2);
                        obj26 = g0gVar2;
                    }
                    et5 et5Var11 = (et5) obj26;
                    boolean zG14 = uu5Var11.g(gt5Var8) | uu5Var11.i(suiVar);
                    Object objT21 = uu5Var11.T();
                    Object obj27 = objT21;
                    if (zG14 || objT21 == jy1Var) {
                        g0g g0gVar3 = new g0g(gt5Var8, suiVar, (byte) 2);
                        uu5Var11.t0(g0gVar3);
                        obj27 = g0gVar3;
                    }
                    et5 et5Var12 = (et5) obj27;
                    boolean z7 = j0gVar.g && !e77.i(suiVar.d, j0gVar.h);
                    if (j0gVar.i && ((i0g) obj9) == i0g.t) {
                        uu5Var11.i0(65778610);
                        boolean zG15 = uu5Var11.g(gt5Var8) | uu5Var11.i(suiVar);
                        Object objT22 = uu5Var11.T();
                        Object obj28 = objT22;
                        if (zG15 || objT22 == jy1Var) {
                            g0g g0gVar4 = new g0g(gt5Var8, suiVar, (byte) 3);
                            uu5Var11.t0(g0gVar4);
                            obj28 = g0gVar4;
                        }
                        uu5Var11.r(false);
                        et5Var2 = (et5) obj28;
                    } else {
                        uu5Var11.i0(65901990);
                        uu5Var11.r(false);
                        et5Var2 = null;
                    }
                    xuh.m(suiVar, et5Var10, null, rl5Var2, et5Var11, et5Var12, z7, et5Var2, uu5Var11, 0, 4);
                    jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 0.0f, wl2.c(0.3f, ((pl8) uu5Var11.k(sl8.a)).a.B), uu5Var11, 6, 2);
                    uu5Var11.r(true);
                    uu5Var11.r(false);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 11:
                return a(obj, obj2, obj3, obj4);
            default:
                rl7 rl7Var7 = (rl7) obj;
                int iIntValue23 = ((Number) obj2).intValue();
                uu5 uu5Var12 = (uu5) obj3;
                int iIntValue24 = ((Number) obj4).intValue();
                gt5 gt5Var9 = (gt5) obj12;
                int i13 = (iIntValue24 & 6) == 0 ? (uu5Var12.g(rl7Var7) ? 4 : 2) | iIntValue24 : iIntValue24;
                if ((iIntValue24 & 48) == 0) {
                    i13 |= uu5Var12.e(iIntValue23) ? 32 : 16;
                }
                if (uu5Var12.Y(i13 & 1, (i13 & 147) != 146)) {
                    lgb lgbVar = (lgb) list.get(iIntValue23);
                    uu5Var12.i0(-1816044103);
                    int i14 = lgbVar.a;
                    Integer num2 = ((n15) obj11).a;
                    boolean z8 = num2 != null && i14 == num2.intValue();
                    xs9 xs9Var = (xs9) obj10;
                    boolean zG16 = uu5Var12.g(gt5Var9) | uu5Var12.i(lgbVar);
                    Object objT23 = uu5Var12.T();
                    Object obj29 = objT23;
                    if (zG16 || objT23 == jy1Var) {
                        rkc rkcVar = new rkc((Object) gt5Var9, (Object) lgbVar, (byte) 11);
                        uu5Var12.t0(rkcVar);
                        obj29 = rkcVar;
                    }
                    a7e.L(lgbVar, z8, xs9Var, (et5) obj29, (t8g) obj9, uu5Var12, 0);
                    uu5Var12.r(false);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ bh0(List list, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = list;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
    }
}
