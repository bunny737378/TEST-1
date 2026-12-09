package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class iqh {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;

    public iqh(iqh iqhVar) {
        ArrayList arrayList = (ArrayList) iqhVar.a;
        LinkedHashSet linkedHashSet = (LinkedHashSet) iqhVar.g;
        LinkedHashSet linkedHashSet2 = de4.u;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList2.add((jj1) de4.v.get((Class) it.next()));
        }
        this.a = arrayList2;
        this.f = new vm4((byte) 5);
        this.g = (ArrayList) iqhVar.e;
        ArrayList arrayList3 = (ArrayList) iqhVar.b;
        this.b = arrayList3;
        ArrayList arrayList4 = (ArrayList) iqhVar.c;
        this.c = arrayList4;
        ArrayList arrayList5 = (ArrayList) iqhVar.d;
        this.d = arrayList5;
        HashSet hashSet = (HashSet) iqhVar.f;
        this.e = hashSet;
        new v17(new qv4(arrayList3, arrayList4, arrayList5, hashSet, new hz3((byte) 0)));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:114:0x0432  */
    /* JADX WARN: Code duplicated, block: B:118:0x0458  */
    /* JADX WARN: Code duplicated, block: B:122:0x045b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0444 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x045d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0383 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x010f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0132  */
    /* JADX WARN: Code duplicated, block: B:33:0x0157  */
    /* JADX WARN: Code duplicated, block: B:36:0x0196  */
    /* JADX WARN: Code duplicated, block: B:39:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x01af  */
    /* JADX WARN: Code duplicated, block: B:43:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:51:0x0208  */
    /* JADX WARN: Code duplicated, block: B:53:0x021d  */
    /* JADX WARN: Code duplicated, block: B:56:0x022c  */
    /* JADX WARN: Code duplicated, block: B:59:0x023a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0255 A[LOOP:5: B:60:0x0253->B:61:0x0255, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0297  */
    /* JADX WARN: Code duplicated, block: B:67:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x02be  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x02db  */
    /* JADX WARN: Code duplicated, block: B:78:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x0311  */
    /* JADX WARN: Code duplicated, block: B:87:0x0329 A[LOOP:6: B:86:0x0327->B:87:0x0329, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:90:0x035e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0372  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x0421 -> B:111:0x0426). Please report as a decompilation issue!!! */
    public final Object a(boolean z, int i, gt5 gt5Var, la3 la3Var) {
        dfc dfcVar;
        boolean z2;
        gt5 gt5Var2;
        int i2;
        boolean zBooleanValue;
        Object objV;
        boolean z3;
        gt5 gt5Var3;
        boolean zBooleanValue2;
        Object objV2;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        w4c w4cVar;
        Object objV3;
        w4c w4cVar2;
        gt5 gt5Var4;
        boolean zBooleanValue3;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objM0;
        boolean z10;
        int i4;
        gt5 gt5Var5;
        boolean z11;
        boolean z12;
        boolean z13;
        List list;
        deb debVar;
        m9c m9cVar;
        i1g i1gVar;
        deb debVar2;
        int i5;
        boolean z14;
        boolean z15;
        w4c w4cVar3;
        boolean z16;
        gt5 gt5Var6;
        i1g i1gVar2;
        deb debVar3;
        ArrayList arrayList;
        boolean z17;
        Object obj;
        Object obj2;
        Object obj3;
        ArrayList arrayList2;
        int size;
        int i6;
        List listG;
        boolean z18;
        int i7;
        List list2;
        ArrayList arrayList3;
        boolean z19;
        dfc dfcVar2;
        w4c w4cVar4;
        boolean z20;
        int i8;
        boolean z21;
        ArrayList arrayList4;
        ArrayList arrayList5;
        wu4 wu4Var;
        ArrayList arrayList6;
        int size2;
        int i9;
        boolean z22;
        int i10;
        gt5 gt5Var7;
        i1g i1gVar3;
        m9c m9cVar2;
        deb debVar4;
        ArrayList arrayList7;
        p1f p1fVar;
        Map map;
        ArrayList arrayList8;
        int size3;
        int i11;
        Iterable iterableG;
        ArrayList arrayList9;
        ArrayList arrayList10;
        p1f p1fVar2;
        lv4 lv4Var;
        efc efcVar;
        List list3;
        w4c w4cVar5;
        boolean z23;
        Map map2;
        Iterator it;
        w4c w4cVar6;
        z0f z0fVar;
        lv4 lv4Var2;
        iqh iqhVar = this;
        l0f l0fVar = (l0f) iqhVar.a;
        if (la3Var instanceof dfc) {
            dfcVar = (dfc) la3Var;
            int i12 = dfcVar.N;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                dfcVar.N = i12 - Integer.MIN_VALUE;
            } else {
                dfcVar = new dfc(iqhVar, la3Var);
            }
        } else {
            dfcVar = new dfc(iqhVar, la3Var);
        }
        dfc dfcVar3 = dfcVar;
        Object objV4 = dfcVar3.L;
        int i13 = dfcVar3.N;
        Object obj4 = iqhVar.f;
        Object obj5 = jc3.q;
        switch (i13) {
            case 0:
                d26.N(objV4);
                oyc oycVar = l0fVar.d;
                dfcVar3.B = gt5Var;
                z2 = z;
                dfcVar3.v = z2;
                dfcVar3.z = i;
                dfcVar3.N = 1;
                objV4 = bf3.v(oycVar, dfcVar3);
                if (objV4 != obj5) {
                    gt5Var2 = gt5Var;
                    i2 = i;
                    zBooleanValue = ((Boolean) objV4).booleanValue();
                    oyc oycVar2 = l0fVar.b;
                    dfcVar3.B = gt5Var2;
                    dfcVar3.v = z2;
                    dfcVar3.z = i2;
                    dfcVar3.w = zBooleanValue;
                    dfcVar3.N = 2;
                    objV = bf3.v(oycVar2, dfcVar3);
                    if (objV != obj5) {
                        z3 = zBooleanValue;
                        objV4 = objV;
                        gt5Var3 = gt5Var2;
                        zBooleanValue2 = ((Boolean) objV4).booleanValue();
                        ph5 ph5Var = ((q6c) iqhVar.b).b;
                        dfcVar3.B = gt5Var3;
                        dfcVar3.v = z2;
                        dfcVar3.z = i2;
                        dfcVar3.w = z3;
                        dfcVar3.x = zBooleanValue2;
                        dfcVar3.N = 3;
                        objV2 = bf3.v(ph5Var, dfcVar3);
                        if (objV2 != obj5) {
                            boolean z24 = z3;
                            z4 = zBooleanValue2;
                            objV4 = objV2;
                            z5 = z2;
                            i3 = i2;
                            z6 = z24;
                            w4cVar = (w4c) objV4;
                            nj njVar = ((zj) iqhVar.c).b;
                            dfcVar3.B = gt5Var3;
                            dfcVar3.C = w4cVar;
                            dfcVar3.v = z5;
                            dfcVar3.z = i3;
                            dfcVar3.w = z6;
                            dfcVar3.x = z4;
                            dfcVar3.N = 4;
                            objV3 = bf3.v(njVar, dfcVar3);
                            if (objV3 != obj5) {
                                gt5 gt5Var8 = gt5Var3;
                                w4cVar2 = w4cVar;
                                objV4 = objV3;
                                gt5Var4 = gt5Var8;
                                zBooleanValue3 = ((Boolean) objV4).booleanValue();
                                gu3 gu3Var = gu3.a;
                                String strB = gu3.B();
                                ate ateVar = (ate) iqhVar.d;
                                dfcVar3.B = gt5Var4;
                                dfcVar3.C = w4cVar2;
                                dfcVar3.v = z5;
                                dfcVar3.z = i3;
                                dfcVar3.w = z6;
                                dfcVar3.x = z4;
                                dfcVar3.y = zBooleanValue3;
                                dfcVar3.N = 5;
                                z7 = z4;
                                z8 = z6;
                                z9 = z5;
                                objM0 = leg.M0(dfcVar3, new ek6(strB, z7, z9 ? 1 : 0, z8, null), ateVar.a, true, false);
                                if (objM0 != obj5) {
                                    z10 = zBooleanValue3;
                                    objV4 = objM0;
                                    i4 = i3;
                                    gt5Var5 = gt5Var4;
                                    z11 = z7;
                                    z12 = z9 ? 1 : 0;
                                    z13 = z8;
                                    list = (List) objV4;
                                    if (list.isEmpty()) {
                                        return mp4.q;
                                    }
                                    if (z12) {
                                        debVar = w4cVar2.A;
                                        m9cVar = w4cVar2.o;
                                        i1gVar = w4cVar2.p;
                                    } else {
                                        debVar = w4cVar2.x;
                                        m9cVar = w4cVar2.i;
                                        i1gVar = w4cVar2.j;
                                    }
                                    sc6 sc6Var = (sc6) iqhVar.e;
                                    vh9 vh9Var = wh9.Companion;
                                    dfcVar3.B = gt5Var5;
                                    dfcVar3.C = w4cVar2;
                                    dfcVar3.D = list;
                                    dfcVar3.E = debVar;
                                    dfcVar3.F = m9cVar;
                                    dfcVar3.G = i1gVar;
                                    dfcVar3.v = z12;
                                    dfcVar3.z = i4;
                                    dfcVar3.w = z13;
                                    dfcVar3.x = z11;
                                    dfcVar3.y = z10;
                                    debVar2 = debVar;
                                    dfcVar3.N = 6;
                                    objV4 = sc6Var.f(de6.u, dfcVar3);
                                    if (objV4 != obj5) {
                                        i5 = i4;
                                        z14 = z13;
                                        z15 = z11;
                                        w4cVar3 = w4cVar2;
                                        z16 = z12;
                                        gt5Var6 = gt5Var5;
                                        i1gVar2 = i1gVar;
                                        debVar3 = debVar2;
                                        Set setD1 = ql2.D1((Iterable) objV4);
                                        List list4 = list;
                                        arrayList = new ArrayList();
                                        for (Object obj6 : list4) {
                                            Object obj7 = obj4;
                                            Object obj8 = obj5;
                                            p1fVar = (p1f) obj6;
                                            boolean z25 = z10;
                                            if (debVar3.contains(p1fVar.a) || !setD1.contains(p1fVar.a)) {
                                                arrayList.add(obj6);
                                            }
                                            obj4 = obj7;
                                            obj5 = obj8;
                                            z10 = z25;
                                        }
                                        z17 = z10;
                                        obj = obj4;
                                        obj2 = obj5;
                                        if (m9cVar == m9c.v) {
                                            qba qbaVar = (qba) iqhVar.g;
                                            wu4Var = (wu4) obj;
                                            arrayList6 = new ArrayList(rl2.t0(arrayList, 10));
                                            size2 = arrayList.size();
                                            i9 = 0;
                                            while (i9 < size2) {
                                                Object obj9 = arrayList.get(i9);
                                                i9++;
                                                arrayList6.add(((p1f) obj9).a);
                                                wu4Var = wu4Var;
                                            }
                                            wu4 wu4Var2 = wu4Var;
                                            v4c v4cVar = w4cVar3.i0;
                                            dfcVar3.B = gt5Var6;
                                            dfcVar3.C = null;
                                            dfcVar3.D = null;
                                            dfcVar3.E = debVar3;
                                            dfcVar3.F = m9cVar;
                                            dfcVar3.G = i1gVar2;
                                            dfcVar3.H = arrayList;
                                            dfcVar3.v = z16;
                                            dfcVar3.z = i5;
                                            dfcVar3.w = z14;
                                            dfcVar3.x = z15;
                                            dfcVar3.y = z17;
                                            dfcVar3.N = 7;
                                            objV4 = qbaVar.a(wu4Var2, arrayList6, z15, v4cVar, dfcVar3);
                                            if (objV4 == obj2) {
                                                return obj2;
                                            }
                                            z22 = z17;
                                            i10 = i5;
                                            gt5Var7 = gt5Var6;
                                            i1gVar3 = i1gVar2;
                                            m9cVar2 = m9cVar;
                                            debVar4 = debVar3;
                                            arrayList7 = arrayList;
                                            map = (Map) objV4;
                                            arrayList8 = new ArrayList();
                                            size3 = arrayList7.size();
                                            i11 = 0;
                                            while (i11 < size3) {
                                                Object obj10 = arrayList7.get(i11);
                                                i11++;
                                                p1fVar2 = (p1f) obj10;
                                                lv4Var = (lv4) map.get(p1fVar2.a);
                                                if (lv4Var != null) {
                                                    efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                                                } else {
                                                    efcVar = null;
                                                }
                                                if (efcVar != null) {
                                                    arrayList8.add(efcVar);
                                                }
                                            }
                                            iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                                            if (!debVar4.isEmpty()) {
                                                arrayList9 = new ArrayList();
                                                arrayList10 = new ArrayList();
                                                for (Object obj11 : iterableG) {
                                                    if (debVar4.contains(((efc) obj11).a.a)) {
                                                        arrayList9.add(obj11);
                                                    } else {
                                                        arrayList10.add(obj11);
                                                    }
                                                }
                                                iterableG = ql2.f1(arrayList9, arrayList10);
                                            }
                                            return ql2.q1(iterableG, i10);
                                        }
                                        obj3 = obj2;
                                        w4c w4cVar7 = w4cVar3;
                                        arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                                        size = arrayList.size();
                                        i6 = 0;
                                        while (i6 < size) {
                                            Object obj12 = arrayList.get(i6);
                                            i6++;
                                            int i14 = size;
                                            p1f p1fVar3 = (p1f) obj12;
                                            arrayList2.add(new z0f(p1fVar3, (String) gt5Var6.j(p1fVar3)));
                                            size = i14;
                                            z15 = z15;
                                            z14 = z14;
                                        }
                                        boolean z26 = z14;
                                        boolean z27 = z15;
                                        listG = qsh.g(arrayList2, m9cVar, i1gVar2, z17);
                                        if (!debVar3.isEmpty()) {
                                            arrayList4 = new ArrayList();
                                            arrayList5 = new ArrayList();
                                            for (Object obj13 : listG) {
                                                if (debVar3.contains(((z0f) obj13).a.a)) {
                                                    arrayList4.add(obj13);
                                                } else {
                                                    arrayList5.add(obj13);
                                                }
                                            }
                                            listG = ql2.f1(arrayList4, arrayList5);
                                        }
                                        ArrayList arrayList11 = new ArrayList(i5);
                                        int i15 = i5;
                                        z18 = z17;
                                        i7 = i15;
                                        list2 = listG;
                                        arrayList3 = arrayList11;
                                        z19 = z16;
                                        dfcVar2 = dfcVar3;
                                        w4cVar4 = w4cVar7;
                                        z20 = z26;
                                        i8 = 0;
                                        z21 = z27;
                                        if (arrayList3.size() < i7 || i8 >= list2.size()) {
                                            return arrayList3;
                                        }
                                        List listSubList = list2.subList(i8, Math.min(i8 + 50, list2.size()));
                                        qba qbaVar2 = (qba) iqhVar.g;
                                        wu4 wu4Var3 = (wu4) obj;
                                        ArrayList arrayList12 = new ArrayList(rl2.t0(listSubList, 10));
                                        Iterator it2 = listSubList.iterator();
                                        while (it2.hasNext()) {
                                            arrayList12.add(((z0f) it2.next()).a.a);
                                        }
                                        v4c v4cVar2 = w4cVar4.i0;
                                        dfcVar2.B = null;
                                        dfcVar2.C = w4cVar4;
                                        dfcVar2.D = null;
                                        dfcVar2.E = null;
                                        dfcVar2.F = null;
                                        dfcVar2.G = null;
                                        dfcVar2.H = null;
                                        dfcVar2.I = list2;
                                        dfcVar2.J = arrayList3;
                                        dfcVar2.K = listSubList;
                                        dfcVar2.v = z19;
                                        dfcVar2.z = i7;
                                        dfcVar2.w = z20;
                                        dfcVar2.x = z21;
                                        dfcVar2.y = z18;
                                        dfcVar2.A = i8;
                                        dfcVar2.N = 8;
                                        Object objA = qbaVar2.a(wu4Var3, arrayList12, z21, v4cVar2, dfcVar2);
                                        if (objA == obj3) {
                                            return obj3;
                                        }
                                        w4c w4cVar8 = w4cVar4;
                                        list3 = listSubList;
                                        w4cVar5 = w4cVar8;
                                        z23 = z20;
                                        objV4 = objA;
                                        map2 = (Map) objV4;
                                        it = list3.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                z0fVar = (z0f) it.next();
                                                lv4Var2 = (lv4) map2.get(z0fVar.a.a);
                                                if (lv4Var2 != null) {
                                                    w4cVar6 = w4cVar5;
                                                    arrayList3.add(new efc(z0fVar.a, lv4Var2, z0fVar.b));
                                                    if (arrayList3.size() != i7) {
                                                        w4cVar5 = w4cVar6;
                                                    }
                                                }
                                            } else {
                                                w4cVar6 = w4cVar5;
                                            }
                                        }
                                        i8 += 50;
                                        iqhVar = this;
                                        w4cVar4 = w4cVar6;
                                        z20 = z23;
                                        if (arrayList3.size() < i7) {
                                        }
                                        return arrayList3;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj5;
            case 1:
                i2 = dfcVar3.z;
                z2 = dfcVar3.v;
                gt5Var2 = dfcVar3.B;
                d26.N(objV4);
                zBooleanValue = ((Boolean) objV4).booleanValue();
                oyc oycVar3 = l0fVar.b;
                dfcVar3.B = gt5Var2;
                dfcVar3.v = z2;
                dfcVar3.z = i2;
                dfcVar3.w = zBooleanValue;
                dfcVar3.N = 2;
                objV = bf3.v(oycVar3, dfcVar3);
                if (objV != obj5) {
                    z3 = zBooleanValue;
                    objV4 = objV;
                    gt5Var3 = gt5Var2;
                    zBooleanValue2 = ((Boolean) objV4).booleanValue();
                    ph5 ph5Var2 = ((q6c) iqhVar.b).b;
                    dfcVar3.B = gt5Var3;
                    dfcVar3.v = z2;
                    dfcVar3.z = i2;
                    dfcVar3.w = z3;
                    dfcVar3.x = zBooleanValue2;
                    dfcVar3.N = 3;
                    objV2 = bf3.v(ph5Var2, dfcVar3);
                    if (objV2 != obj5) {
                        boolean z28 = z3;
                        z4 = zBooleanValue2;
                        objV4 = objV2;
                        z5 = z2;
                        i3 = i2;
                        z6 = z28;
                        w4cVar = (w4c) objV4;
                        nj njVar2 = ((zj) iqhVar.c).b;
                        dfcVar3.B = gt5Var3;
                        dfcVar3.C = w4cVar;
                        dfcVar3.v = z5;
                        dfcVar3.z = i3;
                        dfcVar3.w = z6;
                        dfcVar3.x = z4;
                        dfcVar3.N = 4;
                        objV3 = bf3.v(njVar2, dfcVar3);
                        if (objV3 != obj5) {
                            gt5 gt5Var9 = gt5Var3;
                            w4cVar2 = w4cVar;
                            objV4 = objV3;
                            gt5Var4 = gt5Var9;
                            zBooleanValue3 = ((Boolean) objV4).booleanValue();
                            gu3 gu3Var2 = gu3.a;
                            String strB2 = gu3.B();
                            ate ateVar2 = (ate) iqhVar.d;
                            dfcVar3.B = gt5Var4;
                            dfcVar3.C = w4cVar2;
                            dfcVar3.v = z5;
                            dfcVar3.z = i3;
                            dfcVar3.w = z6;
                            dfcVar3.x = z4;
                            dfcVar3.y = zBooleanValue3;
                            dfcVar3.N = 5;
                            z7 = z4;
                            z8 = z6;
                            z9 = z5;
                            objM0 = leg.M0(dfcVar3, new ek6(strB2, z7, z9 ? 1 : 0, z8, null), ateVar2.a, true, false);
                            if (objM0 != obj5) {
                                z10 = zBooleanValue3;
                                objV4 = objM0;
                                i4 = i3;
                                gt5Var5 = gt5Var4;
                                z11 = z7;
                                z12 = z9 ? 1 : 0;
                                z13 = z8;
                                list = (List) objV4;
                                if (list.isEmpty()) {
                                    return mp4.q;
                                }
                                if (z12) {
                                    debVar = w4cVar2.A;
                                    m9cVar = w4cVar2.o;
                                    i1gVar = w4cVar2.p;
                                } else {
                                    debVar = w4cVar2.x;
                                    m9cVar = w4cVar2.i;
                                    i1gVar = w4cVar2.j;
                                }
                                sc6 sc6Var2 = (sc6) iqhVar.e;
                                vh9 vh9Var2 = wh9.Companion;
                                dfcVar3.B = gt5Var5;
                                dfcVar3.C = w4cVar2;
                                dfcVar3.D = list;
                                dfcVar3.E = debVar;
                                dfcVar3.F = m9cVar;
                                dfcVar3.G = i1gVar;
                                dfcVar3.v = z12;
                                dfcVar3.z = i4;
                                dfcVar3.w = z13;
                                dfcVar3.x = z11;
                                dfcVar3.y = z10;
                                debVar2 = debVar;
                                dfcVar3.N = 6;
                                objV4 = sc6Var2.f(de6.u, dfcVar3);
                                if (objV4 != obj5) {
                                    i5 = i4;
                                    z14 = z13;
                                    z15 = z11;
                                    w4cVar3 = w4cVar2;
                                    z16 = z12;
                                    gt5Var6 = gt5Var5;
                                    i1gVar2 = i1gVar;
                                    debVar3 = debVar2;
                                    Set setD2 = ql2.D1((Iterable) objV4);
                                    List list5 = list;
                                    arrayList = new ArrayList();
                                    while (r17.hasNext()) {
                                        Object obj14 = obj4;
                                        Object obj15 = obj5;
                                        p1fVar = (p1f) obj6;
                                        boolean z29 = z10;
                                        if (debVar3.contains(p1fVar.a)) {
                                            arrayList.add(obj6);
                                        } else {
                                            arrayList.add(obj6);
                                        }
                                        obj4 = obj14;
                                        obj5 = obj15;
                                        z10 = z29;
                                    }
                                    z17 = z10;
                                    obj = obj4;
                                    obj2 = obj5;
                                    if (m9cVar == m9c.v) {
                                        obj3 = obj2;
                                        w4c w4cVar9 = w4cVar3;
                                        arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                                        size = arrayList.size();
                                        i6 = 0;
                                        while (i6 < size) {
                                            Object obj16 = arrayList.get(i6);
                                            i6++;
                                            int i16 = size;
                                            p1f p1fVar4 = (p1f) obj16;
                                            arrayList2.add(new z0f(p1fVar4, (String) gt5Var6.j(p1fVar4)));
                                            size = i16;
                                            z15 = z15;
                                            z14 = z14;
                                        }
                                        boolean z210 = z14;
                                        boolean z211 = z15;
                                        listG = qsh.g(arrayList2, m9cVar, i1gVar2, z17);
                                        if (!debVar3.isEmpty()) {
                                            arrayList4 = new ArrayList();
                                            arrayList5 = new ArrayList();
                                            while (r1.hasNext()) {
                                                if (debVar3.contains(((z0f) obj13).a.a)) {
                                                    arrayList4.add(obj13);
                                                } else {
                                                    arrayList5.add(obj13);
                                                }
                                            }
                                            listG = ql2.f1(arrayList4, arrayList5);
                                        }
                                        ArrayList arrayList13 = new ArrayList(i5);
                                        int i17 = i5;
                                        z18 = z17;
                                        i7 = i17;
                                        list2 = listG;
                                        arrayList3 = arrayList13;
                                        z19 = z16;
                                        dfcVar2 = dfcVar3;
                                        w4cVar4 = w4cVar9;
                                        z20 = z210;
                                        i8 = 0;
                                        z21 = z211;
                                        if (arrayList3.size() < i7) {
                                            break;
                                        }
                                        return arrayList3;
                                    }
                                    qba qbaVar3 = (qba) iqhVar.g;
                                    wu4Var = (wu4) obj;
                                    arrayList6 = new ArrayList(rl2.t0(arrayList, 10));
                                    size2 = arrayList.size();
                                    i9 = 0;
                                    while (i9 < size2) {
                                        Object obj17 = arrayList.get(i9);
                                        i9++;
                                        arrayList6.add(((p1f) obj17).a);
                                        wu4Var = wu4Var;
                                    }
                                    wu4 wu4Var4 = wu4Var;
                                    v4c v4cVar3 = w4cVar3.i0;
                                    dfcVar3.B = gt5Var6;
                                    dfcVar3.C = null;
                                    dfcVar3.D = null;
                                    dfcVar3.E = debVar3;
                                    dfcVar3.F = m9cVar;
                                    dfcVar3.G = i1gVar2;
                                    dfcVar3.H = arrayList;
                                    dfcVar3.v = z16;
                                    dfcVar3.z = i5;
                                    dfcVar3.w = z14;
                                    dfcVar3.x = z15;
                                    dfcVar3.y = z17;
                                    dfcVar3.N = 7;
                                    objV4 = qbaVar3.a(wu4Var4, arrayList6, z15, v4cVar3, dfcVar3);
                                    if (objV4 == obj2) {
                                        return obj2;
                                    }
                                    z22 = z17;
                                    i10 = i5;
                                    gt5Var7 = gt5Var6;
                                    i1gVar3 = i1gVar2;
                                    m9cVar2 = m9cVar;
                                    debVar4 = debVar3;
                                    arrayList7 = arrayList;
                                    map = (Map) objV4;
                                    arrayList8 = new ArrayList();
                                    size3 = arrayList7.size();
                                    i11 = 0;
                                    while (i11 < size3) {
                                        Object obj18 = arrayList7.get(i11);
                                        i11++;
                                        p1fVar2 = (p1f) obj18;
                                        lv4Var = (lv4) map.get(p1fVar2.a);
                                        if (lv4Var != null) {
                                            efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                                        } else {
                                            efcVar = null;
                                        }
                                        if (efcVar != null) {
                                            arrayList8.add(efcVar);
                                        }
                                    }
                                    iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                                    if (!debVar4.isEmpty()) {
                                        arrayList9 = new ArrayList();
                                        arrayList10 = new ArrayList();
                                        while (r0.hasNext()) {
                                            if (debVar4.contains(((efc) obj11).a.a)) {
                                                arrayList9.add(obj11);
                                            } else {
                                                arrayList10.add(obj11);
                                            }
                                        }
                                        iterableG = ql2.f1(arrayList9, arrayList10);
                                    }
                                    return ql2.q1(iterableG, i10);
                                }
                            }
                        }
                    }
                }
                return obj5;
            case 2:
                z3 = dfcVar3.w;
                i2 = dfcVar3.z;
                z2 = dfcVar3.v;
                gt5Var2 = dfcVar3.B;
                d26.N(objV4);
                gt5Var3 = gt5Var2;
                zBooleanValue2 = ((Boolean) objV4).booleanValue();
                ph5 ph5Var3 = ((q6c) iqhVar.b).b;
                dfcVar3.B = gt5Var3;
                dfcVar3.v = z2;
                dfcVar3.z = i2;
                dfcVar3.w = z3;
                dfcVar3.x = zBooleanValue2;
                dfcVar3.N = 3;
                objV2 = bf3.v(ph5Var3, dfcVar3);
                if (objV2 != obj5) {
                    boolean z212 = z3;
                    z4 = zBooleanValue2;
                    objV4 = objV2;
                    z5 = z2;
                    i3 = i2;
                    z6 = z212;
                    w4cVar = (w4c) objV4;
                    nj njVar3 = ((zj) iqhVar.c).b;
                    dfcVar3.B = gt5Var3;
                    dfcVar3.C = w4cVar;
                    dfcVar3.v = z5;
                    dfcVar3.z = i3;
                    dfcVar3.w = z6;
                    dfcVar3.x = z4;
                    dfcVar3.N = 4;
                    objV3 = bf3.v(njVar3, dfcVar3);
                    if (objV3 != obj5) {
                        gt5 gt5Var10 = gt5Var3;
                        w4cVar2 = w4cVar;
                        objV4 = objV3;
                        gt5Var4 = gt5Var10;
                        zBooleanValue3 = ((Boolean) objV4).booleanValue();
                        gu3 gu3Var3 = gu3.a;
                        String strB3 = gu3.B();
                        ate ateVar3 = (ate) iqhVar.d;
                        dfcVar3.B = gt5Var4;
                        dfcVar3.C = w4cVar2;
                        dfcVar3.v = z5;
                        dfcVar3.z = i3;
                        dfcVar3.w = z6;
                        dfcVar3.x = z4;
                        dfcVar3.y = zBooleanValue3;
                        dfcVar3.N = 5;
                        z7 = z4;
                        z8 = z6;
                        z9 = z5;
                        objM0 = leg.M0(dfcVar3, new ek6(strB3, z7, z9 ? 1 : 0, z8, null), ateVar3.a, true, false);
                        if (objM0 != obj5) {
                            z10 = zBooleanValue3;
                            objV4 = objM0;
                            i4 = i3;
                            gt5Var5 = gt5Var4;
                            z11 = z7;
                            z12 = z9 ? 1 : 0;
                            z13 = z8;
                            list = (List) objV4;
                            if (list.isEmpty()) {
                                return mp4.q;
                            }
                            if (z12) {
                                debVar = w4cVar2.A;
                                m9cVar = w4cVar2.o;
                                i1gVar = w4cVar2.p;
                            } else {
                                debVar = w4cVar2.x;
                                m9cVar = w4cVar2.i;
                                i1gVar = w4cVar2.j;
                            }
                            sc6 sc6Var3 = (sc6) iqhVar.e;
                            vh9 vh9Var3 = wh9.Companion;
                            dfcVar3.B = gt5Var5;
                            dfcVar3.C = w4cVar2;
                            dfcVar3.D = list;
                            dfcVar3.E = debVar;
                            dfcVar3.F = m9cVar;
                            dfcVar3.G = i1gVar;
                            dfcVar3.v = z12;
                            dfcVar3.z = i4;
                            dfcVar3.w = z13;
                            dfcVar3.x = z11;
                            dfcVar3.y = z10;
                            debVar2 = debVar;
                            dfcVar3.N = 6;
                            objV4 = sc6Var3.f(de6.u, dfcVar3);
                            if (objV4 != obj5) {
                                i5 = i4;
                                z14 = z13;
                                z15 = z11;
                                w4cVar3 = w4cVar2;
                                z16 = z12;
                                gt5Var6 = gt5Var5;
                                i1gVar2 = i1gVar;
                                debVar3 = debVar2;
                                Set setD3 = ql2.D1((Iterable) objV4);
                                List list6 = list;
                                arrayList = new ArrayList();
                                while (r17.hasNext()) {
                                    Object obj19 = obj4;
                                    Object obj110 = obj5;
                                    p1fVar = (p1f) obj6;
                                    boolean z213 = z10;
                                    if (debVar3.contains(p1fVar.a)) {
                                        arrayList.add(obj6);
                                    } else {
                                        arrayList.add(obj6);
                                    }
                                    obj4 = obj19;
                                    obj5 = obj110;
                                    z10 = z213;
                                }
                                z17 = z10;
                                obj = obj4;
                                obj2 = obj5;
                                if (m9cVar == m9c.v) {
                                    obj3 = obj2;
                                    w4c w4cVar10 = w4cVar3;
                                    arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                                    size = arrayList.size();
                                    i6 = 0;
                                    while (i6 < size) {
                                        Object obj111 = arrayList.get(i6);
                                        i6++;
                                        int i18 = size;
                                        p1f p1fVar5 = (p1f) obj111;
                                        arrayList2.add(new z0f(p1fVar5, (String) gt5Var6.j(p1fVar5)));
                                        size = i18;
                                        z15 = z15;
                                        z14 = z14;
                                    }
                                    boolean z214 = z14;
                                    boolean z215 = z15;
                                    listG = qsh.g(arrayList2, m9cVar, i1gVar2, z17);
                                    if (!debVar3.isEmpty()) {
                                        arrayList4 = new ArrayList();
                                        arrayList5 = new ArrayList();
                                        while (r1.hasNext()) {
                                            if (debVar3.contains(((z0f) obj13).a.a)) {
                                                arrayList4.add(obj13);
                                            } else {
                                                arrayList5.add(obj13);
                                            }
                                        }
                                        listG = ql2.f1(arrayList4, arrayList5);
                                    }
                                    ArrayList arrayList14 = new ArrayList(i5);
                                    int i19 = i5;
                                    z18 = z17;
                                    i7 = i19;
                                    list2 = listG;
                                    arrayList3 = arrayList14;
                                    z19 = z16;
                                    dfcVar2 = dfcVar3;
                                    w4cVar4 = w4cVar10;
                                    z20 = z214;
                                    i8 = 0;
                                    z21 = z215;
                                    if (arrayList3.size() < i7) {
                                        break;
                                    }
                                    return arrayList3;
                                }
                                qba qbaVar4 = (qba) iqhVar.g;
                                wu4Var = (wu4) obj;
                                arrayList6 = new ArrayList(rl2.t0(arrayList, 10));
                                size2 = arrayList.size();
                                i9 = 0;
                                while (i9 < size2) {
                                    Object obj112 = arrayList.get(i9);
                                    i9++;
                                    arrayList6.add(((p1f) obj112).a);
                                    wu4Var = wu4Var;
                                }
                                wu4 wu4Var5 = wu4Var;
                                v4c v4cVar4 = w4cVar3.i0;
                                dfcVar3.B = gt5Var6;
                                dfcVar3.C = null;
                                dfcVar3.D = null;
                                dfcVar3.E = debVar3;
                                dfcVar3.F = m9cVar;
                                dfcVar3.G = i1gVar2;
                                dfcVar3.H = arrayList;
                                dfcVar3.v = z16;
                                dfcVar3.z = i5;
                                dfcVar3.w = z14;
                                dfcVar3.x = z15;
                                dfcVar3.y = z17;
                                dfcVar3.N = 7;
                                objV4 = qbaVar4.a(wu4Var5, arrayList6, z15, v4cVar4, dfcVar3);
                                if (objV4 == obj2) {
                                    return obj2;
                                }
                                z22 = z17;
                                i10 = i5;
                                gt5Var7 = gt5Var6;
                                i1gVar3 = i1gVar2;
                                m9cVar2 = m9cVar;
                                debVar4 = debVar3;
                                arrayList7 = arrayList;
                                map = (Map) objV4;
                                arrayList8 = new ArrayList();
                                size3 = arrayList7.size();
                                i11 = 0;
                                while (i11 < size3) {
                                    Object obj113 = arrayList7.get(i11);
                                    i11++;
                                    p1fVar2 = (p1f) obj113;
                                    lv4Var = (lv4) map.get(p1fVar2.a);
                                    if (lv4Var != null) {
                                        efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                                    } else {
                                        efcVar = null;
                                    }
                                    if (efcVar != null) {
                                        arrayList8.add(efcVar);
                                    }
                                }
                                iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                                if (!debVar4.isEmpty()) {
                                    arrayList9 = new ArrayList();
                                    arrayList10 = new ArrayList();
                                    while (r0.hasNext()) {
                                        if (debVar4.contains(((efc) obj11).a.a)) {
                                            arrayList9.add(obj11);
                                        } else {
                                            arrayList10.add(obj11);
                                        }
                                    }
                                    iterableG = ql2.f1(arrayList9, arrayList10);
                                }
                                return ql2.q1(iterableG, i10);
                            }
                        }
                    }
                }
                return obj5;
            case 3:
                z4 = dfcVar3.x;
                z6 = dfcVar3.w;
                i3 = dfcVar3.z;
                z5 = dfcVar3.v;
                gt5Var3 = dfcVar3.B;
                d26.N(objV4);
                w4cVar = (w4c) objV4;
                nj njVar4 = ((zj) iqhVar.c).b;
                dfcVar3.B = gt5Var3;
                dfcVar3.C = w4cVar;
                dfcVar3.v = z5;
                dfcVar3.z = i3;
                dfcVar3.w = z6;
                dfcVar3.x = z4;
                dfcVar3.N = 4;
                objV3 = bf3.v(njVar4, dfcVar3);
                if (objV3 != obj5) {
                    gt5 gt5Var11 = gt5Var3;
                    w4cVar2 = w4cVar;
                    objV4 = objV3;
                    gt5Var4 = gt5Var11;
                    zBooleanValue3 = ((Boolean) objV4).booleanValue();
                    gu3 gu3Var4 = gu3.a;
                    String strB4 = gu3.B();
                    ate ateVar4 = (ate) iqhVar.d;
                    dfcVar3.B = gt5Var4;
                    dfcVar3.C = w4cVar2;
                    dfcVar3.v = z5;
                    dfcVar3.z = i3;
                    dfcVar3.w = z6;
                    dfcVar3.x = z4;
                    dfcVar3.y = zBooleanValue3;
                    dfcVar3.N = 5;
                    z7 = z4;
                    z8 = z6;
                    z9 = z5;
                    objM0 = leg.M0(dfcVar3, new ek6(strB4, z7, z9 ? 1 : 0, z8, null), ateVar4.a, true, false);
                    if (objM0 != obj5) {
                        z10 = zBooleanValue3;
                        objV4 = objM0;
                        i4 = i3;
                        gt5Var5 = gt5Var4;
                        z11 = z7;
                        z12 = z9 ? 1 : 0;
                        z13 = z8;
                        list = (List) objV4;
                        if (list.isEmpty()) {
                            return mp4.q;
                        }
                        if (z12) {
                            debVar = w4cVar2.A;
                            m9cVar = w4cVar2.o;
                            i1gVar = w4cVar2.p;
                        } else {
                            debVar = w4cVar2.x;
                            m9cVar = w4cVar2.i;
                            i1gVar = w4cVar2.j;
                        }
                        sc6 sc6Var4 = (sc6) iqhVar.e;
                        vh9 vh9Var4 = wh9.Companion;
                        dfcVar3.B = gt5Var5;
                        dfcVar3.C = w4cVar2;
                        dfcVar3.D = list;
                        dfcVar3.E = debVar;
                        dfcVar3.F = m9cVar;
                        dfcVar3.G = i1gVar;
                        dfcVar3.v = z12;
                        dfcVar3.z = i4;
                        dfcVar3.w = z13;
                        dfcVar3.x = z11;
                        dfcVar3.y = z10;
                        debVar2 = debVar;
                        dfcVar3.N = 6;
                        objV4 = sc6Var4.f(de6.u, dfcVar3);
                        if (objV4 != obj5) {
                            i5 = i4;
                            z14 = z13;
                            z15 = z11;
                            w4cVar3 = w4cVar2;
                            z16 = z12;
                            gt5Var6 = gt5Var5;
                            i1gVar2 = i1gVar;
                            debVar3 = debVar2;
                            Set setD4 = ql2.D1((Iterable) objV4);
                            List list7 = list;
                            arrayList = new ArrayList();
                            while (r17.hasNext()) {
                                Object obj114 = obj4;
                                Object obj115 = obj5;
                                p1fVar = (p1f) obj6;
                                boolean z216 = z10;
                                if (debVar3.contains(p1fVar.a)) {
                                    arrayList.add(obj6);
                                } else {
                                    arrayList.add(obj6);
                                }
                                obj4 = obj114;
                                obj5 = obj115;
                                z10 = z216;
                            }
                            z17 = z10;
                            obj = obj4;
                            obj2 = obj5;
                            if (m9cVar == m9c.v) {
                                obj3 = obj2;
                                w4c w4cVar11 = w4cVar3;
                                arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                                size = arrayList.size();
                                i6 = 0;
                                while (i6 < size) {
                                    Object obj116 = arrayList.get(i6);
                                    i6++;
                                    int i110 = size;
                                    p1f p1fVar6 = (p1f) obj116;
                                    arrayList2.add(new z0f(p1fVar6, (String) gt5Var6.j(p1fVar6)));
                                    size = i110;
                                    z15 = z15;
                                    z14 = z14;
                                }
                                boolean z217 = z14;
                                boolean z218 = z15;
                                listG = qsh.g(arrayList2, m9cVar, i1gVar2, z17);
                                if (!debVar3.isEmpty()) {
                                    arrayList4 = new ArrayList();
                                    arrayList5 = new ArrayList();
                                    while (r1.hasNext()) {
                                        if (debVar3.contains(((z0f) obj13).a.a)) {
                                            arrayList4.add(obj13);
                                        } else {
                                            arrayList5.add(obj13);
                                        }
                                    }
                                    listG = ql2.f1(arrayList4, arrayList5);
                                }
                                ArrayList arrayList15 = new ArrayList(i5);
                                int i111 = i5;
                                z18 = z17;
                                i7 = i111;
                                list2 = listG;
                                arrayList3 = arrayList15;
                                z19 = z16;
                                dfcVar2 = dfcVar3;
                                w4cVar4 = w4cVar11;
                                z20 = z217;
                                i8 = 0;
                                z21 = z218;
                                if (arrayList3.size() < i7) {
                                    break;
                                }
                                return arrayList3;
                            }
                            qba qbaVar5 = (qba) iqhVar.g;
                            wu4Var = (wu4) obj;
                            arrayList6 = new ArrayList(rl2.t0(arrayList, 10));
                            size2 = arrayList.size();
                            i9 = 0;
                            while (i9 < size2) {
                                Object obj117 = arrayList.get(i9);
                                i9++;
                                arrayList6.add(((p1f) obj117).a);
                                wu4Var = wu4Var;
                            }
                            wu4 wu4Var6 = wu4Var;
                            v4c v4cVar5 = w4cVar3.i0;
                            dfcVar3.B = gt5Var6;
                            dfcVar3.C = null;
                            dfcVar3.D = null;
                            dfcVar3.E = debVar3;
                            dfcVar3.F = m9cVar;
                            dfcVar3.G = i1gVar2;
                            dfcVar3.H = arrayList;
                            dfcVar3.v = z16;
                            dfcVar3.z = i5;
                            dfcVar3.w = z14;
                            dfcVar3.x = z15;
                            dfcVar3.y = z17;
                            dfcVar3.N = 7;
                            objV4 = qbaVar5.a(wu4Var6, arrayList6, z15, v4cVar5, dfcVar3);
                            if (objV4 == obj2) {
                                return obj2;
                            }
                            z22 = z17;
                            i10 = i5;
                            gt5Var7 = gt5Var6;
                            i1gVar3 = i1gVar2;
                            m9cVar2 = m9cVar;
                            debVar4 = debVar3;
                            arrayList7 = arrayList;
                            map = (Map) objV4;
                            arrayList8 = new ArrayList();
                            size3 = arrayList7.size();
                            i11 = 0;
                            while (i11 < size3) {
                                Object obj118 = arrayList7.get(i11);
                                i11++;
                                p1fVar2 = (p1f) obj118;
                                lv4Var = (lv4) map.get(p1fVar2.a);
                                if (lv4Var != null) {
                                    efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                                } else {
                                    efcVar = null;
                                }
                                if (efcVar != null) {
                                    arrayList8.add(efcVar);
                                }
                            }
                            iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                            if (!debVar4.isEmpty()) {
                                arrayList9 = new ArrayList();
                                arrayList10 = new ArrayList();
                                while (r0.hasNext()) {
                                    if (debVar4.contains(((efc) obj11).a.a)) {
                                        arrayList9.add(obj11);
                                    } else {
                                        arrayList10.add(obj11);
                                    }
                                }
                                iterableG = ql2.f1(arrayList9, arrayList10);
                            }
                            return ql2.q1(iterableG, i10);
                        }
                    }
                }
                return obj5;
            case 4:
                z4 = dfcVar3.x;
                z6 = dfcVar3.w;
                i3 = dfcVar3.z;
                z5 = dfcVar3.v;
                w4cVar2 = dfcVar3.C;
                gt5Var4 = dfcVar3.B;
                d26.N(objV4);
                zBooleanValue3 = ((Boolean) objV4).booleanValue();
                gu3 gu3Var5 = gu3.a;
                String strB5 = gu3.B();
                ate ateVar5 = (ate) iqhVar.d;
                dfcVar3.B = gt5Var4;
                dfcVar3.C = w4cVar2;
                dfcVar3.v = z5;
                dfcVar3.z = i3;
                dfcVar3.w = z6;
                dfcVar3.x = z4;
                dfcVar3.y = zBooleanValue3;
                dfcVar3.N = 5;
                z7 = z4;
                z8 = z6;
                z9 = z5;
                objM0 = leg.M0(dfcVar3, new ek6(strB5, z7, z9 ? 1 : 0, z8, null), ateVar5.a, true, false);
                if (objM0 != obj5) {
                    z10 = zBooleanValue3;
                    objV4 = objM0;
                    i4 = i3;
                    gt5Var5 = gt5Var4;
                    z11 = z7;
                    z12 = z9 ? 1 : 0;
                    z13 = z8;
                    list = (List) objV4;
                    if (list.isEmpty()) {
                        return mp4.q;
                    }
                    if (z12) {
                        debVar = w4cVar2.A;
                        m9cVar = w4cVar2.o;
                        i1gVar = w4cVar2.p;
                    } else {
                        debVar = w4cVar2.x;
                        m9cVar = w4cVar2.i;
                        i1gVar = w4cVar2.j;
                    }
                    sc6 sc6Var5 = (sc6) iqhVar.e;
                    vh9 vh9Var5 = wh9.Companion;
                    dfcVar3.B = gt5Var5;
                    dfcVar3.C = w4cVar2;
                    dfcVar3.D = list;
                    dfcVar3.E = debVar;
                    dfcVar3.F = m9cVar;
                    dfcVar3.G = i1gVar;
                    dfcVar3.v = z12;
                    dfcVar3.z = i4;
                    dfcVar3.w = z13;
                    dfcVar3.x = z11;
                    dfcVar3.y = z10;
                    debVar2 = debVar;
                    dfcVar3.N = 6;
                    objV4 = sc6Var5.f(de6.u, dfcVar3);
                    if (objV4 != obj5) {
                        i5 = i4;
                        z14 = z13;
                        z15 = z11;
                        w4cVar3 = w4cVar2;
                        z16 = z12;
                        gt5Var6 = gt5Var5;
                        i1gVar2 = i1gVar;
                        debVar3 = debVar2;
                        Set setD5 = ql2.D1((Iterable) objV4);
                        List list8 = list;
                        arrayList = new ArrayList();
                        while (r17.hasNext()) {
                            Object obj119 = obj4;
                            Object obj1110 = obj5;
                            p1fVar = (p1f) obj6;
                            boolean z219 = z10;
                            if (debVar3.contains(p1fVar.a)) {
                                arrayList.add(obj6);
                            } else {
                                arrayList.add(obj6);
                            }
                            obj4 = obj119;
                            obj5 = obj1110;
                            z10 = z219;
                        }
                        z17 = z10;
                        obj = obj4;
                        obj2 = obj5;
                        if (m9cVar == m9c.v) {
                            obj3 = obj2;
                            w4c w4cVar12 = w4cVar3;
                            arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                            size = arrayList.size();
                            i6 = 0;
                            while (i6 < size) {
                                Object obj1111 = arrayList.get(i6);
                                i6++;
                                int i112 = size;
                                p1f p1fVar7 = (p1f) obj1111;
                                arrayList2.add(new z0f(p1fVar7, (String) gt5Var6.j(p1fVar7)));
                                size = i112;
                                z15 = z15;
                                z14 = z14;
                            }
                            boolean z2110 = z14;
                            boolean z2111 = z15;
                            listG = qsh.g(arrayList2, m9cVar, i1gVar2, z17);
                            if (!debVar3.isEmpty()) {
                                arrayList4 = new ArrayList();
                                arrayList5 = new ArrayList();
                                while (r1.hasNext()) {
                                    if (debVar3.contains(((z0f) obj13).a.a)) {
                                        arrayList4.add(obj13);
                                    } else {
                                        arrayList5.add(obj13);
                                    }
                                }
                                listG = ql2.f1(arrayList4, arrayList5);
                            }
                            ArrayList arrayList16 = new ArrayList(i5);
                            int i113 = i5;
                            z18 = z17;
                            i7 = i113;
                            list2 = listG;
                            arrayList3 = arrayList16;
                            z19 = z16;
                            dfcVar2 = dfcVar3;
                            w4cVar4 = w4cVar12;
                            z20 = z2110;
                            i8 = 0;
                            z21 = z2111;
                            if (arrayList3.size() < i7) {
                                break;
                            }
                            return arrayList3;
                        }
                        qba qbaVar6 = (qba) iqhVar.g;
                        wu4Var = (wu4) obj;
                        arrayList6 = new ArrayList(rl2.t0(arrayList, 10));
                        size2 = arrayList.size();
                        i9 = 0;
                        while (i9 < size2) {
                            Object obj1112 = arrayList.get(i9);
                            i9++;
                            arrayList6.add(((p1f) obj1112).a);
                            wu4Var = wu4Var;
                        }
                        wu4 wu4Var7 = wu4Var;
                        v4c v4cVar6 = w4cVar3.i0;
                        dfcVar3.B = gt5Var6;
                        dfcVar3.C = null;
                        dfcVar3.D = null;
                        dfcVar3.E = debVar3;
                        dfcVar3.F = m9cVar;
                        dfcVar3.G = i1gVar2;
                        dfcVar3.H = arrayList;
                        dfcVar3.v = z16;
                        dfcVar3.z = i5;
                        dfcVar3.w = z14;
                        dfcVar3.x = z15;
                        dfcVar3.y = z17;
                        dfcVar3.N = 7;
                        objV4 = qbaVar6.a(wu4Var7, arrayList6, z15, v4cVar6, dfcVar3);
                        if (objV4 == obj2) {
                            return obj2;
                        }
                        z22 = z17;
                        i10 = i5;
                        gt5Var7 = gt5Var6;
                        i1gVar3 = i1gVar2;
                        m9cVar2 = m9cVar;
                        debVar4 = debVar3;
                        arrayList7 = arrayList;
                        map = (Map) objV4;
                        arrayList8 = new ArrayList();
                        size3 = arrayList7.size();
                        i11 = 0;
                        while (i11 < size3) {
                            Object obj1113 = arrayList7.get(i11);
                            i11++;
                            p1fVar2 = (p1f) obj1113;
                            lv4Var = (lv4) map.get(p1fVar2.a);
                            if (lv4Var != null) {
                                efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                            } else {
                                efcVar = null;
                            }
                            if (efcVar != null) {
                                arrayList8.add(efcVar);
                            }
                        }
                        iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                        if (!debVar4.isEmpty()) {
                            arrayList9 = new ArrayList();
                            arrayList10 = new ArrayList();
                            while (r0.hasNext()) {
                                if (debVar4.contains(((efc) obj11).a.a)) {
                                    arrayList9.add(obj11);
                                } else {
                                    arrayList10.add(obj11);
                                }
                            }
                            iterableG = ql2.f1(arrayList9, arrayList10);
                        }
                        return ql2.q1(iterableG, i10);
                    }
                }
                return obj5;
            case 5:
                z10 = dfcVar3.y;
                boolean z30 = dfcVar3.x;
                boolean z31 = dfcVar3.w;
                i4 = dfcVar3.z;
                boolean z32 = dfcVar3.v;
                w4cVar2 = dfcVar3.C;
                gt5 gt5Var12 = dfcVar3.B;
                d26.N(objV4);
                gt5Var5 = gt5Var12;
                z12 = z32;
                z13 = z31;
                z11 = z30;
                list = (List) objV4;
                if (list.isEmpty()) {
                    return mp4.q;
                }
                if (z12) {
                    debVar = w4cVar2.A;
                    m9cVar = w4cVar2.o;
                    i1gVar = w4cVar2.p;
                } else {
                    debVar = w4cVar2.x;
                    m9cVar = w4cVar2.i;
                    i1gVar = w4cVar2.j;
                }
                sc6 sc6Var6 = (sc6) iqhVar.e;
                vh9 vh9Var6 = wh9.Companion;
                dfcVar3.B = gt5Var5;
                dfcVar3.C = w4cVar2;
                dfcVar3.D = list;
                dfcVar3.E = debVar;
                dfcVar3.F = m9cVar;
                dfcVar3.G = i1gVar;
                dfcVar3.v = z12;
                dfcVar3.z = i4;
                dfcVar3.w = z13;
                dfcVar3.x = z11;
                dfcVar3.y = z10;
                debVar2 = debVar;
                dfcVar3.N = 6;
                objV4 = sc6Var6.f(de6.u, dfcVar3);
                if (objV4 != obj5) {
                    i5 = i4;
                    z14 = z13;
                    z15 = z11;
                    w4cVar3 = w4cVar2;
                    z16 = z12;
                    gt5Var6 = gt5Var5;
                    i1gVar2 = i1gVar;
                    debVar3 = debVar2;
                    Set setD6 = ql2.D1((Iterable) objV4);
                    List list9 = list;
                    arrayList = new ArrayList();
                    while (r17.hasNext()) {
                        Object obj1114 = obj4;
                        Object obj1115 = obj5;
                        p1fVar = (p1f) obj6;
                        boolean z2112 = z10;
                        if (debVar3.contains(p1fVar.a)) {
                            arrayList.add(obj6);
                        } else {
                            arrayList.add(obj6);
                        }
                        obj4 = obj1114;
                        obj5 = obj1115;
                        z10 = z2112;
                    }
                    z17 = z10;
                    obj = obj4;
                    obj2 = obj5;
                    if (m9cVar == m9c.v) {
                        obj3 = obj2;
                        w4c w4cVar13 = w4cVar3;
                        arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                        size = arrayList.size();
                        i6 = 0;
                        while (i6 < size) {
                            Object obj1116 = arrayList.get(i6);
                            i6++;
                            int i114 = size;
                            p1f p1fVar8 = (p1f) obj1116;
                            arrayList2.add(new z0f(p1fVar8, (String) gt5Var6.j(p1fVar8)));
                            size = i114;
                            z15 = z15;
                            z14 = z14;
                        }
                        boolean z2113 = z14;
                        boolean z2114 = z15;
                        listG = qsh.g(arrayList2, m9cVar, i1gVar2, z17);
                        if (!debVar3.isEmpty()) {
                            arrayList4 = new ArrayList();
                            arrayList5 = new ArrayList();
                            while (r1.hasNext()) {
                                if (debVar3.contains(((z0f) obj13).a.a)) {
                                    arrayList4.add(obj13);
                                } else {
                                    arrayList5.add(obj13);
                                }
                            }
                            listG = ql2.f1(arrayList4, arrayList5);
                        }
                        ArrayList arrayList17 = new ArrayList(i5);
                        int i115 = i5;
                        z18 = z17;
                        i7 = i115;
                        list2 = listG;
                        arrayList3 = arrayList17;
                        z19 = z16;
                        dfcVar2 = dfcVar3;
                        w4cVar4 = w4cVar13;
                        z20 = z2113;
                        i8 = 0;
                        z21 = z2114;
                        if (arrayList3.size() < i7) {
                            break;
                        }
                        return arrayList3;
                    }
                    qba qbaVar7 = (qba) iqhVar.g;
                    wu4Var = (wu4) obj;
                    arrayList6 = new ArrayList(rl2.t0(arrayList, 10));
                    size2 = arrayList.size();
                    i9 = 0;
                    while (i9 < size2) {
                        Object obj1117 = arrayList.get(i9);
                        i9++;
                        arrayList6.add(((p1f) obj1117).a);
                        wu4Var = wu4Var;
                    }
                    wu4 wu4Var8 = wu4Var;
                    v4c v4cVar7 = w4cVar3.i0;
                    dfcVar3.B = gt5Var6;
                    dfcVar3.C = null;
                    dfcVar3.D = null;
                    dfcVar3.E = debVar3;
                    dfcVar3.F = m9cVar;
                    dfcVar3.G = i1gVar2;
                    dfcVar3.H = arrayList;
                    dfcVar3.v = z16;
                    dfcVar3.z = i5;
                    dfcVar3.w = z14;
                    dfcVar3.x = z15;
                    dfcVar3.y = z17;
                    dfcVar3.N = 7;
                    objV4 = qbaVar7.a(wu4Var8, arrayList6, z15, v4cVar7, dfcVar3);
                    if (objV4 == obj2) {
                        return obj2;
                    }
                    z22 = z17;
                    i10 = i5;
                    gt5Var7 = gt5Var6;
                    i1gVar3 = i1gVar2;
                    m9cVar2 = m9cVar;
                    debVar4 = debVar3;
                    arrayList7 = arrayList;
                    map = (Map) objV4;
                    arrayList8 = new ArrayList();
                    size3 = arrayList7.size();
                    i11 = 0;
                    while (i11 < size3) {
                        Object obj1118 = arrayList7.get(i11);
                        i11++;
                        p1fVar2 = (p1f) obj1118;
                        lv4Var = (lv4) map.get(p1fVar2.a);
                        if (lv4Var != null) {
                            efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                        } else {
                            efcVar = null;
                        }
                        if (efcVar != null) {
                            arrayList8.add(efcVar);
                        }
                    }
                    iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                    if (!debVar4.isEmpty()) {
                        arrayList9 = new ArrayList();
                        arrayList10 = new ArrayList();
                        while (r0.hasNext()) {
                            if (debVar4.contains(((efc) obj11).a.a)) {
                                arrayList9.add(obj11);
                            } else {
                                arrayList10.add(obj11);
                            }
                        }
                        iterableG = ql2.f1(arrayList9, arrayList10);
                    }
                    return ql2.q1(iterableG, i10);
                }
                return obj5;
            case 6:
                z10 = dfcVar3.y;
                boolean z33 = dfcVar3.x;
                z14 = dfcVar3.w;
                int i20 = dfcVar3.z;
                z16 = dfcVar3.v;
                i1gVar2 = dfcVar3.G;
                m9cVar = dfcVar3.F;
                debVar3 = dfcVar3.E;
                list = dfcVar3.D;
                w4cVar3 = dfcVar3.C;
                gt5Var6 = dfcVar3.B;
                d26.N(objV4);
                z15 = z33;
                i5 = i20;
                Set setD7 = ql2.D1((Iterable) objV4);
                List list10 = list;
                arrayList = new ArrayList();
                while (r17.hasNext()) {
                    Object obj1119 = obj4;
                    Object obj11110 = obj5;
                    p1fVar = (p1f) obj6;
                    boolean z2115 = z10;
                    if (debVar3.contains(p1fVar.a)) {
                        arrayList.add(obj6);
                    } else {
                        arrayList.add(obj6);
                    }
                    obj4 = obj1119;
                    obj5 = obj11110;
                    z10 = z2115;
                }
                z17 = z10;
                obj = obj4;
                obj2 = obj5;
                if (m9cVar == m9c.v) {
                    obj3 = obj2;
                    w4c w4cVar14 = w4cVar3;
                    arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    size = arrayList.size();
                    i6 = 0;
                    while (i6 < size) {
                        Object obj11111 = arrayList.get(i6);
                        i6++;
                        int i116 = size;
                        p1f p1fVar9 = (p1f) obj11111;
                        arrayList2.add(new z0f(p1fVar9, (String) gt5Var6.j(p1fVar9)));
                        size = i116;
                        z15 = z15;
                        z14 = z14;
                    }
                    boolean z2116 = z14;
                    boolean z2117 = z15;
                    listG = qsh.g(arrayList2, m9cVar, i1gVar2, z17);
                    if (!debVar3.isEmpty()) {
                        arrayList4 = new ArrayList();
                        arrayList5 = new ArrayList();
                        while (r1.hasNext()) {
                            if (debVar3.contains(((z0f) obj13).a.a)) {
                                arrayList4.add(obj13);
                            } else {
                                arrayList5.add(obj13);
                            }
                        }
                        listG = ql2.f1(arrayList4, arrayList5);
                    }
                    ArrayList arrayList18 = new ArrayList(i5);
                    int i117 = i5;
                    z18 = z17;
                    i7 = i117;
                    list2 = listG;
                    arrayList3 = arrayList18;
                    z19 = z16;
                    dfcVar2 = dfcVar3;
                    w4cVar4 = w4cVar14;
                    z20 = z2116;
                    i8 = 0;
                    z21 = z2117;
                    if (arrayList3.size() < i7) {
                        break;
                    }
                    return arrayList3;
                }
                qba qbaVar8 = (qba) iqhVar.g;
                wu4Var = (wu4) obj;
                arrayList6 = new ArrayList(rl2.t0(arrayList, 10));
                size2 = arrayList.size();
                i9 = 0;
                while (i9 < size2) {
                    Object obj11112 = arrayList.get(i9);
                    i9++;
                    arrayList6.add(((p1f) obj11112).a);
                    wu4Var = wu4Var;
                }
                wu4 wu4Var9 = wu4Var;
                v4c v4cVar8 = w4cVar3.i0;
                dfcVar3.B = gt5Var6;
                dfcVar3.C = null;
                dfcVar3.D = null;
                dfcVar3.E = debVar3;
                dfcVar3.F = m9cVar;
                dfcVar3.G = i1gVar2;
                dfcVar3.H = arrayList;
                dfcVar3.v = z16;
                dfcVar3.z = i5;
                dfcVar3.w = z14;
                dfcVar3.x = z15;
                dfcVar3.y = z17;
                dfcVar3.N = 7;
                objV4 = qbaVar8.a(wu4Var9, arrayList6, z15, v4cVar8, dfcVar3);
                if (objV4 == obj2) {
                    return obj2;
                }
                z22 = z17;
                i10 = i5;
                gt5Var7 = gt5Var6;
                i1gVar3 = i1gVar2;
                m9cVar2 = m9cVar;
                debVar4 = debVar3;
                arrayList7 = arrayList;
                map = (Map) objV4;
                arrayList8 = new ArrayList();
                size3 = arrayList7.size();
                i11 = 0;
                while (i11 < size3) {
                    Object obj11113 = arrayList7.get(i11);
                    i11++;
                    p1fVar2 = (p1f) obj11113;
                    lv4Var = (lv4) map.get(p1fVar2.a);
                    if (lv4Var != null) {
                        efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                    } else {
                        efcVar = null;
                    }
                    if (efcVar != null) {
                        arrayList8.add(efcVar);
                    }
                }
                iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                if (!debVar4.isEmpty()) {
                    arrayList9 = new ArrayList();
                    arrayList10 = new ArrayList();
                    while (r0.hasNext()) {
                        if (debVar4.contains(((efc) obj11).a.a)) {
                            arrayList9.add(obj11);
                        } else {
                            arrayList10.add(obj11);
                        }
                    }
                    iterableG = ql2.f1(arrayList9, arrayList10);
                }
                return ql2.q1(iterableG, i10);
            case 7:
                z22 = dfcVar3.y;
                i10 = dfcVar3.z;
                arrayList7 = dfcVar3.H;
                i1gVar3 = dfcVar3.G;
                m9cVar2 = dfcVar3.F;
                debVar4 = dfcVar3.E;
                gt5Var7 = dfcVar3.B;
                d26.N(objV4);
                map = (Map) objV4;
                arrayList8 = new ArrayList();
                size3 = arrayList7.size();
                i11 = 0;
                while (i11 < size3) {
                    Object obj11114 = arrayList7.get(i11);
                    i11++;
                    p1fVar2 = (p1f) obj11114;
                    lv4Var = (lv4) map.get(p1fVar2.a);
                    if (lv4Var != null) {
                        efcVar = new efc(p1fVar2, lv4Var, (String) gt5Var7.j(p1fVar2));
                    } else {
                        efcVar = null;
                    }
                    if (efcVar != null) {
                        arrayList8.add(efcVar);
                    }
                }
                iterableG = qsh.g(arrayList8, m9cVar2, i1gVar3, z22);
                if (!debVar4.isEmpty()) {
                    arrayList9 = new ArrayList();
                    arrayList10 = new ArrayList();
                    while (r0.hasNext()) {
                        if (debVar4.contains(((efc) obj11).a.a)) {
                            arrayList9.add(obj11);
                        } else {
                            arrayList10.add(obj11);
                        }
                    }
                    iterableG = ql2.f1(arrayList9, arrayList10);
                }
                return ql2.q1(iterableG, i10);
            case 8:
                int i21 = dfcVar3.A;
                z18 = dfcVar3.y;
                boolean z34 = dfcVar3.x;
                z23 = dfcVar3.w;
                int i22 = dfcVar3.z;
                boolean z35 = dfcVar3.v;
                list3 = dfcVar3.K;
                arrayList3 = dfcVar3.J;
                list2 = dfcVar3.I;
                w4c w4cVar15 = dfcVar3.C;
                d26.N(objV4);
                obj = obj4;
                w4cVar5 = w4cVar15;
                obj3 = obj5;
                i8 = i21;
                i7 = i22;
                z19 = z35;
                z21 = z34;
                dfcVar2 = dfcVar3;
                map2 = (Map) objV4;
                it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z0fVar = (z0f) it.next();
                        lv4Var2 = (lv4) map2.get(z0fVar.a.a);
                        if (lv4Var2 != null) {
                            w4cVar6 = w4cVar5;
                            arrayList3.add(new efc(z0fVar.a, lv4Var2, z0fVar.b));
                            if (arrayList3.size() != i7) {
                                w4cVar5 = w4cVar6;
                            }
                        }
                    } else {
                        w4cVar6 = w4cVar5;
                    }
                }
                i8 += 50;
                iqhVar = this;
                w4cVar4 = w4cVar6;
                z20 = z23;
                if (arrayList3.size() < i7) {
                    break;
                }
                return arrayList3;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final void b(tx4 tx4Var) {
        i53.A((ri2) this.a, null, null, new l6((byte) 13, (ja3) null, (Object) this, (Object) tx4Var), 3);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061 A[PHI: r12 r13
      0x0061: PHI (r12v3 int) = (r12v1 int), (r12v13 int) binds: [B:29:0x0093, B:19:0x005c] A[DONT_GENERATE, DONT_INLINE]
      0x0061: PHI (r13v11 java.lang.Object) = (r13v10 java.lang.Object), (r13v1 java.lang.Object) binds: [B:29:0x0093, B:19:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x010a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x011a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    /* JADX WARN: Code duplicated, block: B:72:0x012d A[PHI: r3 r12 r13
      0x012d: PHI (r3v10 int) = (r3v4 int), (r3v12 int) binds: [B:67:0x0118, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r12v24 int) = (r12v16 int), (r12v27 int) binds: [B:67:0x0118, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x012d: PHI (r13v27 ui4) = (r13v22 ui4), (r13v28 ui4) binds: [B:67:0x0118, B:71:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0148  */
    /* JADX WARN: Code duplicated, block: B:77:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x015d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0163 A[PHI: r3 r12 r13
      0x0163: PHI (r3v8 int) = (r3v4 int), (r3v9 int) binds: [B:77:0x014c, B:81:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0163: PHI (r12v20 int) = (r12v16 int), (r12v22 int) binds: [B:77:0x014c, B:81:0x0160] A[DONT_GENERATE, DONT_INLINE]
      0x0163: PHI (r13v25 ui4) = (r13v22 ui4), (r13v26 ui4) binds: [B:77:0x014c, B:81:0x0160] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0178  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013a, code lost:
    
        if (r0.p(r13, r2) != r8) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0170, code lost:
    
        if (r0.p(r13, r2) == r8) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(int r12, defpackage.la3 r13) {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iqh.c(int, la3):java.lang.Object");
    }

    public iqh(gj4 gj4Var, un unVar, gj4 gj4Var2, gj4 gj4Var3, l6 l6Var, m12 m12Var, ej4 ej4Var) {
        this.a = gj4Var;
        this.b = unVar;
        this.c = gj4Var2;
        this.d = gj4Var3;
        this.e = l6Var;
        this.f = m12Var;
        this.g = ej4Var;
    }

    public iqh(ri2 ri2Var, zsg zsgVar, gt5 gt5Var, ut5 ut5Var, ut5 ut5Var2, ut5 ut5Var3) {
        zsgVar.getClass();
        this.a = ri2Var;
        this.b = zsgVar;
        this.c = gt5Var;
        this.d = ut5Var;
        this.e = ut5Var2;
        this.f = ut5Var3;
    }

    public iqh(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.d = layoutParams;
        this.e = new Rect();
        this.f = new int[2];
        this.g = new int[2];
        this.a = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.b = viewInflate;
        this.c = (TextView) viewInflate.findViewById(R.id.message);
        layoutParams.setTitle(iqh.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    public iqh(l0f l0fVar, q6c q6cVar, zj zjVar, ate ateVar, sc6 sc6Var, wu4 wu4Var, qba qbaVar) {
        l0fVar.getClass();
        q6cVar.getClass();
        zjVar.getClass();
        ateVar.getClass();
        sc6Var.getClass();
        wu4Var.getClass();
        qbaVar.getClass();
        this.a = l0fVar;
        this.b = q6cVar;
        this.c = zjVar;
        this.d = ateVar;
        this.e = sc6Var;
        this.f = wu4Var;
        this.g = qbaVar;
    }

    public iqh() {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new HashSet();
        this.g = de4.u;
    }

    public iqh(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
        this.f = num2;
        this.g = str5;
    }
}
