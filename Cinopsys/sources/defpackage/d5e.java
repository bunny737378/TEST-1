package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d5e {
    public final ate a;
    public final mv9 b;
    public final rud c;
    public final wu4 d;
    public final ok2 e;
    public final m45 f;
    public final sc6 g;
    public final w1j h;
    public final ob8 i;
    public final utg j;
    public final bug k;
    public final j4e l;
    public final wmf m;
    public final gw0 n;
    public final t4f o;
    public final rza p;
    public final ef8 q;
    public final hb7 r;

    public d5e(ate ateVar, mv9 mv9Var, rud rudVar, wu4 wu4Var, ok2 ok2Var, m45 m45Var, sc6 sc6Var, w1j w1jVar, ob8 ob8Var, utg utgVar, bug bugVar, j4e j4eVar, wmf wmfVar, gw0 gw0Var, t4f t4fVar, rza rzaVar) {
        ateVar.getClass();
        mv9Var.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        ok2Var.getClass();
        m45Var.getClass();
        sc6Var.getClass();
        w1jVar.getClass();
        ob8Var.getClass();
        utgVar.getClass();
        bugVar.getClass();
        j4eVar.getClass();
        wmfVar.getClass();
        gw0Var.getClass();
        t4fVar.getClass();
        rzaVar.getClass();
        this.a = ateVar;
        this.b = mv9Var;
        this.c = rudVar;
        this.d = wu4Var;
        this.e = ok2Var;
        this.f = m45Var;
        this.g = sc6Var;
        this.h = w1jVar;
        this.i = ob8Var;
        this.j = utgVar;
        this.k = bugVar;
        this.l = j4eVar;
        this.m = wmfVar;
        this.n = gw0Var;
        this.o = t4fVar;
        this.p = rzaVar;
        this.q = new ef8("SeedUnconfirmed");
        this.r = dtk.b(new hnd((byte) 11));
    }

    public static final k3b c(vtg vtgVar) {
        return new k3b(vtgVar.b(), Boolean.valueOf(vtgVar.j() == wh9.t));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009f  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0145  */
    /* JADX WARN: Code duplicated, block: B:59:0x0176 A[LOOP:2: B:57:0x0170->B:59:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x0199  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ae A[LOOP:0: B:64:0x01a8->B:66:0x01ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:1: B:51:0x013f->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x00b2 A[SYNTHETIC] */
    public final Object a(wv0 wv0Var, List list, la3 la3Var) {
        n4e n4eVar;
        Set set;
        Serializable serializableH;
        wv0 wv0Var2;
        Set set2;
        LinkedHashSet linkedHashSetN0;
        ArrayList arrayList;
        int iOrdinal;
        k3b k3bVar;
        wv0 wv0Var3;
        List list2;
        wv0 wv0Var4;
        Iterator it;
        List list3;
        ArrayList arrayList2;
        Iterator it2;
        wv0 wv0Var5;
        List list4;
        List list5;
        ArrayList arrayList3;
        Iterator it3;
        if (la3Var instanceof n4e) {
            n4eVar = (n4e) la3Var;
            int i = n4eVar.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                n4eVar.D = i - Integer.MIN_VALUE;
            } else {
                n4eVar = new n4e(this, la3Var);
            }
        } else {
            n4eVar = new n4e(this, la3Var);
        }
        Object objA = n4eVar.B;
        int i2 = n4eVar.D;
        woi woiVar = woi.a;
        j4e j4eVar = this.l;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objA);
                if (!list.isEmpty()) {
                    n4eVar.v = wv0Var;
                    n4eVar.w = list;
                    n4eVar.D = 1;
                    objA = j4eVar.a(wv0Var, n4eVar);
                    if (objA != jc3Var) {
                        set = (Set) objA;
                        n4eVar.v = wv0Var;
                        n4eVar.w = list;
                        n4eVar.x = set;
                        n4eVar.D = 2;
                        serializableH = j4eVar.h(wv0Var, n4eVar);
                        if (serializableH != jc3Var) {
                            wv0Var2 = wv0Var;
                            set2 = set;
                            objA = serializableH;
                            linkedHashSetN0 = cce.n0(set2, (Iterable) objA);
                            arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (!linkedHashSetN0.contains(a4e.a((vtg) obj))) {
                                    arrayList.add(obj);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                iOrdinal = wv0Var2.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal == 1) {
                                        n4eVar.v = wv0Var2;
                                        n4eVar.w = null;
                                        n4eVar.x = null;
                                        n4eVar.D = 3;
                                        objA = this.m.b(arrayList, n4eVar);
                                        if (objA != jc3Var) {
                                            wv0Var3 = wv0Var2;
                                            pmf pmfVar = (pmf) objA;
                                            k3bVar = new k3b(pmfVar.b(), pmfVar.a());
                                            List list6 = (List) k3bVar.q;
                                            list2 = (List) k3bVar.t;
                                            if (!list2.isEmpty()) {
                                                leg.X0(this.q.a, null, tb2.k(list2.size(), "Skipping ", " seed ops whose ids Simkl does not recognize as their titles"), false);
                                            }
                                            Iterator it4 = ql2.D0(list6, 900).iterator();
                                            wv0Var4 = wv0Var3;
                                            it = it4;
                                            list3 = list6;
                                            while (it.hasNext()) {
                                                list5 = (List) it.next();
                                                n4eVar.v = wv0Var4;
                                                n4eVar.w = null;
                                                n4eVar.x = null;
                                                n4eVar.y = list3;
                                                n4eVar.z = list2;
                                                n4eVar.A = it;
                                                n4eVar.D = 4;
                                                if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                                                }
                                            }
                                            arrayList2 = new ArrayList(rl2.t0(list3, 10));
                                            it2 = list3.iterator();
                                            while (it2.hasNext()) {
                                                arrayList2.add(a4e.a((vtg) it2.next()));
                                            }
                                            n4eVar.v = wv0Var4;
                                            n4eVar.w = null;
                                            n4eVar.x = null;
                                            n4eVar.y = null;
                                            n4eVar.z = list2;
                                            n4eVar.A = null;
                                            n4eVar.D = 5;
                                            if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                                                wv0Var5 = wv0Var4;
                                                list4 = list2;
                                                arrayList3 = new ArrayList(rl2.t0(list4, 10));
                                                it3 = list4.iterator();
                                                while (it3.hasNext()) {
                                                    arrayList3.add(a4e.a((vtg) it3.next()));
                                                }
                                                n4eVar.v = null;
                                                n4eVar.w = null;
                                                n4eVar.x = null;
                                                n4eVar.y = null;
                                                n4eVar.z = null;
                                                n4eVar.D = 6;
                                                if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                                                }
                                            }
                                        }
                                    } else if (iOrdinal != 2 && iOrdinal != 3) {
                                        qp3.c();
                                        return null;
                                    }
                                }
                                wv0 wv0Var6 = wv0Var2;
                                k3bVar = new k3b(arrayList, mp4.q);
                                wv0Var3 = wv0Var6;
                                List list7 = (List) k3bVar.q;
                                list2 = (List) k3bVar.t;
                                if (!list2.isEmpty()) {
                                    leg.X0(this.q.a, null, tb2.k(list2.size(), "Skipping ", " seed ops whose ids Simkl does not recognize as their titles"), false);
                                }
                                Iterator it5 = ql2.D0(list7, 900).iterator();
                                wv0Var4 = wv0Var3;
                                it = it5;
                                list3 = list7;
                                while (it.hasNext()) {
                                    list5 = (List) it.next();
                                    n4eVar.v = wv0Var4;
                                    n4eVar.w = null;
                                    n4eVar.x = null;
                                    n4eVar.y = list3;
                                    n4eVar.z = list2;
                                    n4eVar.A = it;
                                    n4eVar.D = 4;
                                    if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                                    }
                                }
                                arrayList2 = new ArrayList(rl2.t0(list3, 10));
                                it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(a4e.a((vtg) it2.next()));
                                }
                                n4eVar.v = wv0Var4;
                                n4eVar.w = null;
                                n4eVar.x = null;
                                n4eVar.y = null;
                                n4eVar.z = list2;
                                n4eVar.A = null;
                                n4eVar.D = 5;
                                if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                                    wv0Var5 = wv0Var4;
                                    list4 = list2;
                                    arrayList3 = new ArrayList(rl2.t0(list4, 10));
                                    it3 = list4.iterator();
                                    while (it3.hasNext()) {
                                        arrayList3.add(a4e.a((vtg) it3.next()));
                                    }
                                    n4eVar.v = null;
                                    n4eVar.w = null;
                                    n4eVar.x = null;
                                    n4eVar.y = null;
                                    n4eVar.z = null;
                                    n4eVar.D = 6;
                                    if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                                    }
                                }
                            }
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            case 1:
                list = n4eVar.w;
                wv0Var = n4eVar.v;
                d26.N(objA);
                set = (Set) objA;
                n4eVar.v = wv0Var;
                n4eVar.w = list;
                n4eVar.x = set;
                n4eVar.D = 2;
                serializableH = j4eVar.h(wv0Var, n4eVar);
                if (serializableH != jc3Var) {
                    wv0Var2 = wv0Var;
                    set2 = set;
                    objA = serializableH;
                    linkedHashSetN0 = cce.n0(set2, (Iterable) objA);
                    arrayList = new ArrayList();
                    while (r14.hasNext()) {
                        if (!linkedHashSetN0.contains(a4e.a((vtg) obj))) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        iOrdinal = wv0Var2.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                n4eVar.v = wv0Var2;
                                n4eVar.w = null;
                                n4eVar.x = null;
                                n4eVar.D = 3;
                                objA = this.m.b(arrayList, n4eVar);
                                if (objA != jc3Var) {
                                    wv0Var3 = wv0Var2;
                                    pmf pmfVar2 = (pmf) objA;
                                    k3bVar = new k3b(pmfVar2.b(), pmfVar2.a());
                                    List list8 = (List) k3bVar.q;
                                    list2 = (List) k3bVar.t;
                                    if (!list2.isEmpty()) {
                                        leg.X0(this.q.a, null, tb2.k(list2.size(), "Skipping ", " seed ops whose ids Simkl does not recognize as their titles"), false);
                                    }
                                    Iterator it6 = ql2.D0(list8, 900).iterator();
                                    wv0Var4 = wv0Var3;
                                    it = it6;
                                    list3 = list8;
                                    while (it.hasNext()) {
                                        list5 = (List) it.next();
                                        n4eVar.v = wv0Var4;
                                        n4eVar.w = null;
                                        n4eVar.x = null;
                                        n4eVar.y = list3;
                                        n4eVar.z = list2;
                                        n4eVar.A = it;
                                        n4eVar.D = 4;
                                        if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                                        }
                                    }
                                    arrayList2 = new ArrayList(rl2.t0(list3, 10));
                                    it2 = list3.iterator();
                                    while (it2.hasNext()) {
                                        arrayList2.add(a4e.a((vtg) it2.next()));
                                    }
                                    n4eVar.v = wv0Var4;
                                    n4eVar.w = null;
                                    n4eVar.x = null;
                                    n4eVar.y = null;
                                    n4eVar.z = list2;
                                    n4eVar.A = null;
                                    n4eVar.D = 5;
                                    if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                                        wv0Var5 = wv0Var4;
                                        list4 = list2;
                                        arrayList3 = new ArrayList(rl2.t0(list4, 10));
                                        it3 = list4.iterator();
                                        while (it3.hasNext()) {
                                            arrayList3.add(a4e.a((vtg) it3.next()));
                                        }
                                        n4eVar.v = null;
                                        n4eVar.w = null;
                                        n4eVar.x = null;
                                        n4eVar.y = null;
                                        n4eVar.z = null;
                                        n4eVar.D = 6;
                                        if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                                        }
                                    }
                                }
                            } else if (iOrdinal != 2) {
                                qp3.c();
                                return null;
                            }
                        }
                        wv0 wv0Var7 = wv0Var2;
                        k3bVar = new k3b(arrayList, mp4.q);
                        wv0Var3 = wv0Var7;
                        List list9 = (List) k3bVar.q;
                        list2 = (List) k3bVar.t;
                        if (!list2.isEmpty()) {
                            leg.X0(this.q.a, null, tb2.k(list2.size(), "Skipping ", " seed ops whose ids Simkl does not recognize as their titles"), false);
                        }
                        Iterator it7 = ql2.D0(list9, 900).iterator();
                        wv0Var4 = wv0Var3;
                        it = it7;
                        list3 = list9;
                        while (it.hasNext()) {
                            list5 = (List) it.next();
                            n4eVar.v = wv0Var4;
                            n4eVar.w = null;
                            n4eVar.x = null;
                            n4eVar.y = list3;
                            n4eVar.z = list2;
                            n4eVar.A = it;
                            n4eVar.D = 4;
                            if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                            }
                        }
                        arrayList2 = new ArrayList(rl2.t0(list3, 10));
                        it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(a4e.a((vtg) it2.next()));
                        }
                        n4eVar.v = wv0Var4;
                        n4eVar.w = null;
                        n4eVar.x = null;
                        n4eVar.y = null;
                        n4eVar.z = list2;
                        n4eVar.A = null;
                        n4eVar.D = 5;
                        if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                            wv0Var5 = wv0Var4;
                            list4 = list2;
                            arrayList3 = new ArrayList(rl2.t0(list4, 10));
                            it3 = list4.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(a4e.a((vtg) it3.next()));
                            }
                            n4eVar.v = null;
                            n4eVar.w = null;
                            n4eVar.x = null;
                            n4eVar.y = null;
                            n4eVar.z = null;
                            n4eVar.D = 6;
                            if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                            }
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 2:
                set2 = n4eVar.x;
                list = n4eVar.w;
                wv0Var2 = n4eVar.v;
                d26.N(objA);
                linkedHashSetN0 = cce.n0(set2, (Iterable) objA);
                arrayList = new ArrayList();
                while (r14.hasNext()) {
                    if (!linkedHashSetN0.contains(a4e.a((vtg) obj))) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    iOrdinal = wv0Var2.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            n4eVar.v = wv0Var2;
                            n4eVar.w = null;
                            n4eVar.x = null;
                            n4eVar.D = 3;
                            objA = this.m.b(arrayList, n4eVar);
                            if (objA != jc3Var) {
                                wv0Var3 = wv0Var2;
                                pmf pmfVar3 = (pmf) objA;
                                k3bVar = new k3b(pmfVar3.b(), pmfVar3.a());
                                List list10 = (List) k3bVar.q;
                                list2 = (List) k3bVar.t;
                                if (!list2.isEmpty()) {
                                    leg.X0(this.q.a, null, tb2.k(list2.size(), "Skipping ", " seed ops whose ids Simkl does not recognize as their titles"), false);
                                }
                                Iterator it8 = ql2.D0(list10, 900).iterator();
                                wv0Var4 = wv0Var3;
                                it = it8;
                                list3 = list10;
                                while (it.hasNext()) {
                                    list5 = (List) it.next();
                                    n4eVar.v = wv0Var4;
                                    n4eVar.w = null;
                                    n4eVar.x = null;
                                    n4eVar.y = list3;
                                    n4eVar.z = list2;
                                    n4eVar.A = it;
                                    n4eVar.D = 4;
                                    if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                                    }
                                }
                                arrayList2 = new ArrayList(rl2.t0(list3, 10));
                                it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(a4e.a((vtg) it2.next()));
                                }
                                n4eVar.v = wv0Var4;
                                n4eVar.w = null;
                                n4eVar.x = null;
                                n4eVar.y = null;
                                n4eVar.z = list2;
                                n4eVar.A = null;
                                n4eVar.D = 5;
                                if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                                    wv0Var5 = wv0Var4;
                                    list4 = list2;
                                    arrayList3 = new ArrayList(rl2.t0(list4, 10));
                                    it3 = list4.iterator();
                                    while (it3.hasNext()) {
                                        arrayList3.add(a4e.a((vtg) it3.next()));
                                    }
                                    n4eVar.v = null;
                                    n4eVar.w = null;
                                    n4eVar.x = null;
                                    n4eVar.y = null;
                                    n4eVar.z = null;
                                    n4eVar.D = 6;
                                    if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                                    }
                                }
                            }
                        } else if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        return jc3Var;
                    }
                    wv0 wv0Var8 = wv0Var2;
                    k3bVar = new k3b(arrayList, mp4.q);
                    wv0Var3 = wv0Var8;
                    List list11 = (List) k3bVar.q;
                    list2 = (List) k3bVar.t;
                    if (!list2.isEmpty()) {
                        leg.X0(this.q.a, null, tb2.k(list2.size(), "Skipping ", " seed ops whose ids Simkl does not recognize as their titles"), false);
                    }
                    Iterator it9 = ql2.D0(list11, 900).iterator();
                    wv0Var4 = wv0Var3;
                    it = it9;
                    list3 = list11;
                    while (it.hasNext()) {
                        list5 = (List) it.next();
                        n4eVar.v = wv0Var4;
                        n4eVar.w = null;
                        n4eVar.x = null;
                        n4eVar.y = list3;
                        n4eVar.z = list2;
                        n4eVar.A = it;
                        n4eVar.D = 4;
                        if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    arrayList2 = new ArrayList(rl2.t0(list3, 10));
                    it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(a4e.a((vtg) it2.next()));
                    }
                    n4eVar.v = wv0Var4;
                    n4eVar.w = null;
                    n4eVar.x = null;
                    n4eVar.y = null;
                    n4eVar.z = list2;
                    n4eVar.A = null;
                    n4eVar.D = 5;
                    if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                        wv0Var5 = wv0Var4;
                        list4 = list2;
                        arrayList3 = new ArrayList(rl2.t0(list4, 10));
                        it3 = list4.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(a4e.a((vtg) it3.next()));
                        }
                        n4eVar.v = null;
                        n4eVar.w = null;
                        n4eVar.x = null;
                        n4eVar.y = null;
                        n4eVar.z = null;
                        n4eVar.D = 6;
                        if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            case 3:
                Set set3 = n4eVar.x;
                wv0Var3 = n4eVar.v;
                d26.N(objA);
                pmf pmfVar4 = (pmf) objA;
                k3bVar = new k3b(pmfVar4.b(), pmfVar4.a());
                List list12 = (List) k3bVar.q;
                list2 = (List) k3bVar.t;
                if (!list2.isEmpty()) {
                    leg.X0(this.q.a, null, tb2.k(list2.size(), "Skipping ", " seed ops whose ids Simkl does not recognize as their titles"), false);
                }
                Iterator it10 = ql2.D0(list12, 900).iterator();
                wv0Var4 = wv0Var3;
                it = it10;
                list3 = list12;
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    n4eVar.v = wv0Var4;
                    n4eVar.w = null;
                    n4eVar.x = null;
                    n4eVar.y = list3;
                    n4eVar.z = list2;
                    n4eVar.A = it;
                    n4eVar.D = 4;
                    if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                arrayList2 = new ArrayList(rl2.t0(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(a4e.a((vtg) it2.next()));
                }
                n4eVar.v = wv0Var4;
                n4eVar.w = null;
                n4eVar.x = null;
                n4eVar.y = null;
                n4eVar.z = list2;
                n4eVar.A = null;
                n4eVar.D = 5;
                if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                    wv0Var5 = wv0Var4;
                    list4 = list2;
                    arrayList3 = new ArrayList(rl2.t0(list4, 10));
                    it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(a4e.a((vtg) it3.next()));
                    }
                    n4eVar.v = null;
                    n4eVar.w = null;
                    n4eVar.x = null;
                    n4eVar.y = null;
                    n4eVar.z = null;
                    n4eVar.D = 6;
                    if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            case 4:
                it = n4eVar.A;
                List list13 = n4eVar.z;
                list3 = n4eVar.y;
                Set set4 = n4eVar.x;
                wv0 wv0Var9 = n4eVar.v;
                d26.N(objA);
                list2 = list13;
                wv0Var4 = wv0Var9;
                while (it.hasNext()) {
                    list5 = (List) it.next();
                    n4eVar.v = wv0Var4;
                    n4eVar.w = null;
                    n4eVar.x = null;
                    n4eVar.y = list3;
                    n4eVar.z = list2;
                    n4eVar.A = it;
                    n4eVar.D = 4;
                    if (this.k.a(wv0Var4, list5, n4eVar) == jc3Var) {
                        return jc3Var;
                    }
                }
                arrayList2 = new ArrayList(rl2.t0(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(a4e.a((vtg) it2.next()));
                }
                n4eVar.v = wv0Var4;
                n4eVar.w = null;
                n4eVar.x = null;
                n4eVar.y = null;
                n4eVar.z = list2;
                n4eVar.A = null;
                n4eVar.D = 5;
                if (j4eVar.f(wv0Var4, arrayList2, n4eVar) != jc3Var) {
                    wv0Var5 = wv0Var4;
                    list4 = list2;
                    arrayList3 = new ArrayList(rl2.t0(list4, 10));
                    it3 = list4.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(a4e.a((vtg) it3.next()));
                    }
                    n4eVar.v = null;
                    n4eVar.w = null;
                    n4eVar.x = null;
                    n4eVar.y = null;
                    n4eVar.z = null;
                    n4eVar.D = 6;
                    if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            case 5:
                list4 = n4eVar.z;
                Set set5 = n4eVar.x;
                wv0Var5 = n4eVar.v;
                d26.N(objA);
                arrayList3 = new ArrayList(rl2.t0(list4, 10));
                it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(a4e.a((vtg) it3.next()));
                }
                n4eVar.v = null;
                n4eVar.w = null;
                n4eVar.x = null;
                n4eVar.y = null;
                n4eVar.z = null;
                n4eVar.D = 6;
                if (j4eVar.g(wv0Var5, arrayList3, n4eVar) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 6:
                Set set6 = n4eVar.x;
                d26.N(objA);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x02a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0225  */
    /* JADX WARN: Code duplicated, block: B:68:0x0240 A[LOOP:3: B:66:0x023a->B:68:0x0240, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x026b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0278  */
    /* JADX WARN: Code duplicated, block: B:77:0x028d A[LOOP:1: B:75:0x0287->B:77:0x028d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ab  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x03b1 -> B:107:0x03b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x026b -> B:72:0x0270). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.wv0 r25, java.util.ArrayList r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.b(wv0, java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0137  */
    /* JADX WARN: Code duplicated, block: B:42:0x013e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f3, code lost:
    
        if (r4 != r13) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.x1j r23, java.util.HashSet r24, java.util.HashSet r25, boolean r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.d(x1j, java.util.HashSet, java.util.HashSet, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008c, code lost:
    
        if (r7 == r5) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.x1j r8, java.util.HashSet r9, java.lang.String r10, defpackage.gt5 r11, defpackage.gt5 r12, defpackage.la3 r13) {
        /*
            r7 = this;
            boolean r0 = r13 instanceof defpackage.r4e
            if (r0 == 0) goto L13
            r0 = r13
            r4e r0 = (defpackage.r4e) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            r4e r0 = new r4e
            r0.<init>(r7, r13)
        L18:
            java.lang.Object r7 = r0.y
            int r13 = r0.A
            r1 = 2
            r2 = 0
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r13 == 0) goto L42
            if (r13 == r3) goto L32
            if (r13 != r1) goto L2c
            defpackage.d26.N(r7)
            goto L8f
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r4
        L32:
            int r8 = r0.x
            ojg r9 = r0.w
            r12 = r9
            gt5 r12 = (defpackage.gt5) r12
            x1j r9 = r0.v
            defpackage.d26.N(r7)
            r6 = r9
            r9 = r8
            r8 = r6
            goto L64
        L42:
            defpackage.d26.N(r7)
            boolean r7 = r9.add(r10)
            r7 = r7 ^ r3
            se6 r9 = r8.t
            se6 r10 = defpackage.se6.u
            if (r9 == r10) goto L98
            r0.v = r8
            r9 = r12
            ojg r9 = (defpackage.ojg) r9
            r0.w = r9
            r0.x = r7
            r0.A = r3
            java.lang.Object r9 = r11.j(r0)
            if (r9 == r5) goto L8e
            r6 = r9
            r9 = r7
            r7 = r6
        L64:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L6e
            r2 = r9
            goto L98
        L6e:
            re6 r7 = r8.u
            re6 r10 = defpackage.re6.t
            if (r7 != r10) goto L98
            if (r9 != 0) goto L97
            java.lang.String r7 = r8.c
            java.lang.String r8 = "unknown"
            boolean r7 = defpackage.e77.i(r7, r8)
            if (r7 == 0) goto L97
            r0.v = r4
            r0.w = r4
            r0.x = r9
            r0.A = r1
            java.lang.Object r7 = r12.j(r0)
            if (r7 != r5) goto L8f
        L8e:
            return r5
        L8f:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L98
        L97:
            r2 = r3
        L98:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.e(x1j, java.util.HashSet, java.lang.String, gt5, gt5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [d5e] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [ja3, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Object f(x1j x1jVar, HashSet hashSet, HashSet hashSet2, boolean z, la3 la3Var) {
        s4e s4eVar;
        String str;
        jc3 jc3Var;
        String str2;
        Object obj;
        Object objM0;
        boolean z2;
        boolean z3;
        ?? r9;
        x1j x1jVar2;
        boolean z4;
        ?? r10;
        ?? r11;
        x1j x1jVar3 = x1jVar;
        HashSet hashSet3 = hashSet;
        HashSet hashSet4 = hashSet2;
        boolean z5 = z;
        if (la3Var instanceof s4e) {
            s4eVar = (s4e) la3Var;
            int i = s4eVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                s4eVar.C = i - Integer.MIN_VALUE;
            } else {
                s4eVar = new s4e(this, la3Var);
            }
        } else {
            s4eVar = new s4e(this, la3Var);
        }
        Object objM1 = s4eVar.A;
        int i2 = s4eVar.C;
        byte b = 0;
        byte b2 = 1;
        ja3 ja3Var = null;
        jc3 jc3Var2 = jc3.q;
        if (i2 == 0) {
            d26.N(objM1);
            str = x1jVar3.f;
            String str3 = x1jVar3.c;
            if (e77.i(str3, "unknown")) {
                z2 = z5;
                z3 = false;
            } else {
                int length = str3.length();
                w1j w1jVar = this.h;
                if (length != 10) {
                    s4eVar.v = x1jVar3;
                    s4eVar.w = hashSet3;
                    s4eVar.x = hashSet4;
                    s4eVar.y = str;
                    s4eVar.z = z5;
                    s4eVar.C = 2;
                    jc3Var = jc3Var2;
                    str2 = str;
                    obj = null;
                    objM1 = leg.M0(s4eVar, new m1j(str2, "movie", str3, ja3Var, (byte) 1), w1jVar.a, true, false);
                    if (objM1 == jc3Var) {
                        return jc3Var;
                    }
                    z2 = z5;
                    if (((Collection) objM1).isEmpty()) {
                        z3 = false;
                        r9 = obj;
                    } else {
                        z3 = true;
                        r9 = obj;
                    }
                    r10 = r9;
                    r10 = r9;
                    if (!hashSet3.contains(str2)) {
                        String strP = bjb.p("movie:", str2);
                        t4e t4eVar = new t4e(this, str2, r9, b);
                        t4e t4eVar2 = new t4e(this, str2, r9, b2);
                        s4eVar.v = x1jVar3;
                        s4eVar.w = r9;
                        s4eVar.x = r9;
                        s4eVar.y = str2;
                        s4eVar.z = z2;
                        s4eVar.C = 3;
                        objM1 = e(x1jVar3, hashSet4, strP, t4eVar, t4eVar2, s4eVar);
                        if (objM1 == jc3Var) {
                            return jc3Var;
                        }
                        x1jVar2 = x1jVar3;
                        z4 = z2;
                        r11 = r9;
                    }
                    return r10;
                }
                s4eVar.v = x1jVar3;
                s4eVar.w = hashSet3;
                s4eVar.x = hashSet4;
                s4eVar.y = str;
                s4eVar.z = z5;
                s4eVar.C = 1;
                objM0 = leg.M0(s4eVar, new ku4(str, str3, ja3Var, (byte) 21), w1jVar.a, true, false);
                if (objM0 == jc3Var2) {
                    return jc3Var2;
                }
                boolean zBooleanValue = ((Boolean) objM0).booleanValue();
                z2 = z5;
                z3 = zBooleanValue;
            }
            r9 = 0;
            jc3Var = jc3Var2;
            str2 = str;
            r10 = r9;
            r10 = r9;
            if (!hashSet3.contains(str2)) {
                String strP2 = bjb.p("movie:", str2);
                t4e t4eVar3 = new t4e(this, str2, r9, b);
                t4e t4eVar4 = new t4e(this, str2, r9, b2);
                s4eVar.v = x1jVar3;
                s4eVar.w = r9;
                s4eVar.x = r9;
                s4eVar.y = str2;
                s4eVar.z = z2;
                s4eVar.C = 3;
                objM1 = e(x1jVar3, hashSet4, strP2, t4eVar3, t4eVar4, s4eVar);
                if (objM1 == jc3Var) {
                    return jc3Var;
                }
                x1jVar2 = x1jVar3;
                z4 = z2;
                r11 = r9;
            }
            return r10;
        }
        if (i2 == 1) {
            boolean z6 = s4eVar.z;
            String str4 = s4eVar.y;
            hashSet4 = s4eVar.x;
            HashSet hashSet5 = s4eVar.w;
            x1j x1jVar4 = s4eVar.v;
            d26.N(objM1);
            z5 = z6;
            x1jVar3 = x1jVar4;
            objM0 = objM1;
            str = str4;
            hashSet3 = hashSet5;
            boolean zBooleanValue2 = ((Boolean) objM0).booleanValue();
            z2 = z5;
            z3 = zBooleanValue2;
            r9 = 0;
            jc3Var = jc3Var2;
            str2 = str;
            r10 = r9;
            r10 = r9;
            if (!hashSet3.contains(str2)) {
                String strP3 = bjb.p("movie:", str2);
                t4e t4eVar5 = new t4e(this, str2, r9, b);
                t4e t4eVar6 = new t4e(this, str2, r9, b2);
                s4eVar.v = x1jVar3;
                s4eVar.w = r9;
                s4eVar.x = r9;
                s4eVar.y = str2;
                s4eVar.z = z2;
                s4eVar.C = 3;
                objM1 = e(x1jVar3, hashSet4, strP3, t4eVar5, t4eVar6, s4eVar);
                if (objM1 == jc3Var) {
                    return jc3Var;
                }
                x1jVar2 = x1jVar3;
                z4 = z2;
                r11 = r9;
            }
            return r10;
        }
        if (i2 == 2) {
            boolean z7 = s4eVar.z;
            String str5 = s4eVar.y;
            hashSet4 = s4eVar.x;
            HashSet hashSet6 = s4eVar.w;
            x1j x1jVar5 = s4eVar.v;
            d26.N(objM1);
            obj = null;
            jc3Var = jc3Var2;
            str2 = str5;
            hashSet3 = hashSet6;
            z5 = z7;
            x1jVar3 = x1jVar5;
            z2 = z5;
            if (((Collection) objM1).isEmpty()) {
                z3 = true;
                r9 = obj;
            } else {
                z3 = false;
                r9 = obj;
            }
            r10 = r9;
            r10 = r9;
            if (!hashSet3.contains(str2) && !z3) {
                String strP4 = bjb.p("movie:", str2);
                t4e t4eVar7 = new t4e(this, str2, r9, b);
                t4e t4eVar8 = new t4e(this, str2, r9, b2);
                s4eVar.v = x1jVar3;
                s4eVar.w = r9;
                s4eVar.x = r9;
                s4eVar.y = str2;
                s4eVar.z = z2;
                s4eVar.C = 3;
                objM1 = e(x1jVar3, hashSet4, strP4, t4eVar7, t4eVar8, s4eVar);
                if (objM1 == jc3Var) {
                    return jc3Var;
                }
                x1jVar2 = x1jVar3;
                z4 = z2;
                r11 = r9;
            }
            return r10;
        }
        if (i2 != 3) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z4 = s4eVar.z;
        String str6 = s4eVar.y;
        x1jVar2 = s4eVar.v;
        d26.N(objM1);
        str2 = str6;
        r11 = 0;
        boolean zBooleanValue3 = ((Boolean) objM1).booleanValue();
        r10 = r11;
        if (!zBooleanValue3 || z4) {
            wh9 wh9Var = wh9.t;
            gu3 gu3Var = gu3.a;
            return new vtg(rmg.u, wh9Var, str2, null, null, null, null, null, gu3.g(x1jVar2.c, "seed"), 0L, null, null, null, null, zBooleanValue3, 130545);
        }
        return r10;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0071 A[PHI: r5
      0x0071: PHI (r5v3 wv0) = (r5v1 wv0), (r5v4 wv0) binds: [B:23:0x006f, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x007c A[PHI: r5
      0x007c: PHI (r5v5 wv0) = (r5v3 wv0), (r5v6 wv0) binds: [B:25:0x007a, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0087 A[PHI: r5
      0x0087: PHI (r5v7 wv0) = (r5v5 wv0), (r5v8 wv0) binds: [B:27:0x0085, B:16:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0092 A[PHI: r5
      0x0092: PHI (r5v9 wv0) = (r5v7 wv0), (r5v10 wv0) binds: [B:29:0x0090, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x009d A[PHI: r5
      0x009d: PHI (r5v11 wv0) = (r5v9 wv0), (r5v12 wv0) binds: [B:31:0x009b, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8 A[PHI: r5
      0x00a8: PHI (r5v13 wv0) = (r5v11 wv0), (r5v14 wv0) binds: [B:33:0x00a6, B:13:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        if (k(r5, r0) == r3) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.wv0 r5, defpackage.la3 r6) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.g(wv0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ac, code lost:
    
        if (r2 == r12) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.HashSet, wv0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.wv0 r31, defpackage.la3 r32) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.h(wv0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x0157  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList, java.util.HashMap, java.util.Iterator, n45, wh9, wv0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b1 -> B:41:0x0155). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00c3 -> B:36:0x00ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00e4 -> B:35:0x00e5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object i(defpackage.wv0 r33, defpackage.la3 r34) {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.i(wv0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:42:0x0109  */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:49:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:52:0x013e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:56:0x0174  */
    /* JADX WARN: Code duplicated, block: B:59:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:62:0x021d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0237 A[PHI: r0 r3 r24 r25 r29 r31 r32 r33 r36
      0x0237: PHI (r0v5 java.util.HashSet) = (r0v4 java.util.HashSet), (r0v8 java.util.HashSet), (r0v9 java.util.HashSet) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r3v10 java.util.HashSet) = (r3v9 java.util.HashSet), (r3v14 java.util.HashSet), (r3v15 java.util.HashSet) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r24v1 java.util.HashSet) = (r24v0 java.util.HashSet), (r24v4 java.util.HashSet), (r24v5 java.util.HashSet) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r25v1 int) = (r25v0 int), (r25v4 int), (r25v5 int) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r29v1 int) = (r29v0 int), (r29v4 int), (r29v5 int) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r31v1 java.util.ArrayList) = (r31v0 java.util.ArrayList), (r31v4 java.util.ArrayList), (r31v5 java.util.ArrayList) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r32v1 wv0) = (r32v0 wv0), (r32v4 wv0), (r32v5 wv0) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r33v2 java.lang.Object) = (r33v1 java.lang.Object), (r33v5 java.lang.Object), (r33v6 java.lang.Object) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x0237: PHI (r36v2 int) = (r36v1 int), (r36v5 int), (r36v6 int) binds: [B:63:0x0235, B:60:0x01f4, B:58:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0239  */
    /* JADX WARN: Code duplicated, block: B:67:0x0263  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x0152, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [de6, java.util.HashSet, wv0] */
    public final Object j(wv0 wv0Var, la3 la3Var) {
        x4e x4eVar;
        wv0 wv0Var2;
        HashSet hashSet;
        wv0 wv0Var3;
        HashSet hashSetW1;
        Object objT;
        HashSet hashSet2;
        wv0 wv0Var4;
        HashSet hashSet3;
        HashSet hashSetW2;
        int i;
        de6 de6Var;
        de6 de6Var2;
        de6 de6Var3;
        HashSet hashSet4;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i2;
        Object obj;
        tc6 tc6Var;
        int iOrdinal;
        int i3;
        int i4;
        HashSet hashSet5;
        ArrayList arrayList3;
        HashSet hashSet6;
        int i5;
        Object obj2;
        HashSet hashSet7;
        wv0 wv0Var5;
        vtg vtgVar;
        if (la3Var instanceof x4e) {
            x4eVar = (x4e) la3Var;
            int i6 = x4eVar.D;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                x4eVar.D = i6 - Integer.MIN_VALUE;
            } else {
                x4eVar = new x4e(this, la3Var);
            }
        } else {
            x4eVar = new x4e(this, la3Var);
        }
        Object objO = x4eVar.B;
        int i7 = x4eVar.D;
        rmg rmgVar = rmg.J;
        utg utgVar = this.j;
        int i8 = 1;
        vtg vtgVar2 = null;
        Object[] objArr = 0;
        Object obj3 = jc3.q;
        if (i7 == 0) {
            d26.N(objO);
            wh9 wh9Var = wh9.u;
            wv0Var2 = wv0Var;
            x4eVar.v = wv0Var2;
            x4eVar.D = 1;
            objO = utgVar.o(rmgVar, wh9Var, x4eVar);
            if (objO != obj3) {
            }
            return obj3;
        }
        if (i7 == 1) {
            wv0Var2 = x4eVar.v;
            d26.N(objO);
        } else {
            if (i7 == 2) {
                hashSet = x4eVar.w;
                wv0Var3 = x4eVar.v;
                d26.N(objO);
                hashSetW1 = ql2.w1((Iterable) objO);
                vh9 vh9Var = wh9.Companion;
                x4eVar.v = wv0Var3;
                x4eVar.w = hashSet;
                x4eVar.x = hashSetW1;
                x4eVar.D = 3;
                objT = utgVar.t(rmgVar, x4eVar);
                if (objT != obj3) {
                    hashSet2 = hashSetW1;
                    objO = objT;
                    wv0Var4 = wv0Var3;
                    hashSet3 = hashSet;
                    hashSetW2 = ql2.w1((Iterable) objO);
                    i = !this.n.b(wv0Var4, ty1.W, wh9.v) ? 1 : 0;
                    if (wv0Var4 == wv0.w) {
                        de6Var = de6.u;
                    } else {
                        de6Var = null;
                    }
                    x4eVar.v = wv0Var4;
                    x4eVar.w = hashSet3;
                    x4eVar.x = hashSet2;
                    x4eVar.y = hashSetW2;
                    x4eVar.z = de6Var;
                    x4eVar.A = i;
                    x4eVar.D = 4;
                    sc6 sc6Var = this.g;
                    de6Var2 = de6Var;
                    objO = leg.M0(x4eVar, new vi(sc6Var, objArr == true ? 1 : 0, (byte) 9), sc6Var.a, true, false);
                    if (objO != obj3) {
                        de6Var3 = de6Var2;
                        hashSet4 = hashSetW2;
                        arrayList = new ArrayList();
                        for (Object obj4 : (Iterable) objO) {
                            if (((tc6) obj4).g() != de6Var3) {
                                arrayList.add(obj4);
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            int i9 = i2 + 1;
                            tc6Var = (tc6) arrayList.get(i2);
                            iOrdinal = tc6Var.c().ordinal();
                            if (iOrdinal != 0) {
                                i3 = i;
                                i4 = size;
                                hashSet5 = hashSet4;
                                arrayList3 = arrayList;
                                hashSet6 = hashSet2;
                                i5 = i8;
                                obj2 = obj3;
                                hashSet7 = hashSet3;
                                wv0Var5 = wv0Var4;
                                if (hashSet6.contains(tc6Var.a())) {
                                    vtgVar2 = null;
                                } else {
                                    vtgVar = new vtg(rmgVar, wh9.t, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                                    vtgVar2 = vtgVar;
                                }
                            } else if (iOrdinal != i8) {
                                i3 = i;
                                i4 = size;
                                hashSet5 = hashSet4;
                                arrayList3 = arrayList;
                                hashSet6 = hashSet2;
                                i5 = i8;
                                obj2 = obj3;
                                hashSet7 = hashSet3;
                                wv0Var5 = wv0Var4;
                                if (hashSet7.contains(tc6Var.a())) {
                                    vtgVar2 = null;
                                } else {
                                    vtgVar = new vtg(rmgVar, wh9.u, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                                    vtgVar2 = vtgVar;
                                }
                            } else if (iOrdinal != 2) {
                                i3 = i;
                                i4 = size;
                                hashSet5 = hashSet4;
                                arrayList3 = arrayList;
                                hashSet6 = hashSet2;
                                obj2 = obj3;
                                hashSet7 = hashSet3;
                                wv0Var5 = wv0Var4;
                                i5 = 1;
                            } else {
                                if (i == 0) {
                                    if (!hashSet4.contains(tc6Var.a() + ":" + tc6Var.f())) {
                                        hashSet5 = hashSet4;
                                        i4 = size;
                                        i5 = 1;
                                        arrayList3 = arrayList;
                                        obj2 = obj3;
                                        wv0Var5 = wv0Var4;
                                        hashSet7 = hashSet3;
                                        i3 = i;
                                        hashSet6 = hashSet2;
                                        vtgVar = new vtg(rmgVar, wh9.v, tc6Var.a(), new Integer(tc6Var.f()), null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253921);
                                        vtgVar2 = vtgVar;
                                    }
                                }
                                i3 = i;
                                i4 = size;
                                hashSet5 = hashSet4;
                                arrayList3 = arrayList;
                                hashSet6 = hashSet2;
                                obj2 = obj3;
                                hashSet7 = hashSet3;
                                wv0Var5 = wv0Var4;
                                i5 = 1;
                                vtgVar2 = null;
                            }
                            if (vtgVar2 != null) {
                                arrayList2.add(vtgVar2);
                            }
                            hashSet3 = hashSet7;
                            hashSet2 = hashSet6;
                            i2 = i9;
                            hashSet4 = hashSet5;
                            size = i4;
                            i8 = i5;
                            arrayList = arrayList3;
                            wv0Var4 = wv0Var5;
                            obj3 = obj2;
                            vtgVar2 = null;
                            i = i3;
                        }
                        ?? r4 = vtgVar2;
                        obj = obj3;
                        x4eVar.v = r4;
                        x4eVar.w = r4;
                        x4eVar.x = r4;
                        x4eVar.y = r4;
                        x4eVar.z = r4;
                        x4eVar.A = i;
                        x4eVar.D = 5;
                        if (a(wv0Var4, arrayList2, x4eVar) == obj) {
                            return obj;
                        }
                    }
                }
                return obj3;
            }
            if (i7 == 3) {
                HashSet hashSet8 = x4eVar.x;
                HashSet hashSet9 = x4eVar.w;
                wv0 wv0Var6 = x4eVar.v;
                d26.N(objO);
                hashSet3 = hashSet9;
                wv0Var4 = wv0Var6;
                hashSet2 = hashSet8;
                hashSetW2 = ql2.w1((Iterable) objO);
                i = !this.n.b(wv0Var4, ty1.W, wh9.v) ? 1 : 0;
                if (wv0Var4 == wv0.w) {
                    de6Var = de6.u;
                } else {
                    de6Var = null;
                }
                x4eVar.v = wv0Var4;
                x4eVar.w = hashSet3;
                x4eVar.x = hashSet2;
                x4eVar.y = hashSetW2;
                x4eVar.z = de6Var;
                x4eVar.A = i;
                x4eVar.D = 4;
                sc6 sc6Var2 = this.g;
                de6Var2 = de6Var;
                objO = leg.M0(x4eVar, new vi(sc6Var2, objArr == true ? 1 : 0, (byte) 9), sc6Var2.a, true, false);
                if (objO != obj3) {
                    de6Var3 = de6Var2;
                    hashSet4 = hashSetW2;
                    arrayList = new ArrayList();
                    while (r1.hasNext()) {
                        if (((tc6) obj4).g() != de6Var3) {
                            arrayList.add(obj4);
                        }
                    }
                    arrayList2 = new ArrayList();
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        int i10 = i2 + 1;
                        tc6Var = (tc6) arrayList.get(i2);
                        iOrdinal = tc6Var.c().ordinal();
                        if (iOrdinal != 0) {
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            i5 = i8;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            if (hashSet6.contains(tc6Var.a())) {
                                vtgVar2 = null;
                            } else {
                                vtgVar = new vtg(rmgVar, wh9.t, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                                vtgVar2 = vtgVar;
                            }
                        } else if (iOrdinal != i8) {
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            i5 = i8;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            if (hashSet7.contains(tc6Var.a())) {
                                vtgVar = new vtg(rmgVar, wh9.u, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                                vtgVar2 = vtgVar;
                            } else {
                                vtgVar2 = null;
                            }
                        } else if (iOrdinal != 2) {
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            i5 = 1;
                        } else {
                            if (i == 0) {
                                if (!hashSet4.contains(tc6Var.a() + ":" + tc6Var.f())) {
                                    hashSet5 = hashSet4;
                                    i4 = size;
                                    i5 = 1;
                                    arrayList3 = arrayList;
                                    obj2 = obj3;
                                    wv0Var5 = wv0Var4;
                                    hashSet7 = hashSet3;
                                    i3 = i;
                                    hashSet6 = hashSet2;
                                    vtgVar = new vtg(rmgVar, wh9.v, tc6Var.a(), new Integer(tc6Var.f()), null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253921);
                                    vtgVar2 = vtgVar;
                                }
                            }
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            i5 = 1;
                            vtgVar2 = null;
                        }
                        if (vtgVar2 != null) {
                            arrayList2.add(vtgVar2);
                        }
                        hashSet3 = hashSet7;
                        hashSet2 = hashSet6;
                        i2 = i10;
                        hashSet4 = hashSet5;
                        size = i4;
                        i8 = i5;
                        arrayList = arrayList3;
                        wv0Var4 = wv0Var5;
                        obj3 = obj2;
                        vtgVar2 = null;
                        i = i3;
                    }
                    ?? r5 = vtgVar2;
                    obj = obj3;
                    x4eVar.v = r5;
                    x4eVar.w = r5;
                    x4eVar.x = r5;
                    x4eVar.y = r5;
                    x4eVar.z = r5;
                    x4eVar.A = i;
                    x4eVar.D = 5;
                    if (a(wv0Var4, arrayList2, x4eVar) == obj) {
                        return obj;
                    }
                }
                return obj3;
            }
            if (i7 == 4) {
                i = x4eVar.A;
                de6Var3 = x4eVar.z;
                hashSetW2 = x4eVar.y;
                hashSet2 = x4eVar.x;
                hashSet3 = x4eVar.w;
                wv0Var4 = x4eVar.v;
                d26.N(objO);
                hashSet4 = hashSetW2;
                arrayList = new ArrayList();
                while (r1.hasNext()) {
                    if (((tc6) obj4).g() != de6Var3) {
                        arrayList.add(obj4);
                    }
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                i2 = 0;
                while (i2 < size) {
                    int i11 = i2 + 1;
                    tc6Var = (tc6) arrayList.get(i2);
                    iOrdinal = tc6Var.c().ordinal();
                    if (iOrdinal != 0) {
                        i3 = i;
                        i4 = size;
                        hashSet5 = hashSet4;
                        arrayList3 = arrayList;
                        hashSet6 = hashSet2;
                        i5 = i8;
                        obj2 = obj3;
                        hashSet7 = hashSet3;
                        wv0Var5 = wv0Var4;
                        if (hashSet6.contains(tc6Var.a())) {
                            vtgVar2 = null;
                        } else {
                            vtgVar = new vtg(rmgVar, wh9.t, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                            vtgVar2 = vtgVar;
                        }
                    } else if (iOrdinal != i8) {
                        i3 = i;
                        i4 = size;
                        hashSet5 = hashSet4;
                        arrayList3 = arrayList;
                        hashSet6 = hashSet2;
                        i5 = i8;
                        obj2 = obj3;
                        hashSet7 = hashSet3;
                        wv0Var5 = wv0Var4;
                        if (hashSet7.contains(tc6Var.a())) {
                            vtgVar = new vtg(rmgVar, wh9.u, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                            vtgVar2 = vtgVar;
                        } else {
                            vtgVar2 = null;
                        }
                    } else if (iOrdinal != 2) {
                        i3 = i;
                        i4 = size;
                        hashSet5 = hashSet4;
                        arrayList3 = arrayList;
                        hashSet6 = hashSet2;
                        obj2 = obj3;
                        hashSet7 = hashSet3;
                        wv0Var5 = wv0Var4;
                        i5 = 1;
                    } else {
                        if (i == 0) {
                            if (!hashSet4.contains(tc6Var.a() + ":" + tc6Var.f())) {
                                hashSet5 = hashSet4;
                                i4 = size;
                                i5 = 1;
                                arrayList3 = arrayList;
                                obj2 = obj3;
                                wv0Var5 = wv0Var4;
                                hashSet7 = hashSet3;
                                i3 = i;
                                hashSet6 = hashSet2;
                                vtgVar = new vtg(rmgVar, wh9.v, tc6Var.a(), new Integer(tc6Var.f()), null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253921);
                                vtgVar2 = vtgVar;
                            }
                        }
                        i3 = i;
                        i4 = size;
                        hashSet5 = hashSet4;
                        arrayList3 = arrayList;
                        hashSet6 = hashSet2;
                        obj2 = obj3;
                        hashSet7 = hashSet3;
                        wv0Var5 = wv0Var4;
                        i5 = 1;
                        vtgVar2 = null;
                    }
                    if (vtgVar2 != null) {
                        arrayList2.add(vtgVar2);
                    }
                    hashSet3 = hashSet7;
                    hashSet2 = hashSet6;
                    i2 = i11;
                    hashSet4 = hashSet5;
                    size = i4;
                    i8 = i5;
                    arrayList = arrayList3;
                    wv0Var4 = wv0Var5;
                    obj3 = obj2;
                    vtgVar2 = null;
                    i = i3;
                }
                ?? r6 = vtgVar2;
                obj = obj3;
                x4eVar.v = r6;
                x4eVar.w = r6;
                x4eVar.x = r6;
                x4eVar.y = r6;
                x4eVar.z = r6;
                x4eVar.A = i;
                x4eVar.D = 5;
                if (a(wv0Var4, arrayList2, x4eVar) == obj) {
                    return obj;
                }
            } else {
                if (i7 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objO);
            }
        }
        return woi.a;
        HashSet hashSetW3 = ql2.w1((Iterable) objO);
        wh9 wh9Var2 = wh9.t;
        x4eVar.v = wv0Var2;
        x4eVar.w = hashSetW3;
        x4eVar.D = 2;
        Object objO2 = utgVar.o(rmgVar, wh9Var2, x4eVar);
        if (objO2 != obj3) {
            wv0 wv0Var7 = wv0Var2;
            hashSet = hashSetW3;
            objO = objO2;
            wv0Var3 = wv0Var7;
            hashSetW1 = ql2.w1((Iterable) objO);
            vh9 vh9Var2 = wh9.Companion;
            x4eVar.v = wv0Var3;
            x4eVar.w = hashSet;
            x4eVar.x = hashSetW1;
            x4eVar.D = 3;
            objT = utgVar.t(rmgVar, x4eVar);
            if (objT != obj3) {
                hashSet2 = hashSetW1;
                objO = objT;
                wv0Var4 = wv0Var3;
                hashSet3 = hashSet;
                hashSetW2 = ql2.w1((Iterable) objO);
                i = !this.n.b(wv0Var4, ty1.W, wh9.v) ? 1 : 0;
                if (wv0Var4 == wv0.w) {
                    de6Var = de6.u;
                } else {
                    de6Var = null;
                }
                x4eVar.v = wv0Var4;
                x4eVar.w = hashSet3;
                x4eVar.x = hashSet2;
                x4eVar.y = hashSetW2;
                x4eVar.z = de6Var;
                x4eVar.A = i;
                x4eVar.D = 4;
                sc6 sc6Var3 = this.g;
                de6Var2 = de6Var;
                objO = leg.M0(x4eVar, new vi(sc6Var3, objArr == true ? 1 : 0, (byte) 9), sc6Var3.a, true, false);
                if (objO != obj3) {
                    de6Var3 = de6Var2;
                    hashSet4 = hashSetW2;
                    arrayList = new ArrayList();
                    while (r1.hasNext()) {
                        if (((tc6) obj4).g() != de6Var3) {
                            arrayList.add(obj4);
                        }
                    }
                    arrayList2 = new ArrayList();
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        int i12 = i2 + 1;
                        tc6Var = (tc6) arrayList.get(i2);
                        iOrdinal = tc6Var.c().ordinal();
                        if (iOrdinal != 0) {
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            i5 = i8;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            if (hashSet6.contains(tc6Var.a())) {
                                vtgVar2 = null;
                            } else {
                                vtgVar = new vtg(rmgVar, wh9.t, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                                vtgVar2 = vtgVar;
                            }
                        } else if (iOrdinal != i8) {
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            i5 = i8;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            if (hashSet7.contains(tc6Var.a())) {
                                vtgVar = new vtg(rmgVar, wh9.u, tc6Var.a(), null, null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253937);
                                vtgVar2 = vtgVar;
                            } else {
                                vtgVar2 = null;
                            }
                        } else if (iOrdinal != 2) {
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            i5 = 1;
                        } else {
                            if (i == 0) {
                                if (!hashSet4.contains(tc6Var.a() + ":" + tc6Var.f())) {
                                    hashSet5 = hashSet4;
                                    i4 = size;
                                    i5 = 1;
                                    arrayList3 = arrayList;
                                    obj2 = obj3;
                                    wv0Var5 = wv0Var4;
                                    hashSet7 = hashSet3;
                                    i3 = i;
                                    hashSet6 = hashSet2;
                                    vtgVar = new vtg(rmgVar, wh9.v, tc6Var.a(), new Integer(tc6Var.f()), null, null, null, null, null, 0L, tc6Var.g().name(), null, null, null, false, 253921);
                                    vtgVar2 = vtgVar;
                                }
                            }
                            i3 = i;
                            i4 = size;
                            hashSet5 = hashSet4;
                            arrayList3 = arrayList;
                            hashSet6 = hashSet2;
                            obj2 = obj3;
                            hashSet7 = hashSet3;
                            wv0Var5 = wv0Var4;
                            i5 = 1;
                            vtgVar2 = null;
                        }
                        if (vtgVar2 != null) {
                            arrayList2.add(vtgVar2);
                        }
                        hashSet3 = hashSet7;
                        hashSet2 = hashSet6;
                        i2 = i12;
                        hashSet4 = hashSet5;
                        size = i4;
                        i8 = i5;
                        arrayList = arrayList3;
                        wv0Var4 = wv0Var5;
                        obj3 = obj2;
                        vtgVar2 = null;
                        i = i3;
                    }
                    ?? r7 = vtgVar2;
                    obj = obj3;
                    x4eVar.v = r7;
                    x4eVar.w = r7;
                    x4eVar.x = r7;
                    x4eVar.y = r7;
                    x4eVar.z = r7;
                    x4eVar.A = i;
                    x4eVar.D = 5;
                    if (a(wv0Var4, arrayList2, x4eVar) == obj) {
                        return obj;
                    }
                    return woi.a;
                }
            }
        }
        return obj3;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0379  */
    /* JADX WARN: Code duplicated, block: B:78:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x016a -> B:40:0x0183). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01f4 -> B:51:0x01fc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0252 -> B:57:0x0254). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x03a9 -> B:79:0x03ad). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(defpackage.wv0 r42, defpackage.la3 r43) {
        /*
            Method dump skipped, instruction units count: 1050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.k(wv0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:39:0x0102  */
    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:44:0x012c  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:52:0x015d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0183  */
    /* JADX WARN: Code duplicated, block: B:56:0x019f  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0206  */
    /* JADX WARN: Code duplicated, block: B:67:0x0212  */
    /* JADX WARN: Code duplicated, block: B:72:0x0241  */
    /* JADX WARN: Code duplicated, block: B:74:0x024f  */
    /* JADX WARN: Code duplicated, block: B:76:0x025f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0274  */
    /* JADX WARN: Code duplicated, block: B:79:0x0279  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x0280  */
    /* JADX WARN: Code duplicated, block: B:83:0x0286  */
    /* JADX WARN: Code duplicated, block: B:86:0x028e  */
    /* JADX WARN: Code duplicated, block: B:88:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:93:0x02e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x022e A[EDGE_INSN: B:94:0x022e->B:69:0x022e BREAK  A[LOOP:0: B:48:0x0145->B:68:0x021f], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x015d, please report this as an issue */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.HashSet, java.util.List, wv0] */
    public final Object l(wv0 wv0Var, la3 la3Var) {
        z4e z4eVar;
        boolean zB;
        boolean z;
        wv0 wv0Var2;
        boolean z2;
        boolean z3;
        HashSet hashSet;
        HashSet hashSetW1;
        HashSet hashSet2;
        HashSet hashSet3;
        List list;
        boolean z4;
        Object objM0;
        wv0 wv0Var3;
        List<lv4> list2;
        HashSet hashSet4;
        boolean z5;
        Object objM1;
        List list3;
        HashSet hashSet5;
        HashSet hashSet6;
        pw7 pw7VarW;
        Iterator it;
        String str;
        pw7 pw7Var;
        HashSet hashSet7;
        wv0 wv0Var4;
        Object obj;
        List listN;
        Integer num;
        int i;
        int i2;
        String str2;
        int iIntValue;
        Double d;
        double dDoubleValue;
        String strValueOf;
        String strB;
        xzd xzdVar;
        Integer numL;
        Iterator it2;
        HashSet hashSet8;
        pw7 pw7Var2;
        HashSet hashSet9;
        wv0 wv0Var5;
        ja3 ja3Var;
        Object obj2;
        int iIntValue2;
        Double dM;
        double dDoubleValue2;
        String strValueOf2;
        String strF;
        wv0 wv0Var6 = wv0Var;
        if (la3Var instanceof z4e) {
            z4eVar = (z4e) la3Var;
            int i3 = z4eVar.D;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                z4eVar.D = i3 - Integer.MIN_VALUE;
            } else {
                z4eVar = new z4e(this, la3Var);
            }
        } else {
            z4eVar = new z4e(this, la3Var);
        }
        Object obj3 = z4eVar.B;
        int i4 = z4eVar.D;
        rmg rmgVar = rmg.x;
        mp4 mp4Var = mp4.q;
        utg utgVar = this.j;
        woi woiVar = woi.a;
        int i5 = 2;
        ja3 ja3Var2 = null;
        Object obj4 = jc3.q;
        if (i4 == 0) {
            d26.N(obj3);
            wh9 wh9Var = wh9.v;
            gw0 gw0Var = this.n;
            ty1 ty1Var = ty1.B;
            boolean zB2 = gw0Var.b(wv0Var6, ty1Var, wh9Var);
            zB = gw0Var.b(wv0Var6, ty1Var, wh9.w);
            if (zB2 || zB) {
                z4eVar.v = wv0Var6;
                z4eVar.z = zB2;
                z4eVar.A = zB;
                z4eVar.D = 1;
                Object objT = utgVar.t(rmgVar, z4eVar);
                if (objT != obj4) {
                    z = zB2;
                    obj3 = objT;
                }
                return obj4;
            }
            return woiVar;
        }
        if (i4 == 1) {
            boolean z6 = z4eVar.A;
            boolean z7 = z4eVar.z;
            wv0 wv0Var7 = z4eVar.v;
            d26.N(obj3);
            zB = z6;
            wv0Var6 = wv0Var7;
            z = z7;
        } else {
            if (i4 == 2) {
                z2 = z4eVar.A;
                z3 = z4eVar.z;
                hashSet = z4eVar.w;
                wv0Var2 = z4eVar.v;
                d26.N(obj3);
                hashSetW1 = ql2.w1((Iterable) obj3);
                if (z3) {
                    hashSet2 = hashSet;
                    hashSet3 = hashSetW1;
                    list = mp4Var;
                    wv0Var3 = wv0Var2;
                    if (z2) {
                        z4eVar.v = wv0Var3;
                        z4eVar.w = hashSet2;
                        z4eVar.x = hashSet3;
                        z4eVar.y = list;
                        z4eVar.z = z3;
                        z4eVar.A = z2;
                        z4eVar.D = 4;
                        z5 = z2;
                        objM1 = leg.M0(z4eVar, new p90(i5, ja3Var2, (byte) 7), this.d.a, true, false);
                        if (objM1 != obj4) {
                            list3 = list;
                            hashSet5 = hashSet3;
                            hashSet6 = hashSet2;
                            obj3 = objM1;
                            z2 = z5;
                        }
                    } else {
                        list2 = mp4Var;
                        hashSet4 = hashSet2;
                    }
                    pw7VarW = bn1.w();
                    it = list.iterator();
                    while (true) {
                        str = ":";
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        xzdVar = (xzd) it.next();
                        numL = xzdVar.l();
                        if (numL != null) {
                            iIntValue2 = numL.intValue();
                            it2 = it;
                            if (hashSet4.contains(xzdVar.i() + ":" + xzdVar.h())) {
                                hashSet8 = hashSet4;
                                pw7Var2 = pw7VarW;
                                hashSet9 = hashSet3;
                                wv0Var5 = wv0Var3;
                                obj2 = obj4;
                                ja3Var = null;
                            } else {
                                HashSet hashSet10 = hashSet4;
                                pw7Var2 = pw7VarW;
                                wh9 wh9Var2 = wh9.v;
                                HashSet hashSet11 = hashSet3;
                                String strI = xzdVar.i();
                                Integer num2 = new Integer(xzdVar.h());
                                dM = xzdVar.m();
                                if (dM != null) {
                                    dDoubleValue2 = dM.doubleValue();
                                } else {
                                    dDoubleValue2 = iIntValue2;
                                }
                                if (dDoubleValue2 % 1.0d == 0.0d) {
                                    strValueOf2 = String.valueOf((int) dDoubleValue2);
                                } else {
                                    strValueOf2 = String.valueOf(dDoubleValue2);
                                }
                                strF = xzdVar.f();
                                if (strF == null) {
                                    gu3 gu3Var = gu3.a;
                                    strF = gu3.B();
                                }
                                String str3 = strF;
                                rmgVar = rmgVar;
                                obj2 = obj4;
                                hashSet9 = hashSet11;
                                hashSet8 = hashSet10;
                                ja3Var = null;
                                wv0Var5 = wv0Var3;
                                pw7Var2.add(new vtg(rmgVar, wh9Var2, strI, num2, null, strValueOf2, str3, null, null, 0L, null, null, null, null, false, 261921));
                            }
                        } else {
                            it2 = it;
                            hashSet8 = hashSet4;
                            pw7Var2 = pw7VarW;
                            hashSet9 = hashSet3;
                            wv0Var5 = wv0Var3;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                        }
                        hashSet4 = hashSet8;
                        hashSet3 = hashSet9;
                        ja3Var2 = ja3Var;
                        pw7VarW = pw7Var2;
                        wv0Var3 = wv0Var5;
                        z2 = z2;
                        obj4 = obj2;
                        it = it2;
                    }
                    boolean z8 = z2;
                    pw7Var = pw7VarW;
                    hashSet7 = hashSet3;
                    wv0Var4 = wv0Var3;
                    ?? r1 = ja3Var2;
                    obj = obj4;
                    for (lv4 lv4Var : list2) {
                        num = lv4Var.l;
                        i = lv4Var.d;
                        i2 = lv4Var.c;
                        if (num != null) {
                            iIntValue = num.intValue();
                            if (hashSet7.contains(lra.n(i2, i, lv4Var.b, str, str))) {
                                str2 = str;
                            } else {
                                wh9 wh9Var3 = wh9.w;
                                String str4 = lv4Var.b;
                                Integer num3 = new Integer(i2);
                                Integer num4 = new Integer(i);
                                d = lv4Var.m;
                                if (d != null) {
                                    dDoubleValue = d.doubleValue();
                                } else {
                                    dDoubleValue = iIntValue;
                                }
                                if (dDoubleValue % 1.0d == 0.0d) {
                                    strValueOf = String.valueOf((int) dDoubleValue);
                                } else {
                                    strValueOf = String.valueOf(dDoubleValue);
                                }
                                strB = lv4Var.n;
                                if (strB == null) {
                                    gu3 gu3Var2 = gu3.a;
                                    strB = gu3.B();
                                }
                                str2 = str;
                                pw7Var.add(new vtg(rmgVar, wh9Var3, str4, num3, num4, strValueOf, strB, null, null, 0L, null, null, null, null, false, 261889));
                            }
                        } else {
                            str2 = str;
                        }
                        str = str2;
                    }
                    listN = bn1.n(pw7Var);
                    z4eVar.v = r1;
                    z4eVar.w = r1;
                    z4eVar.x = r1;
                    z4eVar.y = r1;
                    z4eVar.z = z3;
                    z4eVar.A = z8;
                    z4eVar.D = 5;
                    if (a(wv0Var4, listN, z4eVar) == obj) {
                        return obj;
                    }
                    return woiVar;
                }
                z4eVar.v = wv0Var2;
                z4eVar.w = hashSet;
                z4eVar.x = hashSetW1;
                z4eVar.z = z3;
                z4eVar.A = z2;
                z4eVar.D = 3;
                z4 = z2;
                objM0 = leg.M0(z4eVar, new p90(i5, ja3Var2, (byte) 27), this.c.a, true, false);
                if (objM0 != obj4) {
                    hashSet2 = hashSet;
                    hashSet3 = hashSetW1;
                    obj3 = objM0;
                    z2 = z4;
                    list = (List) obj3;
                    wv0Var3 = wv0Var2;
                    if (z2) {
                        z4eVar.v = wv0Var3;
                        z4eVar.w = hashSet2;
                        z4eVar.x = hashSet3;
                        z4eVar.y = list;
                        z4eVar.z = z3;
                        z4eVar.A = z2;
                        z4eVar.D = 4;
                        z5 = z2;
                        objM1 = leg.M0(z4eVar, new p90(i5, ja3Var2, (byte) 7), this.d.a, true, false);
                        if (objM1 != obj4) {
                            list3 = list;
                            hashSet5 = hashSet3;
                            hashSet6 = hashSet2;
                            obj3 = objM1;
                            z2 = z5;
                        }
                    } else {
                        list2 = mp4Var;
                        hashSet4 = hashSet2;
                    }
                    pw7VarW = bn1.w();
                    it = list.iterator();
                    while (true) {
                        str = ":";
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        xzdVar = (xzd) it.next();
                        numL = xzdVar.l();
                        if (numL != null) {
                            iIntValue2 = numL.intValue();
                            it2 = it;
                            if (hashSet4.contains(xzdVar.i() + ":" + xzdVar.h())) {
                                HashSet hashSet12 = hashSet4;
                                pw7Var2 = pw7VarW;
                                wh9 wh9Var4 = wh9.v;
                                HashSet hashSet13 = hashSet3;
                                String strI2 = xzdVar.i();
                                Integer num5 = new Integer(xzdVar.h());
                                dM = xzdVar.m();
                                if (dM != null) {
                                    dDoubleValue2 = dM.doubleValue();
                                } else {
                                    dDoubleValue2 = iIntValue2;
                                }
                                if (dDoubleValue2 % 1.0d == 0.0d) {
                                    strValueOf2 = String.valueOf((int) dDoubleValue2);
                                } else {
                                    strValueOf2 = String.valueOf(dDoubleValue2);
                                }
                                strF = xzdVar.f();
                                if (strF == null) {
                                    gu3 gu3Var3 = gu3.a;
                                    strF = gu3.B();
                                }
                                String str5 = strF;
                                rmgVar = rmgVar;
                                obj2 = obj4;
                                hashSet9 = hashSet13;
                                hashSet8 = hashSet12;
                                ja3Var = null;
                                wv0Var5 = wv0Var3;
                                pw7Var2.add(new vtg(rmgVar, wh9Var4, strI2, num5, null, strValueOf2, str5, null, null, 0L, null, null, null, null, false, 261921));
                            } else {
                                hashSet8 = hashSet4;
                                pw7Var2 = pw7VarW;
                                hashSet9 = hashSet3;
                                wv0Var5 = wv0Var3;
                                obj2 = obj4;
                                ja3Var = null;
                            }
                        } else {
                            it2 = it;
                            hashSet8 = hashSet4;
                            pw7Var2 = pw7VarW;
                            hashSet9 = hashSet3;
                            wv0Var5 = wv0Var3;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                        }
                        hashSet4 = hashSet8;
                        hashSet3 = hashSet9;
                        ja3Var2 = ja3Var;
                        pw7VarW = pw7Var2;
                        wv0Var3 = wv0Var5;
                        z2 = z2;
                        obj4 = obj2;
                        it = it2;
                    }
                    boolean z9 = z2;
                    pw7Var = pw7VarW;
                    hashSet7 = hashSet3;
                    wv0Var4 = wv0Var3;
                    ?? r2 = ja3Var2;
                    obj = obj4;
                    while (r24.hasNext()) {
                        num = lv4Var.l;
                        i = lv4Var.d;
                        i2 = lv4Var.c;
                        if (num != null) {
                            iIntValue = num.intValue();
                            if (hashSet7.contains(lra.n(i2, i, lv4Var.b, str, str))) {
                                wh9 wh9Var5 = wh9.w;
                                String str6 = lv4Var.b;
                                Integer num6 = new Integer(i2);
                                Integer num7 = new Integer(i);
                                d = lv4Var.m;
                                if (d != null) {
                                    dDoubleValue = d.doubleValue();
                                } else {
                                    dDoubleValue = iIntValue;
                                }
                                if (dDoubleValue % 1.0d == 0.0d) {
                                    strValueOf = String.valueOf((int) dDoubleValue);
                                } else {
                                    strValueOf = String.valueOf(dDoubleValue);
                                }
                                strB = lv4Var.n;
                                if (strB == null) {
                                    gu3 gu3Var4 = gu3.a;
                                    strB = gu3.B();
                                }
                                str2 = str;
                                pw7Var.add(new vtg(rmgVar, wh9Var5, str6, num6, num7, strValueOf, strB, null, null, 0L, null, null, null, null, false, 261889));
                            } else {
                                str2 = str;
                            }
                        } else {
                            str2 = str;
                        }
                        str = str2;
                    }
                    listN = bn1.n(pw7Var);
                    z4eVar.v = r2;
                    z4eVar.w = r2;
                    z4eVar.x = r2;
                    z4eVar.y = r2;
                    z4eVar.z = z3;
                    z4eVar.A = z9;
                    z4eVar.D = 5;
                    if (a(wv0Var4, listN, z4eVar) == obj) {
                        return obj;
                    }
                    return woiVar;
                }
                return obj4;
            }
            if (i4 == 3) {
                z2 = z4eVar.A;
                z3 = z4eVar.z;
                hashSet3 = z4eVar.x;
                hashSet2 = z4eVar.w;
                wv0Var2 = z4eVar.v;
                d26.N(obj3);
                list = (List) obj3;
                wv0Var3 = wv0Var2;
                if (z2) {
                    z4eVar.v = wv0Var3;
                    z4eVar.w = hashSet2;
                    z4eVar.x = hashSet3;
                    z4eVar.y = list;
                    z4eVar.z = z3;
                    z4eVar.A = z2;
                    z4eVar.D = 4;
                    z5 = z2;
                    objM1 = leg.M0(z4eVar, new p90(i5, ja3Var2, (byte) 7), this.d.a, true, false);
                    if (objM1 != obj4) {
                        list3 = list;
                        hashSet5 = hashSet3;
                        hashSet6 = hashSet2;
                        obj3 = objM1;
                        z2 = z5;
                    }
                    return obj4;
                }
                list2 = mp4Var;
                hashSet4 = hashSet2;
                pw7VarW = bn1.w();
                it = list.iterator();
                while (true) {
                    str = ":";
                    if (it.hasNext()) {
                        break;
                    }
                    xzdVar = (xzd) it.next();
                    numL = xzdVar.l();
                    if (numL != null) {
                        iIntValue2 = numL.intValue();
                        it2 = it;
                        if (hashSet4.contains(xzdVar.i() + ":" + xzdVar.h())) {
                            HashSet hashSet14 = hashSet4;
                            pw7Var2 = pw7VarW;
                            wh9 wh9Var6 = wh9.v;
                            HashSet hashSet15 = hashSet3;
                            String strI3 = xzdVar.i();
                            Integer num8 = new Integer(xzdVar.h());
                            dM = xzdVar.m();
                            if (dM != null) {
                                dDoubleValue2 = dM.doubleValue();
                            } else {
                                dDoubleValue2 = iIntValue2;
                            }
                            if (dDoubleValue2 % 1.0d == 0.0d) {
                                strValueOf2 = String.valueOf((int) dDoubleValue2);
                            } else {
                                strValueOf2 = String.valueOf(dDoubleValue2);
                            }
                            strF = xzdVar.f();
                            if (strF == null) {
                                gu3 gu3Var5 = gu3.a;
                                strF = gu3.B();
                            }
                            String str7 = strF;
                            rmgVar = rmgVar;
                            obj2 = obj4;
                            hashSet9 = hashSet15;
                            hashSet8 = hashSet14;
                            ja3Var = null;
                            wv0Var5 = wv0Var3;
                            pw7Var2.add(new vtg(rmgVar, wh9Var6, strI3, num8, null, strValueOf2, str7, null, null, 0L, null, null, null, null, false, 261921));
                        } else {
                            hashSet8 = hashSet4;
                            pw7Var2 = pw7VarW;
                            hashSet9 = hashSet3;
                            wv0Var5 = wv0Var3;
                            obj2 = obj4;
                            ja3Var = null;
                        }
                    } else {
                        it2 = it;
                        hashSet8 = hashSet4;
                        pw7Var2 = pw7VarW;
                        hashSet9 = hashSet3;
                        wv0Var5 = wv0Var3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                    }
                    hashSet4 = hashSet8;
                    hashSet3 = hashSet9;
                    ja3Var2 = ja3Var;
                    pw7VarW = pw7Var2;
                    wv0Var3 = wv0Var5;
                    z2 = z2;
                    obj4 = obj2;
                    it = it2;
                }
                boolean z10 = z2;
                pw7Var = pw7VarW;
                hashSet7 = hashSet3;
                wv0Var4 = wv0Var3;
                ?? r3 = ja3Var2;
                obj = obj4;
                while (r24.hasNext()) {
                    num = lv4Var.l;
                    i = lv4Var.d;
                    i2 = lv4Var.c;
                    if (num != null) {
                        iIntValue = num.intValue();
                        if (hashSet7.contains(lra.n(i2, i, lv4Var.b, str, str))) {
                            wh9 wh9Var7 = wh9.w;
                            String str8 = lv4Var.b;
                            Integer num9 = new Integer(i2);
                            Integer num10 = new Integer(i);
                            d = lv4Var.m;
                            if (d != null) {
                                dDoubleValue = d.doubleValue();
                            } else {
                                dDoubleValue = iIntValue;
                            }
                            if (dDoubleValue % 1.0d == 0.0d) {
                                strValueOf = String.valueOf((int) dDoubleValue);
                            } else {
                                strValueOf = String.valueOf(dDoubleValue);
                            }
                            strB = lv4Var.n;
                            if (strB == null) {
                                gu3 gu3Var6 = gu3.a;
                                strB = gu3.B();
                            }
                            str2 = str;
                            pw7Var.add(new vtg(rmgVar, wh9Var7, str8, num9, num10, strValueOf, strB, null, null, 0L, null, null, null, null, false, 261889));
                        } else {
                            str2 = str;
                        }
                    } else {
                        str2 = str;
                    }
                    str = str2;
                }
                listN = bn1.n(pw7Var);
                z4eVar.v = r3;
                z4eVar.w = r3;
                z4eVar.x = r3;
                z4eVar.y = r3;
                z4eVar.z = z3;
                z4eVar.A = z10;
                z4eVar.D = 5;
                if (a(wv0Var4, listN, z4eVar) == obj) {
                    return obj;
                }
                return woiVar;
            }
            if (i4 != 4) {
                if (i4 == 5) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = z4eVar.A;
            z3 = z4eVar.z;
            list3 = z4eVar.y;
            hashSet5 = z4eVar.x;
            hashSet6 = z4eVar.w;
            wv0Var3 = z4eVar.v;
            d26.N(obj3);
        }
        list2 = (List) obj3;
        list = list3;
        hashSet4 = hashSet6;
        hashSet3 = hashSet5;
        pw7VarW = bn1.w();
        it = list.iterator();
        while (true) {
            str = ":";
            if (it.hasNext()) {
                break;
                break;
            }
            xzdVar = (xzd) it.next();
            numL = xzdVar.l();
            if (numL != null) {
                iIntValue2 = numL.intValue();
                it2 = it;
                if (hashSet4.contains(xzdVar.i() + ":" + xzdVar.h())) {
                    HashSet hashSet16 = hashSet4;
                    pw7Var2 = pw7VarW;
                    wh9 wh9Var8 = wh9.v;
                    HashSet hashSet17 = hashSet3;
                    String strI4 = xzdVar.i();
                    Integer num11 = new Integer(xzdVar.h());
                    dM = xzdVar.m();
                    if (dM != null) {
                        dDoubleValue2 = dM.doubleValue();
                    } else {
                        dDoubleValue2 = iIntValue2;
                    }
                    if (dDoubleValue2 % 1.0d == 0.0d) {
                        strValueOf2 = String.valueOf((int) dDoubleValue2);
                    } else {
                        strValueOf2 = String.valueOf(dDoubleValue2);
                    }
                    strF = xzdVar.f();
                    if (strF == null) {
                        gu3 gu3Var7 = gu3.a;
                        strF = gu3.B();
                    }
                    String str9 = strF;
                    rmgVar = rmgVar;
                    obj2 = obj4;
                    hashSet9 = hashSet17;
                    hashSet8 = hashSet16;
                    ja3Var = null;
                    wv0Var5 = wv0Var3;
                    pw7Var2.add(new vtg(rmgVar, wh9Var8, strI4, num11, null, strValueOf2, str9, null, null, 0L, null, null, null, null, false, 261921));
                } else {
                    hashSet8 = hashSet4;
                    pw7Var2 = pw7VarW;
                    hashSet9 = hashSet3;
                    wv0Var5 = wv0Var3;
                    obj2 = obj4;
                    ja3Var = null;
                }
            } else {
                it2 = it;
                hashSet8 = hashSet4;
                pw7Var2 = pw7VarW;
                hashSet9 = hashSet3;
                wv0Var5 = wv0Var3;
                ja3Var = ja3Var2;
                obj2 = obj4;
            }
            hashSet4 = hashSet8;
            hashSet3 = hashSet9;
            ja3Var2 = ja3Var;
            pw7VarW = pw7Var2;
            wv0Var3 = wv0Var5;
            z2 = z2;
            obj4 = obj2;
            it = it2;
        }
        boolean z11 = z2;
        pw7Var = pw7VarW;
        hashSet7 = hashSet3;
        wv0Var4 = wv0Var3;
        ?? r4 = ja3Var2;
        obj = obj4;
        while (r24.hasNext()) {
            num = lv4Var.l;
            i = lv4Var.d;
            i2 = lv4Var.c;
            if (num != null) {
                iIntValue = num.intValue();
                if (hashSet7.contains(lra.n(i2, i, lv4Var.b, str, str))) {
                    wh9 wh9Var9 = wh9.w;
                    String str10 = lv4Var.b;
                    Integer num12 = new Integer(i2);
                    Integer num13 = new Integer(i);
                    d = lv4Var.m;
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else {
                        dDoubleValue = iIntValue;
                    }
                    if (dDoubleValue % 1.0d == 0.0d) {
                        strValueOf = String.valueOf((int) dDoubleValue);
                    } else {
                        strValueOf = String.valueOf(dDoubleValue);
                    }
                    strB = lv4Var.n;
                    if (strB == null) {
                        gu3 gu3Var8 = gu3.a;
                        strB = gu3.B();
                    }
                    str2 = str;
                    pw7Var.add(new vtg(rmgVar, wh9Var9, str10, num12, num13, strValueOf, strB, null, null, 0L, null, null, null, null, false, 261889));
                } else {
                    str2 = str;
                }
            } else {
                str2 = str;
            }
            str = str2;
        }
        listN = bn1.n(pw7Var);
        z4eVar.v = r4;
        z4eVar.w = r4;
        z4eVar.x = r4;
        z4eVar.y = r4;
        z4eVar.z = z3;
        z4eVar.A = z11;
        z4eVar.D = 5;
        if (a(wv0Var4, listN, z4eVar) == obj) {
            return obj;
        }
        return woiVar;
        HashSet hashSetW2 = ql2.w1((Iterable) obj3);
        vh9 vh9Var = wh9.Companion;
        z4eVar.v = wv0Var6;
        z4eVar.w = hashSetW2;
        z4eVar.z = z;
        z4eVar.A = zB;
        z4eVar.D = 2;
        Object objQ = utgVar.q(rmgVar, z4eVar);
        if (objQ != obj4) {
            boolean z12 = z;
            wv0Var2 = wv0Var6;
            z2 = zB;
            z3 = z12;
            hashSet = hashSetW2;
            obj3 = objQ;
            hashSetW1 = ql2.w1((Iterable) obj3);
            if (z3) {
                hashSet2 = hashSet;
                hashSet3 = hashSetW1;
                list = mp4Var;
                wv0Var3 = wv0Var2;
                if (z2) {
                    z4eVar.v = wv0Var3;
                    z4eVar.w = hashSet2;
                    z4eVar.x = hashSet3;
                    z4eVar.y = list;
                    z4eVar.z = z3;
                    z4eVar.A = z2;
                    z4eVar.D = 4;
                    z5 = z2;
                    objM1 = leg.M0(z4eVar, new p90(i5, ja3Var2, (byte) 7), this.d.a, true, false);
                    if (objM1 != obj4) {
                        list3 = list;
                        hashSet5 = hashSet3;
                        hashSet6 = hashSet2;
                        obj3 = objM1;
                        z2 = z5;
                        list2 = (List) obj3;
                        list = list3;
                        hashSet4 = hashSet6;
                        hashSet3 = hashSet5;
                    }
                } else {
                    list2 = mp4Var;
                    hashSet4 = hashSet2;
                }
                pw7VarW = bn1.w();
                it = list.iterator();
                while (true) {
                    str = ":";
                    if (it.hasNext()) {
                        break;
                        break;
                    }
                    xzdVar = (xzd) it.next();
                    numL = xzdVar.l();
                    if (numL != null) {
                        iIntValue2 = numL.intValue();
                        it2 = it;
                        if (hashSet4.contains(xzdVar.i() + ":" + xzdVar.h())) {
                            HashSet hashSet18 = hashSet4;
                            pw7Var2 = pw7VarW;
                            wh9 wh9Var10 = wh9.v;
                            HashSet hashSet19 = hashSet3;
                            String strI5 = xzdVar.i();
                            Integer num14 = new Integer(xzdVar.h());
                            dM = xzdVar.m();
                            if (dM != null) {
                                dDoubleValue2 = dM.doubleValue();
                            } else {
                                dDoubleValue2 = iIntValue2;
                            }
                            if (dDoubleValue2 % 1.0d == 0.0d) {
                                strValueOf2 = String.valueOf((int) dDoubleValue2);
                            } else {
                                strValueOf2 = String.valueOf(dDoubleValue2);
                            }
                            strF = xzdVar.f();
                            if (strF == null) {
                                gu3 gu3Var9 = gu3.a;
                                strF = gu3.B();
                            }
                            String str11 = strF;
                            rmgVar = rmgVar;
                            obj2 = obj4;
                            hashSet9 = hashSet19;
                            hashSet8 = hashSet18;
                            ja3Var = null;
                            wv0Var5 = wv0Var3;
                            pw7Var2.add(new vtg(rmgVar, wh9Var10, strI5, num14, null, strValueOf2, str11, null, null, 0L, null, null, null, null, false, 261921));
                        } else {
                            hashSet8 = hashSet4;
                            pw7Var2 = pw7VarW;
                            hashSet9 = hashSet3;
                            wv0Var5 = wv0Var3;
                            obj2 = obj4;
                            ja3Var = null;
                        }
                    } else {
                        it2 = it;
                        hashSet8 = hashSet4;
                        pw7Var2 = pw7VarW;
                        hashSet9 = hashSet3;
                        wv0Var5 = wv0Var3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                    }
                    hashSet4 = hashSet8;
                    hashSet3 = hashSet9;
                    ja3Var2 = ja3Var;
                    pw7VarW = pw7Var2;
                    wv0Var3 = wv0Var5;
                    z2 = z2;
                    obj4 = obj2;
                    it = it2;
                }
                boolean z13 = z2;
                pw7Var = pw7VarW;
                hashSet7 = hashSet3;
                wv0Var4 = wv0Var3;
                ?? r5 = ja3Var2;
                obj = obj4;
                while (r24.hasNext()) {
                    num = lv4Var.l;
                    i = lv4Var.d;
                    i2 = lv4Var.c;
                    if (num != null) {
                        iIntValue = num.intValue();
                        if (hashSet7.contains(lra.n(i2, i, lv4Var.b, str, str))) {
                            wh9 wh9Var11 = wh9.w;
                            String str12 = lv4Var.b;
                            Integer num15 = new Integer(i2);
                            Integer num16 = new Integer(i);
                            d = lv4Var.m;
                            if (d != null) {
                                dDoubleValue = d.doubleValue();
                            } else {
                                dDoubleValue = iIntValue;
                            }
                            if (dDoubleValue % 1.0d == 0.0d) {
                                strValueOf = String.valueOf((int) dDoubleValue);
                            } else {
                                strValueOf = String.valueOf(dDoubleValue);
                            }
                            strB = lv4Var.n;
                            if (strB == null) {
                                gu3 gu3Var10 = gu3.a;
                                strB = gu3.B();
                            }
                            str2 = str;
                            pw7Var.add(new vtg(rmgVar, wh9Var11, str12, num15, num16, strValueOf, strB, null, null, 0L, null, null, null, null, false, 261889));
                        } else {
                            str2 = str;
                        }
                    } else {
                        str2 = str;
                    }
                    str = str2;
                }
                listN = bn1.n(pw7Var);
                z4eVar.v = r5;
                z4eVar.w = r5;
                z4eVar.x = r5;
                z4eVar.y = r5;
                z4eVar.z = z3;
                z4eVar.A = z13;
                z4eVar.D = 5;
                if (a(wv0Var4, listN, z4eVar) == obj) {
                    return obj;
                }
                return woiVar;
            }
            z4eVar.v = wv0Var2;
            z4eVar.w = hashSet;
            z4eVar.x = hashSetW1;
            z4eVar.z = z3;
            z4eVar.A = z2;
            z4eVar.D = 3;
            z4 = z2;
            objM0 = leg.M0(z4eVar, new p90(i5, ja3Var2, (byte) 27), this.c.a, true, false);
            if (objM0 != obj4) {
                hashSet2 = hashSet;
                hashSet3 = hashSetW1;
                obj3 = objM0;
                z2 = z4;
                list = (List) obj3;
                wv0Var3 = wv0Var2;
                if (z2) {
                    z4eVar.v = wv0Var3;
                    z4eVar.w = hashSet2;
                    z4eVar.x = hashSet3;
                    z4eVar.y = list;
                    z4eVar.z = z3;
                    z4eVar.A = z2;
                    z4eVar.D = 4;
                    z5 = z2;
                    objM1 = leg.M0(z4eVar, new p90(i5, ja3Var2, (byte) 7), this.d.a, true, false);
                    if (objM1 != obj4) {
                        list3 = list;
                        hashSet5 = hashSet3;
                        hashSet6 = hashSet2;
                        obj3 = objM1;
                        z2 = z5;
                        list2 = (List) obj3;
                        list = list3;
                        hashSet4 = hashSet6;
                        hashSet3 = hashSet5;
                    }
                } else {
                    list2 = mp4Var;
                    hashSet4 = hashSet2;
                }
                pw7VarW = bn1.w();
                it = list.iterator();
                while (true) {
                    str = ":";
                    if (it.hasNext()) {
                        break;
                        break;
                    }
                    xzdVar = (xzd) it.next();
                    numL = xzdVar.l();
                    if (numL != null) {
                        iIntValue2 = numL.intValue();
                        it2 = it;
                        if (hashSet4.contains(xzdVar.i() + ":" + xzdVar.h())) {
                            HashSet hashSet110 = hashSet4;
                            pw7Var2 = pw7VarW;
                            wh9 wh9Var12 = wh9.v;
                            HashSet hashSet111 = hashSet3;
                            String strI6 = xzdVar.i();
                            Integer num17 = new Integer(xzdVar.h());
                            dM = xzdVar.m();
                            if (dM != null) {
                                dDoubleValue2 = dM.doubleValue();
                            } else {
                                dDoubleValue2 = iIntValue2;
                            }
                            if (dDoubleValue2 % 1.0d == 0.0d) {
                                strValueOf2 = String.valueOf((int) dDoubleValue2);
                            } else {
                                strValueOf2 = String.valueOf(dDoubleValue2);
                            }
                            strF = xzdVar.f();
                            if (strF == null) {
                                gu3 gu3Var11 = gu3.a;
                                strF = gu3.B();
                            }
                            String str13 = strF;
                            rmgVar = rmgVar;
                            obj2 = obj4;
                            hashSet9 = hashSet111;
                            hashSet8 = hashSet110;
                            ja3Var = null;
                            wv0Var5 = wv0Var3;
                            pw7Var2.add(new vtg(rmgVar, wh9Var12, strI6, num17, null, strValueOf2, str13, null, null, 0L, null, null, null, null, false, 261921));
                        } else {
                            hashSet8 = hashSet4;
                            pw7Var2 = pw7VarW;
                            hashSet9 = hashSet3;
                            wv0Var5 = wv0Var3;
                            obj2 = obj4;
                            ja3Var = null;
                        }
                    } else {
                        it2 = it;
                        hashSet8 = hashSet4;
                        pw7Var2 = pw7VarW;
                        hashSet9 = hashSet3;
                        wv0Var5 = wv0Var3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                    }
                    hashSet4 = hashSet8;
                    hashSet3 = hashSet9;
                    ja3Var2 = ja3Var;
                    pw7VarW = pw7Var2;
                    wv0Var3 = wv0Var5;
                    z2 = z2;
                    obj4 = obj2;
                    it = it2;
                }
                boolean z14 = z2;
                pw7Var = pw7VarW;
                hashSet7 = hashSet3;
                wv0Var4 = wv0Var3;
                ?? r6 = ja3Var2;
                obj = obj4;
                while (r24.hasNext()) {
                    num = lv4Var.l;
                    i = lv4Var.d;
                    i2 = lv4Var.c;
                    if (num != null) {
                        iIntValue = num.intValue();
                        if (hashSet7.contains(lra.n(i2, i, lv4Var.b, str, str))) {
                            wh9 wh9Var13 = wh9.w;
                            String str14 = lv4Var.b;
                            Integer num18 = new Integer(i2);
                            Integer num19 = new Integer(i);
                            d = lv4Var.m;
                            if (d != null) {
                                dDoubleValue = d.doubleValue();
                            } else {
                                dDoubleValue = iIntValue;
                            }
                            if (dDoubleValue % 1.0d == 0.0d) {
                                strValueOf = String.valueOf((int) dDoubleValue);
                            } else {
                                strValueOf = String.valueOf(dDoubleValue);
                            }
                            strB = lv4Var.n;
                            if (strB == null) {
                                gu3 gu3Var12 = gu3.a;
                                strB = gu3.B();
                            }
                            str2 = str;
                            pw7Var.add(new vtg(rmgVar, wh9Var13, str14, num18, num19, strValueOf, strB, null, null, 0L, null, null, null, null, false, 261889));
                        } else {
                            str2 = str;
                        }
                    } else {
                        str2 = str;
                    }
                    str = str2;
                }
                listN = bn1.n(pw7Var);
                z4eVar.v = r6;
                z4eVar.w = r6;
                z4eVar.x = r6;
                z4eVar.y = r6;
                z4eVar.z = z3;
                z4eVar.A = z14;
                z4eVar.D = 5;
                if (a(wv0Var4, listN, z4eVar) == obj) {
                    return obj;
                }
                return woiVar;
            }
        }
        return obj4;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:40:0x010d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0118  */
    /* JADX WARN: Code duplicated, block: B:44:0x0121  */
    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x0131  */
    /* JADX WARN: Code duplicated, block: B:50:0x016c  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:74:0x0233  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1, types: [ja3, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.HashSet, pw7, wv0] */
    public final Object m(wv0 wv0Var, la3 la3Var) {
        a5e a5eVar;
        wv0 wv0Var2;
        HashSet hashSet;
        wv0 wv0Var3;
        HashSet hashSetW1;
        pw7 pw7VarW;
        Object objM0;
        HashSet hashSet2;
        wv0 wv0Var4;
        HashSet hashSet3;
        pw7 pw7Var;
        Iterator it;
        HashSet hashSet4;
        wv0 wv0Var5;
        ?? r0;
        Object objM1;
        Object obj;
        wv0 wv0Var6;
        HashSet hashSet5;
        pw7 pw7Var2;
        cze czeVar;
        Integer numC;
        HashSet hashSet6;
        wv0 wv0Var7;
        HashSet hashSet7;
        ja3 ja3Var;
        Object obj2;
        pw7 pw7Var3;
        int iIntValue;
        Double D;
        double dDoubleValue;
        String strValueOf;
        String strR;
        ?? r1;
        List listN;
        Integer num;
        HashSet hashSet8;
        Object obj3;
        wv0 wv0Var8;
        int iIntValue2;
        Double d;
        double dDoubleValue2;
        String strValueOf2;
        String strB;
        if (la3Var instanceof a5e) {
            a5eVar = (a5e) la3Var;
            int i = a5eVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                a5eVar.C = i - Integer.MIN_VALUE;
            } else {
                a5eVar = new a5e(this, la3Var);
            }
        } else {
            a5eVar = new a5e(this, la3Var);
        }
        Object objO = a5eVar.A;
        int i2 = a5eVar.C;
        rmg rmgVar = rmg.x;
        utg utgVar = this.j;
        int i3 = 2;
        ja3 ja3Var2 = null;
        Object obj4 = jc3.q;
        if (i2 == 0) {
            d26.N(objO);
            wh9 wh9Var = wh9.u;
            wv0Var2 = wv0Var;
            a5eVar.v = wv0Var2;
            a5eVar.C = 1;
            objO = utgVar.o(rmgVar, wh9Var, a5eVar);
            if (objO != obj4) {
            }
            return obj4;
        }
        if (i2 == 1) {
            wv0Var2 = a5eVar.v;
            d26.N(objO);
        } else {
            if (i2 == 2) {
                hashSet = a5eVar.w;
                wv0Var3 = a5eVar.v;
                d26.N(objO);
                hashSetW1 = ql2.w1((Iterable) objO);
                pw7VarW = bn1.w();
                a5eVar.v = wv0Var3;
                a5eVar.w = hashSet;
                a5eVar.x = hashSetW1;
                a5eVar.y = pw7VarW;
                a5eVar.z = pw7VarW;
                a5eVar.C = 3;
                objM0 = leg.M0(a5eVar, new p90(i3, ja3Var2, (byte) 28), this.a.a, true, false);
                if (objM0 != obj4) {
                    wv0 wv0Var9 = wv0Var3;
                    hashSet2 = hashSetW1;
                    objO = objM0;
                    wv0Var4 = wv0Var9;
                    hashSet3 = hashSet;
                    pw7Var = pw7VarW;
                    for (it = ((Iterable) objO).iterator(); it.hasNext(); it = it) {
                        czeVar = (cze) it.next();
                        numC = czeVar.C();
                        if (numC != null) {
                            iIntValue = numC.intValue();
                            if (hashSet3.contains(czeVar.g())) {
                                hashSet6 = hashSet2;
                                wv0Var7 = wv0Var4;
                                hashSet7 = hashSet3;
                                ja3Var = ja3Var2;
                                obj2 = obj4;
                                pw7Var3 = pw7VarW;
                            } else {
                                HashSet hashSet9 = hashSet2;
                                wh9 wh9Var2 = wh9.u;
                                wv0 wv0Var10 = wv0Var4;
                                String strG = czeVar.g();
                                D = czeVar.D();
                                if (D != null) {
                                    dDoubleValue = D.doubleValue();
                                } else {
                                    dDoubleValue = iIntValue;
                                }
                                if (dDoubleValue % 1.0d == 0.0d) {
                                    strValueOf = String.valueOf((int) dDoubleValue);
                                } else {
                                    strValueOf = String.valueOf(dDoubleValue);
                                }
                                strR = czeVar.r();
                                if (strR == null) {
                                    gu3 gu3Var = gu3.a;
                                    strR = gu3.B();
                                }
                                hashSet7 = hashSet3;
                                hashSet6 = hashSet9;
                                ja3Var = ja3Var2;
                                obj2 = obj4;
                                pw7Var3 = pw7VarW;
                                wv0Var7 = wv0Var10;
                                pw7Var.add(new vtg(rmgVar, wh9Var2, strG, null, null, strValueOf, strR, null, null, 0L, null, null, null, null, false, 261937));
                            }
                        } else {
                            hashSet6 = hashSet2;
                            wv0Var7 = wv0Var4;
                            hashSet7 = hashSet3;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                            pw7Var3 = pw7VarW;
                        }
                        ja3Var2 = ja3Var;
                        wv0Var4 = wv0Var7;
                        hashSet3 = hashSet7;
                        hashSet2 = hashSet6;
                        pw7VarW = pw7Var3;
                        obj4 = obj2;
                    }
                    hashSet4 = hashSet2;
                    wv0Var5 = wv0Var4;
                    r0 = ja3Var2;
                    a5eVar.v = wv0Var5;
                    a5eVar.w = r0;
                    a5eVar.x = hashSet4;
                    a5eVar.y = pw7VarW;
                    a5eVar.z = pw7Var;
                    a5eVar.C = 4;
                    mv9 mv9Var = this.b;
                    objM1 = leg.M0(a5eVar, new dv9(mv9Var, r0, (byte) 0), mv9Var.a, true, false);
                    obj = obj4;
                    if (objM1 == obj) {
                        return obj;
                    }
                    wv0Var6 = wv0Var5;
                    objO = objM1;
                    hashSet5 = hashSet4;
                    pw7Var2 = pw7VarW;
                    r1 = r0;
                    for (n0a n0aVar : (Iterable) objO) {
                        num = n0aVar.i;
                        if (num != null) {
                            iIntValue2 = num.intValue();
                            if (hashSet5.contains(n0aVar.b)) {
                                hashSet8 = hashSet5;
                                obj3 = obj;
                                wv0Var8 = wv0Var6;
                            } else {
                                HashSet hashSet10 = hashSet5;
                                wh9 wh9Var3 = wh9.t;
                                Object obj5 = obj;
                                String str = n0aVar.b;
                                d = n0aVar.j;
                                if (d != null) {
                                    dDoubleValue2 = d.doubleValue();
                                } else {
                                    dDoubleValue2 = iIntValue2;
                                }
                                if (dDoubleValue2 % 1.0d == 0.0d) {
                                    strValueOf2 = String.valueOf((int) dDoubleValue2);
                                } else {
                                    strValueOf2 = String.valueOf(dDoubleValue2);
                                }
                                strB = n0aVar.m;
                                if (strB == null) {
                                    gu3 gu3Var2 = gu3.a;
                                    strB = gu3.B();
                                }
                                hashSet8 = hashSet10;
                                wv0Var8 = wv0Var6;
                                obj3 = obj5;
                                pw7Var.add(new vtg(rmgVar, wh9Var3, str, null, null, strValueOf2, strB, null, null, 0L, null, null, null, null, false, 261937));
                            }
                        } else {
                            hashSet8 = hashSet5;
                            obj3 = obj;
                            wv0Var8 = wv0Var6;
                        }
                        hashSet5 = hashSet8;
                        wv0Var6 = wv0Var8;
                        obj = obj3;
                    }
                    listN = bn1.n(pw7Var2);
                    a5eVar.v = r1;
                    a5eVar.w = r1;
                    a5eVar.x = r1;
                    a5eVar.y = r1;
                    a5eVar.z = r1;
                    a5eVar.C = 5;
                    if (a(wv0Var6, listN, a5eVar) == obj) {
                        return obj;
                    }
                }
                return obj4;
            }
            if (i2 == 3) {
                pw7Var = a5eVar.z;
                pw7 pw7Var4 = a5eVar.y;
                HashSet hashSet11 = a5eVar.x;
                HashSet hashSet12 = a5eVar.w;
                wv0 wv0Var11 = a5eVar.v;
                d26.N(objO);
                wv0Var4 = wv0Var11;
                pw7VarW = pw7Var4;
                hashSet2 = hashSet11;
                hashSet3 = hashSet12;
                while (it.hasNext()) {
                    czeVar = (cze) it.next();
                    numC = czeVar.C();
                    if (numC != null) {
                        iIntValue = numC.intValue();
                        if (hashSet3.contains(czeVar.g())) {
                            HashSet hashSet13 = hashSet2;
                            wh9 wh9Var4 = wh9.u;
                            wv0 wv0Var12 = wv0Var4;
                            String strG2 = czeVar.g();
                            D = czeVar.D();
                            if (D != null) {
                                dDoubleValue = D.doubleValue();
                            } else {
                                dDoubleValue = iIntValue;
                            }
                            if (dDoubleValue % 1.0d == 0.0d) {
                                strValueOf = String.valueOf((int) dDoubleValue);
                            } else {
                                strValueOf = String.valueOf(dDoubleValue);
                            }
                            strR = czeVar.r();
                            if (strR == null) {
                                gu3 gu3Var3 = gu3.a;
                                strR = gu3.B();
                            }
                            hashSet7 = hashSet3;
                            hashSet6 = hashSet13;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                            pw7Var3 = pw7VarW;
                            wv0Var7 = wv0Var12;
                            pw7Var.add(new vtg(rmgVar, wh9Var4, strG2, null, null, strValueOf, strR, null, null, 0L, null, null, null, null, false, 261937));
                        } else {
                            hashSet6 = hashSet2;
                            wv0Var7 = wv0Var4;
                            hashSet7 = hashSet3;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                            pw7Var3 = pw7VarW;
                        }
                    } else {
                        hashSet6 = hashSet2;
                        wv0Var7 = wv0Var4;
                        hashSet7 = hashSet3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                        pw7Var3 = pw7VarW;
                    }
                    ja3Var2 = ja3Var;
                    wv0Var4 = wv0Var7;
                    hashSet3 = hashSet7;
                    hashSet2 = hashSet6;
                    pw7VarW = pw7Var3;
                    obj4 = obj2;
                }
                hashSet4 = hashSet2;
                wv0Var5 = wv0Var4;
                r0 = ja3Var2;
                a5eVar.v = wv0Var5;
                a5eVar.w = r0;
                a5eVar.x = hashSet4;
                a5eVar.y = pw7VarW;
                a5eVar.z = pw7Var;
                a5eVar.C = 4;
                mv9 mv9Var2 = this.b;
                objM1 = leg.M0(a5eVar, new dv9(mv9Var2, r0, (byte) 0), mv9Var2.a, true, false);
                obj = obj4;
                if (objM1 == obj) {
                    return obj;
                }
                wv0Var6 = wv0Var5;
                objO = objM1;
                hashSet5 = hashSet4;
                pw7Var2 = pw7VarW;
                r1 = r0;
                while (r1.hasNext()) {
                    num = n0aVar.i;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                        if (hashSet5.contains(n0aVar.b)) {
                            HashSet hashSet14 = hashSet5;
                            wh9 wh9Var5 = wh9.t;
                            Object obj6 = obj;
                            String str2 = n0aVar.b;
                            d = n0aVar.j;
                            if (d != null) {
                                dDoubleValue2 = d.doubleValue();
                            } else {
                                dDoubleValue2 = iIntValue2;
                            }
                            if (dDoubleValue2 % 1.0d == 0.0d) {
                                strValueOf2 = String.valueOf((int) dDoubleValue2);
                            } else {
                                strValueOf2 = String.valueOf(dDoubleValue2);
                            }
                            strB = n0aVar.m;
                            if (strB == null) {
                                gu3 gu3Var4 = gu3.a;
                                strB = gu3.B();
                            }
                            hashSet8 = hashSet14;
                            wv0Var8 = wv0Var6;
                            obj3 = obj6;
                            pw7Var.add(new vtg(rmgVar, wh9Var5, str2, null, null, strValueOf2, strB, null, null, 0L, null, null, null, null, false, 261937));
                        } else {
                            hashSet8 = hashSet5;
                            obj3 = obj;
                            wv0Var8 = wv0Var6;
                        }
                    } else {
                        hashSet8 = hashSet5;
                        obj3 = obj;
                        wv0Var8 = wv0Var6;
                    }
                    hashSet5 = hashSet8;
                    wv0Var6 = wv0Var8;
                    obj = obj3;
                }
                listN = bn1.n(pw7Var2);
                a5eVar.v = r1;
                a5eVar.w = r1;
                a5eVar.x = r1;
                a5eVar.y = r1;
                a5eVar.z = r1;
                a5eVar.C = 5;
                if (a(wv0Var6, listN, a5eVar) == obj) {
                    return obj;
                }
            } else if (i2 == 4) {
                pw7Var = a5eVar.z;
                pw7 pw7Var5 = a5eVar.y;
                hashSet5 = a5eVar.x;
                wv0Var6 = a5eVar.v;
                d26.N(objO);
                pw7Var2 = pw7Var5;
                obj = obj4;
                r1 = 0;
                while (r1.hasNext()) {
                    num = n0aVar.i;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                        if (hashSet5.contains(n0aVar.b)) {
                            HashSet hashSet15 = hashSet5;
                            wh9 wh9Var6 = wh9.t;
                            Object obj7 = obj;
                            String str3 = n0aVar.b;
                            d = n0aVar.j;
                            if (d != null) {
                                dDoubleValue2 = d.doubleValue();
                            } else {
                                dDoubleValue2 = iIntValue2;
                            }
                            if (dDoubleValue2 % 1.0d == 0.0d) {
                                strValueOf2 = String.valueOf((int) dDoubleValue2);
                            } else {
                                strValueOf2 = String.valueOf(dDoubleValue2);
                            }
                            strB = n0aVar.m;
                            if (strB == null) {
                                gu3 gu3Var5 = gu3.a;
                                strB = gu3.B();
                            }
                            hashSet8 = hashSet15;
                            wv0Var8 = wv0Var6;
                            obj3 = obj7;
                            pw7Var.add(new vtg(rmgVar, wh9Var6, str3, null, null, strValueOf2, strB, null, null, 0L, null, null, null, null, false, 261937));
                        } else {
                            hashSet8 = hashSet5;
                            obj3 = obj;
                            wv0Var8 = wv0Var6;
                        }
                    } else {
                        hashSet8 = hashSet5;
                        obj3 = obj;
                        wv0Var8 = wv0Var6;
                    }
                    hashSet5 = hashSet8;
                    wv0Var6 = wv0Var8;
                    obj = obj3;
                }
                listN = bn1.n(pw7Var2);
                a5eVar.v = r1;
                a5eVar.w = r1;
                a5eVar.x = r1;
                a5eVar.y = r1;
                a5eVar.z = r1;
                a5eVar.C = 5;
                if (a(wv0Var6, listN, a5eVar) == obj) {
                    return obj;
                }
            } else {
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objO);
            }
        }
        return woi.a;
        HashSet hashSetW2 = ql2.w1((Iterable) objO);
        wh9 wh9Var7 = wh9.t;
        a5eVar.v = wv0Var2;
        a5eVar.w = hashSetW2;
        a5eVar.C = 2;
        Object objO2 = utgVar.o(rmgVar, wh9Var7, a5eVar);
        if (objO2 != obj4) {
            wv0 wv0Var13 = wv0Var2;
            hashSet = hashSetW2;
            objO = objO2;
            wv0Var3 = wv0Var13;
            hashSetW1 = ql2.w1((Iterable) objO);
            pw7VarW = bn1.w();
            a5eVar.v = wv0Var3;
            a5eVar.w = hashSet;
            a5eVar.x = hashSetW1;
            a5eVar.y = pw7VarW;
            a5eVar.z = pw7VarW;
            a5eVar.C = 3;
            objM0 = leg.M0(a5eVar, new p90(i3, ja3Var2, (byte) 28), this.a.a, true, false);
            if (objM0 != obj4) {
                wv0 wv0Var14 = wv0Var3;
                hashSet2 = hashSetW1;
                objO = objM0;
                wv0Var4 = wv0Var14;
                hashSet3 = hashSet;
                pw7Var = pw7VarW;
                while (it.hasNext()) {
                    czeVar = (cze) it.next();
                    numC = czeVar.C();
                    if (numC != null) {
                        iIntValue = numC.intValue();
                        if (hashSet3.contains(czeVar.g())) {
                            HashSet hashSet16 = hashSet2;
                            wh9 wh9Var8 = wh9.u;
                            wv0 wv0Var15 = wv0Var4;
                            String strG3 = czeVar.g();
                            D = czeVar.D();
                            if (D != null) {
                                dDoubleValue = D.doubleValue();
                            } else {
                                dDoubleValue = iIntValue;
                            }
                            if (dDoubleValue % 1.0d == 0.0d) {
                                strValueOf = String.valueOf((int) dDoubleValue);
                            } else {
                                strValueOf = String.valueOf(dDoubleValue);
                            }
                            strR = czeVar.r();
                            if (strR == null) {
                                gu3 gu3Var6 = gu3.a;
                                strR = gu3.B();
                            }
                            hashSet7 = hashSet3;
                            hashSet6 = hashSet16;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                            pw7Var3 = pw7VarW;
                            wv0Var7 = wv0Var15;
                            pw7Var.add(new vtg(rmgVar, wh9Var8, strG3, null, null, strValueOf, strR, null, null, 0L, null, null, null, null, false, 261937));
                        } else {
                            hashSet6 = hashSet2;
                            wv0Var7 = wv0Var4;
                            hashSet7 = hashSet3;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                            pw7Var3 = pw7VarW;
                        }
                    } else {
                        hashSet6 = hashSet2;
                        wv0Var7 = wv0Var4;
                        hashSet7 = hashSet3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                        pw7Var3 = pw7VarW;
                    }
                    ja3Var2 = ja3Var;
                    wv0Var4 = wv0Var7;
                    hashSet3 = hashSet7;
                    hashSet2 = hashSet6;
                    pw7VarW = pw7Var3;
                    obj4 = obj2;
                }
                hashSet4 = hashSet2;
                wv0Var5 = wv0Var4;
                r0 = ja3Var2;
                a5eVar.v = wv0Var5;
                a5eVar.w = r0;
                a5eVar.x = hashSet4;
                a5eVar.y = pw7VarW;
                a5eVar.z = pw7Var;
                a5eVar.C = 4;
                mv9 mv9Var3 = this.b;
                objM1 = leg.M0(a5eVar, new dv9(mv9Var3, r0, (byte) 0), mv9Var3.a, true, false);
                obj = obj4;
                if (objM1 == obj) {
                    return obj;
                }
                wv0Var6 = wv0Var5;
                objO = objM1;
                hashSet5 = hashSet4;
                pw7Var2 = pw7VarW;
                r1 = r0;
                while (r1.hasNext()) {
                    num = n0aVar.i;
                    if (num != null) {
                        iIntValue2 = num.intValue();
                        if (hashSet5.contains(n0aVar.b)) {
                            HashSet hashSet17 = hashSet5;
                            wh9 wh9Var9 = wh9.t;
                            Object obj8 = obj;
                            String str4 = n0aVar.b;
                            d = n0aVar.j;
                            if (d != null) {
                                dDoubleValue2 = d.doubleValue();
                            } else {
                                dDoubleValue2 = iIntValue2;
                            }
                            if (dDoubleValue2 % 1.0d == 0.0d) {
                                strValueOf2 = String.valueOf((int) dDoubleValue2);
                            } else {
                                strValueOf2 = String.valueOf(dDoubleValue2);
                            }
                            strB = n0aVar.m;
                            if (strB == null) {
                                gu3 gu3Var7 = gu3.a;
                                strB = gu3.B();
                            }
                            hashSet8 = hashSet17;
                            wv0Var8 = wv0Var6;
                            obj3 = obj8;
                            pw7Var.add(new vtg(rmgVar, wh9Var9, str4, null, null, strValueOf2, strB, null, null, 0L, null, null, null, null, false, 261937));
                        } else {
                            hashSet8 = hashSet5;
                            obj3 = obj;
                            wv0Var8 = wv0Var6;
                        }
                    } else {
                        hashSet8 = hashSet5;
                        obj3 = obj;
                        wv0Var8 = wv0Var6;
                    }
                    hashSet5 = hashSet8;
                    wv0Var6 = wv0Var8;
                    obj = obj3;
                }
                listN = bn1.n(pw7Var2);
                a5eVar.v = r1;
                a5eVar.w = r1;
                a5eVar.x = r1;
                a5eVar.y = r1;
                a5eVar.z = r1;
                a5eVar.C = 5;
                if (a(wv0Var6, listN, a5eVar) == obj) {
                    return obj;
                }
                return woi.a;
            }
        }
        return obj4;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0314  */
    /* JADX WARN: Code duplicated, block: B:78:0x0363  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x036b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0392  */
    /* JADX WARN: Code duplicated, block: B:87:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:88:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:90:0x03ca  */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.Object, java.util.ArrayList, java.util.HashSet, java.util.Iterator, java.util.List, wv0, x1j] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0392 -> B:83:0x039c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x03af -> B:85:0x03b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(defpackage.wv0 r40, defpackage.la3 r41) {
        /*
            Method dump skipped, instruction units count: 1362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5e.n(wv0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:40:0x0139  */
    /* JADX WARN: Code duplicated, block: B:44:0x017c  */
    /* JADX WARN: Code duplicated, block: B:48:0x018d  */
    /* JADX WARN: Code duplicated, block: B:50:0x019b  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:54:0x01df  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v1, types: [ja3, java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.HashSet, pw7, wv0] */
    public final Object o(wv0 wv0Var, la3 la3Var) {
        c5e c5eVar;
        wv0 wv0Var2;
        HashSet hashSet;
        wv0 wv0Var3;
        HashSet hashSetW1;
        pw7 pw7VarW;
        Object objM0;
        HashSet hashSet2;
        wv0 wv0Var4;
        HashSet hashSet3;
        pw7 pw7Var;
        Iterator it;
        HashSet hashSet4;
        wv0 wv0Var5;
        ?? r0;
        Object objM1;
        Object obj;
        wv0 wv0Var6;
        HashSet hashSet5;
        pw7 pw7Var2;
        cze czeVar;
        HashSet hashSet6;
        wv0 wv0Var7;
        HashSet hashSet7;
        ja3 ja3Var;
        Object obj2;
        pw7 pw7Var3;
        String strF;
        ?? r1;
        List listN;
        HashSet hashSet8;
        Object obj3;
        wv0 wv0Var8;
        String strB;
        if (la3Var instanceof c5e) {
            c5eVar = (c5e) la3Var;
            int i = c5eVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5eVar.C = i - Integer.MIN_VALUE;
            } else {
                c5eVar = new c5e(this, la3Var);
            }
        } else {
            c5eVar = new c5e(this, la3Var);
        }
        Object objO = c5eVar.A;
        int i2 = c5eVar.C;
        rmg rmgVar = rmg.q;
        utg utgVar = this.j;
        int i3 = 2;
        ja3 ja3Var2 = null;
        Object obj4 = jc3.q;
        if (i2 == 0) {
            d26.N(objO);
            wh9 wh9Var = wh9.u;
            wv0Var2 = wv0Var;
            c5eVar.v = wv0Var2;
            c5eVar.C = 1;
            objO = utgVar.o(rmgVar, wh9Var, c5eVar);
            if (objO != obj4) {
            }
            return obj4;
        }
        if (i2 == 1) {
            wv0Var2 = c5eVar.v;
            d26.N(objO);
        } else {
            if (i2 == 2) {
                hashSet = c5eVar.w;
                wv0Var3 = c5eVar.v;
                d26.N(objO);
                hashSetW1 = ql2.w1((Iterable) objO);
                pw7VarW = bn1.w();
                c5eVar.v = wv0Var3;
                c5eVar.w = hashSet;
                c5eVar.x = hashSetW1;
                c5eVar.y = pw7VarW;
                c5eVar.z = pw7VarW;
                c5eVar.C = 3;
                objM0 = leg.M0(c5eVar, new p90(i3, ja3Var2, (byte) 29), this.a.a, true, false);
                if (objM0 != obj4) {
                    wv0 wv0Var9 = wv0Var3;
                    hashSet2 = hashSetW1;
                    objO = objM0;
                    wv0Var4 = wv0Var9;
                    hashSet3 = hashSet;
                    pw7Var = pw7VarW;
                    for (it = ((Iterable) objO).iterator(); it.hasNext(); it = it) {
                        czeVar = (cze) it.next();
                        if (hashSet3.contains(czeVar.g())) {
                            hashSet6 = hashSet2;
                            wv0Var7 = wv0Var4;
                            hashSet7 = hashSet3;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                            pw7Var3 = pw7VarW;
                        } else {
                            HashSet hashSet9 = hashSet2;
                            wh9 wh9Var2 = wh9.u;
                            wv0 wv0Var10 = wv0Var4;
                            String strG = czeVar.g();
                            strF = czeVar.F();
                            if (strF == null) {
                                gu3 gu3Var = gu3.a;
                                strF = gu3.B();
                            }
                            hashSet6 = hashSet9;
                            hashSet7 = hashSet3;
                            ja3Var = ja3Var2;
                            obj2 = obj4;
                            pw7Var3 = pw7VarW;
                            wv0Var7 = wv0Var10;
                            pw7Var.add(new vtg(rmgVar, wh9Var2, strG, null, null, null, null, strF, null, 0L, null, null, null, null, false, 261873));
                        }
                        ja3Var2 = ja3Var;
                        wv0Var4 = wv0Var7;
                        hashSet2 = hashSet6;
                        hashSet3 = hashSet7;
                        pw7VarW = pw7Var3;
                        obj4 = obj2;
                    }
                    hashSet4 = hashSet2;
                    wv0Var5 = wv0Var4;
                    r0 = ja3Var2;
                    c5eVar.v = wv0Var5;
                    c5eVar.w = r0;
                    c5eVar.x = hashSet4;
                    c5eVar.y = pw7VarW;
                    c5eVar.z = pw7Var;
                    c5eVar.C = 4;
                    mv9 mv9Var = this.b;
                    objM1 = leg.M0(c5eVar, new dv9(mv9Var, r0, (byte) 1), mv9Var.a, true, false);
                    obj = obj4;
                    if (objM1 == obj) {
                        return obj;
                    }
                    wv0Var6 = wv0Var5;
                    objO = objM1;
                    hashSet5 = hashSet4;
                    pw7Var2 = pw7VarW;
                    r1 = r0;
                    for (n0a n0aVar : (Iterable) objO) {
                        if (hashSet5.contains(n0aVar.b)) {
                            hashSet8 = hashSet5;
                            obj3 = obj;
                            wv0Var8 = wv0Var6;
                        } else {
                            HashSet hashSet10 = hashSet5;
                            wh9 wh9Var3 = wh9.t;
                            Object obj5 = obj;
                            String str = n0aVar.b;
                            strB = n0aVar.l;
                            if (strB == null) {
                                gu3 gu3Var2 = gu3.a;
                                strB = gu3.B();
                            }
                            hashSet8 = hashSet10;
                            wv0Var8 = wv0Var6;
                            obj3 = obj5;
                            pw7Var.add(new vtg(rmgVar, wh9Var3, str, null, null, null, null, strB, null, 0L, null, null, null, null, false, 261873));
                        }
                        hashSet5 = hashSet8;
                        wv0Var6 = wv0Var8;
                        obj = obj3;
                    }
                    listN = bn1.n(pw7Var2);
                    c5eVar.v = r1;
                    c5eVar.w = r1;
                    c5eVar.x = r1;
                    c5eVar.y = r1;
                    c5eVar.z = r1;
                    c5eVar.C = 5;
                    if (a(wv0Var6, listN, c5eVar) == obj) {
                        return obj;
                    }
                }
                return obj4;
            }
            if (i2 == 3) {
                pw7Var = c5eVar.z;
                pw7 pw7Var4 = c5eVar.y;
                HashSet hashSet11 = c5eVar.x;
                HashSet hashSet12 = c5eVar.w;
                wv0 wv0Var11 = c5eVar.v;
                d26.N(objO);
                wv0Var4 = wv0Var11;
                pw7VarW = pw7Var4;
                hashSet2 = hashSet11;
                hashSet3 = hashSet12;
                while (it.hasNext()) {
                    czeVar = (cze) it.next();
                    if (hashSet3.contains(czeVar.g())) {
                        HashSet hashSet13 = hashSet2;
                        wh9 wh9Var4 = wh9.u;
                        wv0 wv0Var12 = wv0Var4;
                        String strG2 = czeVar.g();
                        strF = czeVar.F();
                        if (strF == null) {
                            gu3 gu3Var3 = gu3.a;
                            strF = gu3.B();
                        }
                        hashSet6 = hashSet13;
                        hashSet7 = hashSet3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                        pw7Var3 = pw7VarW;
                        wv0Var7 = wv0Var12;
                        pw7Var.add(new vtg(rmgVar, wh9Var4, strG2, null, null, null, null, strF, null, 0L, null, null, null, null, false, 261873));
                    } else {
                        hashSet6 = hashSet2;
                        wv0Var7 = wv0Var4;
                        hashSet7 = hashSet3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                        pw7Var3 = pw7VarW;
                    }
                    ja3Var2 = ja3Var;
                    wv0Var4 = wv0Var7;
                    hashSet2 = hashSet6;
                    hashSet3 = hashSet7;
                    pw7VarW = pw7Var3;
                    obj4 = obj2;
                }
                hashSet4 = hashSet2;
                wv0Var5 = wv0Var4;
                r0 = ja3Var2;
                c5eVar.v = wv0Var5;
                c5eVar.w = r0;
                c5eVar.x = hashSet4;
                c5eVar.y = pw7VarW;
                c5eVar.z = pw7Var;
                c5eVar.C = 4;
                mv9 mv9Var2 = this.b;
                objM1 = leg.M0(c5eVar, new dv9(mv9Var2, r0, (byte) 1), mv9Var2.a, true, false);
                obj = obj4;
                if (objM1 == obj) {
                    return obj;
                }
                wv0Var6 = wv0Var5;
                objO = objM1;
                hashSet5 = hashSet4;
                pw7Var2 = pw7VarW;
                r1 = r0;
                while (r1.hasNext()) {
                    if (hashSet5.contains(n0aVar.b)) {
                        HashSet hashSet14 = hashSet5;
                        wh9 wh9Var5 = wh9.t;
                        Object obj6 = obj;
                        String str2 = n0aVar.b;
                        strB = n0aVar.l;
                        if (strB == null) {
                            gu3 gu3Var4 = gu3.a;
                            strB = gu3.B();
                        }
                        hashSet8 = hashSet14;
                        wv0Var8 = wv0Var6;
                        obj3 = obj6;
                        pw7Var.add(new vtg(rmgVar, wh9Var5, str2, null, null, null, null, strB, null, 0L, null, null, null, null, false, 261873));
                    } else {
                        hashSet8 = hashSet5;
                        obj3 = obj;
                        wv0Var8 = wv0Var6;
                    }
                    hashSet5 = hashSet8;
                    wv0Var6 = wv0Var8;
                    obj = obj3;
                }
                listN = bn1.n(pw7Var2);
                c5eVar.v = r1;
                c5eVar.w = r1;
                c5eVar.x = r1;
                c5eVar.y = r1;
                c5eVar.z = r1;
                c5eVar.C = 5;
                if (a(wv0Var6, listN, c5eVar) == obj) {
                    return obj;
                }
            } else if (i2 == 4) {
                pw7Var = c5eVar.z;
                pw7 pw7Var5 = c5eVar.y;
                hashSet5 = c5eVar.x;
                wv0Var6 = c5eVar.v;
                d26.N(objO);
                pw7Var2 = pw7Var5;
                obj = obj4;
                r1 = 0;
                while (r1.hasNext()) {
                    if (hashSet5.contains(n0aVar.b)) {
                        HashSet hashSet15 = hashSet5;
                        wh9 wh9Var6 = wh9.t;
                        Object obj7 = obj;
                        String str3 = n0aVar.b;
                        strB = n0aVar.l;
                        if (strB == null) {
                            gu3 gu3Var5 = gu3.a;
                            strB = gu3.B();
                        }
                        hashSet8 = hashSet15;
                        wv0Var8 = wv0Var6;
                        obj3 = obj7;
                        pw7Var.add(new vtg(rmgVar, wh9Var6, str3, null, null, null, null, strB, null, 0L, null, null, null, null, false, 261873));
                    } else {
                        hashSet8 = hashSet5;
                        obj3 = obj;
                        wv0Var8 = wv0Var6;
                    }
                    hashSet5 = hashSet8;
                    wv0Var6 = wv0Var8;
                    obj = obj3;
                }
                listN = bn1.n(pw7Var2);
                c5eVar.v = r1;
                c5eVar.w = r1;
                c5eVar.x = r1;
                c5eVar.y = r1;
                c5eVar.z = r1;
                c5eVar.C = 5;
                if (a(wv0Var6, listN, c5eVar) == obj) {
                    return obj;
                }
            } else {
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objO);
            }
        }
        return woi.a;
        HashSet hashSetW2 = ql2.w1((Iterable) objO);
        wh9 wh9Var7 = wh9.t;
        c5eVar.v = wv0Var2;
        c5eVar.w = hashSetW2;
        c5eVar.C = 2;
        Object objO2 = utgVar.o(rmgVar, wh9Var7, c5eVar);
        if (objO2 != obj4) {
            wv0 wv0Var13 = wv0Var2;
            hashSet = hashSetW2;
            objO = objO2;
            wv0Var3 = wv0Var13;
            hashSetW1 = ql2.w1((Iterable) objO);
            pw7VarW = bn1.w();
            c5eVar.v = wv0Var3;
            c5eVar.w = hashSet;
            c5eVar.x = hashSetW1;
            c5eVar.y = pw7VarW;
            c5eVar.z = pw7VarW;
            c5eVar.C = 3;
            objM0 = leg.M0(c5eVar, new p90(i3, ja3Var2, (byte) 29), this.a.a, true, false);
            if (objM0 != obj4) {
                wv0 wv0Var14 = wv0Var3;
                hashSet2 = hashSetW1;
                objO = objM0;
                wv0Var4 = wv0Var14;
                hashSet3 = hashSet;
                pw7Var = pw7VarW;
                while (it.hasNext()) {
                    czeVar = (cze) it.next();
                    if (hashSet3.contains(czeVar.g())) {
                        HashSet hashSet16 = hashSet2;
                        wh9 wh9Var8 = wh9.u;
                        wv0 wv0Var15 = wv0Var4;
                        String strG3 = czeVar.g();
                        strF = czeVar.F();
                        if (strF == null) {
                            gu3 gu3Var6 = gu3.a;
                            strF = gu3.B();
                        }
                        hashSet6 = hashSet16;
                        hashSet7 = hashSet3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                        pw7Var3 = pw7VarW;
                        wv0Var7 = wv0Var15;
                        pw7Var.add(new vtg(rmgVar, wh9Var8, strG3, null, null, null, null, strF, null, 0L, null, null, null, null, false, 261873));
                    } else {
                        hashSet6 = hashSet2;
                        wv0Var7 = wv0Var4;
                        hashSet7 = hashSet3;
                        ja3Var = ja3Var2;
                        obj2 = obj4;
                        pw7Var3 = pw7VarW;
                    }
                    ja3Var2 = ja3Var;
                    wv0Var4 = wv0Var7;
                    hashSet2 = hashSet6;
                    hashSet3 = hashSet7;
                    pw7VarW = pw7Var3;
                    obj4 = obj2;
                }
                hashSet4 = hashSet2;
                wv0Var5 = wv0Var4;
                r0 = ja3Var2;
                c5eVar.v = wv0Var5;
                c5eVar.w = r0;
                c5eVar.x = hashSet4;
                c5eVar.y = pw7VarW;
                c5eVar.z = pw7Var;
                c5eVar.C = 4;
                mv9 mv9Var3 = this.b;
                objM1 = leg.M0(c5eVar, new dv9(mv9Var3, r0, (byte) 1), mv9Var3.a, true, false);
                obj = obj4;
                if (objM1 == obj) {
                    return obj;
                }
                wv0Var6 = wv0Var5;
                objO = objM1;
                hashSet5 = hashSet4;
                pw7Var2 = pw7VarW;
                r1 = r0;
                while (r1.hasNext()) {
                    if (hashSet5.contains(n0aVar.b)) {
                        HashSet hashSet17 = hashSet5;
                        wh9 wh9Var9 = wh9.t;
                        Object obj8 = obj;
                        String str4 = n0aVar.b;
                        strB = n0aVar.l;
                        if (strB == null) {
                            gu3 gu3Var7 = gu3.a;
                            strB = gu3.B();
                        }
                        hashSet8 = hashSet17;
                        wv0Var8 = wv0Var6;
                        obj3 = obj8;
                        pw7Var.add(new vtg(rmgVar, wh9Var9, str4, null, null, null, null, strB, null, 0L, null, null, null, null, false, 261873));
                    } else {
                        hashSet8 = hashSet5;
                        obj3 = obj;
                        wv0Var8 = wv0Var6;
                    }
                    hashSet5 = hashSet8;
                    wv0Var6 = wv0Var8;
                    obj = obj3;
                }
                listN = bn1.n(pw7Var2);
                c5eVar.v = r1;
                c5eVar.w = r1;
                c5eVar.x = r1;
                c5eVar.y = r1;
                c5eVar.z = r1;
                c5eVar.C = 5;
                if (a(wv0Var6, listN, c5eVar) == obj) {
                    return obj;
                }
                return woi.a;
            }
        }
        return obj4;
    }
}
