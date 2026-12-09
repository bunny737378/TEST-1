package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ea4 extends pzi {
    public final wv0 b;
    public final Map c;
    public final gw0 d;
    public final q6c e;
    public final tw1 f;
    public final nd3 g;
    public final n5g h;
    public final oyc i;
    public p4g j;
    public final LinkedHashSet k;

    public ea4(wv0 wv0Var, Map map, gw0 gw0Var, q6c q6cVar, tw1 tw1Var, nd3 nd3Var) {
        this.b = wv0Var;
        this.c = map;
        this.d = gw0Var;
        this.e = q6cVar;
        this.f = tw1Var;
        this.g = nd3Var;
        n5g n5gVarA = o5g.a(new u94());
        this.h = n5gVarA;
        this.i = rn3.s(n5gVarA);
        this.k = new LinkedHashSet();
        ca4 ca4Var = new ca4(q6cVar.b, (byte) 0);
        ja3 ja3Var = null;
        ual.Q(new kh5(ca4Var, new p6(this, ja3Var, (byte) 17), (byte) 2), e9e.r(this));
        i53.A(e9e.r(this), null, null, new k6((Object) this, ja3Var, (byte) 20), 3);
    }

    public static mx6 k(List list, boolean z) {
        List<ww1> list2;
        ww1 ww1Var;
        xw1 xw1Var;
        if (z) {
            list2 = fa4.b;
            ww1Var = ww1.q;
        } else {
            list2 = fa4.a;
            ww1Var = ww1.x;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strV = cz1.V(((ev1) next).b(), z, false);
            if (strV == null) {
                strV = ww1Var.name();
            }
            ws4 ws4VarA = ww1.a();
            g2 g2VarE = tb2.e(ws4VarA, ws4VarA);
            while (g2VarE.hasNext()) {
                Object next2 = g2VarE.next();
                if (e77.i(((ww1) next2).name(), strV)) {
                    obj = next2;
                    break;
                }
            }
            ww1 ww1Var2 = (ww1) obj;
            if (ww1Var2 == null) {
                ww1Var2 = ww1Var;
            }
            Object arrayList = linkedHashMap.get(ww1Var2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(ww1Var2, arrayList);
            }
            ((List) arrayList).add(next);
        }
        ArrayList arrayList2 = new ArrayList();
        for (ww1 ww1Var3 : list2) {
            List list3 = (List) linkedHashMap.get(ww1Var3);
            if (list3 == null || list3.isEmpty()) {
                xw1Var = null;
            } else {
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list3) {
                    ev1 ev1Var = (ev1) obj2;
                    if (hashSet.add(new iji(ev1Var.f(), Integer.valueOf(ev1Var.e()), Integer.valueOf(ev1Var.c())))) {
                        arrayList3.add(obj2);
                    }
                }
                xw1Var = new xw1(ww1Var3, ayc.h0(arrayList3));
            }
            if (xw1Var != null) {
                arrayList2.add(xw1Var);
            }
        }
        return ayc.h0(arrayList2);
    }

    public static mx6 q(mx6 mx6Var, String str, String str2) {
        ArrayList arrayList = new ArrayList(rl2.t0(mx6Var, 10));
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            xw1 xw1Var = (xw1) it.next();
            mx6<ev1> mx6VarB = xw1Var.b();
            if (mx6VarB == null || !mx6VarB.isEmpty()) {
                for (ev1 ev1Var : mx6VarB) {
                    if (e77.i(ev1Var.f(), str) && ev1Var.d() == null) {
                        ww1 ww1VarC = xw1Var.c();
                        mx6<ev1> mx6VarB2 = xw1Var.b();
                        ArrayList arrayList2 = new ArrayList(rl2.t0(mx6VarB2, 10));
                        for (ev1 ev1VarA : mx6VarB2) {
                            if (e77.i(ev1VarA.f(), str) && ev1VarA.d() == null) {
                                ev1VarA = ev1.a(ev1VarA, str2, null, 16777087);
                            }
                            arrayList2.add(ev1VarA);
                        }
                        xw1Var = new xw1(ww1VarC, ayc.h0(arrayList2));
                        break;
                    }
                }
            }
            arrayList.add(xw1Var);
        }
        return ayc.h0(arrayList);
    }

    public static /* synthetic */ void s(ea4 ea4Var, gt5 gt5Var) {
        ea4Var.r(((u94) ea4Var.h.getValue()).g(), gt5Var);
    }

    public final boolean e(String str) {
        if (str == null) {
            return true;
        }
        ea8 ea8VarB = ca8.b(ea8.Companion, str);
        gu3 gu3Var = gu3.a;
        return ea8VarB.compareTo(ia8.c(gu3.N(), new zq3(0, 0, j().j(), 3))) < 0;
    }

    public final boolean f(String str) {
        if (str == null) {
            return true;
        }
        ea8 ea8VarB = ca8.b(ea8.Companion, str);
        gu3 gu3Var = gu3.a;
        return ea8VarB.compareTo(tl8.A(gu3.N(), new zq3(0, 0, j().h(), 3))) > 0;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:53:0x011d  */
    /* JADX WARN: Code duplicated, block: B:64:0x016d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:91:0x0117 A[SYNTHETIC] */
    public final Serializable g(tv1 tv1Var, String str, int i, la3 la3Var) {
        y94 y94Var;
        String str2;
        boolean z;
        String str3;
        boolean z2;
        String str4;
        boolean z3;
        List<ww1> list;
        ww1 ww1Var;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        List list2;
        xw1 xw1Var;
        String strV;
        Iterator it;
        Object next;
        ww1 ww1Var2;
        Object arrayList2;
        if (la3Var instanceof y94) {
            y94Var = (y94) la3Var;
            int i2 = y94Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y94Var.z = i2 - Integer.MIN_VALUE;
            } else {
                y94Var = new y94(this, la3Var);
            }
        } else {
            y94Var = new y94(this, la3Var);
        }
        y94 y94Var2 = y94Var;
        Object obj = y94Var2.x;
        int i3 = y94Var2.z;
        if (i3 != 0) {
            if (i3 == 1) {
                z = y94Var2.w;
                str2 = y94Var2.v;
                d26.N(obj);
                return new iji(k((List) obj, z), null, str2);
            }
            if (i3 == 2) {
                z2 = y94Var2.w;
                str3 = y94Var2.v;
                d26.N(obj);
                return new iji(k((List) obj, z2), null, str3);
            }
            if (i3 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = y94Var2.w;
            str4 = y94Var2.v;
            d26.N(obj);
            List list3 = (List) obj;
            if (z3) {
                list = fa4.b;
                ww1Var = ww1.q;
            } else {
                list = fa4.a;
                ww1Var = ww1.x;
            }
            linkedHashMap = new LinkedHashMap();
            for (Object obj2 : list3) {
                strV = cz1.V(((cw1) obj2).b(), z3, true);
                if (strV == null) {
                    strV = ww1Var.name();
                }
                it = ww1.a().iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!e77.i(((ww1) next).name(), strV));
                ww1Var2 = (ww1) next;
                if (ww1Var2 == null) {
                    ww1Var2 = ww1Var;
                }
                arrayList2 = linkedHashMap.get(ww1Var2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(ww1Var2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            arrayList = new ArrayList();
            for (ww1 ww1Var3 : list) {
                list2 = (List) linkedHashMap.get(ww1Var3);
                if (list2 != null || list2.isEmpty()) {
                    xw1Var = null;
                } else {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : list2) {
                        cw1 cw1Var = (cw1) obj3;
                        if (hashSet.add(new k3b(cw1Var.a(), cw1Var.b()))) {
                            arrayList3.add(obj3);
                        }
                    }
                    xw1Var = new xw1(ww1Var3, ayc.h0(arrayList3));
                }
                if (xw1Var != null) {
                    arrayList.add(xw1Var);
                }
            }
            return new iji(null, ayc.h0(arrayList), str4);
        }
        d26.N(obj);
        String string = ia8.c(ca8.b(ea8.Companion, str), new zq3(0, 0, i - 1, 3)).toString();
        u94 u94Var = (u94) this.h.getValue();
        boolean zL = l();
        int iOrdinal = tv1Var.ordinal();
        jc3 jc3Var = jc3.q;
        if (iOrdinal == 0) {
            y84 y84VarJ = j();
            bx1 bx1VarQ = u94Var.q();
            rc5 rc5VarH = h(tv1Var);
            y94Var2.v = string;
            y94Var2.w = zL;
            y94Var2.z = 1;
            Object objK = y84VarJ.k(tv1Var, bx1VarQ, str, i, rc5VarH, y94Var2);
            if (objK != jc3Var) {
                str2 = string;
                obj = objK;
                z = zL;
                return new iji(k((List) obj, z), null, str2);
            }
        } else if (iOrdinal == 1) {
            y84 y84VarJ2 = j();
            bx1 bx1VarE = u94Var.e();
            rc5 rc5VarH2 = h(tv1Var);
            y94Var2.v = string;
            y94Var2.w = zL;
            y94Var2.z = 2;
            Object objK2 = y84VarJ2.k(tv1Var, bx1VarE, str, i, rc5VarH2, y94Var2);
            if (objK2 != jc3Var) {
                str3 = string;
                obj = objK2;
                z2 = zL;
                return new iji(k((List) obj, z2), null, str3);
            }
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            y84 y84VarJ3 = j();
            ew1 ew1VarL = u94Var.l();
            rc5 rc5VarH3 = h(tv1Var);
            y94Var2.v = string;
            y94Var2.w = zL;
            y94Var2.z = 3;
            Object objD = y84VarJ3.d(ew1VarL, str, i, rc5VarH3, y94Var2);
            if (objD != jc3Var) {
                str4 = string;
                obj = objD;
                z3 = zL;
                List list4 = (List) obj;
                if (z3) {
                    list = fa4.b;
                    ww1Var = ww1.q;
                } else {
                    list = fa4.a;
                    ww1Var = ww1.x;
                }
                linkedHashMap = new LinkedHashMap();
                while (r0.hasNext()) {
                    strV = cz1.V(((cw1) obj2).b(), z3, true);
                    if (strV == null) {
                        strV = ww1Var.name();
                    }
                    it = ww1.a().iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!e77.i(((ww1) next).name(), strV));
                    ww1Var2 = (ww1) next;
                    if (ww1Var2 == null) {
                        ww1Var2 = ww1Var;
                    }
                    arrayList2 = linkedHashMap.get(ww1Var2);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(ww1Var2, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    list2 = (List) linkedHashMap.get(ww1Var3);
                    if (list2 != null) {
                        xw1Var = null;
                    } else {
                        xw1Var = null;
                    }
                    if (xw1Var != null) {
                        arrayList.add(xw1Var);
                    }
                }
                return new iji(null, ayc.h0(arrayList), str4);
            }
        }
        return jc3Var;
    }

    public final rc5 h(tv1 tv1Var) {
        int iOrdinal = tv1Var.ordinal();
        n5g n5gVar = this.h;
        if (iOrdinal == 0) {
            return ((u94) n5gVar.getValue()).o();
        }
        if (iOrdinal == 1) {
            return ((u94) n5gVar.getValue()).c();
        }
        if (iOrdinal == 2) {
            return ((u94) n5gVar.getValue()).i();
        }
        qp3.c();
        return null;
    }

    public final fw1 i() {
        n5g n5gVar = this.h;
        int iOrdinal = ((u94) n5gVar.getValue()).g().ordinal();
        if (iOrdinal == 0) {
            return ((u94) n5gVar.getValue()).p();
        }
        if (iOrdinal == 1) {
            return ((u94) n5gVar.getValue()).d();
        }
        if (iOrdinal == 2) {
            return ((u94) n5gVar.getValue()).k();
        }
        qp3.c();
        return null;
    }

    public final y84 j() {
        Map map = this.c;
        wv0 wv0Var = this.b;
        y84 y84Var = (y84) map.get(wv0Var);
        if (y84Var != null) {
            return y84Var;
        }
        qp3.i("No DiscoverCalendarRepository for backend ", wv0Var);
        return null;
    }

    public final boolean l() {
        return ((u94) this.h.getValue()).f() == lv1.u;
    }

    public final void m() {
        Object value;
        u94 u94VarA;
        p4g p4gVar = this.j;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        n5g n5gVar = this.h;
        tv1 tv1VarG = ((u94) n5gVar.getValue()).g();
        this.k.clear();
        gu3 gu3Var = gu3.a;
        ea8 ea8VarN = gu3.N();
        String string = l() ? tl8.A(ea8VarN, new zq3(0, 0, 14, 3)).toString() : ea8VarN.toString();
        do {
            value = n5gVar.getValue();
            u94 u94Var = (u94) value;
            fw1 fw1Var = new fw1(63, null, null, false, false);
            int iOrdinal = u94Var.g().ordinal();
            if (iOrdinal == 0) {
                u94VarA = u94.a(u94Var, null, null, null, null, null, null, null, true, false, null, fw1Var, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147481983);
            } else if (iOrdinal == 1) {
                u94VarA = u94.a(u94Var, null, null, null, null, null, null, null, true, false, null, null, fw1Var, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147480959);
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                u94VarA = u94.a(u94Var, null, null, null, null, null, null, null, true, false, null, null, null, fw1Var, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147478911);
            }
        } while (!n5gVar.i(value, u94VarA));
        this.j = i53.A(e9e.r(this), null, null, new x94(this, tv1VarG, string, ja3Var, (byte) 1), 3);
    }

    public final void n() {
        Object value;
        n5g n5gVar = this.h;
        ja3 ja3Var = null;
        if (((u94) n5gVar.getValue()).j().isEmpty() && !((u94) n5gVar.getValue()).s()) {
            i53.A(e9e.r(this), null, null, new ii((Object) this, ja3Var, (byte) 6), 3);
        }
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, u94.a((u94) value, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, this.g.a(), false, null, null, null, 2113929215)));
        if (!((u94) n5gVar.getValue()).m().isEmpty() || ((u94) n5gVar.getValue()).t()) {
            return;
        }
        i53.A(e9e.r(this), null, null, new n93(this, ja3Var, (byte) 14), 3);
    }

    public final mx6 o(mx6 mx6Var, mx6 mx6Var2, gt5 gt5Var) {
        xw1 xw1Var;
        if (mx6Var == null) {
            return mx6Var2;
        }
        if (mx6Var2 == null) {
            return mx6Var;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            xw1 xw1Var2 = (xw1) it.next();
            ww1 ww1VarC = xw1Var2.c();
            Object arrayList = linkedHashMap.get(ww1VarC);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(ww1VarC, arrayList);
            }
            ((List) arrayList).addAll(xw1Var2.b());
        }
        Iterator<E> it2 = mx6Var2.iterator();
        while (it2.hasNext()) {
            xw1 xw1Var3 = (xw1) it2.next();
            ww1 ww1VarC2 = xw1Var3.c();
            Object arrayList2 = linkedHashMap.get(ww1VarC2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(ww1VarC2, arrayList2);
            }
            ((List) arrayList2).addAll(xw1Var3.b());
        }
        List<ww1> list = l() ? fa4.b : fa4.a;
        ArrayList arrayList3 = new ArrayList();
        for (ww1 ww1Var : list) {
            List list2 = (List) linkedHashMap.get(ww1Var);
            if (list2 == null || list2.isEmpty()) {
                xw1Var = null;
            } else {
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : list2) {
                    if (hashSet.add(gt5Var.j(obj))) {
                        arrayList4.add(obj);
                    }
                }
                xw1Var = new xw1(ww1Var, ayc.h0(arrayList4));
            }
            if (xw1Var != null) {
                arrayList3.add(xw1Var);
            }
        }
        return ayc.h0(arrayList3);
    }

    public final void p(w84 w84Var) {
        Object value;
        u94 u94VarA;
        String strE;
        String strB;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        boolean z = w84Var instanceof i84;
        byte b = 1;
        ja3 ja3Var = null;
        n5g n5gVar = this.h;
        if (z) {
            tv1 tv1VarA = ((i84) w84Var).a();
            if (((u94) n5gVar.getValue()).g() != tv1VarA) {
                do {
                    value5 = n5gVar.getValue();
                } while (!n5gVar.i(value5, u94.a((u94) value5, tv1VarA, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147483134)));
                i53.A(e9e.r(this), null, null, new n93((byte) 12, ja3Var, this, tv1VarA), 3);
                int iOrdinal = tv1VarA.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return;
                        } else if (((u94) n5gVar.getValue()).h() != null) {
                            return;
                        }
                    } else if (((u94) n5gVar.getValue()).b() != null) {
                        return;
                    }
                } else if (((u94) n5gVar.getValue()).n() != null) {
                    return;
                }
                m();
                return;
            }
            return;
        }
        if (w84Var instanceof k84) {
            bx1 bx1VarA = ((k84) w84Var).a();
            if (((u94) n5gVar.getValue()).q() != bx1VarA) {
                do {
                    value4 = n5gVar.getValue();
                } while (!n5gVar.i(value4, u94.a((u94) value4, null, bx1VarA, null, null, null, null, null, false, false, null, new fw1(63, null, null, false, false), null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147482093)));
                i53.A(e9e.r(this), null, null, new w94(this, bx1VarA, ja3Var, b), 3);
                m();
                return;
            }
            return;
        }
        byte b2 = 0;
        if (w84Var instanceof f84) {
            bx1 bx1VarA2 = ((f84) w84Var).a();
            if (((u94) n5gVar.getValue()).e() != bx1VarA2) {
                do {
                    value3 = n5gVar.getValue();
                } while (!n5gVar.i(value3, u94.a((u94) value3, null, null, bx1VarA2, null, null, null, null, false, false, null, null, new fw1(63, null, null, false, false), null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147481051)));
                i53.A(e9e.r(this), null, null, new w94(this, bx1VarA2, ja3Var, b2), 3);
                m();
                return;
            }
            return;
        }
        byte b3 = 13;
        if (w84Var instanceof j84) {
            ew1 ew1VarA = ((j84) w84Var).a();
            if (((u94) n5gVar.getValue()).l() != ew1VarA) {
                do {
                    value2 = n5gVar.getValue();
                } while (!n5gVar.i(value2, u94.a((u94) value2, null, null, null, ew1VarA, null, null, null, false, false, null, null, null, new fw1(63, null, null, false, false), null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147478967)));
                i53.A(e9e.r(this), null, null, new n93(b3, ja3Var, this, ew1VarA), 3);
                m();
                return;
            }
            return;
        }
        if (w84Var.equals(p84.a)) {
            m();
            return;
        }
        if (w84Var.equals(r84.a)) {
            if (l()) {
                u94 u94Var = (u94) n5gVar.getValue();
                tv1 tv1VarG = u94Var.g();
                fw1 fw1VarI = i();
                if (fw1VarI.h() || u94Var.r() || !fw1VarI.d() || (strB = fw1VarI.b()) == null) {
                    return;
                }
                ea8 ea8VarA = tl8.A(tl8.A(ca8.b(ea8.Companion, strB), new zq3(0, 0, 1, 3)), new zq3(0, 0, 13, 3));
                if (!f(strB)) {
                    s(this, new d24((byte) 5));
                    return;
                } else {
                    s(this, new d24((byte) 6));
                    this.j = i53.A(e9e.r(this), null, null, new z94(ea8VarA, this, tv1VarG, ja3Var, (byte) 1), 3);
                    return;
                }
            }
            u94 u94Var2 = (u94) n5gVar.getValue();
            tv1 tv1VarG2 = u94Var2.g();
            fw1 fw1VarI2 = i();
            if (fw1VarI2.g() || u94Var2.r() || !fw1VarI2.c() || (strE = fw1VarI2.e()) == null) {
                return;
            }
            ea8 ea8VarC = ia8.c(ca8.b(ea8.Companion, strE), new zq3(0, 0, 1, 3));
            if (!e(strE)) {
                s(this, new d24((byte) 7));
                return;
            } else {
                s(this, new d24((byte) 8));
                this.j = i53.A(e9e.r(this), null, null, new z94(ea8VarC, this, tv1VarG2, ja3Var, (byte) 0), 3);
                return;
            }
        }
        boolean zEquals = w84Var.equals(s84.a);
        LinkedHashSet linkedHashSet = this.k;
        if (zEquals) {
            p4g p4gVar = this.j;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            tv1 tv1VarG3 = ((u94) n5gVar.getValue()).g();
            linkedHashSet.clear();
            gu3 gu3Var = gu3.a;
            ea8 ea8VarN = gu3.N();
            String string = l() ? tl8.A(ea8VarN, new zq3(0, 0, 14, 3)).toString() : ea8VarN.toString();
            do {
                value = n5gVar.getValue();
                u94 u94Var3 = (u94) value;
                int iOrdinal2 = u94Var3.g().ordinal();
                if (iOrdinal2 == 0) {
                    u94VarA = u94.a(u94Var3, null, null, null, null, null, null, null, false, true, null, new fw1(63, null, null, false, false), null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147481855);
                } else if (iOrdinal2 == 1) {
                    u94VarA = u94.a(u94Var3, null, null, null, null, null, null, null, false, true, null, null, new fw1(63, null, null, false, false), null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147480831);
                } else {
                    if (iOrdinal2 != 2) {
                        qp3.c();
                        return;
                    }
                    u94VarA = u94.a(u94Var3, null, null, null, null, null, null, null, false, true, null, null, null, new fw1(63, null, null, false, false), null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147478783);
                }
            } while (!n5gVar.i(value, u94VarA));
            this.j = i53.A(e9e.r(this), null, null, new x94(this, tv1VarG3, string, ja3Var, (byte) 2), 3);
            return;
        }
        if (w84Var instanceof v84) {
            v(((v84) w84Var).a());
            return;
        }
        if (w84Var instanceof t84) {
            t(((t84) w84Var).a());
            return;
        }
        if (w84Var instanceof u84) {
            u(((u84) w84Var).a());
            return;
        }
        if (w84Var.equals(n84.a)) {
            v(new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047));
            return;
        }
        if (w84Var.equals(l84.a)) {
            t(new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047));
            return;
        }
        if (w84Var.equals(m84.a)) {
            u(new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047));
            return;
        }
        if (w84Var.equals(q84.a)) {
            n();
            return;
        }
        if (w84Var instanceof h84) {
            s4c s4cVarA = ((h84) w84Var).a();
            while (true) {
                Object value6 = n5gVar.getValue();
                s4c s4cVar = s4cVarA;
                if (n5gVar.i(value6, u94.a((u94) value6, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, s4cVarA, null, null, 2013265919))) {
                    i53.A(e9e.r(this), null, null, new n93((byte) 11, ja3Var, this, s4cVar), 3);
                    return;
                }
                s4cVarA = s4cVar;
            }
        } else {
            if (!(w84Var instanceof g84)) {
                if (!(w84Var instanceof o84)) {
                    qp3.c();
                    return;
                }
                String strA = ((o84) w84Var).a();
                tv1 tv1VarG4 = ((u94) n5gVar.getValue()).g();
                if (linkedHashSet.add(tv1VarG4.name() + ":" + strA)) {
                    i53.A(e9e.r(this), null, null, new x94(this, strA, tv1VarG4, null), 3);
                    return;
                }
                return;
            }
            lv1 lv1VarA = ((g84) w84Var).a();
            if (((u94) n5gVar.getValue()).f() == lv1VarA) {
                return;
            }
            while (true) {
                Object value7 = n5gVar.getValue();
                boolean z2 = false;
                int i = 63;
                String str = null;
                String str2 = null;
                boolean z3 = false;
                lv1 lv1Var = lv1VarA;
                if (n5gVar.i(value7, u94.a((u94) value7, null, null, null, null, null, null, null, false, false, null, new fw1(i, str, str2, z3, z2), new fw1(i, str, str2, z3, z2), new fw1(i, str, str2, z3, z2), null, null, null, null, null, null, false, null, null, null, false, null, false, null, lv1Var, null, 1879040399))) {
                    i53.A(e9e.r(this), null, null, new n93((byte) 10, ja3Var, this, lv1Var), 3);
                    m();
                    return;
                }
                lv1VarA = lv1Var;
            }
        }
    }

    public final void r(tv1 tv1Var, gt5 gt5Var) {
        n5g n5gVar;
        Object value;
        u94 u94VarA;
        do {
            n5gVar = this.h;
            value = n5gVar.getValue();
            u94 u94Var = (u94) value;
            int iOrdinal = tv1Var.ordinal();
            if (iOrdinal == 0) {
                u94VarA = u94.a(u94Var, null, null, null, null, null, null, null, false, false, null, (fw1) gt5Var.j(u94Var.p()), null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147482623);
            } else if (iOrdinal == 1) {
                u94VarA = u94.a(u94Var, null, null, null, null, null, null, null, false, false, null, null, (fw1) gt5Var.j(u94Var.d()), null, null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147481599);
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                u94VarA = u94.a(u94Var, null, null, null, null, null, null, null, false, false, null, null, null, (fw1) gt5Var.j(u94Var.k()), null, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147479551);
            }
        } while (!n5gVar.i(value, u94VarA));
    }

    public final void t(rc5 rc5Var) {
        n5g n5gVar = this.h;
        if (e77.i(((u94) n5gVar.getValue()).c(), rc5Var)) {
            return;
        }
        while (true) {
            Object value = n5gVar.getValue();
            n5g n5gVar2 = n5gVar;
            if (n5gVar2.i(value, u94.a((u94) value, null, null, null, null, null, null, null, false, false, null, null, new fw1(63, null, null, false, false), null, null, rc5Var, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147464671))) {
                i53.A(e9e.r(this), null, null, new da4(this, rc5Var, null, (byte) 0), 3);
                m();
                return;
            }
            n5gVar = n5gVar2;
        }
    }

    public final void u(rc5 rc5Var) {
        n5g n5gVar = this.h;
        if (e77.i(((u94) n5gVar.getValue()).i(), rc5Var)) {
            return;
        }
        while (true) {
            Object value = n5gVar.getValue();
            n5g n5gVar2 = n5gVar;
            if (n5gVar2.i(value, u94.a((u94) value, null, null, null, null, null, null, null, false, false, null, null, null, new fw1(63, null, null, false, false), null, null, rc5Var, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147446207))) {
                i53.A(e9e.r(this), null, null, new da4(this, rc5Var, null, (byte) 1), 3);
                m();
                return;
            }
            n5gVar = n5gVar2;
        }
    }

    public final void v(rc5 rc5Var) {
        n5g n5gVar = this.h;
        if (e77.i(((u94) n5gVar.getValue()).o(), rc5Var)) {
            return;
        }
        while (true) {
            Object value = n5gVar.getValue();
            n5g n5gVar2 = n5gVar;
            if (n5gVar2.i(value, u94.a((u94) value, null, null, null, null, null, null, null, false, false, null, new fw1(63, null, null, false, false), null, null, rc5Var, null, null, null, null, null, false, null, null, null, false, null, false, null, null, null, 2147473903))) {
                i53.A(e9e.r(this), null, null, new da4(this, rc5Var, null, (byte) 2), 3);
                m();
                return;
            }
            n5gVar = n5gVar2;
        }
    }
}
