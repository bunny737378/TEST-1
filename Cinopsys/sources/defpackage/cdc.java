package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cdc implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yec t;

    public /* synthetic */ cdc(yec yecVar, byte b) {
        this.q = b;
        this.t = yecVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [pzi, yec] */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [mp4] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    private final Object b(ja3 ja3Var, Object obj) {
        Object value;
        int i;
        String str;
        ?? arrayList;
        ArrayList arrayList2;
        List list = (List) obj;
        ArrayList arrayList3 = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kk4 kk4Var = (kk4) it.next();
            kk4Var.getClass();
            String str2 = kk4Var.a;
            Integer num = kk4Var.b;
            String str3 = kk4Var.j;
            if (str3 == null) {
                str = kk4Var.c;
                if (str == null) {
                    str = "";
                }
            } else {
                str = str3;
            }
            Integer num2 = kk4Var.d;
            String str4 = kk4Var.e;
            String str5 = kk4Var.k;
            String str6 = kk4Var.l;
            String str7 = kk4Var.n;
            Double d = kk4Var.t;
            if (d == null) {
                d = kk4Var.h;
            }
            Double d2 = d;
            Integer num3 = kk4Var.f;
            Integer num4 = kk4Var.g;
            if (num4 == null) {
                num4 = kk4Var.q;
            }
            Integer num5 = num4;
            String str8 = kk4Var.o;
            String str9 = kk4Var.p;
            Iterator it2 = it;
            if (str9 != null) {
                List listM1 = xcg.m1(str9, new String[]{","}, 6);
                arrayList = new ArrayList();
                for (Object obj2 : listM1) {
                    if (!xcg.X0((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = mp4.q;
            }
            String str10 = kk4Var.i;
            if (str10 == null) {
                str10 = kk4Var.r;
            }
            String str11 = str10;
            String str12 = kk4Var.s;
            String str13 = kk4Var.m;
            if (str13 != null) {
                List listM2 = xcg.m1(str13, new String[]{","}, 6);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : listM2) {
                    if (!xcg.X0((String) obj3)) {
                        arrayList4.add(obj3);
                    }
                }
                arrayList2 = arrayList4;
            } else {
                arrayList2 = null;
            }
            arrayList3.add(new jk4(str2, num, str, num2, str4, str5, str6, str7, d2, num3, num5, str8, arrayList, str11, str12, arrayList2, str3 != null));
            it = it2;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj4 = arrayList3.get(i2);
            i2++;
            if (hashSet.add(((jk4) obj4).a)) {
                arrayList5.add(obj4);
            }
        }
        ?? r1 = this.t;
        n5g n5gVar = r1.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, ayc.k0(arrayList5), null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1073741825, -1, -1, -1, 7)));
        ArrayList arrayList6 = new ArrayList(rl2.t0(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList6.add(((kk4) it3.next()).a);
        }
        if (arrayList6.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            i53.A(e9e.r(r1), null, null, new ycc(r1, arrayList6, null, 0 == true ? 1 : 0), 3);
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj5 : list) {
            kk4 kk4Var2 = (kk4) obj5;
            if (kk4Var2.h == null && kk4Var2.t == null) {
                arrayList7.add(obj5);
            }
        }
        ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList7, 10));
        int size2 = arrayList7.size();
        while (i < size2) {
            Object obj6 = arrayList7.get(i);
            i++;
            arrayList8.add(((kk4) obj6).a);
        }
        if (!arrayList8.isEmpty()) {
            r1.v("movies", arrayList8, new pu2((yec) r1, (ja3) null));
        }
        return woi.a;
    }

    private final Object c(ja3 ja3Var, Object obj) {
        Object value;
        List list = (List) obj;
        yec yecVar = this.t;
        v30 v30Var = (v30) yecVar.g.j.q.getValue();
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(vbb.Y0((nk4) it.next(), v30Var));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            lk4 lk4Var = (lk4) obj2;
            if (hashSet.add(new k3b(lk4Var.a, new Integer(lk4Var.h)))) {
                arrayList2.add(obj2);
            }
        }
        n5g n5gVar = yecVar.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, ayc.k0(arrayList2), null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -2, -1, -1, 7)));
        ArrayList arrayList3 = new ArrayList(rl2.t0(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((nk4) it2.next()).a);
        }
        List listY1 = ql2.y1(ql2.C1(arrayList3));
        if (!listY1.isEmpty()) {
            yecVar.p(listY1);
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            if (((lk4) obj3).l == null) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
        int size3 = arrayList4.size();
        while (i < size3) {
            Object obj4 = arrayList4.get(i);
            i++;
            arrayList5.add(((lk4) obj4).a);
        }
        List listY2 = ql2.y1(ql2.C1(arrayList5));
        if (!listY2.isEmpty()) {
            yecVar.v("seasons", listY2, new fd6(yecVar, null));
        }
        return woi.a;
    }

    private final Object d(ja3 ja3Var, Object obj) {
        Object value;
        List<bm5> list = (List) obj;
        int i = 10;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        for (bm5 bm5Var : list) {
            String str = bm5Var.a;
            String str2 = bm5Var.b;
            String str3 = bm5Var.c;
            String str4 = bm5Var.d;
            String str5 = bm5Var.e;
            int i2 = bm5Var.g;
            String str6 = bm5Var.h;
            String str7 = bm5Var.i;
            Iterable iterable = bm5Var.j;
            if (iterable == null) {
                iterable = mp4.q;
            }
            ArrayList arrayList2 = new ArrayList(rl2.t0(iterable, i));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(new rqb(null, null, (String) it.next(), null));
            }
            arrayList.add(new kt7(str, str2, str3, null, str4, str5, i2, str6, str7, arrayList2, bm5Var.k, bm5Var.l));
            i = 10;
        }
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, ayc.h0(arrayList), null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -131073, -1, -1, 7)));
        return woi.a;
    }

    private final Object e(ja3 ja3Var, Object obj) {
        Object value;
        deb debVarM0 = ayc.m0((Set) obj);
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, debVarM0, debVarM0, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -1, -24577, 7)));
        return woi.a;
    }

    private final Object f(ja3 ja3Var, Object obj) {
        Object value;
        List list = (List) obj;
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, ayc.h0(list), null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -24577, -1, -1, 7)));
        return woi.a;
    }

    private final Object g(ja3 ja3Var, Object obj) {
        Object value;
        List list = (List) obj;
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, ayc.k0(list), null, new fw1(3, null, null, false, false), null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -40961, -1, -1, -1, 7)));
        return woi.a;
    }

    private final Object h(ja3 ja3Var, Object obj) {
        Object value;
        p4g p4gVar;
        k3b k3bVar = (k3b) obj;
        List list = (List) k3bVar.q;
        List list2 = (List) k3bVar.t;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(vbb.c1((s0a) it.next()));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (hashSet.add(((q0a) obj2).a)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(vbb.c1((s0a) it2.next()));
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            if (hashSet2.add(((q0a) obj3).a)) {
                arrayList4.add(obj3);
            }
        }
        yec yecVar = this.t;
        n5g n5gVar = yecVar.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, ayc.k0(arrayList2), ayc.k0(arrayList4), null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -7, -1, -1, -1, 7)));
        ArrayList arrayListF1 = ql2.f1(list, list2);
        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayListF1, 10));
        int size3 = arrayListF1.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj4 = arrayListF1.get(i3);
            i3++;
            arrayList5.add(((s0a) obj4).a);
        }
        if (!arrayList5.isEmpty() && ((p4gVar = yecVar.a0.k) == null || !p4gVar.c())) {
            i53.A(e9e.r(yecVar), null, null, new ycc(yecVar, arrayList5, null, b), 3);
        }
        return woi.a;
    }

    private final Object i(ja3 ja3Var, Object obj) {
        Object value;
        lcc lccVar;
        List list = (List) obj;
        yec yecVar = this.t;
        n5g n5gVar = yecVar.R;
        do {
            value = n5gVar.getValue();
            lccVar = (lcc) value;
        } while (!n5gVar.i(value, lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, ayc.k0(list), (list.isEmpty() && lccVar.b0 == v58.x) ? v58.q : lccVar.b0, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -58720257, -1, -1, 7)));
        fmd fmdVar = yecVar.A;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((kld) it.next()).a);
        }
        fmdVar.getClass();
        i53.A(fmdVar.b, null, null, new y53((byte) 7, null, fmdVar, arrayList), 3);
        return woi.a;
    }

    private final Object j(ja3 ja3Var, Object obj) {
        Object value;
        List list = (List) obj;
        yec yecVar = this.t;
        n5g n5gVar = yecVar.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, ayc.k0(list), null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -3145729, -1, -1, 7)));
        xwf xwfVar = yecVar.z;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((iwf) it.next()).a);
        }
        xwfVar.getClass();
        i53.A(xwfVar.b, null, null, new y53((byte) 9, null, xwfVar, arrayList), 3);
        return woi.a;
    }

    private final Object n(ja3 ja3Var, Object obj) {
        Object value;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, zBooleanValue, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -65537, -1, 7)));
        return woi.a;
    }

    private final Object o(ja3 ja3Var, Object obj) {
        Object value;
        List list = (List) obj;
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, ayc.h0(list), null, null, null, null, null, null, null, null, null, null, null, -1, -1, -1, -8388609, 7)));
        return woi.a;
    }

    private final Object p(ja3 ja3Var, Object obj) {
        Object value;
        tdb tdbVar = (tdb) obj;
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, tdbVar, null, null, null, null, null, null, null, null, null, null, -1, -1, -1, -16777217, 7)));
        return woi.a;
    }

    private final Object q(ja3 ja3Var, Object obj) {
        Object value;
        tdb tdbVar = (tdb) obj;
        n5g n5gVar = this.t.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, tdbVar, null, null, null, null, null, null, null, null, -1, -1, -1, -67108865, 7)));
        return woi.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0365  */
    /* JADX WARN: Code duplicated, block: B:102:0x036b  */
    /* JADX WARN: Code duplicated, block: B:103:0x036d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0373  */
    /* JADX WARN: Code duplicated, block: B:106:0x0376  */
    /* JADX WARN: Code duplicated, block: B:110:0x0392  */
    /* JADX WARN: Code duplicated, block: B:112:0x0398  */
    /* JADX WARN: Code duplicated, block: B:113:0x039d  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:118:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:119:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:121:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:122:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:128:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:131:0x03da  */
    /* JADX WARN: Code duplicated, block: B:132:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:134:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:135:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:137:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:138:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:141:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:142:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:145:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:149:0x0406  */
    /* JADX WARN: Code duplicated, block: B:151:0x040c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0419  */
    /* JADX WARN: Code duplicated, block: B:155:0x041f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0427  */
    /* JADX WARN: Code duplicated, block: B:159:0x042d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0435  */
    /* JADX WARN: Code duplicated, block: B:163:0x043b  */
    /* JADX WARN: Code duplicated, block: B:175:0x066e  */
    /* JADX WARN: Code duplicated, block: B:180:0x067f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0686  */
    /* JADX WARN: Code duplicated, block: B:186:0x068d  */
    /* JADX WARN: Code duplicated, block: B:190:0x069e A[LOOP:3: B:188:0x0698->B:190:0x069e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x06ad A[LOOP:0: B:62:0x0165->B:193:0x06ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:209:0x067b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x019c  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0335  */
    /* JADX WARN: Code duplicated, block: B:93:0x0352  */
    /* JADX WARN: Code duplicated, block: B:95:0x0357  */
    /* JADX WARN: Code duplicated, block: B:97:0x035c  */
    public final Object a(w4c w4cVar, ja3 ja3Var) {
        bdc bdcVar;
        j1d j1dVar;
        j1d j1dVar2;
        j1d j1dVar3;
        o1d o1dVar;
        int i;
        th9 th9Var;
        th9 th9Var2;
        int i2;
        j1d j1dVar4;
        o1d o1dVar2;
        j1d j1dVar5;
        j1d j1dVar6;
        th9 th9Var3;
        o1d o1dVar3;
        j1d j1dVar7;
        j1d j1dVar8;
        th9 th9Var4;
        n5g n5gVar;
        Object value;
        lcc lccVar;
        s4c s4cVarValueOf;
        s4c s4cVar;
        deb debVar;
        deb debVar2;
        deb debVar3;
        deb debVar4;
        deb debVar5;
        deb debVar6;
        ArrayList arrayList;
        Iterator it;
        ceb cebVar;
        ArrayList arrayList2;
        Iterator it2;
        deb debVar7;
        deb debVar8;
        lcc lccVarB;
        th9 th9Var5;
        Iterator it3;
        String str;
        int iHashCode;
        a1a a1aVar;
        a1a a1aVar2;
        String str2;
        i1f i1fVar;
        i1f i1fVar2;
        i1f i1fVar3;
        i1f i1fVar4;
        i1f i1fVar5;
        i1f i1fVar6;
        i1f i1fVar7;
        boolean z;
        boolean z2;
        pw7 pw7VarW;
        th9 th9Var6;
        th9 th9Var7;
        z78 z78VarValueOf;
        wt7 wt7VarValueOf;
        uxf uxfVarValueOf;
        deb debVar9;
        k3b k3bVar;
        y0e y0eVarValueOf;
        w4c w4cVar2 = w4cVar;
        if (ja3Var instanceof bdc) {
            bdcVar = (bdc) ja3Var;
            int i3 = bdcVar.E;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bdcVar.E = i3 - Integer.MIN_VALUE;
            } else {
                bdcVar = new bdc(this, ja3Var);
            }
        } else {
            bdcVar = new bdc(this, ja3Var);
        }
        Object obj = bdcVar.C;
        int i4 = bdcVar.E;
        th9 th9Var8 = th9.q;
        th9 th9Var9 = th9.t;
        th9 th9Var10 = th9.u;
        yec yecVar = this.t;
        jc3 jc3Var = jc3.q;
        if (i4 != 0) {
            if (i4 == 1) {
                int i5 = bdcVar.B;
                o1dVar2 = bdcVar.z;
                j1dVar5 = bdcVar.y;
                j1d j1dVar9 = bdcVar.x;
                j1dVar6 = bdcVar.w;
                w4c w4cVar3 = bdcVar.v;
                d26.N(obj);
                i = i5;
                w4cVar2 = w4cVar3;
                j1dVar4 = j1dVar9;
                th9Var = th9Var10;
                i2 = 1;
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i6 = bdcVar.B;
                th9Var4 = bdcVar.A;
                o1dVar3 = bdcVar.z;
                j1dVar8 = bdcVar.y;
                j1dVar4 = bdcVar.x;
                j1dVar7 = bdcVar.w;
                w4c w4cVar4 = bdcVar.v;
                d26.N(obj);
                i = i6;
                w4cVar2 = w4cVar4;
                th9Var8 = th9Var8;
                th9Var9 = th9Var9;
                th9Var = th9Var10;
            }
            th9Var2 = th9Var4;
            j1dVar3 = j1dVar8;
            j1dVar2 = j1dVar4;
            j1dVar = j1dVar7;
            o1dVar = o1dVar3;
            n5gVar = yecVar.R;
            while (true) {
                value = n5gVar.getValue();
                lccVar = (lcc) value;
                try {
                    s4cVarValueOf = s4c.valueOf(w4cVar2.Z);
                    while (true) {
                        cebVar = (ceb) it;
                        if (cebVar.hasNext()) {
                            try {
                                y0eVarValueOf = y0e.valueOf((String) cebVar.next());
                            } catch (IllegalArgumentException unused) {
                                y0eVarValueOf = null;
                            }
                            if (y0eVarValueOf != null) {
                                arrayList.add(y0eVarValueOf);
                            }
                            it = it;
                        } else {
                            deb debVarM0 = ayc.m0(arrayList);
                            Map map = w4cVar2.a0;
                            arrayList2 = new ArrayList();
                            it2 = map.entrySet().iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                Iterator it4 = it2;
                                deb debVar10 = debVar;
                                try {
                                    debVar9 = debVar2;
                                    try {
                                        k3bVar = new k3b((String) entry.getKey(), s4c.valueOf((String) entry.getValue()));
                                    } catch (IllegalArgumentException unused2) {
                                        k3bVar = null;
                                    }
                                } catch (IllegalArgumentException unused3) {
                                    debVar9 = debVar2;
                                }
                                if (k3bVar != null) {
                                    arrayList2.add(k3bVar);
                                }
                                it2 = it4;
                                debVar = debVar10;
                                debVar2 = debVar9;
                            }
                            debVar7 = debVar;
                            debVar8 = debVar2;
                            lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, s4cVar, ayc.l0(jk8.b0(arrayList2)), null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, ayc.m0(w4cVar2.v), ayc.m0(w4cVar2.w), ayc.m0(w4cVar2.x), ayc.m0(w4cVar2.y), ayc.m0(w4cVar2.z), ayc.m0(w4cVar2.A), ayc.m0(w4cVar2.B), ayc.m0(w4cVar2.C), null, null, false, null, null, 0, false, false, false, debVarM0, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -13, -4202465, 7);
                            if (i != 0) {
                                str = w4cVar2.b;
                                iHashCode = str.hashCode();
                                a1aVar = a1a.u;
                                if (iHashCode != -279939603) {
                                    if (iHashCode != -178324674) {
                                        if (iHashCode == 1925736384 || !str.equals("dropped")) {
                                            a1aVar2 = a1a.t;
                                        } else {
                                            a1aVar2 = a1a.v;
                                        }
                                    } else if (str.equals("calendar")) {
                                        a1aVar2 = a1aVar;
                                    } else {
                                        a1aVar2 = a1a.t;
                                    }
                                } else if (str.equals("watchlist")) {
                                    a1aVar2 = a1a.q;
                                } else {
                                    a1aVar2 = a1a.t;
                                }
                                str2 = w4cVar2.c;
                                i1fVar = i1f.q;
                                i1fVar2 = i1f.t;
                                i1fVar3 = i1f.u;
                                i1fVar4 = i1f.w;
                                i1fVar5 = i1f.v;
                                switch (str2) {
                                    case "watchlist":
                                        i1fVar6 = i1fVar2;
                                        break;
                                    case "calendar":
                                        i1fVar6 = i1fVar5;
                                        break;
                                    case "watched":
                                        i1fVar6 = i1fVar3;
                                        break;
                                    case "dropped":
                                        i1fVar6 = i1fVar4;
                                        break;
                                    default:
                                        i1fVar6 = i1fVar;
                                        break;
                                }
                                switch (w4cVar2.d) {
                                    case "watchlist":
                                        i1fVar7 = i1fVar2;
                                        break;
                                    case "calendar":
                                        i1fVar7 = i1fVar5;
                                        break;
                                    case "watched":
                                        i1fVar7 = i1fVar3;
                                        break;
                                    case "dropped":
                                        i1fVar7 = i1fVar4;
                                        break;
                                    default:
                                        i1fVar7 = i1fVar;
                                        break;
                                }
                                if (a1aVar2 == a1aVar) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                j1dVar.q = z;
                                if (i1fVar6 == i1fVar5) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                j1dVar2.q = z2;
                                j1dVar3.q = w4cVar2.G == lv1.v || w4cVar2.H != kv1.q;
                                pw7VarW = bn1.w();
                                if (debVar4.isEmpty()) {
                                    th9Var6 = th9Var8;
                                } else {
                                    th9Var6 = th9Var8;
                                    pw7VarW.add(th9Var6);
                                }
                                if (debVar6.isEmpty()) {
                                    th9Var7 = th9Var9;
                                } else {
                                    th9Var7 = th9Var9;
                                    pw7VarW.add(th9Var7);
                                }
                                if (debVar5.isEmpty()) {
                                    th9Var5 = th9Var;
                                } else {
                                    th9Var5 = th9Var;
                                    pw7VarW.add(th9Var5);
                                }
                                o1dVar.q = bn1.n(pw7VarW);
                                try {
                                    z78VarValueOf = z78.valueOf(w4cVar2.c0);
                                } catch (IllegalArgumentException unused4) {
                                    z78VarValueOf = z78.q;
                                }
                                try {
                                    wt7VarValueOf = wt7.valueOf(w4cVar2.e0);
                                } catch (IllegalArgumentException unused5) {
                                    wt7VarValueOf = wt7.q;
                                }
                                try {
                                    uxfVarValueOf = uxf.valueOf(w4cVar2.g0);
                                } catch (IllegalArgumentException unused6) {
                                    uxfVarValueOf = uxf.q;
                                }
                                th9Var8 = th9Var6;
                                t3c t3cVarA = t3c.a(lccVar.J0, w4cVar2.e, w4cVar2.f, null, false, false, null, debVar4, debVar7, 60);
                                t3c t3cVarA2 = t3c.a(lccVar.K0, w4cVar2.g, w4cVar2.h, null, w4cVar2.I, false, null, debVar4, debVar7, 52);
                                t3c t3cVarA3 = t3c.a(lccVar.L0, w4cVar2.i, w4cVar2.j, null, false, w4cVar2.J, null, debVar6, debVar3, 44);
                                t3c t3cVarA4 = t3c.a(lccVar.M0, w4cVar2.k, w4cVar2.l, null, w4cVar2.M, false, null, debVar6, debVar3, 52);
                                t3c t3cVarA5 = t3c.a(lccVar.N0, w4cVar2.m, w4cVar2.n, null, false, false, w4cVar2.K, debVar6, debVar3, 28);
                                t3c t3cVar = new t3c(w4cVar2.o, w4cVar2.p, w4cVar2.u, null, debVar5, debVar8, 44);
                                t3c t3cVar2 = new t3c(w4cVar2.q, w4cVar2.r, false, null, debVar5, debVar8, 60);
                                t3c t3cVar3 = new t3c(w4cVar2.s, w4cVar2.t, false, w4cVar2.L, debVar5, debVar8, 28);
                                th9Var9 = th9Var7;
                                y78 y78VarA = y78.a(lccVar.R0, z78VarValueOf, w4cVar2.d0, 4);
                                qt7 qt7VarA = qt7.a(lccVar.T, wt7VarValueOf, w4cVar2.f0, null, 4);
                                txf txfVar = lccVar.Z;
                                i1g i1gVar = w4cVar2.h0;
                                txfVar.getClass();
                                uxfVarValueOf.getClass();
                                i1gVar.getClass();
                                lccVarB = lcc.b(lccVarB, false, null, null, null, null, null, false, false, null, null, null, null, null, null, w4cVar2.D, null, null, false, null, w4cVar2.E, w4cVar2.F, null, null, false, null, w4cVar2.G, w4cVar2.H, null, null, false, null, null, null, null, null, null, ik4.a(lccVar.L, yec.G(w4cVar2.T), w4cVar2.U, null, 4), ik4.a(lccVar.M, yec.G(w4cVar2.V), w4cVar2.W, null, 4), ik4.a(lccVar.N, yec.G(w4cVar2.X), w4cVar2.Y, null, 4), false, false, false, null, null, qt7VarA, false, null, null, false, null, new txf(uxfVarValueOf, i1gVar), null, null, false, null, null, null, null, false, null, 0, null, null, th9Var2, a1aVar2, i1fVar6, i1fVar7, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, t3cVarA, t3cVarA2, t3cVarA3, t3cVarA4, t3cVarA5, t3cVar, t3cVar2, t3cVar3, y78VarA, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -102252545, -4227297, 134217231, -16, 7);
                            } else {
                                th9Var5 = th9Var;
                            }
                            if (n5gVar.i(value, lccVarB)) {
                                if (j1dVar.q) {
                                    yecVar.z();
                                }
                                if (j1dVar2.q) {
                                    yecVar.A();
                                }
                                if (j1dVar3.q) {
                                    yecVar.y();
                                }
                                it3 = ((Iterable) o1dVar.q).iterator();
                                while (it3.hasNext()) {
                                    yecVar.I((th9) it3.next());
                                }
                                return woi.a;
                            }
                            n5gVar = n5gVar;
                            th9Var = th9Var5;
                            i = i;
                            yecVar = yecVar;
                        }
                    }
                } catch (IllegalArgumentException unused7) {
                    s4cVarValueOf = s4c.q;
                }
                s4cVar = s4cVarValueOf;
                deb debVar11 = w4cVar2.b0;
                debVar = w4cVar2.N;
                debVar2 = w4cVar2.P;
                debVar3 = w4cVar2.O;
                debVar4 = w4cVar2.Q;
                debVar5 = w4cVar2.S;
                debVar6 = w4cVar2.R;
                arrayList = new ArrayList();
                it = debVar11.iterator();
            }
        } else {
            d26.N(obj);
            j1dVar = new j1d();
            j1dVar2 = new j1d();
            j1dVar3 = new j1d();
            o1dVar = new o1d();
            o1dVar.q = mp4.q;
            boolean z3 = yecVar.U;
            i = !z3 ? 1 : 0;
            yecVar.U = true;
            if (z3) {
                th9Var = th9Var10;
            } else {
                int i7 = bn1.i;
                xx6 xx6Var = yec.b0;
                th9Var = th9Var10;
                if (xx6Var.t != i7) {
                    xx6Var.t = i7;
                    oyc oycVar = yecVar.k.b;
                    fv9 fv9Var = new fv9(2, null, (byte) 12);
                    bdcVar.v = w4cVar2;
                    bdcVar.w = j1dVar;
                    bdcVar.x = j1dVar2;
                    bdcVar.y = j1dVar3;
                    bdcVar.z = o1dVar;
                    bdcVar.B = i;
                    i2 = 1;
                    bdcVar.E = 1;
                    Object objW = bf3.w(oycVar, fv9Var, bdcVar);
                    if (objW != jc3Var) {
                        j1dVar4 = j1dVar2;
                        o1dVar2 = o1dVar;
                        j1dVar5 = j1dVar3;
                        j1dVar6 = j1dVar;
                        obj = objW;
                    }
                    return jc3Var;
                }
            }
            th9Var9 = th9Var9;
            String str3 = w4cVar2.a;
            int iHashCode2 = str3.hashCode();
            if (iHashCode2 != 92962932) {
                if (iHashCode2 != 102982549) {
                    if (iHashCode2 == 109413654 && str3.equals("shows")) {
                        th9Var2 = th9Var9;
                    } else {
                        th9Var2 = th9Var8;
                    }
                } else if (str3.equals("lists")) {
                    th9Var2 = th9.v;
                } else {
                    th9Var2 = th9Var8;
                }
            } else if (str3.equals("anime")) {
                th9Var2 = th9Var;
            } else {
                th9Var2 = th9Var8;
            }
            n5gVar = yecVar.R;
            while (true) {
                value = n5gVar.getValue();
                lccVar = (lcc) value;
                s4cVarValueOf = s4c.valueOf(w4cVar2.Z);
                s4cVar = s4cVarValueOf;
                deb debVar12 = w4cVar2.b0;
                debVar = w4cVar2.N;
                debVar2 = w4cVar2.P;
                debVar3 = w4cVar2.O;
                debVar4 = w4cVar2.Q;
                debVar5 = w4cVar2.S;
                debVar6 = w4cVar2.R;
                arrayList = new ArrayList();
                it = debVar12.iterator();
                while (true) {
                    cebVar = (ceb) it;
                    if (cebVar.hasNext()) {
                        y0eVarValueOf = y0e.valueOf((String) cebVar.next());
                        if (y0eVarValueOf != null) {
                            arrayList.add(y0eVarValueOf);
                        }
                        it = it;
                    } else {
                        deb debVarM1 = ayc.m0(arrayList);
                        Map map2 = w4cVar2.a0;
                        arrayList2 = new ArrayList();
                        it2 = map2.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry2 = (Map.Entry) it2.next();
                            Iterator it5 = it2;
                            deb debVar13 = debVar;
                            debVar9 = debVar2;
                            k3bVar = new k3b((String) entry2.getKey(), s4c.valueOf((String) entry2.getValue()));
                            if (k3bVar != null) {
                                arrayList2.add(k3bVar);
                            }
                            it2 = it5;
                            debVar = debVar13;
                            debVar2 = debVar9;
                        }
                        debVar7 = debVar;
                        debVar8 = debVar2;
                        lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, s4cVar, ayc.l0(jk8.b0(arrayList2)), null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, ayc.m0(w4cVar2.v), ayc.m0(w4cVar2.w), ayc.m0(w4cVar2.x), ayc.m0(w4cVar2.y), ayc.m0(w4cVar2.z), ayc.m0(w4cVar2.A), ayc.m0(w4cVar2.B), ayc.m0(w4cVar2.C), null, null, false, null, null, 0, false, false, false, debVarM1, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -13, -4202465, 7);
                        if (i != 0) {
                            str = w4cVar2.b;
                            iHashCode = str.hashCode();
                            a1aVar = a1a.u;
                            if (iHashCode != -279939603) {
                                if (iHashCode != -178324674) {
                                    if (iHashCode == 1925736384) {
                                        a1aVar2 = a1a.t;
                                    } else {
                                        a1aVar2 = a1a.t;
                                    }
                                } else if (str.equals("calendar")) {
                                    a1aVar2 = a1aVar;
                                } else {
                                    a1aVar2 = a1a.t;
                                }
                            } else if (str.equals("watchlist")) {
                                a1aVar2 = a1a.q;
                            } else {
                                a1aVar2 = a1a.t;
                            }
                            str2 = w4cVar2.c;
                            i1fVar = i1f.q;
                            i1fVar2 = i1f.t;
                            i1fVar3 = i1f.u;
                            i1fVar4 = i1f.w;
                            i1fVar5 = i1f.v;
                            switch (str2) {
                                case -279939603:
                                    if (!str2.equals("watchlist")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar2;
                                    }
                                    break;
                                case -178324674:
                                    if (!str2.equals("calendar")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar5;
                                    }
                                    break;
                                case 1125964206:
                                    if (!str2.equals("watched")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar3;
                                    }
                                    break;
                                case 1925736384:
                                    if (!str2.equals("dropped")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar4;
                                    }
                                    break;
                                default:
                                    i1fVar6 = i1fVar;
                                    break;
                            }
                            switch (w4cVar2.d) {
                                case -279939603:
                                    if (!r3.equals("watchlist")) {
                                        i1fVar7 = i1fVar2;
                                    }
                                    break;
                                case -178324674:
                                    if (!r3.equals("calendar")) {
                                        i1fVar7 = i1fVar5;
                                    }
                                    break;
                                case 1125964206:
                                    if (!r3.equals("watched")) {
                                        i1fVar7 = i1fVar3;
                                    }
                                    break;
                                case 1925736384:
                                    if (!r3.equals("dropped")) {
                                        i1fVar7 = i1fVar4;
                                    }
                                    break;
                                default:
                                    i1fVar7 = i1fVar;
                                    break;
                            }
                            if (a1aVar2 == a1aVar) {
                                z = true;
                            } else {
                                z = false;
                            }
                            j1dVar.q = z;
                            if (i1fVar6 == i1fVar5) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            j1dVar2.q = z2;
                            j1dVar3.q = w4cVar2.G == lv1.v || w4cVar2.H != kv1.q;
                            pw7VarW = bn1.w();
                            if (debVar4.isEmpty()) {
                                th9Var6 = th9Var8;
                                pw7VarW.add(th9Var6);
                            } else {
                                th9Var6 = th9Var8;
                            }
                            if (debVar6.isEmpty()) {
                                th9Var7 = th9Var9;
                                pw7VarW.add(th9Var7);
                            } else {
                                th9Var7 = th9Var9;
                            }
                            if (debVar5.isEmpty()) {
                                th9Var5 = th9Var;
                                pw7VarW.add(th9Var5);
                            } else {
                                th9Var5 = th9Var;
                            }
                            o1dVar.q = bn1.n(pw7VarW);
                            z78VarValueOf = z78.valueOf(w4cVar2.c0);
                            wt7VarValueOf = wt7.valueOf(w4cVar2.e0);
                            uxfVarValueOf = uxf.valueOf(w4cVar2.g0);
                            th9Var8 = th9Var6;
                            t3c t3cVarA6 = t3c.a(lccVar.J0, w4cVar2.e, w4cVar2.f, null, false, false, null, debVar4, debVar7, 60);
                            t3c t3cVarA7 = t3c.a(lccVar.K0, w4cVar2.g, w4cVar2.h, null, w4cVar2.I, false, null, debVar4, debVar7, 52);
                            t3c t3cVarA8 = t3c.a(lccVar.L0, w4cVar2.i, w4cVar2.j, null, false, w4cVar2.J, null, debVar6, debVar3, 44);
                            t3c t3cVarA9 = t3c.a(lccVar.M0, w4cVar2.k, w4cVar2.l, null, w4cVar2.M, false, null, debVar6, debVar3, 52);
                            t3c t3cVarA10 = t3c.a(lccVar.N0, w4cVar2.m, w4cVar2.n, null, false, false, w4cVar2.K, debVar6, debVar3, 28);
                            t3c t3cVar4 = new t3c(w4cVar2.o, w4cVar2.p, w4cVar2.u, null, debVar5, debVar8, 44);
                            t3c t3cVar5 = new t3c(w4cVar2.q, w4cVar2.r, false, null, debVar5, debVar8, 60);
                            t3c t3cVar6 = new t3c(w4cVar2.s, w4cVar2.t, false, w4cVar2.L, debVar5, debVar8, 28);
                            th9Var9 = th9Var7;
                            y78 y78VarA2 = y78.a(lccVar.R0, z78VarValueOf, w4cVar2.d0, 4);
                            qt7 qt7VarA2 = qt7.a(lccVar.T, wt7VarValueOf, w4cVar2.f0, null, 4);
                            txf txfVar2 = lccVar.Z;
                            i1g i1gVar2 = w4cVar2.h0;
                            txfVar2.getClass();
                            uxfVarValueOf.getClass();
                            i1gVar2.getClass();
                            lccVarB = lcc.b(lccVarB, false, null, null, null, null, null, false, false, null, null, null, null, null, null, w4cVar2.D, null, null, false, null, w4cVar2.E, w4cVar2.F, null, null, false, null, w4cVar2.G, w4cVar2.H, null, null, false, null, null, null, null, null, null, ik4.a(lccVar.L, yec.G(w4cVar2.T), w4cVar2.U, null, 4), ik4.a(lccVar.M, yec.G(w4cVar2.V), w4cVar2.W, null, 4), ik4.a(lccVar.N, yec.G(w4cVar2.X), w4cVar2.Y, null, 4), false, false, false, null, null, qt7VarA2, false, null, null, false, null, new txf(uxfVarValueOf, i1gVar2), null, null, false, null, null, null, null, false, null, 0, null, null, th9Var2, a1aVar2, i1fVar6, i1fVar7, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, t3cVarA6, t3cVarA7, t3cVarA8, t3cVarA9, t3cVarA10, t3cVar4, t3cVar5, t3cVar6, y78VarA2, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -102252545, -4227297, 134217231, -16, 7);
                        } else {
                            th9Var5 = th9Var;
                        }
                        if (n5gVar.i(value, lccVarB)) {
                            if (j1dVar.q) {
                                yecVar.z();
                            }
                            if (j1dVar2.q) {
                                yecVar.A();
                            }
                            if (j1dVar3.q) {
                                yecVar.y();
                            }
                            it3 = ((Iterable) o1dVar.q).iterator();
                            while (it3.hasNext()) {
                                yecVar.I((th9) it3.next());
                            }
                            return woi.a;
                        }
                        n5gVar = n5gVar;
                        th9Var = th9Var5;
                        i = i;
                        yecVar = yecVar;
                    }
                }
            }
        }
        int iOrdinal = ((a7a) obj).a.b.ordinal();
        if (iOrdinal == 0) {
            th9Var3 = th9Var8;
        } else if (iOrdinal == i2) {
            th9Var3 = th9Var9;
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            th9Var3 = th9Var;
        }
        q6c q6cVar = yecVar.h;
        int iOrdinal2 = th9Var3.ordinal();
        String str4 = iOrdinal2 != i2 ? iOrdinal2 != 2 ? "movies" : "anime" : "shows";
        bdcVar.v = w4cVar2;
        bdcVar.w = j1dVar6;
        bdcVar.x = j1dVar4;
        bdcVar.y = j1dVar5;
        bdcVar.z = o1dVar2;
        bdcVar.A = th9Var3;
        bdcVar.B = i;
        bdcVar.E = 2;
        if (q6cVar.t(str4, bdcVar) != jc3Var) {
            o1dVar3 = o1dVar2;
            j1dVar7 = j1dVar6;
            j1dVar8 = j1dVar5;
            th9Var4 = th9Var3;
            th9Var2 = th9Var4;
            j1dVar3 = j1dVar8;
            j1dVar2 = j1dVar4;
            j1dVar = j1dVar7;
            o1dVar = o1dVar3;
            n5gVar = yecVar.R;
            while (true) {
                value = n5gVar.getValue();
                lccVar = (lcc) value;
                s4cVarValueOf = s4c.valueOf(w4cVar2.Z);
                s4cVar = s4cVarValueOf;
                deb debVar14 = w4cVar2.b0;
                debVar = w4cVar2.N;
                debVar2 = w4cVar2.P;
                debVar3 = w4cVar2.O;
                debVar4 = w4cVar2.Q;
                debVar5 = w4cVar2.S;
                debVar6 = w4cVar2.R;
                arrayList = new ArrayList();
                it = debVar14.iterator();
                while (true) {
                    cebVar = (ceb) it;
                    if (cebVar.hasNext()) {
                        y0eVarValueOf = y0e.valueOf((String) cebVar.next());
                        if (y0eVarValueOf != null) {
                            arrayList.add(y0eVarValueOf);
                        }
                        it = it;
                    } else {
                        deb debVarM2 = ayc.m0(arrayList);
                        Map map3 = w4cVar2.a0;
                        arrayList2 = new ArrayList();
                        it2 = map3.entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it2.next();
                            Iterator it6 = it2;
                            deb debVar15 = debVar;
                            debVar9 = debVar2;
                            k3bVar = new k3b((String) entry3.getKey(), s4c.valueOf((String) entry3.getValue()));
                            if (k3bVar != null) {
                                arrayList2.add(k3bVar);
                            }
                            it2 = it6;
                            debVar = debVar15;
                            debVar2 = debVar9;
                        }
                        debVar7 = debVar;
                        debVar8 = debVar2;
                        lccVarB = lcc.b(lccVar, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, s4cVar, ayc.l0(jk8.b0(arrayList2)), null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, ayc.m0(w4cVar2.v), ayc.m0(w4cVar2.w), ayc.m0(w4cVar2.x), ayc.m0(w4cVar2.y), ayc.m0(w4cVar2.z), ayc.m0(w4cVar2.A), ayc.m0(w4cVar2.B), ayc.m0(w4cVar2.C), null, null, false, null, null, 0, false, false, false, debVarM2, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -13, -4202465, 7);
                        if (i != 0) {
                            str = w4cVar2.b;
                            iHashCode = str.hashCode();
                            a1aVar = a1a.u;
                            if (iHashCode != -279939603) {
                                if (iHashCode != -178324674) {
                                    if (iHashCode == 1925736384) {
                                        a1aVar2 = a1a.t;
                                    } else {
                                        a1aVar2 = a1a.t;
                                    }
                                } else if (str.equals("calendar")) {
                                    a1aVar2 = a1aVar;
                                } else {
                                    a1aVar2 = a1a.t;
                                }
                            } else if (str.equals("watchlist")) {
                                a1aVar2 = a1a.q;
                            } else {
                                a1aVar2 = a1a.t;
                            }
                            str2 = w4cVar2.c;
                            i1fVar = i1f.q;
                            i1fVar2 = i1f.t;
                            i1fVar3 = i1f.u;
                            i1fVar4 = i1f.w;
                            i1fVar5 = i1f.v;
                            switch (str2) {
                                case -279939603:
                                    if (!str2.equals("watchlist")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar2;
                                    }
                                    break;
                                case -178324674:
                                    if (!str2.equals("calendar")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar5;
                                    }
                                    break;
                                case 1125964206:
                                    if (!str2.equals("watched")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar3;
                                    }
                                    break;
                                case 1925736384:
                                    if (!str2.equals("dropped")) {
                                        i1fVar6 = i1fVar;
                                    } else {
                                        i1fVar6 = i1fVar4;
                                    }
                                    break;
                                default:
                                    i1fVar6 = i1fVar;
                                    break;
                            }
                            switch (w4cVar2.d) {
                                case -279939603:
                                    if (!r3.equals("watchlist")) {
                                        i1fVar7 = i1fVar2;
                                    }
                                    break;
                                case -178324674:
                                    if (!r3.equals("calendar")) {
                                        i1fVar7 = i1fVar5;
                                    }
                                    break;
                                case 1125964206:
                                    if (!r3.equals("watched")) {
                                        i1fVar7 = i1fVar3;
                                    }
                                    break;
                                case 1925736384:
                                    if (!r3.equals("dropped")) {
                                        i1fVar7 = i1fVar4;
                                    }
                                    break;
                                default:
                                    i1fVar7 = i1fVar;
                                    break;
                            }
                            if (a1aVar2 == a1aVar) {
                                z = true;
                            } else {
                                z = false;
                            }
                            j1dVar.q = z;
                            if (i1fVar6 == i1fVar5) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            j1dVar2.q = z2;
                            j1dVar3.q = w4cVar2.G == lv1.v || w4cVar2.H != kv1.q;
                            pw7VarW = bn1.w();
                            if (debVar4.isEmpty()) {
                                th9Var6 = th9Var8;
                                pw7VarW.add(th9Var6);
                            } else {
                                th9Var6 = th9Var8;
                            }
                            if (debVar6.isEmpty()) {
                                th9Var7 = th9Var9;
                                pw7VarW.add(th9Var7);
                            } else {
                                th9Var7 = th9Var9;
                            }
                            if (debVar5.isEmpty()) {
                                th9Var5 = th9Var;
                                pw7VarW.add(th9Var5);
                            } else {
                                th9Var5 = th9Var;
                            }
                            o1dVar.q = bn1.n(pw7VarW);
                            z78VarValueOf = z78.valueOf(w4cVar2.c0);
                            wt7VarValueOf = wt7.valueOf(w4cVar2.e0);
                            uxfVarValueOf = uxf.valueOf(w4cVar2.g0);
                            th9Var8 = th9Var6;
                            t3c t3cVarA11 = t3c.a(lccVar.J0, w4cVar2.e, w4cVar2.f, null, false, false, null, debVar4, debVar7, 60);
                            t3c t3cVarA12 = t3c.a(lccVar.K0, w4cVar2.g, w4cVar2.h, null, w4cVar2.I, false, null, debVar4, debVar7, 52);
                            t3c t3cVarA13 = t3c.a(lccVar.L0, w4cVar2.i, w4cVar2.j, null, false, w4cVar2.J, null, debVar6, debVar3, 44);
                            t3c t3cVarA14 = t3c.a(lccVar.M0, w4cVar2.k, w4cVar2.l, null, w4cVar2.M, false, null, debVar6, debVar3, 52);
                            t3c t3cVarA15 = t3c.a(lccVar.N0, w4cVar2.m, w4cVar2.n, null, false, false, w4cVar2.K, debVar6, debVar3, 28);
                            t3c t3cVar7 = new t3c(w4cVar2.o, w4cVar2.p, w4cVar2.u, null, debVar5, debVar8, 44);
                            t3c t3cVar8 = new t3c(w4cVar2.q, w4cVar2.r, false, null, debVar5, debVar8, 60);
                            t3c t3cVar9 = new t3c(w4cVar2.s, w4cVar2.t, false, w4cVar2.L, debVar5, debVar8, 28);
                            th9Var9 = th9Var7;
                            y78 y78VarA3 = y78.a(lccVar.R0, z78VarValueOf, w4cVar2.d0, 4);
                            qt7 qt7VarA3 = qt7.a(lccVar.T, wt7VarValueOf, w4cVar2.f0, null, 4);
                            txf txfVar3 = lccVar.Z;
                            i1g i1gVar3 = w4cVar2.h0;
                            txfVar3.getClass();
                            uxfVarValueOf.getClass();
                            i1gVar3.getClass();
                            lccVarB = lcc.b(lccVarB, false, null, null, null, null, null, false, false, null, null, null, null, null, null, w4cVar2.D, null, null, false, null, w4cVar2.E, w4cVar2.F, null, null, false, null, w4cVar2.G, w4cVar2.H, null, null, false, null, null, null, null, null, null, ik4.a(lccVar.L, yec.G(w4cVar2.T), w4cVar2.U, null, 4), ik4.a(lccVar.M, yec.G(w4cVar2.V), w4cVar2.W, null, 4), ik4.a(lccVar.N, yec.G(w4cVar2.X), w4cVar2.Y, null, 4), false, false, false, null, null, qt7VarA3, false, null, null, false, null, new txf(uxfVarValueOf, i1gVar3), null, null, false, null, null, null, null, false, null, 0, null, null, th9Var2, a1aVar2, i1fVar6, i1fVar7, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, t3cVarA11, t3cVarA12, t3cVarA13, t3cVarA14, t3cVarA15, t3cVar7, t3cVar8, t3cVar9, y78VarA3, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -102252545, -4227297, 134217231, -16, 7);
                        } else {
                            th9Var5 = th9Var;
                        }
                        if (n5gVar.i(value, lccVarB)) {
                            if (j1dVar.q) {
                                yecVar.z();
                            }
                            if (j1dVar2.q) {
                                yecVar.A();
                            }
                            if (j1dVar3.q) {
                                yecVar.y();
                            }
                            it3 = ((Iterable) o1dVar.q).iterator();
                            while (it3.hasNext()) {
                                yecVar.I((th9) it3.next());
                            }
                            return woi.a;
                        }
                        n5gVar = n5gVar;
                        th9Var = th9Var5;
                        i = i;
                        yecVar = yecVar;
                    }
                }
            }
        }
        return jc3Var;
    }

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        Object value5;
        Object next;
        Object value6;
        Object next2;
        Object value7;
        byte b = this.q;
        int i = 0;
        byte b2 = 10;
        woi woiVar = woi.a;
        yec yecVar = this.t;
        switch (b) {
            case 0:
                return a((w4c) obj, ja3Var);
            case 1:
                iji ijiVar = (iji) obj;
                wv0 wv0Var = (wv0) ijiVar.q;
                boolean zBooleanValue = ((Boolean) ijiVar.t).booleanValue();
                List list = (List) ijiVar.u;
                gw0 gw0Var = yecVar.I;
                Set set = gw0.b;
                boolean zB = gw0Var.b(wv0Var, ty1.x0, null);
                boolean zB2 = gw0Var.b(wv0Var, ty1.K, null);
                n5g n5gVar = yecVar.R;
                while (true) {
                    Object value8 = n5gVar.getValue();
                    boolean zG = gw0Var.g(wv0Var, zBooleanValue);
                    boolean zB3 = gw0Var.b(wv0Var, ty1.u, null);
                    boolean zB4 = gw0Var.b(wv0Var, ty1.E, null);
                    boolean zB5 = gw0Var.b(wv0Var, ty1.M, null);
                    mx6 mx6VarH0 = ayc.h0(list);
                    boolean zB6 = gw0Var.b(wv0Var, ty1.v0, null);
                    boolean zB7 = gw0Var.b(wv0Var, ty1.I0, null);
                    List list2 = kfa.r;
                    int iG0 = v7h.g0(wv0Var);
                    wh9 wh9Var = wh9.w;
                    wv0 wv0Var2 = wv0Var;
                    if (n5gVar.i(value8, yec.Z(lcc.b((lcc) value8, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, wv0Var2, zG, zB3, zB4, zB, zB2, zB5, mx6VarH0, zB6, zB7, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, iG0, gw0Var.b(wv0Var, ty1.Y, wh9Var), gw0Var.b(wv0Var, ty1.B, wh9Var), gw0Var.b(wv0Var, ty1.l0, wh9Var), null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -134086657, -3932161, 7)))) {
                        return woiVar;
                    }
                    wv0Var = wv0Var2;
                }
                break;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                n5g n5gVar2 = yecVar.R;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, zBooleanValue2, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -4097, -1, 7)));
                return woiVar;
            case 3:
                List list3 = (List) obj;
                n5g n5gVar3 = yecVar.R;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, lcc.b((lcc) value2, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, ayc.h0(list3), null, null, null, null, null, null, null, -1, -1, -1, -134217729, 7)));
                return woiVar;
            case 4:
                List list4 = (List) obj;
                n5g n5gVar4 = yecVar.R;
                do {
                    value3 = n5gVar4.getValue();
                } while (!n5gVar4.i(value3, lcc.b((lcc) value3, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, ayc.h0(list4), null, null, null, null, null, null, -1, -1, -1, -268435457, 7)));
                return woiVar;
            case 5:
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(rl2.t0(list5, 10));
                for (Iterator it = list5.iterator(); it.hasNext(); it = it) {
                    za8 za8Var = (za8) it.next();
                    arrayList.add(new i38(za8Var.b, za8Var.c, za8Var.d, za8Var.e, za8Var.f, za8Var.m, za8Var.g, za8Var.l, za8Var.n, za8Var.o, za8Var.p, za8Var.r, mp4.q, za8Var.t, 40960));
                }
                n5g n5gVar5 = yecVar.R;
                do {
                    value4 = n5gVar5.getValue();
                } while (!n5gVar5.i(value4, yec.Z(lcc.b((lcc) value4, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, ayc.k0(yec.a0(arrayList, (Map) yecVar.m.a.q.getValue())), null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -6145, -1, -1, 7))));
                ArrayList arrayList2 = new ArrayList(rl2.t0(list5, 10));
                Iterator it2 = list5.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((za8) it2.next()).b);
                }
                if (!arrayList2.isEmpty()) {
                    i53.A(e9e.r(yecVar), null, null, new cr((byte) 27, null, yecVar, arrayList2), 3);
                }
                return woiVar;
            case 6:
                k3b k3bVar = (k3b) obj;
                List list6 = (List) k3bVar.q;
                List list7 = (List) k3bVar.t;
                v30 v30Var = (v30) yecVar.g.j.q.getValue();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj2 : list6) {
                    String str = ((qk4) obj2).a;
                    Object objU = linkedHashMap.get(str);
                    if (objU == null) {
                        objU = cg5.u(str, linkedHashMap);
                    }
                    ((List) objU).add(obj2);
                }
                ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                Iterator it3 = linkedHashMap.entrySet().iterator();
                while (it3.hasNext()) {
                    List list8 = (List) ((Map.Entry) it3.next()).getValue();
                    Iterator it4 = list8.iterator();
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (it4.hasNext()) {
                            String str2 = ((qk4) next).b;
                            do {
                                Object next3 = it4.next();
                                String str3 = ((qk4) next3).b;
                                if (str2.compareTo(str3) < 0) {
                                    next = next3;
                                    str2 = str3;
                                }
                            } while (it4.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    qk4 qk4Var = (qk4) next;
                    if (qk4Var == null) {
                        qk4Var = (qk4) ql2.K0(list8);
                    }
                    arrayList3.add(qk4Var);
                }
                ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList3.get(i2);
                    i2++;
                    arrayList4.add(vbb.Z0((qk4) obj3, v30Var));
                }
                List listN1 = ql2.n1(arrayList4, new mcc(b2));
                ArrayList arrayList5 = new ArrayList(rl2.t0(list7, 10));
                Iterator it5 = list7.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(vbb.Y0((nk4) it5.next(), v30Var));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList6 = new ArrayList();
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj4 = arrayList5.get(i);
                    i++;
                    lk4 lk4Var = (lk4) obj4;
                    if (hashSet.add(new k3b(lk4Var.a, new Integer(lk4Var.h)))) {
                        arrayList6.add(obj4);
                    }
                }
                n5g n5gVar6 = yecVar.R;
                do {
                    value5 = n5gVar6.getValue();
                } while (!n5gVar6.i(value5, lcc.b((lcc) value5, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, ayc.k0(listN1), ayc.k0(arrayList6), null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -13, -1, -1, 7)));
                return woiVar;
            case 7:
                return b(ja3Var, obj);
            case 8:
                List list9 = (List) obj;
                v30 v30Var2 = (v30) yecVar.g.j.q.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj5 : list9) {
                    String str4 = ((qk4) obj5).a;
                    Object objU2 = linkedHashMap2.get(str4);
                    if (objU2 == null) {
                        objU2 = cg5.u(str4, linkedHashMap2);
                    }
                    ((List) objU2).add(obj5);
                }
                ArrayList arrayList7 = new ArrayList(linkedHashMap2.size());
                Iterator it6 = linkedHashMap2.entrySet().iterator();
                while (it6.hasNext()) {
                    List list10 = (List) ((Map.Entry) it6.next()).getValue();
                    Iterator it7 = list10.iterator();
                    if (it7.hasNext()) {
                        next2 = it7.next();
                        if (it7.hasNext()) {
                            String str5 = ((qk4) next2).b;
                            do {
                                Object next4 = it7.next();
                                String str6 = ((qk4) next4).b;
                                if (str5.compareTo(str6) < 0) {
                                    next2 = next4;
                                    str5 = str6;
                                }
                            } while (it7.hasNext());
                        }
                    } else {
                        next2 = null;
                    }
                    qk4 qk4Var2 = (qk4) next2;
                    if (qk4Var2 == null) {
                        qk4Var2 = (qk4) ql2.K0(list10);
                    }
                    arrayList7.add(qk4Var2);
                }
                ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList7, 10));
                int size3 = arrayList7.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj6 = arrayList7.get(i3);
                    i3++;
                    arrayList8.add(vbb.Z0((qk4) obj6, v30Var2));
                }
                List listN2 = ql2.n1(arrayList8, new mcc((byte) 11));
                n5g n5gVar7 = yecVar.R;
                do {
                    value6 = n5gVar7.getValue();
                } while (!n5gVar7.i(value6, lcc.b((lcc) value6, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, ayc.k0(listN2), null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, -1, -1, -1, 7)));
                ArrayList arrayList9 = new ArrayList(rl2.t0(list9, 10));
                Iterator it8 = list9.iterator();
                while (it8.hasNext()) {
                    arrayList9.add(((qk4) it8.next()).a);
                }
                List listY1 = ql2.y1(ql2.C1(arrayList9));
                if (!listY1.isEmpty()) {
                    yecVar.p(listY1);
                }
                ArrayList arrayList10 = new ArrayList();
                for (Object obj7 : listN2) {
                    if (((pk4) obj7).i == null) {
                        arrayList10.add(obj7);
                    }
                }
                ArrayList arrayList11 = new ArrayList(rl2.t0(arrayList10, 10));
                int size4 = arrayList10.size();
                while (i < size4) {
                    Object obj8 = arrayList10.get(i);
                    i++;
                    arrayList11.add(((pk4) obj8).a);
                }
                if (!arrayList11.isEmpty()) {
                    yecVar.v("shows", arrayList11, new d9c(yecVar, null));
                }
                return woiVar;
            case 9:
                return c(ja3Var, obj);
            case 10:
                return d(ja3Var, obj);
            case 11:
                return e(ja3Var, obj);
            case 12:
                return f(ja3Var, obj);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return g(ja3Var, obj);
            case 14:
                return h(ja3Var, obj);
            case 15:
                return i(ja3Var, obj);
            case 16:
                return j(ja3Var, obj);
            case 17:
                return n(ja3Var, obj);
            case 18:
                return o(ja3Var, obj);
            case 19:
                return p(ja3Var, obj);
            case 20:
                return q(ja3Var, obj);
            default:
                List list11 = (List) obj;
                n5g n5gVar8 = yecVar.R;
                do {
                    value7 = n5gVar8.getValue();
                } while (!n5gVar8.i(value7, lcc.b((lcc) value7, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, ayc.h0(list11), null, null, null, null, null, null, null, null, null, -1, -1, -1, -33554433, 7)));
                return woiVar;
        }
    }
}
