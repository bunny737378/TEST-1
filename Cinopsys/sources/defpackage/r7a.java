package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r7a {
    public static final List a = bn1.O(un9.u, un9.v, un9.w);

    public static final List a(List list, String str, Integer num) {
        str.getClass();
        qh9 qh9VarB = b(list, str, num);
        if (qh9VarB == null) {
            return list;
        }
        List listN = bn1.N(qh9VarB);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((qh9) obj) != qh9VarB) {
                arrayList.add(obj);
            }
        }
        return ql2.f1(listN, arrayList);
    }

    public static final qh9 b(List list, String str, Integer num) {
        Object obj;
        Object next;
        Object next2;
        str.getClass();
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            qh9 qh9Var = (qh9) next;
            if (e77.i(qh9Var.d, num) && edg.x0(qh9Var.c, str, true)) {
                break;
            }
        }
        qh9 qh9Var2 = (qh9) next;
        if (qh9Var2 == null) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                qh9 qh9Var3 = (qh9) next2;
                if (num != null) {
                    Integer num2 = qh9Var3.d;
                    int iIntValue = num.intValue();
                    if (num2 != null && num2.intValue() == iIntValue) {
                        break;
                    }
                }
            }
            qh9Var2 = (qh9) next2;
            if (qh9Var2 == null) {
                for (Object obj2 : list) {
                    if (edg.x0(((qh9) obj2).c, str, true)) {
                        obj = obj2;
                        break;
                    }
                }
                qh9 qh9Var4 = (qh9) obj;
                return qh9Var4 == null ? (qh9) ql2.M0(list) : qh9Var4;
            }
        }
        return qh9Var2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0271  */
    /* JADX WARN: Code duplicated, block: B:105:0x0283 A[LOOP:11: B:101:0x026b->B:105:0x0283, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x0294  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c6 A[LOOP:13: B:120:0x02b4->B:123:0x02c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x02db  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0313  */
    /* JADX WARN: Code duplicated, block: B:136:0x031a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0325  */
    /* JADX WARN: Code duplicated, block: B:142:0x0336  */
    /* JADX WARN: Code duplicated, block: B:143:0x033d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0348  */
    /* JADX WARN: Code duplicated, block: B:149:0x034e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0353  */
    /* JADX WARN: Code duplicated, block: B:153:0x035a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0361  */
    /* JADX WARN: Code duplicated, block: B:158:0x0376  */
    /* JADX WARN: Code duplicated, block: B:161:0x0384  */
    /* JADX WARN: Code duplicated, block: B:164:0x0392  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b2 A[LOOP:16: B:168:0x03b0->B:169:0x03b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:174:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:176:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:180:0x0406 A[PHI: r0 r2
      0x0406: PHI (r0v37 mx6) = (r0v36 mx6), (r0v56 mx6) binds: [B:171:0x03ce, B:298:0x0406] A[DONT_GENERATE, DONT_INLINE]
      0x0406: PHI (r2v20 long) = (r2v19 long), (r2v31 long) binds: [B:171:0x03ce, B:298:0x0406] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:183:0x0416  */
    /* JADX WARN: Code duplicated, block: B:189:0x042b  */
    /* JADX WARN: Code duplicated, block: B:191:0x0432  */
    /* JADX WARN: Code duplicated, block: B:194:0x0452 A[LOOP:19: B:190:0x0430->B:194:0x0452, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:195:0x0455  */
    /* JADX WARN: Code duplicated, block: B:199:0x046e  */
    /* JADX WARN: Code duplicated, block: B:202:0x0480  */
    /* JADX WARN: Code duplicated, block: B:204:0x0496 A[LOOP:21: B:200:0x047a->B:204:0x0496, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x04a8 A[LOOP:20: B:197:0x0468->B:210:0x04a8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x04be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0376 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:? A[LOOP:14: B:154:0x035f->B:290:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x039c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0406 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0401 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0455 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x04ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x0499 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x049d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0349 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v72, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [k3b] */
    /* JADX WARN: Type inference failed for: r15v10, types: [k3b] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [k3b] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r24v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1, types: [vm9] */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Double, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public static final ArrayList c(List list, Map map) {
        ?? r5;
        ?? k3bVar;
        List listN1;
        String str;
        int i;
        boolean z;
        Iterator it;
        ?? r6;
        ?? r28;
        ?? next;
        oqi oqiVar;
        String str2;
        Iterator it2;
        ?? r7;
        int size;
        int i2;
        List list2;
        ?? r0;
        wv0 wv0VarValueOf;
        mx6 mx6VarH0;
        ?? r18;
        ?? r15;
        ?? r1;
        Iterator it3;
        ym9 ym9Var;
        int size2;
        ?? ValueOf;
        ym9 ym9Var2;
        int size3;
        Integer numValueOf;
        String str3;
        int iIntValue;
        boolean z2;
        long j;
        Iterator it4;
        int i3;
        ArrayList arrayList;
        int size4;
        int i4;
        mx6 mx6VarH1;
        long j2;
        boolean z3;
        mx6 mx6Var;
        int size5;
        int i5;
        ?? r8;
        boolean z4;
        Iterator it5;
        ?? r27;
        oqi oqiVar2;
        Iterator it6;
        Iterator it7;
        ?? next2;
        vm9 vm9Var;
        int size6;
        int i6;
        Object obj;
        int i7;
        int size7;
        int i8;
        mx6 mx6Var2;
        Integer num;
        int i9;
        int size8;
        int i10;
        Object obj2;
        xk0 xk0Var;
        Object acdVar;
        Object next3;
        ArrayList arrayListW = tb2.w(list);
        for (Object obj3 : list) {
            oqi oqiVar3 = (oqi) obj3;
            ws4 ws4Var = wv0.z;
            if (ws4Var == null || !ws4Var.isEmpty()) {
                g2 g2VarE = tb2.e(ws4Var, ws4Var);
                while (g2VarE.hasNext()) {
                    if (e77.i(((wv0) g2VarE.next()).name(), oqiVar3.d)) {
                        arrayListW.add(obj3);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size9 = arrayListW.size();
        int i11 = 0;
        while (true) {
            r5 = 0;
            if (i11 >= size9) {
                break;
            }
            Object obj4 = arrayListW.get(i11);
            i11++;
            oqi oqiVar4 = (oqi) obj4;
            ws4 ws4Var2 = un9.y;
            g2 g2VarE2 = tb2.e(ws4Var2, ws4Var2);
            do {
                if (!g2VarE2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = g2VarE2.next();
            } while (!e77.i(((un9) next3).name(), oqiVar4.c));
            un9 un9Var = (un9) next3;
            k3b k3bVar2 = un9Var != null ? new k3b(un9Var, oqiVar4) : null;
            if (k3bVar2 != null) {
                arrayList2.add(k3bVar2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size10 = arrayList2.size();
        int i12 = 0;
        while (i12 < size10) {
            Object obj5 = arrayList2.get(i12);
            i12++;
            k3b k3bVar3 = (k3b) obj5;
            un9 un9Var2 = (un9) k3bVar3.q;
            oqi oqiVar5 = (oqi) k3bVar3.t;
            iji ijiVar = new iji(un9Var2, Integer.valueOf(oqiVar5.f), Boolean.valueOf(oqiVar5.e));
            Object arrayList3 = linkedHashMap.get(ijiVar);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(ijiVar, arrayList3);
            }
            ((List) arrayList3).add(obj5);
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Iterator it8 = linkedHashMap.entrySet().iterator(); it8.hasNext(); it8 = it8) {
            Map.Entry entry = (Map.Entry) it8.next();
            iji ijiVar2 = (iji) entry.getKey();
            List list3 = (List) entry.getValue();
            un9 un9Var3 = (un9) ijiVar2.q;
            ArrayList arrayList5 = new ArrayList(rl2.t0(list3, 10));
            Iterator it9 = list3.iterator();
            while (it9.hasNext()) {
                arrayList5.add((oqi) ((k3b) it9.next()).t);
            }
            Iterator it10 = arrayList5.iterator();
            if (!it10.hasNext()) {
                ?? r29 = r5;
                w46.b();
                return r29;
            }
            Object next4 = it10.next();
            if (it10.hasNext()) {
                long j3 = ((oqi) next4).o;
                do {
                    Object next5 = it10.next();
                    long j4 = ((oqi) next5).o;
                    if (j3 < j4) {
                        next4 = next5;
                        j3 = j4;
                    }
                } while (it10.hasNext());
            }
            oqi oqiVar6 = (oqi) next4;
            ArrayList arrayList6 = new ArrayList();
            int size11 = arrayList5.size();
            int i13 = 0;
            while (i13 < size11) {
                int i14 = i13 + 1;
                oqi oqiVar7 = (oqi) arrayList5.get(i13);
                try {
                    hb7 hb7Var = uqi.b;
                    acdVar = e77.u(oqiVar7);
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                boolean z5 = acdVar instanceof acd;
                ?? r2 = acdVar;
                if (z5) {
                    r2 = r5;
                }
                ym9 ym9Var3 = (ym9) r2;
                if (ym9Var3 != null) {
                    arrayList6.add(ym9Var3);
                }
                i13 = i14;
            }
            ArrayList arrayList7 = new ArrayList();
            int size12 = arrayList6.size();
            int i15 = 0;
            while (i15 < size12) {
                Object obj6 = arrayList6.get(i15);
                i15++;
                ym9 ym9Var4 = (ym9) obj6;
                boolean z6 = ym9Var4.i;
                bn9 bn9Var = ym9Var4.a;
                boolean z7 = !z6 || bn9Var == bn9.u;
                switch (bn9Var.ordinal()) {
                    case 0:
                    case 1:
                        xk0Var = new xk0(wk0.q, z7, r5);
                        break;
                    case 2:
                        xk0Var = new xk0(wk0.t, z7, ym9Var4.j);
                        break;
                    case 3:
                        xk0Var = new xk0(wk0.u, z7, r5);
                        break;
                    case 4:
                        xk0Var = new xk0(wk0.y, z7, r5);
                        break;
                    case 5:
                        xk0Var = new xk0(wk0.v, z7, r5);
                        break;
                    case 6:
                        xk0Var = new xk0(wk0.w, z7, r5);
                        break;
                    case 7:
                        xk0Var = new xk0(wk0.x, z7, r5);
                        break;
                    case 8:
                        xk0Var = new xk0(wk0.z, z7, r5);
                        break;
                    default:
                        qp3.c();
                        return r5;
                }
                arrayList7.add(xk0Var);
            }
            List listY1 = ql2.y1(ql2.C1(arrayList7));
            int size13 = arrayList6.size();
            int i16 = 0;
            do {
                if (i16 < size13) {
                    Object obj7 = arrayList6.get(i16);
                    i16++;
                    ym9 ym9Var5 = (ym9) obj7;
                    rm9 rm9Var = (rm9) ql2.l1(ym9Var5.s);
                    if (rm9Var != null) {
                        k3bVar = new k3b(Integer.valueOf(rm9Var.b), Integer.valueOf(rm9Var.c));
                    } else {
                        Integer num2 = ym9Var5.k;
                        k3bVar = num2 != null ? new k3b(Integer.valueOf(num2.intValue()), ym9Var5.l) : r5;
                    }
                } else {
                    k3bVar = r5;
                }
                listN1 = ql2.n1(arrayList5, new c49((byte) 7));
                str = oqiVar6.f + ":" + oqiVar6.e + ":" + un9Var3.name();
                i = oqiVar6.f;
                z = oqiVar6.e;
                it = listN1.iterator();
                r6 = r5;
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        r28 = r6;
                        if (xcg.X0(((oqi) next).g)) {
                            r6 = r28;
                        }
                    } else {
                        r28 = r6;
                        next = r28;
                    }
                }
                oqiVar = (oqi) next;
                if (oqiVar != null || (str2 = oqiVar.g) == null) {
                    str2 = oqiVar6.g;
                }
                it2 = listN1.iterator();
                do {
                    if (it2.hasNext()) {
                        r7 = ((oqi) it2.next()).h;
                    } else {
                        r7 = r28;
                    }
                    size = arrayList5.size();
                    i2 = 0;
                    while (true) {
                        if (i2 < size) {
                            Object obj8 = arrayList5.get(i2);
                            i2++;
                            list2 = listY1;
                            r0 = ((oqi) obj8).i;
                            if (r0 == 0) {
                                listY1 = list2;
                            }
                        } else {
                            list2 = listY1;
                            r0 = r28;
                        }
                    }
                    wv0VarValueOf = wv0.valueOf(oqiVar6.d);
                    mx6VarH0 = ayc.h0(list2);
                    r18 = r0;
                    if (k3bVar != 0) {
                        r1 = (Integer) k3bVar.q;
                        r15 = (Integer) k3bVar.t;
                    } else {
                        ?? r3 = r28;
                        r15 = r3;
                        r1 = r3;
                    }
                    it3 = arrayList6.iterator();
                    if (it3.hasNext()) {
                        ym9Var = (ym9) it3.next();
                        if (ym9Var.s.size() > 1) {
                            size2 = ym9Var.s.size();
                        } else {
                            size2 = 0;
                        }
                        ValueOf = Integer.valueOf(size2);
                        while (it3.hasNext()) {
                            ym9Var2 = (ym9) it3.next();
                            String str4 = str2;
                            if (ym9Var2.s.size() > 1) {
                                size3 = ym9Var2.s.size();
                            } else {
                                size3 = 0;
                            }
                            numValueOf = Integer.valueOf(size3);
                            if (ValueOf.compareTo(numValueOf) < 0) {
                                ValueOf = numValueOf;
                            }
                            str2 = str4;
                            ValueOf = ValueOf;
                        }
                    } else {
                        ValueOf = r28;
                    }
                    str3 = str2;
                    if (ValueOf != 0) {
                        iIntValue = ValueOf.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (arrayList6.isEmpty()) {
                        z2 = false;
                    } else {
                        size8 = arrayList6.size();
                        i10 = 0;
                        while (true) {
                            if (i10 < size8) {
                                obj2 = arrayList6.get(i10);
                                i10++;
                                if (!((ym9) obj2).s.isEmpty()) {
                                    z2 = true;
                                }
                            } else {
                                z2 = false;
                            }
                        }
                    }
                    j = oqiVar6.o;
                    it4 = arrayList5.iterator();
                    if (it4.hasNext()) {
                        w46.b();
                        return r28;
                    }
                    i3 = ((oqi) it4.next()).m;
                    while (it4.hasNext()) {
                        i9 = ((oqi) it4.next()).m;
                        if (i3 < i9) {
                            i3 = i9;
                        }
                    }
                    arrayList = new ArrayList(rl2.t0(arrayList5, 10));
                    size4 = arrayList5.size();
                    int i17 = iIntValue;
                    for (i4 = 0; i4 < size4; i4++) {
                        arrayList.add(((oqi) arrayList5.get(i4)).a);
                    }
                    mx6VarH1 = ayc.h0(arrayList);
                    if (arrayList5.isEmpty()) {
                        j2 = j;
                        z3 = false;
                        mx6Var = mx6VarH1;
                    } else {
                        size7 = arrayList5.size();
                        i8 = 0;
                        while (true) {
                            if (i8 < size7) {
                                Object obj9 = arrayList5.get(i8);
                                i8++;
                                mx6Var2 = mx6VarH1;
                                oqi oqiVar8 = (oqi) obj9;
                                j2 = j;
                                num = (Integer) map.get(oqiVar8.a);
                                int i18 = oqiVar8.m;
                                if (num == null && num.intValue() == i18) {
                                    mx6Var = mx6Var2;
                                    z3 = true;
                                } else {
                                    mx6VarH1 = mx6Var2;
                                    j = j2;
                                }
                            } else {
                                j2 = j;
                                z3 = false;
                                mx6Var = mx6VarH1;
                            }
                        }
                    }
                    size5 = arrayList5.size();
                    i5 = 0;
                    do {
                        if (i5 < size5) {
                            Object obj10 = arrayList5.get(i5);
                            i5++;
                            r8 = ((oqi) obj10).k;
                        } else {
                            r8 = r28;
                        }
                        if (arrayList5.isEmpty()) {
                            z4 = false;
                        } else {
                            size6 = arrayList5.size();
                            i6 = 0;
                            while (true) {
                                if (i6 < size6) {
                                    obj = arrayList5.get(i6);
                                    i6++;
                                    i7 = size6;
                                    if (((oqi) obj).l) {
                                        z4 = true;
                                    } else {
                                        size6 = i7;
                                    }
                                } else {
                                    z4 = false;
                                }
                            }
                        }
                        it5 = listN1.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                oqiVar2 = (oqi) it5.next();
                                it6 = vm9.C.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        next2 = it6.next();
                                        it7 = it5;
                                        if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                            it5 = it7;
                                        }
                                    } else {
                                        it7 = it5;
                                        next2 = r28;
                                    }
                                }
                                vm9Var = (vm9) next2;
                                if (vm9Var != null) {
                                    r27 = vm9Var;
                                } else {
                                    it5 = it7;
                                }
                            } else {
                                r27 = r28;
                            }
                        }
                        arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i17, j2, i3, mx6Var, z3, r8, z4, z2, r27));
                        r5 = r28;
                    } while (r8 == 0);
                    if (arrayList5.isEmpty()) {
                        size6 = arrayList5.size();
                        i6 = 0;
                        while (true) {
                            if (i6 < size6) {
                                obj = arrayList5.get(i6);
                                i6++;
                                i7 = size6;
                                if (((oqi) obj).l) {
                                    z4 = true;
                                } else {
                                    size6 = i7;
                                }
                            } else {
                                z4 = false;
                            }
                        }
                    } else {
                        z4 = false;
                    }
                    it5 = listN1.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            oqiVar2 = (oqi) it5.next();
                            it6 = vm9.C.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next2 = it6.next();
                                    it7 = it5;
                                    if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                        it5 = it7;
                                    }
                                } else {
                                    it7 = it5;
                                    next2 = r28;
                                }
                            }
                            vm9Var = (vm9) next2;
                            if (vm9Var != null) {
                                r27 = vm9Var;
                            } else {
                                it5 = it7;
                            }
                        } else {
                            r27 = r28;
                        }
                    }
                    arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i17, j2, i3, mx6Var, z3, r8, z4, z2, r27));
                    r5 = r28;
                } while (r7 == 0);
                size = arrayList5.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj11 = arrayList5.get(i2);
                        i2++;
                        list2 = listY1;
                        r0 = ((oqi) obj11).i;
                        if (r0 == 0) {
                            listY1 = list2;
                        }
                    } else {
                        list2 = listY1;
                        r0 = r28;
                    }
                }
                wv0VarValueOf = wv0.valueOf(oqiVar6.d);
                mx6VarH0 = ayc.h0(list2);
                r18 = r0;
                if (k3bVar != 0) {
                    r1 = (Integer) k3bVar.q;
                    r15 = (Integer) k3bVar.t;
                } else {
                    ?? r4 = r28;
                    r15 = r4;
                    r1 = r4;
                }
                it3 = arrayList6.iterator();
                if (it3.hasNext()) {
                    ValueOf = r28;
                } else {
                    ym9Var = (ym9) it3.next();
                    if (ym9Var.s.size() > 1) {
                        size2 = ym9Var.s.size();
                    } else {
                        size2 = 0;
                    }
                    ValueOf = Integer.valueOf(size2);
                    while (it3.hasNext()) {
                        ym9Var2 = (ym9) it3.next();
                        String str5 = str2;
                        if (ym9Var2.s.size() > 1) {
                            size3 = ym9Var2.s.size();
                        } else {
                            size3 = 0;
                        }
                        numValueOf = Integer.valueOf(size3);
                        if (ValueOf.compareTo(numValueOf) < 0) {
                            ValueOf = numValueOf;
                        }
                        str2 = str5;
                        ValueOf = ValueOf;
                    }
                }
                str3 = str2;
                if (ValueOf != 0) {
                    iIntValue = ValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (arrayList6.isEmpty()) {
                    size8 = arrayList6.size();
                    i10 = 0;
                    while (true) {
                        if (i10 < size8) {
                            obj2 = arrayList6.get(i10);
                            i10++;
                            if (!((ym9) obj2).s.isEmpty()) {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                        }
                    }
                } else {
                    z2 = false;
                }
                j = oqiVar6.o;
                it4 = arrayList5.iterator();
                if (it4.hasNext()) {
                    w46.b();
                    return r28;
                }
                i3 = ((oqi) it4.next()).m;
                while (it4.hasNext()) {
                    i9 = ((oqi) it4.next()).m;
                    if (i3 < i9) {
                        i3 = i9;
                    }
                }
                arrayList = new ArrayList(rl2.t0(arrayList5, 10));
                size4 = arrayList5.size();
                int i19 = iIntValue;
                while (i4 < size4) {
                    arrayList.add(((oqi) arrayList5.get(i4)).a);
                }
                mx6VarH1 = ayc.h0(arrayList);
                if (arrayList5.isEmpty()) {
                    size7 = arrayList5.size();
                    i8 = 0;
                    while (true) {
                        if (i8 < size7) {
                            Object obj12 = arrayList5.get(i8);
                            i8++;
                            mx6Var2 = mx6VarH1;
                            oqi oqiVar9 = (oqi) obj12;
                            j2 = j;
                            num = (Integer) map.get(oqiVar9.a);
                            int i110 = oqiVar9.m;
                            if (num == null) {
                            }
                            mx6VarH1 = mx6Var2;
                            j = j2;
                        } else {
                            j2 = j;
                            z3 = false;
                            mx6Var = mx6VarH1;
                        }
                    }
                } else {
                    j2 = j;
                    z3 = false;
                    mx6Var = mx6VarH1;
                }
                size5 = arrayList5.size();
                i5 = 0;
                do {
                    if (i5 < size5) {
                        Object obj13 = arrayList5.get(i5);
                        i5++;
                        r8 = ((oqi) obj13).k;
                    } else {
                        r8 = r28;
                    }
                    if (arrayList5.isEmpty()) {
                        size6 = arrayList5.size();
                        i6 = 0;
                        while (true) {
                            if (i6 < size6) {
                                obj = arrayList5.get(i6);
                                i6++;
                                i7 = size6;
                                if (((oqi) obj).l) {
                                    z4 = true;
                                } else {
                                    size6 = i7;
                                }
                            } else {
                                z4 = false;
                            }
                        }
                    } else {
                        z4 = false;
                    }
                    it5 = listN1.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            oqiVar2 = (oqi) it5.next();
                            it6 = vm9.C.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next2 = it6.next();
                                    it7 = it5;
                                    if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                        it5 = it7;
                                    }
                                } else {
                                    it7 = it5;
                                    next2 = r28;
                                }
                            }
                            vm9Var = (vm9) next2;
                            if (vm9Var != null) {
                                r27 = vm9Var;
                            } else {
                                it5 = it7;
                            }
                        } else {
                            r27 = r28;
                        }
                    }
                    arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i19, j2, i3, mx6Var, z3, r8, z4, z2, r27));
                    r5 = r28;
                } while (r8 == 0);
                if (arrayList5.isEmpty()) {
                    size6 = arrayList5.size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size6) {
                            obj = arrayList5.get(i6);
                            i6++;
                            i7 = size6;
                            if (((oqi) obj).l) {
                                z4 = true;
                            } else {
                                size6 = i7;
                            }
                        } else {
                            z4 = false;
                        }
                    }
                } else {
                    z4 = false;
                }
                it5 = listN1.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        oqiVar2 = (oqi) it5.next();
                        it6 = vm9.C.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next2 = it6.next();
                                it7 = it5;
                                if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                    it5 = it7;
                                }
                            } else {
                                it7 = it5;
                                next2 = r28;
                            }
                        }
                        vm9Var = (vm9) next2;
                        if (vm9Var != null) {
                            r27 = vm9Var;
                        } else {
                            it5 = it7;
                        }
                    } else {
                        r27 = r28;
                    }
                }
                arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i19, j2, i3, mx6Var, z3, r8, z4, z2, r27));
                r5 = r28;
            } while (k3bVar == 0);
            listN1 = ql2.n1(arrayList5, new c49((byte) 7));
            str = oqiVar6.f + ":" + oqiVar6.e + ":" + un9Var3.name();
            i = oqiVar6.f;
            z = oqiVar6.e;
            it = listN1.iterator();
            r6 = r5;
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    r28 = r6;
                    if (xcg.X0(((oqi) next).g)) {
                        r6 = r28;
                    }
                } else {
                    r28 = r6;
                    next = r28;
                }
            }
            oqiVar = (oqi) next;
            if (oqiVar != null) {
                str2 = oqiVar6.g;
            } else {
                str2 = oqiVar6.g;
            }
            it2 = listN1.iterator();
            do {
                if (it2.hasNext()) {
                    r7 = ((oqi) it2.next()).h;
                } else {
                    r7 = r28;
                }
                size = arrayList5.size();
                i2 = 0;
                while (true) {
                    if (i2 < size) {
                        Object obj14 = arrayList5.get(i2);
                        i2++;
                        list2 = listY1;
                        r0 = ((oqi) obj14).i;
                        if (r0 == 0) {
                            listY1 = list2;
                        }
                    } else {
                        list2 = listY1;
                        r0 = r28;
                    }
                }
                wv0VarValueOf = wv0.valueOf(oqiVar6.d);
                mx6VarH0 = ayc.h0(list2);
                r18 = r0;
                if (k3bVar != 0) {
                    r1 = (Integer) k3bVar.q;
                    r15 = (Integer) k3bVar.t;
                } else {
                    ?? r9 = r28;
                    r15 = r9;
                    r1 = r9;
                }
                it3 = arrayList6.iterator();
                if (it3.hasNext()) {
                    ValueOf = r28;
                } else {
                    ym9Var = (ym9) it3.next();
                    if (ym9Var.s.size() > 1) {
                        size2 = ym9Var.s.size();
                    } else {
                        size2 = 0;
                    }
                    ValueOf = Integer.valueOf(size2);
                    while (it3.hasNext()) {
                        ym9Var2 = (ym9) it3.next();
                        String str6 = str2;
                        if (ym9Var2.s.size() > 1) {
                            size3 = ym9Var2.s.size();
                        } else {
                            size3 = 0;
                        }
                        numValueOf = Integer.valueOf(size3);
                        if (ValueOf.compareTo(numValueOf) < 0) {
                            ValueOf = numValueOf;
                        }
                        str2 = str6;
                        ValueOf = ValueOf;
                    }
                }
                str3 = str2;
                if (ValueOf != 0) {
                    iIntValue = ValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
                if (arrayList6.isEmpty()) {
                    size8 = arrayList6.size();
                    i10 = 0;
                    while (true) {
                        if (i10 < size8) {
                            obj2 = arrayList6.get(i10);
                            i10++;
                            if (!((ym9) obj2).s.isEmpty()) {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                        }
                    }
                } else {
                    z2 = false;
                }
                j = oqiVar6.o;
                it4 = arrayList5.iterator();
                if (it4.hasNext()) {
                    w46.b();
                    return r28;
                }
                i3 = ((oqi) it4.next()).m;
                while (it4.hasNext()) {
                    i9 = ((oqi) it4.next()).m;
                    if (i3 < i9) {
                        i3 = i9;
                    }
                }
                arrayList = new ArrayList(rl2.t0(arrayList5, 10));
                size4 = arrayList5.size();
                int i111 = iIntValue;
                while (i4 < size4) {
                    arrayList.add(((oqi) arrayList5.get(i4)).a);
                }
                mx6VarH1 = ayc.h0(arrayList);
                if (arrayList5.isEmpty()) {
                    size7 = arrayList5.size();
                    i8 = 0;
                    while (true) {
                        if (i8 < size7) {
                            Object obj15 = arrayList5.get(i8);
                            i8++;
                            mx6Var2 = mx6VarH1;
                            oqi oqiVar10 = (oqi) obj15;
                            j2 = j;
                            num = (Integer) map.get(oqiVar10.a);
                            int i112 = oqiVar10.m;
                            if (num == null) {
                            }
                            mx6VarH1 = mx6Var2;
                            j = j2;
                        } else {
                            j2 = j;
                            z3 = false;
                            mx6Var = mx6VarH1;
                        }
                    }
                } else {
                    j2 = j;
                    z3 = false;
                    mx6Var = mx6VarH1;
                }
                size5 = arrayList5.size();
                i5 = 0;
                do {
                    if (i5 < size5) {
                        Object obj16 = arrayList5.get(i5);
                        i5++;
                        r8 = ((oqi) obj16).k;
                    } else {
                        r8 = r28;
                    }
                    if (arrayList5.isEmpty()) {
                        size6 = arrayList5.size();
                        i6 = 0;
                        while (true) {
                            if (i6 < size6) {
                                obj = arrayList5.get(i6);
                                i6++;
                                i7 = size6;
                                if (((oqi) obj).l) {
                                    z4 = true;
                                } else {
                                    size6 = i7;
                                }
                            } else {
                                z4 = false;
                            }
                        }
                    } else {
                        z4 = false;
                    }
                    it5 = listN1.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            oqiVar2 = (oqi) it5.next();
                            it6 = vm9.C.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    next2 = it6.next();
                                    it7 = it5;
                                    if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                        it5 = it7;
                                    }
                                } else {
                                    it7 = it5;
                                    next2 = r28;
                                }
                            }
                            vm9Var = (vm9) next2;
                            if (vm9Var != null) {
                                r27 = vm9Var;
                            } else {
                                it5 = it7;
                            }
                        } else {
                            r27 = r28;
                        }
                    }
                    arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i111, j2, i3, mx6Var, z3, r8, z4, z2, r27));
                    r5 = r28;
                } while (r8 == 0);
                if (arrayList5.isEmpty()) {
                    size6 = arrayList5.size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size6) {
                            obj = arrayList5.get(i6);
                            i6++;
                            i7 = size6;
                            if (((oqi) obj).l) {
                                z4 = true;
                            } else {
                                size6 = i7;
                            }
                        } else {
                            z4 = false;
                        }
                    }
                } else {
                    z4 = false;
                }
                it5 = listN1.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        oqiVar2 = (oqi) it5.next();
                        it6 = vm9.C.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next2 = it6.next();
                                it7 = it5;
                                if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                    it5 = it7;
                                }
                            } else {
                                it7 = it5;
                                next2 = r28;
                            }
                        }
                        vm9Var = (vm9) next2;
                        if (vm9Var != null) {
                            r27 = vm9Var;
                        } else {
                            it5 = it7;
                        }
                    } else {
                        r27 = r28;
                    }
                }
                arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i111, j2, i3, mx6Var, z3, r8, z4, z2, r27));
                r5 = r28;
            } while (r7 == 0);
            size = arrayList5.size();
            i2 = 0;
            while (true) {
                if (i2 < size) {
                    Object obj17 = arrayList5.get(i2);
                    i2++;
                    list2 = listY1;
                    r0 = ((oqi) obj17).i;
                    if (r0 == 0) {
                        listY1 = list2;
                    }
                } else {
                    list2 = listY1;
                    r0 = r28;
                }
            }
            wv0VarValueOf = wv0.valueOf(oqiVar6.d);
            mx6VarH0 = ayc.h0(list2);
            r18 = r0;
            if (k3bVar != 0) {
                r1 = (Integer) k3bVar.q;
                r15 = (Integer) k3bVar.t;
            } else {
                ?? r10 = r28;
                r15 = r10;
                r1 = r10;
            }
            it3 = arrayList6.iterator();
            if (it3.hasNext()) {
                ValueOf = r28;
            } else {
                ym9Var = (ym9) it3.next();
                if (ym9Var.s.size() > 1) {
                    size2 = ym9Var.s.size();
                } else {
                    size2 = 0;
                }
                ValueOf = Integer.valueOf(size2);
                while (it3.hasNext()) {
                    ym9Var2 = (ym9) it3.next();
                    String str7 = str2;
                    if (ym9Var2.s.size() > 1) {
                        size3 = ym9Var2.s.size();
                    } else {
                        size3 = 0;
                    }
                    numValueOf = Integer.valueOf(size3);
                    if (ValueOf.compareTo(numValueOf) < 0) {
                        ValueOf = numValueOf;
                    }
                    str2 = str7;
                    ValueOf = ValueOf;
                }
            }
            str3 = str2;
            if (ValueOf != 0) {
                iIntValue = ValueOf.intValue();
            } else {
                iIntValue = 0;
            }
            if (arrayList6.isEmpty()) {
                size8 = arrayList6.size();
                i10 = 0;
                while (true) {
                    if (i10 < size8) {
                        obj2 = arrayList6.get(i10);
                        i10++;
                        if (!((ym9) obj2).s.isEmpty()) {
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                }
            } else {
                z2 = false;
            }
            j = oqiVar6.o;
            it4 = arrayList5.iterator();
            if (it4.hasNext()) {
                w46.b();
                return r28;
            }
            i3 = ((oqi) it4.next()).m;
            while (it4.hasNext()) {
                i9 = ((oqi) it4.next()).m;
                if (i3 < i9) {
                    i3 = i9;
                }
            }
            arrayList = new ArrayList(rl2.t0(arrayList5, 10));
            size4 = arrayList5.size();
            int i113 = iIntValue;
            while (i4 < size4) {
                arrayList.add(((oqi) arrayList5.get(i4)).a);
            }
            mx6VarH1 = ayc.h0(arrayList);
            if (arrayList5.isEmpty()) {
                size7 = arrayList5.size();
                i8 = 0;
                while (true) {
                    if (i8 < size7) {
                        Object obj18 = arrayList5.get(i8);
                        i8++;
                        mx6Var2 = mx6VarH1;
                        oqi oqiVar11 = (oqi) obj18;
                        j2 = j;
                        num = (Integer) map.get(oqiVar11.a);
                        int i114 = oqiVar11.m;
                        if (num == null) {
                        }
                        mx6VarH1 = mx6Var2;
                        j = j2;
                    } else {
                        j2 = j;
                        z3 = false;
                        mx6Var = mx6VarH1;
                    }
                }
            } else {
                j2 = j;
                z3 = false;
                mx6Var = mx6VarH1;
            }
            size5 = arrayList5.size();
            i5 = 0;
            do {
                if (i5 < size5) {
                    Object obj19 = arrayList5.get(i5);
                    i5++;
                    r8 = ((oqi) obj19).k;
                } else {
                    r8 = r28;
                }
                if (arrayList5.isEmpty()) {
                    size6 = arrayList5.size();
                    i6 = 0;
                    while (true) {
                        if (i6 < size6) {
                            obj = arrayList5.get(i6);
                            i6++;
                            i7 = size6;
                            if (((oqi) obj).l) {
                                z4 = true;
                            } else {
                                size6 = i7;
                            }
                        } else {
                            z4 = false;
                        }
                    }
                } else {
                    z4 = false;
                }
                it5 = listN1.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        oqiVar2 = (oqi) it5.next();
                        it6 = vm9.C.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next2 = it6.next();
                                it7 = it5;
                                if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                    it5 = it7;
                                }
                            } else {
                                it7 = it5;
                                next2 = r28;
                            }
                        }
                        vm9Var = (vm9) next2;
                        if (vm9Var != null) {
                            r27 = vm9Var;
                        } else {
                            it5 = it7;
                        }
                    } else {
                        r27 = r28;
                    }
                }
                arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i113, j2, i3, mx6Var, z3, r8, z4, z2, r27));
                r5 = r28;
            } while (r8 == 0);
            if (arrayList5.isEmpty()) {
                size6 = arrayList5.size();
                i6 = 0;
                while (true) {
                    if (i6 < size6) {
                        obj = arrayList5.get(i6);
                        i6++;
                        i7 = size6;
                        if (((oqi) obj).l) {
                            z4 = true;
                        } else {
                            size6 = i7;
                        }
                    } else {
                        z4 = false;
                    }
                }
            } else {
                z4 = false;
            }
            it5 = listN1.iterator();
            while (true) {
                if (it5.hasNext()) {
                    oqiVar2 = (oqi) it5.next();
                    it6 = vm9.C.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            next2 = it6.next();
                            it7 = it5;
                            if (!e77.i(((vm9) next2).name(), oqiVar2.r)) {
                                it5 = it7;
                            }
                        } else {
                            it7 = it5;
                            next2 = r28;
                        }
                    }
                    vm9Var = (vm9) next2;
                    if (vm9Var != null) {
                        r27 = vm9Var;
                    } else {
                        it5 = it7;
                    }
                } else {
                    r27 = r28;
                }
            }
            arrayList4.add(new yk0(str, i, z, str3, r7, r18, un9Var3, wv0VarValueOf, mx6VarH0, r1, r15, i113, j2, i3, mx6Var, z3, r8, z4, z2, r27));
            r5 = r28;
        }
        ?? r210 = r5;
        ArrayList arrayList8 = new ArrayList();
        for (un9 un9Var4 : a) {
            ArrayList arrayList9 = new ArrayList();
            int size14 = arrayList4.size();
            int i20 = 0;
            while (i20 < size14) {
                Object obj20 = arrayList4.get(i20);
                i20++;
                if (((yk0) obj20).g == un9Var4) {
                    arrayList9.add(obj20);
                }
            }
            List listN2 = ql2.n1(arrayList9, new c49((byte) 6));
            boolean zIsEmpty = listN2.isEmpty();
            ?? r11 = listN2;
            if (zIsEmpty) {
                r11 = r210;
            }
            ?? zk0Var = r11 != 0 ? new zk0(un9Var4, ayc.h0(r11)) : r210;
            if (zk0Var != 0) {
                arrayList8.add(zk0Var);
            }
        }
        return arrayList8;
    }

    public static final boolean d(uv4 uv4Var, dyg dygVar) {
        Long lQ;
        uv4Var.getClass();
        dygVar.getClass();
        Long l = uv4Var.b.f;
        if (l != null) {
            long jLongValue = l.longValue();
            ea8 ea8Var = dygVar.d;
            if (ea8Var != null && (lQ = dr4.q(ea8Var.toString())) != null && Math.abs(jLongValue - lQ.longValue()) <= 129600000) {
                return true;
            }
        }
        return false;
    }

    public static final boolean e(uv4 uv4Var, dyg dygVar) {
        uv4Var.getClass();
        dygVar.getClass();
        sv4 sv4Var = sv4.a;
        String str = uv4Var.b.e;
        String str2 = dygVar.c;
        if (str == null) {
            str = "";
        }
        List<String> listM1 = xcg.m1(str, new String[]{" / "}, 6);
        if (listM1.isEmpty()) {
            return false;
        }
        for (String str3 : listM1) {
            sv4 sv4Var2 = sv4.a;
            if (sv4.d(xcg.y1(str3).toString(), str2)) {
                return true;
            }
        }
        return false;
    }
}
