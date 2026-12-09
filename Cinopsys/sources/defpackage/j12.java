package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j12 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ j12(mx6 mx6Var, do7 do7Var, String str, e4a e4aVar, l8a l8aVar, e4a e4aVar2) {
        this.q = (byte) 1;
        this.u = mx6Var;
        this.v = do7Var;
        this.t = str;
        this.w = e4aVar;
        this.x = l8aVar;
        this.y = e4aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0674  */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        Integer numValueOf;
        Object obj5;
        Object obj6;
        jy1 jy1Var;
        boolean zI;
        Object obj7;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        jy1 jy1Var2 = a13.a;
        Object obj8 = this.y;
        Object obj9 = this.v;
        Object obj10 = this.x;
        Object obj11 = this.w;
        Object obj12 = this.u;
        Object obj13 = this.t;
        switch (b) {
            case 0:
                String str = (String) obj13;
                gt5 gt5Var = (gt5) obj9;
                e1g e1gVar = (e1g) obj11;
                et5 et5Var = (et5) obj10;
                ck5 ck5Var = (ck5) obj8;
                String str2 = (String) obj12;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var.b0();
                } else {
                    pr9 pr9Var2 = pr9.q;
                    if (!zBooleanValue) {
                        uu5Var.i0(-1949531251);
                        cz1.d(48, uu5Var, leg.J0(pr9Var2, 4.0f, 0.0f, 0.0f, 0.0f, 14), str2);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1950085748);
                        boolean zG = uu5Var.g(e1gVar) | uu5Var.g(et5Var);
                        Object objT = uu5Var.T();
                        if (zG || objT == jy1Var2) {
                            z = false;
                            objT = new m12(e1gVar, et5Var, false ? 1 : 0);
                            uu5Var.t0(objT);
                        } else {
                            z = false;
                        }
                        n7b.G(str, gt5Var, (et5) objT, ck5Var, ual.d0(R.string.followed_people_search_hint, uu5Var), 44.0f, ttf.f(pr9Var2, 1.0f), uu5Var, 1575936);
                        uu5Var.r(z);
                    }
                }
                break;
            case 1:
                Object obj14 = (mx6) obj12;
                do7 do7Var = (do7) obj9;
                String str3 = (String) obj13;
                e4a e4aVar = (e4a) obj11;
                l8a l8aVar = (l8a) obj10;
                e4a e4aVar2 = (e4a) obj8;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.d(cf4Var.q) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var2.b0();
                } else if (!((b8a) e4aVar.getValue()).b) {
                    uu5Var2.i0(-1146937908);
                    uu5Var2.r(false);
                } else if (!((k0) obj14).isEmpty()) {
                    uu5Var2.i0(-1195144764);
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    s1b s1bVarM = leg.M(0.0f, cf4Var.q, 0.0f, 32.0f, 5);
                    boolean zI2 = uu5Var2.i(obj14) | uu5Var2.g(str3) | uu5Var2.g(e4aVar) | uu5Var2.i(l8aVar) | uu5Var2.g(e4aVar2);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var2) {
                        objT2 = new p9(obj14, (Object) str3, (Object) l8aVar, e4aVar, e4aVar2, (byte) 12);
                        uu5Var2.t0(objT2);
                    }
                    gk7.b(sr9VarD, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT2, uu5Var2, 6, 0, 1016);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1146936389);
                    uh7.b(cf4Var.q, (iIntValue2 >> 3) & 14, uu5Var2);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                do7 do7Var2 = (do7) obj12;
                final n6d n6dVar = (n6d) obj9;
                final e4a e4aVar3 = (e4a) obj11;
                hc3 hc3Var = (hc3) obj10;
                final String str4 = (String) obj13;
                final cyf cyfVar = (cyf) obj8;
                do2 do2Var = (do2) obj;
                cf4 cf4Var2 = (cf4) obj2;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                do2Var.getClass();
                int i = (iIntValue3 & 6) == 0 ? (uu5Var3.g(do2Var) ? 4 : 2) | iIntValue3 : iIntValue3;
                if ((iIntValue3 & 48) == 0) {
                    i |= uu5Var3.d(cf4Var2.q) ? 32 : 16;
                }
                if (!uu5Var3.Y(i & 1, (i & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    final deb debVar = ((k6d) e4aVar3.getValue()).c;
                    final String strN = e77.n(((k6d) e4aVar3.getValue()).d, uu5Var3);
                    final mx6 mx6Var = ((k6d) e4aVar3.getValue()).a;
                    final deb debVar2 = ((k6d) e4aVar3.getValue()).b;
                    boolean zG2 = uu5Var3.g(mx6Var) | uu5Var3.g(debVar) | uu5Var3.g(debVar2);
                    Object objT3 = uu5Var3.T();
                    if (zG2 || objT3 == jy1Var2) {
                        ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
                        Iterator it = mx6Var.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            Iterator it2 = it;
                            uc ucVar = (uc) it.next();
                            if (debVar.contains(ucVar) || debVar2.contains(ucVar)) {
                                numValueOf = null;
                            } else {
                                i2++;
                                numValueOf = Integer.valueOf(i2);
                            }
                            arrayList.add(numValueOf);
                            it = it2;
                        }
                        uu5Var3.t0(arrayList);
                        obj5 = arrayList;
                    } else {
                        obj5 = objT3;
                    }
                    final List list = (List) obj5;
                    uu5Var3.i0(1440063664);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = mx6Var.iterator();
                    while (it3.hasNext()) {
                        Iterator it4 = it3;
                        Object next = it4.next();
                        hc3 hc3Var2 = hc3Var;
                        uc ucVar2 = (uc) next;
                        if (!debVar.contains(ucVar2) && !debVar2.contains(ucVar2)) {
                            arrayList2.add(next);
                        }
                        it3 = it4;
                        hc3Var = hc3Var2;
                    }
                    final hc3 hc3Var3 = hc3Var;
                    ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj15 = arrayList2.get(i3);
                        i3++;
                        arrayList3.add(q7b.l0((uc) obj15, uu5Var3));
                        arrayList2 = arrayList2;
                    }
                    uu5Var3.r(false);
                    int iZ = rpe.Z(16.0f, arrayList3, Float.POSITIVE_INFINITY, uu5Var3, 384);
                    uu5Var3.i0(1440072464);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it5 = mx6Var.iterator();
                    while (it5.hasNext()) {
                        Object next2 = it5.next();
                        Iterator it6 = it5;
                        uc ucVar3 = (uc) next2;
                        if (!debVar.contains(ucVar3) && !debVar2.contains(ucVar3)) {
                            arrayList4.add(next2);
                        }
                        it5 = it6;
                    }
                    ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                    int size2 = arrayList4.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj16 = arrayList4.get(i4);
                        i4++;
                        arrayList5.add(q7b.l0((uc) obj16, uu5Var3));
                        arrayList4 = arrayList4;
                    }
                    uu5Var3.r(false);
                    final int iMin = Math.min(iZ, rpe.Z(20.0f, arrayList5, 640.0f, uu5Var3, 0));
                    et5 et5VarB = f8d.b(uu5Var3);
                    s1b s1bVarM2 = leg.M(0.0f, cf4Var2.q, 0.0f, 0.0f, 13);
                    boolean zG3 = uu5Var3.g(et5VarB) | uu5Var3.i(n6dVar);
                    Object objT4 = uu5Var3.T();
                    if (zG3 || objT4 == jy1Var2) {
                        k93 k93Var = new k93(et5VarB, n6dVar, null, (byte) 4);
                        uu5Var3.t0(k93Var);
                        obj6 = k93Var;
                    } else {
                        obj6 = objT4;
                    }
                    final h9d h9dVarG0 = q7b.g0(do7Var2, s1bVarM2, (wt5) obj6, uu5Var3, 12);
                    sr9 sr9VarF = ttf.f(do2Var.b(1.0f, pr9Var, true), 1.0f);
                    s1b s1bVarM3 = leg.M(16.0f, cf4Var2.q, 16.0f, 0.0f, 8);
                    boolean zG4 = uu5Var3.g(mx6Var) | uu5Var3.g(h9dVarG0) | uu5Var3.i(list) | uu5Var3.e(iMin) | uu5Var3.g(debVar) | uu5Var3.g(strN) | uu5Var3.g(debVar2) | uu5Var3.g(e4aVar3) | uu5Var3.i(hc3Var3) | uu5Var3.g(str4) | uu5Var3.i(n6dVar);
                    Object objT5 = uu5Var3.T();
                    if (!zG4) {
                        jy1Var = jy1Var2;
                        if (objT5 == jy1Var) {
                        }
                        gk7.b(sr9VarF, do7Var2, s1bVarM3, null, null, null, false, null, null, (gt5) objT5, uu5Var3, 0, 0, 1016);
                        zI = uu5Var3.i(n6dVar);
                        Object objT6 = uu5Var3.T();
                        obj7 = objT6;
                        if (zI || objT6 == jy1Var) {
                            ok5 ok5Var = new ok5(n6dVar, (byte) 25);
                            uu5Var3.t0(ok5Var);
                            obj7 = ok5Var;
                        }
                        rpe.y((et5) obj7, hoe.R(leg.F0(ttf.f(pr9Var, 1.0f), 16.0f)), false, null, null, null, d77.Y, uu5Var3, 805306368, 508);
                    } else {
                        jy1Var = jy1Var2;
                    }
                    objT5 = new gt5() { // from class: g6d
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.gt5
                        public final Object j(Object obj17) {
                            mn7 mn7Var = (mn7) obj17;
                            mn7Var.getClass();
                            adb adbVar = new adb((byte) 15);
                            mx6 mx6Var2 = mx6Var;
                            mn7Var.u0(((k0) mx6Var2).b(), new dbc(adbVar, mx6Var2, (byte) 15), new sac(mx6Var2, (byte) 16), new cz2(2039820996, true, new j6d(mx6Var2, h9dVarG0, list, iMin, debVar, strN, debVar2, n6dVar, e4aVar3, hc3Var3, str4, cyfVar)));
                            return woi.a;
                        }
                    };
                    uu5Var3.t0(objT5);
                    gk7.b(sr9VarF, do7Var2, s1bVarM3, null, null, null, false, null, null, (gt5) objT5, uu5Var3, 0, 0, 1016);
                    zI = uu5Var3.i(n6dVar);
                    Object objT7 = uu5Var3.T();
                    obj7 = objT7;
                    if (zI) {
                        ok5 ok5Var2 = new ok5(n6dVar, (byte) 25);
                        uu5Var3.t0(ok5Var2);
                        obj7 = ok5Var2;
                    } else {
                        ok5 ok5Var3 = new ok5(n6dVar, (byte) 25);
                        uu5Var3.t0(ok5Var3);
                        obj7 = ok5Var3;
                    }
                    rpe.y((et5) obj7, hoe.R(leg.F0(ttf.f(pr9Var, 1.0f), 16.0f)), false, null, null, null, d77.Y, uu5Var3, 805306368, 508);
                }
                break;
            case 3:
                qx3 qx3Var = (qx3) obj13;
                List list2 = (List) obj12;
                do7 do7Var3 = (do7) obj11;
                e4a e4aVar4 = (e4a) obj10;
                gt5 gt5Var2 = (gt5) obj9;
                fui fuiVar = (fui) obj8;
                cf4 cf4Var3 = (cf4) obj2;
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= uu5Var4.d(cf4Var3.q) ? 32 : 16;
                }
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    uu5Var4.b0();
                } else {
                    sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                    boolean zI3 = uu5Var4.i(list2);
                    Object objT8 = uu5Var4.T();
                    if (zI3 || objT8 == jy1Var2) {
                        objT8 = new wt0(list2, (byte) 9);
                        uu5Var4.t0(objT8);
                    }
                    e77.d(qx3Var, sr9VarD2, null, null, 0, 0.0f, null, null, false, (gt5) objT8, null, null, null, null, ul8.N(-202258309, new j12(list2, cf4Var3, do7Var3, e4aVar4, gt5Var2, fuiVar, (byte) 4), uu5Var4), uu5Var4, 48, 196608, 31740);
                }
                break;
            default:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                List list3 = (List) obj13;
                cf4 cf4Var4 = (cf4) obj12;
                do7 do7Var4 = (do7) obj11;
                e4a e4aVar5 = (e4a) obj10;
                gt5 gt5Var3 = (gt5) obj9;
                fui fuiVar2 = (fui) obj8;
                int iIntValue5 = ((Integer) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                rg1 rg1Var = xe8.y;
                ((l2b) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= uu5Var5.e(iIntValue5) ? 32 : 16;
                }
                int i5 = iIntValue6;
                if (!uu5Var5.Y(i5 & 1, (i5 & 145) != 144)) {
                    uu5Var5.b0();
                } else {
                    boolean zI4 = e77.i(list3.get(iIntValue5), ((aui) e4aVar5.getValue()).f);
                    za7 za7Var = ci7.l0;
                    if (!zI4 || ((aui) e4aVar5.getValue()).b) {
                        uu5Var5.i0(-1096699368);
                        sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC = tn1.c(rg1Var, false);
                        int iHashCode = Long.hashCode(uu5Var5.U);
                        scb scbVarM = uu5Var5.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarD3);
                        u03.d.getClass();
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(za7Var);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(e00Var4, uu5Var5, wa9VarC);
                        tl8.P(e00Var3, uu5Var5, scbVarM);
                        tb2.x(iHashCode, uu5Var5, e00Var2, uu5Var5);
                        tl8.P(e00Var, uu5Var5, sr9VarF0);
                        r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var5, 0, 63);
                        uu5Var5.r(true);
                        uu5Var5.r(false);
                    } else if (((aui) e4aVar5.getValue()).j) {
                        uu5Var5.i0(-1096687379);
                        sr9 sr9VarF1 = leg.F0(ttf.d(pr9Var, 1.0f), 32.0f);
                        wa9 wa9VarC2 = tn1.c(rg1Var, false);
                        int iHashCode2 = Long.hashCode(uu5Var5.U);
                        scb scbVarM2 = uu5Var5.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var5, sr9VarF1);
                        u03.d.getClass();
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(za7Var);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(e00Var4, uu5Var5, wa9VarC2);
                        tl8.P(e00Var3, uu5Var5, scbVarM2);
                        tb2.x(iHashCode2, uu5Var5, e00Var2, uu5Var5);
                        tl8.P(e00Var, uu5Var5, sr9VarF2);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var5, 48);
                        int iHashCode3 = Long.hashCode(uu5Var5.U);
                        scb scbVarM3 = uu5Var5.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var5, pr9Var);
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(za7Var);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(e00Var4, uu5Var5, bo2VarA);
                        tl8.P(e00Var3, uu5Var5, scbVarM3);
                        tb2.x(iHashCode3, uu5Var5, e00Var2, uu5Var5);
                        tl8.P(e00Var, uu5Var5, sr9VarF3);
                        String strD0 = ual.d0(R.string.error_generic, uu5Var5);
                        zk4 zk4Var = sl8.a;
                        r4h.b(strD0, null, ((pl8) uu5Var5.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var)).b.j, uu5Var5, 0, 0, 130042);
                        ayc.k(uu5Var5, ttf.h(pr9Var, 16.0f));
                        boolean zI5 = uu5Var5.i(fuiVar2);
                        Object objT9 = uu5Var5.T();
                        if (zI5 || objT9 == jy1Var2) {
                            objT9 = new ogb(0, fuiVar2, fui.class, "retry", "retry()V", 0, (byte) 27);
                            uu5Var5.t0(objT9);
                        }
                        rpe.j((et5) ((fu5) objT9), null, false, null, null, null, null, null, null, f81.a0, uu5Var5, 805306368, 510);
                        lra.x(uu5Var5, true, true, false);
                    } else if (!((k0) ((aui) e4aVar5.getValue()).a).isEmpty()) {
                        uu5Var5.i0(363866254);
                        sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                        s1b s1bVar = new s1b(16.0f, cf4Var4.q + 8.0f + 0.0f, 16.0f, 8.0f);
                        ee0 ee0Var = new ee0(12.0f, true, new ds());
                        boolean zG5 = uu5Var5.g(e4aVar5) | uu5Var5.g(gt5Var3) | uu5Var5.i(fuiVar2);
                        Object objT10 = uu5Var5.T();
                        if (zG5 || objT10 == jy1Var2) {
                            objT10 = new dng(e4aVar5, gt5Var3, fuiVar2);
                            uu5Var5.t0(objT10);
                        }
                        gk7.b(sr9VarD4, do7Var4, s1bVar, ee0Var, null, null, false, null, null, (gt5) objT10, uu5Var5, 24582, 0, 1000);
                        uu5Var5.r(false);
                    } else {
                        uu5Var5.i0(-1096658020);
                        sr9 sr9VarD5 = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC3 = tn1.c(rg1Var, false);
                        int iHashCode4 = Long.hashCode(uu5Var5.U);
                        scb scbVarM4 = uu5Var5.m();
                        sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarD5);
                        u03.d.getClass();
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(za7Var);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(e00Var4, uu5Var5, wa9VarC3);
                        tl8.P(e00Var3, uu5Var5, scbVarM4);
                        tb2.x(iHashCode4, uu5Var5, e00Var2, uu5Var5);
                        tl8.P(e00Var, uu5Var5, sr9VarF4);
                        String strD1 = ual.d0(R.string.no_comments_yet, uu5Var5);
                        zk4 zk4Var2 = sl8.a;
                        r4h.b(strD1, leg.H0(pr9Var, 32.0f, 0.0f, 2), ((pl8) uu5Var5.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var2)).b.j, uu5Var5, 48, 0, 131064);
                        uu5Var5.r(true);
                        uu5Var5.r(false);
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ j12(do7 do7Var, n6d n6dVar, e4a e4aVar, hc3 hc3Var, String str, cyf cyfVar) {
        this.q = (byte) 2;
        this.u = do7Var;
        this.v = n6dVar;
        this.w = e4aVar;
        this.x = hc3Var;
        this.t = str;
        this.y = cyfVar;
    }

    public /* synthetic */ j12(Object obj, Object obj2, do7 do7Var, e4a e4aVar, gt5 gt5Var, fui fuiVar, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.w = do7Var;
        this.x = e4aVar;
        this.v = gt5Var;
        this.y = fuiVar;
    }

    public /* synthetic */ j12(String str, gt5 gt5Var, e1g e1gVar, et5 et5Var, ck5 ck5Var, String str2) {
        this.q = (byte) 0;
        this.t = str;
        this.v = gt5Var;
        this.w = e1gVar;
        this.x = et5Var;
        this.y = ck5Var;
        this.u = str2;
    }
}
