package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vsd implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ vsd(mx6 mx6Var, t8g t8gVar, gt5 gt5Var, et5 et5Var) {
        this.q = (byte) 7;
        this.v = mx6Var;
        this.u = t8gVar;
        this.t = gt5Var;
        this.w = et5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        woi woiVar;
        boolean z;
        boolean z2;
        sr9 sr9Var;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        sr9 sr9VarT = pr9.q;
        int i = 5;
        int i2 = 2;
        Object obj4 = a13.a;
        woi woiVar2 = woi.a;
        Object obj5 = this.t;
        Object obj6 = this.w;
        Object obj7 = this.u;
        Object obj8 = this.v;
        switch (b) {
            case 0:
                qh9 qh9Var = (qh9) obj8;
                gt5 gt5Var = (gt5) obj5;
                gt5 gt5Var2 = (gt5) obj7;
                wv0 wv0Var = (wv0) obj6;
                rl7 rl7Var = (rl7) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                rl7Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(rl7Var) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    sr9 sr9VarB = et9.b(rl7Var, false);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.i(qh9Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == obj4) {
                        objT = new mi6(gt5Var, qh9Var, (byte) 4);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.i(qh9Var);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == obj4) {
                        objT2 = new mi6(gt5Var2, qh9Var, (byte) 5);
                        uu5Var.t0(objT2);
                    }
                    p7b.r(qh9Var, et5Var, (et5) objT2, sr9VarB, wv0Var, uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar2;
            case 1:
                woi woiVar3 = woiVar2;
                List<String> list = (List) obj8;
                vg8 vg8Var = (vg8) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                gt5 gt5Var4 = (gt5) obj7;
                wi5 wi5Var = (wi5) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                wi5Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.g(wi5Var) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                    return woiVar3;
                }
                for (String str : list) {
                    uu5Var2.f0(-1329812222, str);
                    Object objT3 = uu5Var2.T();
                    if (objT3 == obj4) {
                        objT3 = new f4a(Boolean.TRUE);
                        uu5Var2.t0(objT3);
                    }
                    f4a f4aVar = (f4a) objT3;
                    wi5 wi5Var2 = wi5Var;
                    uu5 uu5Var3 = uu5Var2;
                    ul8.b(wi5Var2, f4aVar, new gn1(vg8Var, new nz((byte) 7)).K(sr9VarT).K(new gn1(vg8Var, new nz((byte) 8))), null, qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2), null, ul8.N(-1981116893, new qa0((byte) 26, gt5Var4, (Object) str, (Object) f4aVar), uu5Var2), uu5Var3, (iIntValue2 & 14) | 1572864);
                    if (!f4aVar.a0() || ((Boolean) f4aVar.t.getValue()).booleanValue()) {
                        woiVar = woiVar3;
                        z = false;
                        uu5Var3.i0(1726333188);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1726228439);
                        boolean zG3 = uu5Var3.g(gt5Var3) | uu5Var3.g(str);
                        Object objT4 = uu5Var3.T();
                        if (zG3 || objT4 == obj4) {
                            objT4 = new t6a((byte) 13, null, gt5Var3, str);
                            uu5Var3.t0(objT4);
                        }
                        woiVar = woiVar3;
                        jn4.h((ut5) objT4, uu5Var3, woiVar);
                        z = false;
                        uu5Var3.r(false);
                    }
                    uu5Var3.r(z);
                    uu5Var2 = uu5Var3;
                    woiVar3 = woiVar;
                    wi5Var = wi5Var2;
                }
                return woiVar3;
            case 2:
                fce fceVar = (fce) obj8;
                gce gceVar = (gce) obj5;
                mge mgeVar = (mge) obj7;
                qfe qfeVar = (qfe) obj6;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var4.b0();
                } else if (fceVar == lge.i) {
                    uu5Var4.i0(66697953);
                    boolean zI = uu5Var4.i(mgeVar);
                    Object objT5 = uu5Var4.T();
                    if (zI || objT5 == obj4) {
                        objT5 = new xz2(mgeVar, (byte) 5);
                        uu5Var4.t0(objT5);
                    }
                    et5 et5Var2 = (et5) objT5;
                    boolean zI2 = uu5Var4.i(mgeVar);
                    Object objT6 = uu5Var4.T();
                    if (zI2 || objT6 == obj4) {
                        objT6 = new xz2(mgeVar, (byte) 6);
                        uu5Var4.t0(objT6);
                    }
                    et5 et5Var3 = (et5) objT6;
                    boolean zI3 = uu5Var4.i(mgeVar);
                    Object objT7 = uu5Var4.T();
                    if (zI3 || objT7 == obj4) {
                        objT7 = new xz2(mgeVar, (byte) 7);
                        uu5Var4.t0(objT7);
                    }
                    et5 et5Var4 = (et5) objT7;
                    boolean zI4 = uu5Var4.i(mgeVar);
                    Object objT8 = uu5Var4.T();
                    if (zI4 || objT8 == obj4) {
                        objT8 = new xz2(mgeVar, (byte) 8);
                        uu5Var4.t0(objT8);
                    }
                    et5 et5Var5 = (et5) objT8;
                    boolean zI5 = uu5Var4.i(mgeVar);
                    Object objT9 = uu5Var4.T();
                    if (zI5 || objT9 == obj4) {
                        objT9 = new xz2(mgeVar, (byte) 9);
                        uu5Var4.t0(objT9);
                    }
                    h6e.y(gceVar, et5Var2, et5Var3, et5Var4, et5Var5, (et5) objT9, uu5Var4, 0);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.i0(67219776);
                    uu5Var4.r(false);
                    h7e.o(fceVar, mgeVar, gceVar, qfeVar, uu5Var4, 8);
                }
                return woiVar2;
            case 3:
                cte cteVar = (cte) obj8;
                String str2 = (String) obj5;
                fl3 fl3Var = (fl3) obj7;
                ta taVar = (ta) obj6;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    sy1.g(cteVar.b, cteVar.o, str2, fl3Var, null, cteVar.a, taVar, false, ul8.N(1280009267, new ue2(cteVar, (byte) 5), uu5Var5), uu5Var5, 100663296, 144);
                } else {
                    uu5Var5.b0();
                }
                return woiVar2;
            case 4:
                List list2 = (List) obj8;
                l8g l8gVar = (l8g) obj5;
                a6a a6aVar = (a6a) obj7;
                cn2 cn2Var = (cn2) obj6;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        lk8 lk8Var = (lk8) it.next();
                        int i3 = lk8Var.f;
                        long j = i3;
                        String strV = ual.V(R.plurals.stats_episodes_plural, i3, new Object[]{x7g.d(j)}, uu5Var6);
                        String strE = x7g.e(lk8Var.e, "yMMMd");
                        sr9 sr9VarF = ttf.f(sr9VarT, 1.0f);
                        boolean zG4 = uu5Var6.g(l8gVar) | uu5Var6.i(a6aVar) | uu5Var6.g(lk8Var);
                        Object objT10 = uu5Var6.T();
                        if (zG4 || objT10 == obj4) {
                            objT10 = new etd((Object) l8gVar, (Object) a6aVar, (Object) lk8Var, (byte) 13);
                            uu5Var6.t0(objT10);
                        }
                        Iterator it2 = it;
                        sr9 sr9VarH0 = leg.H0(ayc.q(sr9VarF, false, null, null, (et5) objT10, 15), 16.0f, 0.0f, i2);
                        boolean zG5 = uu5Var6.g(lk8Var) | uu5Var6.g(strE) | uu5Var6.g(strV);
                        Object objT11 = uu5Var6.T();
                        if (zG5 || objT11 == obj4) {
                            objT11 = new qxb(lk8Var, strE, strV, (byte) 20);
                            uu5Var6.t0(objT11);
                        }
                        sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) objT11);
                        l8g l8gVar2 = l8gVar;
                        a6a a6aVar2 = a6aVar;
                        xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), xe8.E, uu5Var6, 48);
                        int iHashCode = Long.hashCode(uu5Var6.U);
                        scb scbVarM = uu5Var6.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var6, sr9VarA);
                        u03.d.getClass();
                        uu5Var6.m0();
                        if (uu5Var6.T) {
                            uu5Var6.l(za7Var);
                        } else {
                            uu5Var6.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var6, xhdVarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var6, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var6, numValueOf);
                        tl8.K(uu5Var6);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var6, sr9VarF0);
                        sr9 sr9VarQ = ttf.q(sr9VarT, 56.0f, 84.0f);
                        float f = h9g.a;
                        sr9 sr9VarW = v76.w(dtk.g(sr9VarQ, new z3g(8.0f, 8.0f, 8.0f, 8.0f)), cn2Var.r, qt.e);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode2 = Long.hashCode(uu5Var6.U);
                        scb scbVarM2 = uu5Var6.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarW);
                        uu5Var6.m0();
                        if (uu5Var6.T) {
                            uu5Var6.l(za7Var);
                        } else {
                            uu5Var6.w0();
                        }
                        tl8.P(e00Var, uu5Var6, wa9VarC);
                        tl8.P(e00Var2, uu5Var6, scbVarM2);
                        tb2.x(iHashCode2, uu5Var6, e00Var3, uu5Var6);
                        tl8.P(e00Var4, uu5Var6, sr9VarF1);
                        uu5 uu5Var7 = uu5Var6;
                        qgl.a(lk8Var.d, null, yn1.a.b(sr9VarT), s73.a, uu5Var7, 1572912, 1976);
                        uu5Var7.r(true);
                        xj7 xj7Var = new xj7(1.0f, true);
                        bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var7, 0);
                        int iHashCode3 = Long.hashCode(uu5Var7.U);
                        scb scbVarM3 = uu5Var7.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var7, xj7Var);
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            uu5Var7.l(za7Var);
                        } else {
                            uu5Var7.w0();
                        }
                        tl8.P(e00Var, uu5Var7, bo2VarA);
                        tl8.P(e00Var2, uu5Var7, scbVarM3);
                        tb2.x(iHashCode3, uu5Var7, e00Var3, uu5Var7);
                        tl8.P(e00Var4, uu5Var7, sr9VarF2);
                        String str3 = lk8Var.c;
                        zk4 zk4Var = sl8.a;
                        r4h.b(str3, null, cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5h.a(((pl8) uu5Var7.k(zk4Var)).b.i, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var7, 0, 24960, 110586);
                        r4h.b(strE, null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(zk4Var)).b.l, uu5Var7, 0, 0, 131066);
                        uu5Var7.r(true);
                        bo2 bo2VarA2 = zn2.a(jn4.c, xe8.I, uu5Var7, 48);
                        int iHashCode4 = Long.hashCode(uu5Var7.U);
                        scb scbVarM4 = uu5Var7.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var7, sr9VarT);
                        uu5Var7.m0();
                        if (uu5Var7.T) {
                            uu5Var7.l(za7Var);
                        } else {
                            uu5Var7.w0();
                        }
                        tl8.P(e00Var, uu5Var7, bo2VarA2);
                        tl8.P(e00Var2, uu5Var7, scbVarM4);
                        tb2.x(iHashCode4, uu5Var7, e00Var3, uu5Var7);
                        tl8.P(e00Var4, uu5Var7, sr9VarF3);
                        r4h.b(x7g.d(j), null, cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var7.k(zk4Var)).b.f, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777147), uu5Var7, 0, 0, 131066);
                        r4h.b(xcg.y1(xcg.f1(strV, x7g.d(j))).toString(), null, cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(zk4Var)).b.o, uu5Var7, 0, 0, 131066);
                        uu5Var7.r(true);
                        uu5Var7.r(true);
                        uu5Var6 = uu5Var7;
                        l8gVar = l8gVar2;
                        a6aVar = a6aVar2;
                        i2 = 2;
                        it = it2;
                    }
                } else {
                    uu5Var6.b0();
                }
                return woiVar2;
            case 5:
                ArrayList arrayList = (ArrayList) obj8;
                List list3 = (List) obj5;
                t8g t8gVar = (t8g) obj7;
                ea8 ea8Var = (ea8) obj6;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= uu5Var8.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var8.Y(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    cf4 cf4Var = new cf4((((ao1Var.c() - 18.0f) + 0.0f) / 7.0f) + 0.0f);
                    cf4 cf4Var2 = new cf4(38.0f);
                    if (cf4Var.compareTo(cf4Var2) > 0) {
                        cf4Var = cf4Var2;
                    }
                    yv1 yv1Var = (yv1) ql2.M0(arrayList);
                    if (yv1Var == null) {
                        uu5Var8.i0(-1315683100);
                        uu5Var8.r(false);
                    } else {
                        uu5Var8.i0(-1315683099);
                        o7g.u(yv1Var, (int[]) list3.get(0), t8gVar, false, cf4Var.q, null, false, ea8Var, null, uu5Var8, 1575936, 288);
                        uu5Var8.r(false);
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar2;
            case 6:
                e00 e00Var5 = akd.w;
                e00 e00Var6 = akd.z;
                e00 e00Var7 = akd.x;
                e00 e00Var8 = akd.y;
                ArrayList arrayList2 = (ArrayList) obj8;
                List list4 = (List) obj7;
                t8g t8gVar2 = (t8g) obj6;
                gt5 gt5Var5 = (gt5) obj5;
                ao1 ao1Var2 = (ao1) obj;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ao1Var2.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= uu5Var9.g(ao1Var2) ? 4 : 2;
                }
                if (uu5Var9.Y(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    float fC = (((((((ao1Var2.c() - 24.0f) + 0.0f) / 3.0f) + 0.0f) - 18.0f) + 0.0f) / 7.0f) + 0.0f;
                    bo2 bo2VarA3 = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var9, 6);
                    int iHashCode5 = Long.hashCode(uu5Var9.U);
                    scb scbVarM5 = uu5Var9.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var9, sr9VarT);
                    u03.d.getClass();
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(e00Var8, uu5Var9, bo2VarA3);
                    tl8.P(e00Var7, uu5Var9, scbVarM5);
                    tb2.x(iHashCode5, uu5Var9, e00Var6, uu5Var9);
                    tl8.P(e00Var5, uu5Var9, sr9VarF4);
                    uu5Var9.i0(-843023867);
                    ArrayList arrayListD0 = ql2.D0(arrayList2, 3);
                    int size = arrayListD0.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj9 = arrayListD0.get(i5);
                        int i6 = i5 + 1;
                        int i7 = i4 + 1;
                        if (i4 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        List list5 = (List) obj9;
                        ArrayList arrayList3 = arrayListD0;
                        int i8 = size;
                        int i9 = i4;
                        xhd xhdVarA2 = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var9, 6);
                        int iHashCode6 = Long.hashCode(uu5Var9.U);
                        scb scbVarM6 = uu5Var9.m();
                        sr9 sr9VarF5 = v7h.f0(uu5Var9, sr9VarT);
                        u03.d.getClass();
                        uu5Var9.m0();
                        if (uu5Var9.T) {
                            uu5Var9.l(za7Var);
                        } else {
                            uu5Var9.w0();
                        }
                        tl8.P(e00Var8, uu5Var9, xhdVarA2);
                        tl8.P(e00Var7, uu5Var9, scbVarM6);
                        tb2.x(iHashCode6, uu5Var9, e00Var6, uu5Var9);
                        Iterator itP = b3.p(uu5Var9, sr9VarF5, e00Var5, -579455231, list5);
                        int i10 = 0;
                        while (itP.hasNext()) {
                            Object next = itP.next();
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            yv1 yv1Var2 = (yv1) next;
                            int[] iArr = (int[]) list4.get((i9 * 3) + i10);
                            boolean zG6 = uu5Var9.g(gt5Var5) | uu5Var9.g(yv1Var2);
                            Object objT12 = uu5Var9.T();
                            if (zG6 || objT12 == obj4) {
                                objT12 = new ghe(gt5Var5, yv1Var2, (byte) 15);
                                uu5Var9.t0(objT12);
                            }
                            o7g.u(yv1Var2, iArr, t8gVar2, false, fC, null, false, null, (et5) objT12, uu5Var9, 3072, 224);
                            i10 = i11;
                        }
                        uu5Var9.r(false);
                        uu5Var9.r(true);
                        i5 = i6;
                        arrayListD0 = arrayList3;
                        i4 = i7;
                        size = i8;
                    }
                    uu5Var9.r(false);
                    uu5Var9.r(true);
                } else {
                    uu5Var9.b0();
                }
                return woiVar2;
            case 7:
                mx6 mx6Var = (mx6) obj8;
                t8g t8gVar3 = (t8g) obj7;
                gt5 gt5Var6 = (gt5) obj5;
                Object obj10 = (et5) obj6;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var10.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    uu5Var10.b0();
                } else if (((k0) mx6Var).b() <= 13) {
                    uu5Var10.i0(-1281360065);
                    h9g.k(mx6Var, t8gVar3, gt5Var6, null, null, uu5Var10, 24576);
                    uu5Var10.r(false);
                } else {
                    uu5Var10.i0(-1281252619);
                    s1b s1bVarL = leg.L(2, 16.0f);
                    ee0 ee0Var = new ee0(h9g.h, true, new ds());
                    boolean zG7 = uu5Var10.g(mx6Var) | uu5Var10.g(t8gVar3) | uu5Var10.g(gt5Var6) | uu5Var10.g(obj10);
                    Object objT13 = uu5Var10.T();
                    if (zG7 || objT13 == obj4) {
                        Object gybVar = new gyb((byte) 12, gt5Var6, (Object) mx6Var, (Object) t8gVar3, obj10);
                        uu5Var10.t0(gybVar);
                        objT13 = gybVar;
                    }
                    gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT13, uu5Var10, 0, 0, 1003);
                    uu5Var10.r(false);
                }
                return woiVar2;
            case 8:
                e00 e00Var9 = akd.w;
                e00 e00Var10 = akd.z;
                e00 e00Var11 = akd.x;
                e00 e00Var12 = akd.y;
                pw7 pw7Var = (pw7) obj8;
                t8g t8gVar4 = (t8g) obj5;
                String str4 = (String) obj7;
                k9g k9gVar = (k9g) obj6;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                pg1 pg1Var = xe8.G;
                be0 be0Var = jn4.c;
                ((do2) obj).getClass();
                if (!uu5Var11.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    uu5Var11.b0();
                    return woiVar2;
                }
                sr9 sr9VarQ2 = pr9.q;
                sr9 sr9VarH1 = leg.H0(sr9VarQ2, 16.0f, 0.0f, 2);
                bo2 bo2VarA4 = zn2.a(be0Var, pg1Var, uu5Var11, 0);
                int iHashCode7 = Long.hashCode(uu5Var11.U);
                scb scbVarM7 = uu5Var11.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var11, sr9VarH1);
                u03.d.getClass();
                uu5Var11.m0();
                if (uu5Var11.T) {
                    uu5Var11.l(za7Var);
                } else {
                    uu5Var11.w0();
                }
                tl8.P(e00Var12, uu5Var11, bo2VarA4);
                tl8.P(e00Var11, uu5Var11, scbVarM7);
                tb2.x(iHashCode7, uu5Var11, e00Var10, uu5Var11);
                tl8.P(e00Var9, uu5Var11, sr9VarF6);
                uu5Var11.i0(1701185163);
                ListIterator listIterator = pw7Var.listIterator(0);
                int i12 = 0;
                while (true) {
                    ow7 ow7Var = (ow7) listIterator;
                    if (!ow7Var.hasNext()) {
                        uu5Var11.r(false);
                        uu5Var11.r(true);
                        return woiVar2;
                    }
                    Object next2 = ow7Var.next();
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    c35 c35Var = (c35) next2;
                    if (i12 > 0) {
                        uu5Var11.i0(467088740);
                        uu5 uu5Var12 = uu5Var11;
                        jz1.l(null, 1.0f, t8gVar4.b, uu5Var12, 48, 1);
                        uu5Var11 = uu5Var12;
                        z2 = false;
                    } else {
                        z2 = false;
                        uu5Var11.i0(1594912480);
                    }
                    uu5Var11.r(z2);
                    String strR0 = ql2.R0(ze0.M0(new String[]{c35Var.a, c35Var.b, c35Var.c}), str4, null, null, null, 62);
                    et5 et5Var6 = c35Var.d;
                    if (et5Var6 != null) {
                        sr9Var = sr9VarQ2;
                        sr9VarQ2 = ayc.q(sr9Var, false, null, new hgd(0), et5Var6, 11);
                    } else {
                        sr9Var = sr9VarQ2;
                    }
                    boolean zG8 = uu5Var11.g(strR0);
                    Object objT14 = uu5Var11.T();
                    if (zG8 || objT14 == obj4) {
                        objT14 = new b5f(strR0, (byte) 10);
                        uu5Var11.t0(objT14);
                    }
                    sr9 sr9VarA2 = a8e.a(sr9VarQ2, (gt5) objT14);
                    bo2 bo2VarA5 = zn2.a(be0Var, pg1Var, uu5Var11, 0);
                    t8g t8gVar5 = t8gVar4;
                    int iHashCode8 = Long.hashCode(uu5Var11.U);
                    scb scbVarM8 = uu5Var11.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var11, sr9VarA2);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(e00Var12, uu5Var11, bo2VarA5);
                    tl8.P(e00Var11, uu5Var11, scbVarM8);
                    tb2.x(iHashCode8, uu5Var11, e00Var10, uu5Var11);
                    tl8.P(e00Var9, uu5Var11, sr9VarF7);
                    s6e.e(c35Var, k9gVar, uu5Var11, 0);
                    uu5Var11.r(true);
                    i12 = i13;
                    t8gVar4 = t8gVar5;
                    sr9VarQ2 = sr9Var;
                    listIterator = listIterator;
                }
                break;
            case 9:
                quc qucVar = (quc) obj8;
                t8g t8gVar6 = (t8g) obj5;
                k9g k9gVar2 = (k9g) obj7;
                et5 et5Var7 = (et5) obj6;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var13.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    uu5Var13.b0();
                } else if (qucVar.b < 10) {
                    uu5Var13.i0(-207433940);
                    z6e.f(0, uu5Var13, ual.d0(R.string.stats_rating_spread_gate, uu5Var13));
                    uu5Var13.r(false);
                } else {
                    uu5Var13.i0(-207346086);
                    z6e.m(qucVar, t8gVar6, k9gVar2, et5Var7, uu5Var13, 0);
                    uu5Var13.r(false);
                }
                return woiVar2;
            case 10:
                h1g h1gVar = (h1g) obj8;
                eq7 eq7Var = (eq7) obj5;
                c4h c4hVar = (c4h) obj7;
                ana anaVar = (ana) obj6;
                sr9 sr9Var2 = (sr9) obj;
                uu5 uu5Var14 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var14.i0(-84507373);
                boolean zBooleanValue = ((Boolean) uu5Var14.k(x13.v)).booleanValue();
                boolean zH = uu5Var14.h(zBooleanValue);
                Object objT15 = uu5Var14.T();
                if (zH || objT15 == obj4) {
                    objT15 = new bi3(zBooleanValue);
                    uu5Var14.t0(objT15);
                }
                bi3 bi3Var = (bi3) objT15;
                boolean z3 = h1gVar.a != 16;
                if (((lp7) ((c9k) uu5Var14.k(x13.q))).c() && eq7Var.c() && h5h.d(c4hVar.b) && z3) {
                    uu5Var14.i0(-707487962);
                    b40 b40Var = c4hVar.a;
                    h5h h5hVar = new h5h(c4hVar.b);
                    boolean zI6 = uu5Var14.i(bi3Var);
                    Object objT16 = uu5Var14.T();
                    if (zI6 || objT16 == obj4) {
                        objT16 = new l26(bi3Var, null, (byte) 28);
                        uu5Var14.t0(objT16);
                    }
                    jn4.i(b40Var, h5hVar, (ut5) objT16, uu5Var14);
                    boolean zI7 = uu5Var14.i(bi3Var) | uu5Var14.i(anaVar) | uu5Var14.g(c4hVar) | uu5Var14.i(eq7Var) | uu5Var14.g(h1gVar);
                    Object objT17 = uu5Var14.T();
                    if (zI7 || objT17 == obj4) {
                        Object p9Var = new p9(bi3Var, anaVar, c4hVar, eq7Var, h1gVar, (byte) 22);
                        uu5Var14.t0(p9Var);
                        objT17 = p9Var;
                    }
                    sr9VarT = bv3.t(sr9Var2, (gt5) objT17);
                    uu5Var14.r(false);
                } else {
                    uu5Var14.i0(-705473241);
                    uu5Var14.r(false);
                }
                uu5Var14.r(false);
                return sr9VarT;
            default:
                Map map = (Map) obj8;
                ued uedVar = (ued) obj7;
                b40 b40Var2 = (b40) obj6;
                gt5 gt5Var7 = (gt5) obj5;
                ao1 ao1Var3 = (ao1) obj;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ao1Var3.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= uu5Var15.g(ao1Var3) ? 4 : 2;
                }
                if (uu5Var15.Y(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    long j2 = ao1Var3.b;
                    w04 w04Var = (w04) uu5Var15.k(x13.e);
                    uu5Var15.i0(1916224877);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        n17 n17Var = (n17) entry.getValue();
                        long jB = h63.b(0, g63.h(j2), 0, g63.g(j2), i);
                        uu5Var15.i0(-1990137059);
                        Object objT18 = uu5Var15.T();
                        if (objT18 == obj4) {
                            gt5 gt5Var8 = n17Var.a;
                            Object f4bVar = new f4b(gt5Var8 != null ? (a57) gt5Var8.j(w04Var) : null, ya6.L);
                            uu5Var15.t0(f4bVar);
                            objT18 = f4bVar;
                        }
                        e4a e4aVar = (e4a) objT18;
                        a57 a57Var = (a57) e4aVar.getValue();
                        long jZ = a57Var != null ? w04Var.Z((int) (a57Var.a >> 32)) : qt.D(0);
                        a57 a57Var2 = (a57) e4aVar.getValue();
                        long jZ2 = a57Var2 != null ? w04Var.Z((int) (a57Var2.a & 4294967295L)) : qt.D(1);
                        n17Var.getClass();
                        w04 w04Var2 = w04Var;
                        w17 w17Var = new w17(new oib(jZ, jZ2), ul8.N(-877544637, new o17((byte) 0, jB, n17Var, w04Var2, e4aVar), uu5Var15));
                        uu5Var15.r(false);
                        linkedHashMap.put(key, w17Var);
                        w04Var = w04Var2;
                        i = 5;
                    }
                    uu5Var15.r(false);
                    ted.a(uedVar, b40Var2, null, gt5Var7, linkedHashMap, uu5Var15, 0, 2);
                } else {
                    uu5Var15.b0();
                }
                return woiVar2;
        }
    }

    public /* synthetic */ vsd(byte b, gt5 gt5Var, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.v = obj;
        this.u = obj2;
        this.w = obj3;
        this.t = gt5Var;
    }

    public /* synthetic */ vsd(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.v = obj;
        this.t = obj2;
        this.u = obj3;
        this.w = obj4;
    }

    public /* synthetic */ vsd(List list, vg8 vg8Var, gt5 gt5Var, gt5 gt5Var2) {
        this.q = (byte) 1;
        this.v = list;
        this.w = vg8Var;
        this.t = gt5Var;
        this.u = gt5Var2;
    }
}
