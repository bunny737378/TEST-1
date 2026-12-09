package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class kmg {
    public final utg a;
    public final ydi b;
    public final ih2 c;
    public final jq2 d;
    public final sc6 e;
    public final ate f;
    public final mv9 g;
    public final rud h;
    public final wu4 i;
    public final ok2 j;
    public final m45 k;
    public final ahd l;
    public final rza m;
    public final u68 n;
    public final kfa o;
    public final b76 p;
    public final o72 q;
    public final j4e r;
    public final ha7 s;
    public final w1j t;
    public final ef8 u;
    public final v4a v;

    public kmg(utg utgVar, ydi ydiVar, ih2 ih2Var, jq2 jq2Var, sc6 sc6Var, ate ateVar, mv9 mv9Var, rud rudVar, wu4 wu4Var, ok2 ok2Var, m45 m45Var, ahd ahdVar, rza rzaVar, u68 u68Var, kfa kfaVar, hi2 hi2Var, xw2 xw2Var, akd akdVar, xe8 xe8Var, b76 b76Var, hi2 hi2Var2, o72 o72Var, j4e j4eVar, ha7 ha7Var, w1j w1jVar) {
        utgVar.getClass();
        ydiVar.getClass();
        ih2Var.getClass();
        jq2Var.getClass();
        sc6Var.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        ok2Var.getClass();
        m45Var.getClass();
        ahdVar.getClass();
        rzaVar.getClass();
        u68Var.getClass();
        kfaVar.getClass();
        b76Var.getClass();
        o72Var.getClass();
        j4eVar.getClass();
        ha7Var.getClass();
        w1jVar.getClass();
        this.a = utgVar;
        this.b = ydiVar;
        this.c = ih2Var;
        this.d = jq2Var;
        this.e = sc6Var;
        this.f = ateVar;
        this.g = mv9Var;
        this.h = rudVar;
        this.i = wu4Var;
        this.j = ok2Var;
        this.k = m45Var;
        this.l = ahdVar;
        this.m = rzaVar;
        this.n = u68Var;
        this.o = kfaVar;
        this.p = b76Var;
        this.q = o72Var;
        this.r = j4eVar;
        this.s = ha7Var;
        this.t = w1jVar;
        this.u = new ef8("SyncManager");
        this.v = new v4a();
    }

    public static final List b(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vtg vtgVar = (vtg) obj;
            if (vtgVar.j() == wh9.t && !set.contains(vtgVar.b())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((vtg) obj2).b());
        }
        return ql2.y1(ql2.C1(arrayList2));
    }

    public static final List c(List list, Set set) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vtg vtgVar = (vtg) obj;
            if (vtgVar.j() == wh9.u && !set.contains(vtgVar.b())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((vtg) obj2).b());
        }
        return ql2.F0(arrayList2);
    }

    public static final boolean d(vtg vtgVar, Set set, Set set2, boolean z) {
        int iOrdinal = vtgVar.j().ordinal();
        if (iOrdinal == 0) {
            return set.contains(vtgVar.b());
        }
        if (iOrdinal != 1) {
            return set2.contains(vtgVar.b()) || z;
        }
        return set2.contains(vtgVar.b());
    }

    /* JADX WARN: Code duplicated, block: B:107:0x034e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0382 A[LOOP:7: B:114:0x0380->B:115:0x0382, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:120:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:123:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:128:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:132:0x0407  */
    /* JADX WARN: Code duplicated, block: B:134:0x040b  */
    /* JADX WARN: Code duplicated, block: B:136:0x040f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0412  */
    /* JADX WARN: Code duplicated, block: B:147:0x043c  */
    /* JADX WARN: Code duplicated, block: B:150:0x046d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0484  */
    /* JADX WARN: Code duplicated, block: B:156:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:158:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:159:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:161:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:169:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:171:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:173:0x0518  */
    /* JADX WARN: Code duplicated, block: B:175:0x0525  */
    /* JADX WARN: Code duplicated, block: B:178:0x053e A[LOOP:4: B:176:0x0538->B:178:0x053e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:180:0x055b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0578  */
    /* JADX WARN: Code duplicated, block: B:186:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:189:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:193:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:196:0x060e  */
    /* JADX WARN: Code duplicated, block: B:199:0x063c  */
    /* JADX WARN: Code duplicated, block: B:202:0x064f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0687  */
    /* JADX WARN: Code duplicated, block: B:209:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:215:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:222:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:? A[LOOP:0: B:187:0x05b3->B:224:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:? A[LOOP:1: B:200:0x0649->B:228:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:? A[LOOP:2: B:213:0x06da->B:232:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0706 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:? A[LOOP:3: B:207:0x06a2->B:236:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0293  */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0466, code lost:
    
        if (r7.v(r2, r4) != r15) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x04ad, code lost:
    
        if (r13.m(r0, r9) != r15) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x05a1, code lost:
    
        if (r8.f(r2, r7, r4) != r15) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0637, code lost:
    
        if (r8.c(r2, r7, r4) != r15) goto L198;
     */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.util.ArrayList, java.util.Set, rmg] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x0466 -> B:149:0x0468). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:154:0x04ad -> B:155:0x04af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x05a1 -> B:185:0x05a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:197:0x0637 -> B:198:0x0639). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.rmg r29, java.util.List r30, defpackage.fug r31, defpackage.la3 r32) {
        /*
            Method dump skipped, instruction units count: 1844
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.a(rmg, java.util.List, fug, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a0, code lost:
    
        if (r10.v(r11, r0, "Unauthorized - token expired") != r2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00df, code lost:
    
        if (r10.v(r12, r0, r11) == r2) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.la3 r11, defpackage.pbd r12, defpackage.vtg r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.e(la3, pbd, vtg, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(rmg rmgVar, List list, la3 la3Var) {
        vlg vlgVar;
        Iterator it;
        if (la3Var instanceof vlg) {
            vlgVar = (vlg) la3Var;
            int i = vlgVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                vlgVar.y = i - Integer.MIN_VALUE;
            } else {
                vlgVar = new vlg(this, la3Var);
            }
        } else {
            vlgVar = new vlg(this, la3Var);
        }
        Object obj = vlgVar.w;
        int i2 = vlgVar.y;
        if (i2 == 0) {
            d26.N(obj);
            this.u.b(rmgVar + ": account limit reached (420) — dropping " + list.size() + " item(s) from queue");
            ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                bjb.x(((vtg) it2.next()).g(), arrayList);
            }
            it = ql2.D0(arrayList, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = vlgVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            vlgVar.v = it;
            vlgVar.y = 1;
            Object objE = this.a.e(list2, vlgVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    public final Object g(rmg rmgVar, List list, ylg ylgVar) {
        ArrayList arrayList;
        Integer numValueOf;
        Double dP0;
        ArrayList arrayList2;
        Integer numValueOf2;
        Double dP1;
        rmg rmgVar2 = rmg.w;
        byte b = 25;
        final byte b2 = 9;
        int i = 10;
        ydi ydiVar = this.b;
        if (rmgVar == rmgVar2) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strN = ((vtg) it.next()).n();
                Long lI0 = strN != null ? edg.I0(10, strN) : null;
                if (lI0 != null) {
                    arrayList3.add(lI0);
                }
            }
            if (arrayList3.isEmpty()) {
                leg.X0(this.u.a, null, tb2.k(list.size(), "REMOVE_HISTORY_ENTRY: all ", " payloads failed to parse, skipping API call"), false);
                ds.r("All REMOVE_HISTORY_ENTRY payloads unparseable");
                return null;
            }
            final xnb xnbVar = new xnb(null, null, arrayList3, 15);
            bm2 bm2Var = ydiVar.a;
            return bm2Var.e(qo6.c, "sync/history/remove", new gt5() { // from class: udi
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    xnb xnbVar2 = xnbVar;
                    kad kadVar = (kad) obj;
                    switch (b3) {
                        case 0:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 1:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 2:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 3:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 4:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 5:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 6:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 7:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        case 8:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                        default:
                            kadVar.getClass();
                            kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar2));
                            break;
                    }
                    return woiVar;
                }
            }, new wdi(bm2Var, b), ylgVar);
        }
        list.getClass();
        rmgVar.getClass();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : list) {
            if (((vtg) obj).j() == wh9.t) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList4.get(i2);
            i2++;
            arrayList5.add(akd.s((vtg) obj2, rmgVar));
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : list) {
            if (((vtg) obj3).j() == wh9.u) {
                arrayList6.add(obj3);
            }
        }
        ArrayList arrayList7 = new ArrayList(rl2.t0(arrayList6, 10));
        int size2 = arrayList6.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj4 = arrayList6.get(i3);
            i3++;
            arrayList7.add(akd.s((vtg) obj4, rmgVar));
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : list) {
            if (((vtg) obj5).j() == wh9.v) {
                arrayList8.add(obj5);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size3 = arrayList8.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj6 = arrayList8.get(i4);
            i4++;
            String strB = ((vtg) obj6).b();
            Object objU = linkedHashMap.get(strB);
            if (objU == null) {
                objU = cg5.u(strB, linkedHashMap);
            }
            ((List) objU).add(obj6);
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj7 : list) {
            if (((vtg) obj7).j() == wh9.w) {
                arrayList9.add(obj7);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size4 = arrayList9.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj8 = arrayList9.get(i5);
            i5++;
            String strB2 = ((vtg) obj8).b();
            Object objU2 = linkedHashMap2.get(strB2);
            if (objU2 == null) {
                objU2 = cg5.u(strB2, linkedHashMap2);
            }
            ((List) objU2).add(obj8);
        }
        boolean zIsEmpty = linkedHashMap.isEmpty();
        rmg rmgVar3 = rmg.S;
        rmg rmgVar4 = rmg.u;
        rmg rmgVar5 = rmg.x;
        if (zIsEmpty) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List<vtg> list2 = (List) entry.getValue();
                vyh vyhVar = new vyh(ul8.c0(str));
                ArrayList arrayList10 = new ArrayList(rl2.t0(list2, i));
                for (vtg vtgVar : list2) {
                    Integer numQ = vtgVar.q();
                    int iIntValue = numQ != null ? numQ.intValue() : 0;
                    if (rmgVar == rmgVar5) {
                        String strN2 = vtgVar.n();
                        numValueOf = (strN2 == null || (dP0 = ddg.p0(strN2)) == null) ? null : Integer.valueOf((int) dP0.doubleValue());
                    } else {
                        numValueOf = null;
                    }
                    arrayList10.add(new pob(iIntValue, numValueOf, rmgVar == rmgVar5 ? vtgVar.o() : null, rmgVar == rmgVar4 ? vtgVar.r() : null, rmgVar == rmgVar3 ? vtgVar.i() : null, null, 32));
                }
                arrayList.add(new aob(null, null, null, null, null, vyhVar, arrayList10, 65247));
                i = 10;
            }
        }
        if (linkedHashMap2.isEmpty()) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(linkedHashMap2.size());
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                String str2 = (String) entry2.getKey();
                List list3 = (List) entry2.getValue();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj9 : list3) {
                    Integer numQ2 = ((vtg) obj9).q();
                    Integer numValueOf3 = Integer.valueOf(numQ2 != null ? numQ2.intValue() : 0);
                    Object objV = linkedHashMap3.get(numValueOf3);
                    if (objV == null) {
                        objV = cg5.v(linkedHashMap3, numValueOf3);
                    }
                    ((List) objV).add(obj9);
                }
                vyh vyhVar2 = new vyh(ul8.c0(str2));
                ArrayList arrayList11 = new ArrayList(linkedHashMap3.size());
                Iterator it2 = linkedHashMap3.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    int iIntValue2 = ((Number) entry3.getKey()).intValue();
                    List<vtg> list4 = (List) entry3.getValue();
                    ArrayList arrayList12 = arrayList;
                    ArrayList arrayList13 = new ArrayList(rl2.t0(list4, 10));
                    for (vtg vtgVar2 : list4) {
                        Integer numE = vtgVar2.e();
                        int iIntValue3 = numE != null ? numE.intValue() : 0;
                        if (rmgVar == rmgVar5) {
                            String strN3 = vtgVar2.n();
                            numValueOf2 = (strN3 == null || (dP1 = ddg.p0(strN3)) == null) ? null : Integer.valueOf((int) dP1.doubleValue());
                        } else {
                            it2 = it2;
                            ydiVar = ydiVar;
                            numValueOf2 = null;
                        }
                        arrayList13.add(new unb(iIntValue3, numValueOf2, rmgVar == rmgVar5 ? vtgVar2.o() : null, rmgVar == rmgVar4 ? vtgVar2.r() : null, rmgVar == rmgVar3 ? vtgVar2.i() : null));
                        it2 = it2;
                        ydiVar = ydiVar;
                    }
                    arrayList11.add(new pob(iIntValue2, null, null, null, null, arrayList13, 4062));
                    arrayList = arrayList12;
                }
                arrayList2.add(new aob(null, null, null, null, null, vyhVar2, arrayList11, 65247));
                arrayList = arrayList;
            }
        }
        ArrayList arrayList14 = arrayList;
        ydi ydiVar2 = ydiVar;
        mp4 mp4Var = mp4.q;
        ArrayList arrayListF1 = ql2.f1(arrayList7, arrayList14 != null ? arrayList14 : mp4Var);
        Iterable iterable = arrayList2;
        if (arrayList2 == null) {
            iterable = mp4Var;
        }
        ArrayList arrayListF2 = ql2.f1(arrayListF1, iterable);
        if (arrayList5.isEmpty()) {
            arrayList5 = null;
        }
        if (arrayListF2.isEmpty()) {
            arrayListF2 = null;
        }
        byte b3 = 16;
        final xnb xnbVar2 = new xnb(arrayList5, arrayListF2, null, 16);
        switch (rmgVar.ordinal()) {
            case 0:
                bm2 bm2Var2 = ydiVar2.a;
                final byte b4 = 4;
                return bm2Var2.e(qo6.c, "sync/watchlist", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b5 = b4;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b5) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new w9i(bm2Var2, b3), ylgVar);
            case 1:
                bm2 bm2Var3 = ydiVar2.a;
                final byte b5 = 6;
                return bm2Var3.e(qo6.c, "sync/watchlist/remove", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b6 = b5;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b6) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new wdi(bm2Var3, (byte) 26), ylgVar);
            case 2:
                bm2 bm2Var4 = ydiVar2.a;
                final byte b6 = 5;
                return bm2Var4.e(qo6.c, "sync/history", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b7) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new w9i(bm2Var4, (byte) 15), ylgVar);
            case 3:
                bm2 bm2Var5 = ydiVar2.a;
                final byte b7 = 9;
                return bm2Var5.e(qo6.c, "sync/history/remove", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b8 = b7;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b8) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new wdi(bm2Var5, (byte) 25), ylgVar);
            case 4:
            default:
                qp3.c();
                return null;
            case 5:
                bm2 bm2Var6 = ydiVar2.a;
                final byte b8 = 2;
                return bm2Var6.e(qo6.c, "sync/ratings", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b9 = b8;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b9) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new w9i(bm2Var6, (byte) 11), ylgVar);
            case 6:
                bm2 bm2Var7 = ydiVar2.a;
                final byte b9 = 8;
                return bm2Var7.e(qo6.c, "sync/ratings/remove", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b10 = b9;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b10) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new wdi(bm2Var7, (byte) 29), ylgVar);
            case 7:
            case 8:
            case 9:
            case 10:
                ds.r("Comment operations should be processed via processCommentOperation()");
                return null;
            case 11:
            case 12:
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
            case 14:
            case 15:
            case 16:
                ds.r("List operations should be processed via ListSyncProcessor");
                return null;
            case 17:
            case 18:
                ds.r("Hidden operations should be processed via processHiddenOperation()");
                return null;
            case 19:
            case 20:
            case 21:
                ds.r("Note operations should be processed via processNoteOperation()");
                return null;
            case 22:
            case 23:
            case 24:
            case 25:
                ds.r("List like and follow operations should be processed via ListSyncProcessor");
                return null;
            case 26:
                bm2 bm2Var8 = ydiVar2.a;
                final byte b10 = 1;
                return bm2Var8.e(qo6.c, "sync/collection", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b11 = b10;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b11) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new w9i(bm2Var8, (byte) 13), ylgVar);
            case 27:
                bm2 bm2Var9 = ydiVar2.a;
                final byte b11 = 3;
                return bm2Var9.e(qo6.c, "sync/collection/remove", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b12 = b11;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b12) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new wdi(bm2Var9, (byte) 23), ylgVar);
            case 28:
                bm2 bm2Var10 = ydiVar2.a;
                final byte b12 = 0;
                return bm2Var10.e(qo6.c, "sync/favorites", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b13 = b12;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b13) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new w9i(bm2Var10, (byte) 14), ylgVar);
            case 29:
                bm2 bm2Var11 = ydiVar2.a;
                final byte b13 = 7;
                return bm2Var11.e(qo6.c, "sync/favorites/remove", new gt5() { // from class: udi
                    @Override // defpackage.gt5
                    public final Object j(Object obj10) {
                        byte b14 = b13;
                        woi woiVar = woi.a;
                        xnb xnbVar3 = xnbVar2;
                        kad kadVar = (kad) obj10;
                        switch (b14) {
                            case 0:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 1:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 2:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 3:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 4:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 5:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 6:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 7:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            case 8:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                            default:
                                kadVar.getClass();
                                kadVar.h = edg.v0(kadVar.a.c(xnb.Companion.serializer(), xnbVar3));
                                break;
                        }
                        return woiVar;
                    }
                }, new wdi(bm2Var11, (byte) 24), ylgVar);
            case 30:
                ds.r("REORDER_FAVOURITES should be processed via ListSyncProcessor");
                return null;
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
                ds.r("Smart list and saved filter operations are processed by ListSyncProcessor");
                return null;
            case 37:
                ds.r("SCROBBLE_STOP should be processed via processScrobbleStopOperation()");
                return null;
            case 38:
                ds.r("UNTRACK_SHOW is a Simkl operation, processed by SimklPushProcessor");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r7.d(r10, r0) != r8) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.pbd r11, defpackage.vtg r12, defpackage.la3 r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.wlg
            if (r0 == 0) goto L13
            r0 = r13
            wlg r0 = (defpackage.wlg) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            wlg r0 = new wlg
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L40
            if (r1 == r5) goto L37
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            defpackage.d26.N(r13)
            return r13
        L2d:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r6
        L33:
            defpackage.d26.N(r13)
            goto L8f
        L37:
            rmg r10 = r0.w
            vtg r12 = r0.v
            defpackage.d26.N(r13)
            goto Lb8
        L40:
            defpackage.d26.N(r13)
            rmg r13 = r12.l()
            boolean r1 = r11.a()
            utg r7 = r10.a
            jc3 r8 = defpackage.jc3.q
            if (r1 != 0) goto La6
            int r1 = r11.a
            r9 = 204(0xcc, float:2.86E-43)
            if (r1 == r9) goto La6
            r9 = 404(0x194, float:5.66E-43)
            if (r1 != r9) goto L95
            java.lang.String r11 = r12.c()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r13)
            java.lang.String r13 = ": Note "
            r1.append(r13)
            r1.append(r11)
            java.lang.String r11 = " not found (404) - removing from queue"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            ef8 r10 = r10.u
            java.lang.String r10 = r10.a
            defpackage.leg.X0(r10, r6, r11, r2)
            long r10 = r12.g()
            r0.v = r6
            r0.w = r6
            r0.z = r4
            java.lang.Object r10 = r7.d(r10, r0)
            if (r10 == r8) goto Lb6
        L8f:
            y50 r10 = new y50
            r10.<init>(r5, r2)
            return r10
        L95:
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r0.v = r6
            r0.w = r6
            r0.z = r3
            java.lang.Object r10 = r10.e(r0, r11, r12, r13)
            if (r10 == r8) goto Lb6
            return r10
        La6:
            long r10 = r12.g()
            r0.v = r12
            r0.w = r13
            r0.z = r5
            java.lang.Object r10 = r7.d(r10, r0)
            if (r10 != r8) goto Lb7
        Lb6:
            return r8
        Lb7:
            r10 = r13
        Lb8:
            r12.getClass()
            java.util.Objects.toString(r10)
            y50 r10 = new y50
            r10.<init>(r5, r2)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.h(pbd, vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:37:0x00df  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0160  */
    /* JADX WARN: Code duplicated, block: B:59:0x0162  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v5, types: [ja3, rmg, vtg] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final Object i(pbd pbdVar, vtg vtgVar, boolean z, la3 la3Var) {
        xlg xlgVar;
        rmg rmgVarL;
        ?? r8;
        Object obj;
        boolean z2;
        rmg rmgVar;
        p2i p2iVar;
        boolean z3;
        String strN;
        Long lI0;
        Object objM0;
        Object obj2;
        vtg vtgVar2;
        rmg rmgVar2;
        String strN2;
        Long lI1;
        Object objM1;
        Object obj3;
        vtg vtgVar3 = vtgVar;
        if (la3Var instanceof xlg) {
            xlgVar = (xlg) la3Var;
            int i = xlgVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                xlgVar.B = i - Integer.MIN_VALUE;
            } else {
                xlgVar = new xlg(this, la3Var);
            }
        } else {
            xlgVar = new xlg(this, la3Var);
        }
        Object obj4 = xlgVar.z;
        int i2 = xlgVar.B;
        woi woiVar = woi.a;
        kfa kfaVar = this.o;
        ja3 ja3Var = null;
        Object obj5 = jc3.q;
        switch (i2) {
            case 0:
                d26.N(obj4);
                rmgVarL = vtgVar3.l();
                boolean zA = pbdVar.a();
                utg utgVar = this.a;
                if (zA) {
                    p2iVar = (p2i) pbdVar.d;
                    long jG = vtgVar3.g();
                    xlgVar.v = vtgVar3;
                    xlgVar.w = rmgVarL;
                    xlgVar.x = p2iVar;
                    xlgVar.y = z;
                    xlgVar.B = 1;
                    if (utgVar.d(jG, xlgVar) == obj5) {
                        return obj5;
                    }
                    z3 = z;
                    if (z3 && p2iVar != null) {
                        strN = vtgVar3.n();
                        if (strN != null) {
                            lI0 = edg.I0(10, strN);
                        } else {
                            lI0 = null;
                        }
                        if (lI0 != null) {
                            long jLongValue = lI0.longValue();
                            String strValueOf = String.valueOf(p2iVar.a());
                            xlgVar.v = vtgVar3;
                            xlgVar.w = rmgVarL;
                            xlgVar.x = null;
                            xlgVar.y = z3;
                            xlgVar.B = 2;
                            objM0 = leg.M0(xlgVar, new u41(strValueOf, jLongValue, ja3Var, (byte) 2), kfaVar.b.a, false, true);
                            if (objM0 != obj5) {
                                objM0 = woiVar;
                            }
                            if (objM0 == obj5) {
                                obj2 = objM0;
                            } else {
                                obj2 = woiVar;
                            }
                            if (obj2 != obj5) {
                                return obj5;
                            }
                            vtgVar2 = vtgVar3;
                            rmgVar2 = rmgVarL;
                            rmgVarL = rmgVar2;
                            vtgVar3 = vtgVar2;
                        }
                    }
                    wh9 wh9VarJ = vtgVar3.j();
                    Objects.toString(rmgVarL);
                    Objects.toString(wh9VarJ);
                    return new y50(1, 0);
                }
                r8 = 0;
                obj = obj5;
                int i3 = pbdVar.a;
                if (i3 != 404) {
                    if (i3 != 420) {
                        String strValueOf2 = String.valueOf(rmgVarL);
                        xlgVar.v = null;
                        xlgVar.w = null;
                        xlgVar.y = z;
                        xlgVar.B = 6;
                        Object objE = e(xlgVar, pbdVar, vtgVar3, strValueOf2);
                        return objE == obj ? obj : objE;
                    }
                    List listN = bn1.N(vtgVar3);
                    xlgVar.v = null;
                    xlgVar.w = null;
                    xlgVar.y = z;
                    xlgVar.B = 5;
                    if (f(rmgVarL, listN, xlgVar) == obj) {
                        return obj;
                    }
                    return new y50(0, 1);
                }
                leg.X0(this.u.a, null, rmgVarL + ": Not found (404) - removing from queue", false);
                long jG2 = vtgVar3.g();
                xlgVar.v = vtgVar3;
                xlgVar.w = rmgVarL;
                xlgVar.y = z;
                xlgVar.B = 3;
                if (utgVar.d(jG2, xlgVar) == obj) {
                    return obj;
                }
                z2 = z;
                rmgVar = rmgVarL;
                if (rmgVar == rmg.M && (strN2 = vtgVar3.n()) != null && (lI1 = edg.I0(10, strN2)) != null) {
                    long jLongValue2 = lI1.longValue();
                    xlgVar.v = r8;
                    xlgVar.w = r8;
                    xlgVar.y = z2;
                    xlgVar.B = 4;
                    objM1 = leg.M0(xlgVar, new w41(jLongValue2, r8, (byte) 11), kfaVar.b.a, false, true);
                    if (objM1 != obj) {
                        objM1 = woiVar;
                    }
                    if (objM1 == obj) {
                        obj3 = objM1;
                    } else {
                        obj3 = woiVar;
                    }
                    if (obj3 == obj) {
                        return obj;
                    }
                }
                return new y50(1, 0);
            case 1:
                z3 = xlgVar.y;
                p2iVar = xlgVar.x;
                rmg rmgVar3 = xlgVar.w;
                vtg vtgVar4 = xlgVar.v;
                d26.N(obj4);
                rmgVarL = rmgVar3;
                vtgVar3 = vtgVar4;
                if (z3) {
                    strN = vtgVar3.n();
                    if (strN != null) {
                        lI0 = edg.I0(10, strN);
                    } else {
                        lI0 = null;
                    }
                    if (lI0 != null) {
                        long jLongValue3 = lI0.longValue();
                        String strValueOf3 = String.valueOf(p2iVar.a());
                        xlgVar.v = vtgVar3;
                        xlgVar.w = rmgVarL;
                        xlgVar.x = null;
                        xlgVar.y = z3;
                        xlgVar.B = 2;
                        objM0 = leg.M0(xlgVar, new u41(strValueOf3, jLongValue3, ja3Var, (byte) 2), kfaVar.b.a, false, true);
                        if (objM0 != obj5) {
                            objM0 = woiVar;
                        }
                        if (objM0 == obj5) {
                            obj2 = objM0;
                        } else {
                            obj2 = woiVar;
                        }
                        if (obj2 != obj5) {
                            return obj5;
                        }
                        vtgVar2 = vtgVar3;
                        rmgVar2 = rmgVarL;
                        rmgVarL = rmgVar2;
                        vtgVar3 = vtgVar2;
                    }
                }
                wh9 wh9VarJ2 = vtgVar3.j();
                Objects.toString(rmgVarL);
                Objects.toString(wh9VarJ2);
                return new y50(1, 0);
            case 2:
                rmgVar2 = xlgVar.w;
                vtgVar2 = xlgVar.v;
                d26.N(obj4);
                rmgVarL = rmgVar2;
                vtgVar3 = vtgVar2;
                wh9 wh9VarJ3 = vtgVar3.j();
                Objects.toString(rmgVarL);
                Objects.toString(wh9VarJ3);
                return new y50(1, 0);
            case 3:
                z2 = xlgVar.y;
                rmgVar = xlgVar.w;
                vtgVar3 = xlgVar.v;
                d26.N(obj4);
                r8 = 0;
                obj = obj5;
                if (rmgVar == rmg.M) {
                    long jLongValue4 = lI1.longValue();
                    xlgVar.v = r8;
                    xlgVar.w = r8;
                    xlgVar.y = z2;
                    xlgVar.B = 4;
                    objM1 = leg.M0(xlgVar, new w41(jLongValue4, r8, (byte) 11), kfaVar.b.a, false, true);
                    if (objM1 != obj) {
                        objM1 = woiVar;
                    }
                    if (objM1 == obj) {
                        obj3 = objM1;
                    } else {
                        obj3 = woiVar;
                    }
                    if (obj3 == obj) {
                        return obj;
                    }
                }
                return new y50(1, 0);
            case 4:
                d26.N(obj4);
                return new y50(1, 0);
            case 5:
                d26.N(obj4);
                return new y50(0, 1);
            case 6:
                d26.N(obj4);
                return obj4;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x033d A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0341 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x037a A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x037e A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x03a0 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x03cb A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x03cf A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x041d A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0447 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x044b A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0456 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0472 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x047b  */
    /* JADX WARN: Code duplicated, block: B:140:0x04b5 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x04df A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x050f A[LOOP:7: B:149:0x0509->B:151:0x050f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x0534  */
    /* JADX WARN: Code duplicated, block: B:165:0x0556 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[LOOP:0: B:153:0x052e->B:167:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x04d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:1: B:138:0x04af->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:? A[LOOP:2: B:119:0x0417->B:175:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[LOOP:3: B:109:0x039a->B:179:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[LOOP:4: B:95:0x030c->B:183:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[LOOP:5: B:85:0x02af->B:187:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[LOOP:6: B:59:0x01b6->B:191:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0190 A[Catch: Exception -> 0x04e5, LOOP:8: B:53:0x018a->B:55:0x0190, LOOP_END, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a6 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01bc A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01e1 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ef A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x021b A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0239 A[Catch: Exception -> 0x04e5, PHI: r1 r2
      0x0239: PHI (r1v19 ??) = (r1v81 ??), (r1v28 ??) binds: [B:73:0x0237, B:38:0x011c] A[DONT_GENERATE, DONT_INLINE]
      0x0239: PHI (r2v14 ??) = (r2v59 ??), (r2v17 ??) binds: [B:73:0x0237, B:38:0x011c] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0245 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0261  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0275 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0279 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02b5 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02e0 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02e4 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0312 A[Catch: Exception -> 0x04e5, TryCatch #2 {Exception -> 0x04e5, blocks: (B:138:0x04af, B:140:0x04b5, B:143:0x04d5, B:132:0x0468, B:119:0x0417, B:121:0x041d, B:124:0x043d, B:109:0x039a, B:111:0x03a0, B:114:0x03c1, B:95:0x030c, B:97:0x0312, B:100:0x0333, B:85:0x02af, B:87:0x02b5, B:90:0x02d6, B:80:0x026b, B:74:0x0239, B:76:0x0245, B:59:0x01b6, B:61:0x01bc, B:64:0x01db, B:66:0x01e1, B:68:0x01ef, B:70:0x01f5, B:72:0x021e, B:71:0x021b, B:52:0x0173, B:53:0x018a, B:55:0x0190, B:56:0x01a2, B:58:0x01a6, B:82:0x0275, B:84:0x0279, B:92:0x02e0, B:94:0x02e4, B:102:0x033d, B:104:0x0341, B:106:0x037a, B:108:0x037e, B:116:0x03cb, B:118:0x03cf, B:126:0x0447, B:128:0x044b, B:130:0x0456, B:134:0x0472, B:137:0x047d, B:145:0x04df, B:146:0x04e4, B:50:0x0160), top: B:161:0x0160 }] */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0466, code lost:
    
        if (r0 != r13) goto L132;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x0341, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x037e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:118:0x03cf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0279, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x02e4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v34, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, rmg] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object, rmg] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object, rmg] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Enum, rmg] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32, types: [rmg] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41, types: [rmg] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50, types: [rmg] */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59, types: [rmg] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v67, types: [rmg] */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v80 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.lang.Object, kmg] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.rmg r24, java.util.List r25, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 1406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.j(rmg, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e9 A[Catch: Exception -> 0x023a, TRY_LEAVE, TryCatch #9 {Exception -> 0x023a, blocks: (B:99:0x01ce, B:101:0x01e9, B:97:0x01b8, B:107:0x01f8, B:113:0x0215), top: B:134:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:112:0x0214  */
    /* JADX WARN: Code duplicated, block: B:115:0x0228  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0272, code lost:
    
        if (r12.v(r2, r9, r0) == r13) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x013b, code lost:
    
        if (r0 != r13) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0183, code lost:
    
        if (r0 != r13) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0083: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:132), block:B:27:0x007f */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00ae: MOVE (r14 I:??[long, double]) = (r7 I:??[long, double]) (LINE:175), block:B:35:0x00a9 */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [ef8] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v3, types: [ef8] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [utg] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v4, types: [utg] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [long] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18, types: [long] */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23, types: [long] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3, types: [long] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [kmg] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ef8] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [vtg] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.vtg r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.k(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x022f: MOVE (r1 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]) (LINE:560), block:B:58:0x022e */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:186:0x04f3 -> B:372:0x0500). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x053e -> B:196:0x0540). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:287:0x076e -> B:288:0x0770). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 24961. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public final java.lang.Object l(defpackage.rmg r26, java.util.List r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 2496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.l(rmg, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ab, code lost:
    
        if (r0 != r11) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [rmg] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [rmg] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Object, rmg, vtg, y50] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Object, y50] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object, y50] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [kmg] */
    /* JADX WARN: Type inference failed for: r2v0, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v2, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v23, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v42, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v6, types: [vtg] */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v4, types: [utg] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v9, types: [utg] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Enum, java.lang.Object, rmg] */
    /* JADX WARN: Type inference failed for: r4v16, types: [rmg] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [rmg] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29, types: [rmg] */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(defpackage.vtg r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.m(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(n20 n20Var, la3 la3Var) throws Throwable {
        cmg cmgVar;
        n20 n20Var2;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof cmg) {
            cmgVar = (cmg) la3Var;
            int i = cmgVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmgVar.z = i - Integer.MIN_VALUE;
            } else {
                cmgVar = new cmg(this, la3Var);
            }
        } else {
            cmgVar = new cmg(this, la3Var);
        }
        Object objO = cmgVar.x;
        int i2 = cmgVar.z;
        Object obj = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objO);
                cmgVar.v = n20Var;
                v4a v4aVar3 = this.v;
                cmgVar.w = v4aVar3;
                cmgVar.z = 1;
                if (v4aVar3.c(cmgVar) != obj) {
                    n20Var2 = n20Var;
                    v4aVar = v4aVar3;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = cmgVar.w;
                try {
                    d26.N(objO);
                    gug gugVar = (gug) objO;
                    v4aVar2.g(null);
                    return gugVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4aVar = cmgVar.w;
            n20Var2 = cmgVar.v;
            d26.N(objO);
            cmgVar.v = null;
            cmgVar.w = v4aVar;
            cmgVar.z = 2;
            objO = o(n20Var2, cmgVar);
            if (objO != obj) {
                v4aVar2 = v4aVar;
                gug gugVar2 = (gug) objO;
                v4aVar2.g(null);
                return gugVar2;
            }
            return obj;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x01ca A[EDGE_INSN: B:159:0x01ca->B:59:0x01ca BREAK  A[LOOP:2: B:52:0x01a2->B:58:0x01c3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15, types: [j1d, java.lang.Throwable, java.util.List, m1d, n20] */
    /* JADX WARN: Type inference failed for: r10v20, types: [j1d, java.util.List, m1d, n20] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v49, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:120:0x0427 -> B:121:0x0432). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:54:0x01a6
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object o(defpackage.n20 r33, defpackage.la3 r34) {
        /*
            Method dump skipped, instruction units count: 1265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.o(n20, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bb -> B:39:0x00bf). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object p(defpackage.rmg r13, java.util.List r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.p(rmg, java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[Catch: Exception -> 0x018a, TryCatch #2 {Exception -> 0x018a, blocks: (B:64:0x0144, B:66:0x014c, B:70:0x0156, B:75:0x016b, B:27:0x005e, B:35:0x0079, B:40:0x008c, B:43:0x0094, B:46:0x009d, B:48:0x00a5, B:50:0x00b1, B:56:0x00c4, B:61:0x0121), top: B:96:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0094 A[Catch: Exception -> 0x018a, TryCatch #2 {Exception -> 0x018a, blocks: (B:64:0x0144, B:66:0x014c, B:70:0x0156, B:75:0x016b, B:27:0x005e, B:35:0x0079, B:40:0x008c, B:43:0x0094, B:46:0x009d, B:48:0x00a5, B:50:0x00b1, B:56:0x00c4, B:61:0x0121), top: B:96:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d A[Catch: Exception -> 0x018a, TryCatch #2 {Exception -> 0x018a, blocks: (B:64:0x0144, B:66:0x014c, B:70:0x0156, B:75:0x016b, B:27:0x005e, B:35:0x0079, B:40:0x008c, B:43:0x0094, B:46:0x009d, B:48:0x00a5, B:50:0x00b1, B:56:0x00c4, B:61:0x0121), top: B:96:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121 A[Catch: Exception -> 0x018a, TRY_ENTER, TryCatch #2 {Exception -> 0x018a, blocks: (B:64:0x0144, B:66:0x014c, B:70:0x0156, B:75:0x016b, B:27:0x005e, B:35:0x0079, B:40:0x008c, B:43:0x0094, B:46:0x009d, B:48:0x00a5, B:50:0x00b1, B:56:0x00c4, B:61:0x0121), top: B:96:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0143  */
    /* JADX WARN: Code duplicated, block: B:66:0x014c A[Catch: Exception -> 0x018a, TryCatch #2 {Exception -> 0x018a, blocks: (B:64:0x0144, B:66:0x014c, B:70:0x0156, B:75:0x016b, B:27:0x005e, B:35:0x0079, B:40:0x008c, B:43:0x0094, B:46:0x009d, B:48:0x00a5, B:50:0x00b1, B:56:0x00c4, B:61:0x0121), top: B:96:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:75:0x016b A[Catch: Exception -> 0x018a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x018a, blocks: (B:64:0x0144, B:66:0x014c, B:70:0x0156, B:75:0x016b, B:27:0x005e, B:35:0x0079, B:40:0x008c, B:43:0x0094, B:46:0x009d, B:48:0x00a5, B:50:0x00b1, B:56:0x00c4, B:61:0x0121), top: B:96:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:77:0x017e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a9, code lost:
    
        if (r11.v(r1, r9, r0) == r15) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [kmg] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [vtg] */
    /* JADX WARN: Type inference failed for: r3v12, types: [vtg] */
    /* JADX WARN: Type inference failed for: r3v14, types: [vtg] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [vtg] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(defpackage.vtg r17, defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmg.q(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object r(vtg vtgVar, la3 la3Var) {
        jmg jmgVar;
        int i;
        boolean z;
        Long lI0;
        if (la3Var instanceof jmg) {
            jmgVar = (jmg) la3Var;
            int i2 = jmgVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jmgVar.y = i2 - Integer.MIN_VALUE;
            } else {
                jmgVar = new jmg(this, la3Var);
            }
        } else {
            jmgVar = new jmg(this, la3Var);
        }
        jmg jmgVar2 = jmgVar;
        Object objH = jmgVar2.w;
        int i3 = jmgVar2.y;
        plg plgVar = plg.a;
        try {
            if (i3 == 0) {
                d26.N(objH);
                String strN = vtgVar.n();
                if (strN != null && (lI0 = edg.I0(10, strN)) != null) {
                    return new olg(lI0.longValue());
                }
                Long lF0 = s6e.f0(vtgVar.r());
                if (lF0 != null) {
                    long jLongValue = lF0.longValue();
                    if (vtgVar.j() == wh9.t) {
                        z = true;
                        i = 1;
                    } else {
                        i = 1;
                        z = false;
                    }
                    ydi ydiVar = this.b;
                    String str = z ? "movies" : "episodes";
                    o37 o37Var = o37.u;
                    long j = jLongValue * 60000;
                    String string = rn3.z(j).toString();
                    String string2 = rn3.z(j + 59999).toString();
                    jmgVar2.v = vtgVar;
                    jmgVar2.y = i;
                    objH = ydi.h(ydiVar, 0, 250, str, string, string2, "min", jmgVar2, 1);
                    jc3 jc3Var = jc3.q;
                    if (objH == jc3Var) {
                        return jc3Var;
                    }
                }
                return plgVar;
            }
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vtgVar = jmgVar2.v;
            d26.N(objH);
            pbd pbdVar = (pbd) objH;
            if (pbdVar.a == 429) {
                return new qlg(pbdVar);
            }
            if (pbdVar.a()) {
                List list = (List) pbdVar.d;
                if (list == null) {
                    list = mp4.q;
                }
                Long lG0 = s6e.g0(vtgVar, list);
                if (lG0 != null) {
                    return new olg(lG0.longValue());
                }
            }
            return plgVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.u.a, null, b3.l(vtgVar.g(), "Play lookup for queue row ", " failed: ", e2.getMessage()), false);
            return plgVar;
        }
    }
}
