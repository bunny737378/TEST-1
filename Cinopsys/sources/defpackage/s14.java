package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s14 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ s14(List list, ml7 ml7Var, String str, gt5 gt5Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.q = (byte) 2;
        this.w = list;
        this.t = ml7Var;
        this.u = str;
        this.x = gt5Var;
        this.v = e4aVar;
        this.y = e4aVar2;
        this.z = e4aVar3;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj5 = this.z;
        Object obj6 = this.y;
        Object obj7 = this.v;
        Object obj8 = this.x;
        Object obj9 = this.u;
        Object obj10 = this.t;
        Object obj11 = this.w;
        switch (b) {
            case 0:
                v2 v2Var = (v2) obj10;
                v2 v2Var2 = (v2) obj9;
                v2 v2Var3 = (v2) obj7;
                List list = (List) obj11;
                gt5 gt5Var = (gt5) obj8;
                gt5 gt5Var2 = (gt5) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var.b0();
                } else if (zBooleanValue) {
                    uu5Var.i0(-1014982198);
                    s1b s1bVarL = leg.L(2, 16.0f);
                    ee0 ee0Var = new ee0(16.0f, true, new ds());
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new as3((byte) 27);
                        uu5Var.t0(objT);
                    }
                    gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 12607488, 6, 875);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1014511618);
                    v2Var.getClass();
                    v2Var2.getClass();
                    v2Var3.getClass();
                    list.getClass();
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj12 : v2Var2) {
                        if (hashSet.add(((if9) obj12).a)) {
                            arrayList.add(obj12);
                        }
                    }
                    List listQ1 = ql2.q1(arrayList, 2);
                    ArrayList arrayList2 = new ArrayList(rl2.t0(listQ1, 10));
                    Iterator it = listQ1.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((if9) it.next()).a);
                    }
                    Set setD1 = ql2.D1(arrayList2);
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj13 : list) {
                        if (hashSet2.add(Integer.valueOf(((wfh) obj13).a))) {
                            arrayList3.add(obj13);
                        }
                    }
                    List<wfh> listQ2 = ql2.q1(arrayList3, 2);
                    ArrayList arrayList4 = new ArrayList(rl2.t0(listQ2, 10));
                    for (wfh wfhVar : listQ2) {
                        String strValueOf = String.valueOf(wfhVar.a);
                        String str = wfhVar.b;
                        String str2 = wfhVar.c;
                        arrayList4.add(new s22(new if9(strValueOf, str, (String) null, str2 != null ? "https://image.tmdb.org/t/p/w185".concat(str2) : null, (String) null, Integer.valueOf(wfhVar.a), 20), c12.q));
                    }
                    ArrayList arrayList5 = new ArrayList(rl2.t0(listQ1, 10));
                    Iterator it2 = listQ1.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(new s22((if9) it2.next(), c12.t));
                    }
                    ArrayList arrayListF1 = ql2.f1(arrayList4, arrayList5);
                    HashSet hashSet3 = new HashSet();
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj14 : v2Var) {
                        if (hashSet3.add(((if9) obj14).a)) {
                            arrayList6.add(obj14);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    int size = arrayList6.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj15 = arrayList6.get(i2);
                        i2++;
                        if (!setD1.contains(((if9) obj15).a)) {
                            arrayList7.add(obj15);
                        }
                    }
                    List listQ3 = ql2.q1(arrayList7, 15);
                    ArrayList arrayList8 = new ArrayList(rl2.t0(listQ3, 10));
                    Iterator it3 = listQ3.iterator();
                    while (it3.hasNext()) {
                        arrayList8.add(new s22((if9) it3.next(), c12.u));
                    }
                    ArrayList arrayListF2 = ql2.f1(arrayListF1, arrayList8);
                    HashSet hashSet4 = new HashSet();
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj16 : v2Var3) {
                        if (hashSet4.add(((if9) obj16).a)) {
                            arrayList9.add(obj16);
                        }
                    }
                    List listQ4 = ql2.q1(arrayList9, 2);
                    ArrayList arrayList10 = new ArrayList(rl2.t0(listQ4, 10));
                    Iterator it4 = listQ4.iterator();
                    while (it4.hasNext()) {
                        arrayList10.add(new s22((if9) it4.next(), c12.v));
                    }
                    ArrayList arrayListF3 = ql2.f1(arrayListF2, arrayList10);
                    s1b s1bVarL2 = leg.L(2, 16.0f);
                    ee0 ee0Var2 = new ee0(16.0f, true, new ds());
                    boolean zI = uu5Var.i(arrayListF3) | uu5Var.g(gt5Var) | uu5Var.g(gt5Var2) | uu5Var.g(gt5Var3);
                    Object objT2 = uu5Var.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new mf(arrayListF3, gt5Var, gt5Var2, gt5Var3);
                        uu5Var.t0(objT2);
                    }
                    gk7.d(null, null, s1bVarL2, ee0Var2, null, null, false, null, null, (gt5) objT2, uu5Var, 24576, 0, 1003);
                    uu5Var.r(false);
                }
                return woiVar;
            case 1:
                e4a e4aVar = (e4a) obj10;
                e1g e1gVar = (e1g) obj9;
                e4a e4aVar2 = (e4a) obj7;
                ck5 ck5Var = (ck5) obj11;
                um5 um5Var = (um5) obj8;
                e4a e4aVar3 = (e4a) obj6;
                e4a e4aVar4 = (e4a) obj5;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var2.h(zBooleanValue2) ? 32 : 16;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var2.b0();
                } else if (zBooleanValue2) {
                    uu5Var2.i0(-1668313449);
                    String str3 = (String) e4aVar.getValue();
                    boolean zG = uu5Var2.g(e4aVar);
                    Object objT3 = uu5Var2.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new vj3(e4aVar, (byte) 12);
                        uu5Var2.t0(objT3);
                    }
                    gt5 gt5Var4 = (gt5) objT3;
                    boolean zG2 = uu5Var2.g(e1gVar) | uu5Var2.g(e4aVar) | uu5Var2.g(e4aVar2);
                    Object objT4 = uu5Var2.T();
                    if (zG2 || objT4 == jy1Var) {
                        z = false;
                        objT4 = new nm5(e1gVar, e4aVar, e4aVar2, (byte) 0);
                        uu5Var2.t0(objT4);
                    } else {
                        z = false;
                    }
                    n7b.G(str3, gt5Var4, (et5) objT4, ck5Var, ual.d0(R.string.followed_people_search_hint, uu5Var2), 40.0f, ttf.f(pr9Var, 1.0f), uu5Var2, 1575936);
                    uu5Var2.r(z);
                } else {
                    uu5Var2.i0(-1667606711);
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    xe8 xe8Var = jn4.g;
                    qg1 qg1Var = xe8.E;
                    xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var2, 54);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, xhdVarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF0);
                    um5Var.getClass();
                    int iOrdinal = um5Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.followed_people_sort_followed;
                    } else if (iOrdinal == 1) {
                        i = R.string.followed_people_sort_name;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.followed_people_sort_age;
                    }
                    String strD0 = ual.d0(i, uu5Var2);
                    xj7 xj7Var = new xj7(1.0f, false);
                    Object objT5 = uu5Var2.T();
                    if (objT5 == jy1Var) {
                        objT5 = new l94(e4aVar3, (byte) 26);
                        uu5Var2.t0(objT5);
                    }
                    as4.e(strD0, false, (et5) objT5, xj7Var, true, null, uu5Var2, 25008, 32);
                    xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, xhdVarA2);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    if (((vm5) e4aVar4.getValue()).c()) {
                        uu5Var2.i0(-817494570);
                        String strE0 = ual.e0(R.string.followed_people_ages_loading, new Object[]{Integer.valueOf(((vm5) e4aVar4.getValue()).b()), Integer.valueOf(((k0) ((vm5) e4aVar4.getValue()).a).b())}, uu5Var2);
                        boolean zG3 = uu5Var2.g(e4aVar4);
                        Object objT6 = uu5Var2.T();
                        if (zG3 || objT6 == jy1Var) {
                            objT6 = new l94(e4aVar4, (byte) 27);
                            uu5Var2.t0(objT6);
                        }
                        et5 et5Var = (et5) objT6;
                        sr9 sr9VarP = ttf.p(pr9Var, 16.0f);
                        boolean zG4 = uu5Var2.g(strE0);
                        Object objT7 = uu5Var2.T();
                        if (zG4 || objT7 == jy1Var) {
                            objT7 = new u6(strE0, (byte) 27);
                            uu5Var2.t0(objT7);
                        }
                        r4c.b(et5Var, a8e.b(sr9VarP, false, (gt5) objT7), 0L, 2.0f, 0L, 0, 0.0f, uu5Var2, 3072);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-816730575);
                        uu5Var2.r(false);
                    }
                    String strV = ual.V(R.plurals.settings_people_followed, ((k0) ((vm5) e4aVar4.getValue()).a).b(), new Object[]{Integer.valueOf(((k0) ((vm5) e4aVar4.getValue()).a).b())}, uu5Var2);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strV, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 0, 24960, 110586);
                    boolean zG5 = uu5Var2.g(e4aVar2);
                    Object objT8 = uu5Var2.T();
                    if (zG5 || objT8 == jy1Var) {
                        objT8 = new l94(e4aVar2, (byte) 28);
                        uu5Var2.t0(objT8);
                    }
                    aab.M((et5) objT8, null, uu5Var2, 0);
                    lra.x(uu5Var2, true, true, false);
                }
                return woiVar;
            default:
                e00 e00Var5 = akd.w;
                e00 e00Var6 = akd.z;
                e00 e00Var7 = akd.x;
                e00 e00Var8 = akd.y;
                List list2 = (List) obj11;
                ml7 ml7Var = (ml7) obj10;
                String str4 = (String) obj9;
                gt5 gt5Var5 = (gt5) obj8;
                e4a e4aVar5 = (e4a) obj7;
                e4a e4aVar6 = (e4a) obj6;
                e4a e4aVar7 = (e4a) obj5;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                rg1 rg1Var = xe8.y;
                ((do2) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= uu5Var3.d(cf4Var.q) ? 32 : 16;
                }
                int i3 = iIntValue3;
                if (uu5Var3.Y(i3 & 1, (i3 & 145) != 144)) {
                    ayc.k(uu5Var3, ttf.h(pr9Var, cf4Var.q));
                    if (((vm5) e4aVar5.getValue()).b) {
                        if (((k0) ((vm5) e4aVar5.getValue()).a).isEmpty()) {
                            uu5Var3.i0(-1692352388);
                            sr9 sr9VarF2 = leg.F0(ttf.d(pr9Var, 1.0f), 24.0f);
                            wa9 wa9VarC = tn1.c(rg1Var, false);
                            int iHashCode3 = Long.hashCode(uu5Var3.U);
                            scb scbVarM3 = uu5Var3.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarF2);
                            u03.d.getClass();
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var8, uu5Var3, wa9VarC);
                            tl8.P(e00Var7, uu5Var3, scbVarM3);
                            tb2.x(iHashCode3, uu5Var3, e00Var6, uu5Var3);
                            tl8.P(e00Var5, uu5Var3, sr9VarF3);
                            String strD1 = ual.d0(R.string.followed_people_empty, uu5Var3);
                            zk4 zk4Var2 = sl8.a;
                            r4h.b(strD1, null, ((pl8) uu5Var3.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var2)).b.k, uu5Var3, 0, 0, 130042);
                            uu5Var3.r(true);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-1691802696);
                            uu5Var3.r(false);
                            if (xcg.X0((String) e4aVar6.getValue())) {
                                uu5Var3.i0(-1691678603);
                                gq4.k(0, uu5Var3, ((vm5) e4aVar5.getValue()).a);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(-1691614216);
                                uu5Var3.r(false);
                            }
                            if (list2.isEmpty()) {
                                uu5Var3.i0(-1691563593);
                                sr9 sr9VarF4 = leg.F0(ttf.d(pr9Var, 1.0f), 24.0f);
                                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                                int iHashCode4 = Long.hashCode(uu5Var3.U);
                                scb scbVarM4 = uu5Var3.m();
                                sr9 sr9VarF5 = v7h.f0(uu5Var3, sr9VarF4);
                                u03.d.getClass();
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var8, uu5Var3, wa9VarC2);
                                tl8.P(e00Var7, uu5Var3, scbVarM4);
                                tb2.x(iHashCode4, uu5Var3, e00Var6, uu5Var3);
                                tl8.P(e00Var5, uu5Var3, sr9VarF5);
                                String strD2 = ual.d0(R.string.followed_people_no_results, uu5Var3);
                                zk4 zk4Var3 = sl8.a;
                                r4h.b(strD2, null, ((pl8) uu5Var3.k(zk4Var3)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(zk4Var3)).b.k, uu5Var3, 0, 0, 130042);
                                uu5Var3.r(true);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(-1691009096);
                                uu5Var3.r(false);
                                v56 v56Var = new v56(v8k.e(uu5Var3));
                                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                                ee0 ee0Var3 = new ee0(12.0f, true, new ds());
                                ee0 ee0Var4 = new ee0(16.0f, true, new ds());
                                WeakHashMap weakHashMap = mak.w;
                                s1b s1bVar = new s1b(16.0f, 16.0f, 16.0f, nal.c(e9e.j(uu5Var3).e, uu5Var3).a() + 16.0f + 0.0f);
                                boolean zI2 = uu5Var3.i(list2) | uu5Var3.g(str4) | uu5Var3.g(gt5Var5);
                                Object objT9 = uu5Var3.T();
                                if (zI2 || objT9 == jy1Var) {
                                    objT9 = new mf(list2, str4, gt5Var5, e4aVar7);
                                    uu5Var3.t0(objT9);
                                }
                                jn4.n(v56Var, sr9VarD, ml7Var, s1bVar, ee0Var4, ee0Var3, null, false, null, null, (gt5) objT9, uu5Var3, 48, 1936);
                            }
                        }
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ s14(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
        this.y = obj6;
        this.z = obj7;
    }
}
