package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class f7i {
    public final ahd a;
    public final ydi b;
    public final mv9 c;
    public final ate d;
    public final rud e;
    public final wu4 f;
    public final jq2 g;
    public final pti h;
    public final sc6 i;
    public final jt7 j;
    public final ok2 k;
    public final m45 l;
    public final utg m;
    public final w1j n;
    public final rvf o;
    public final h4d p;
    public final mt7 q;
    public final q0b r;
    public final v2j s;
    public final ac3 t;
    public final ef8 u;

    public f7i(ahd ahdVar, ydi ydiVar, mv9 mv9Var, ate ateVar, rud rudVar, wu4 wu4Var, jq2 jq2Var, pti ptiVar, sc6 sc6Var, jt7 jt7Var, ok2 ok2Var, m45 m45Var, utg utgVar, w1j w1jVar, rvf rvfVar, h4d h4dVar, mt7 mt7Var, q0b q0bVar, v2j v2jVar, ac3 ac3Var) {
        ahdVar.getClass();
        ydiVar.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        jq2Var.getClass();
        ptiVar.getClass();
        sc6Var.getClass();
        jt7Var.getClass();
        ok2Var.getClass();
        m45Var.getClass();
        utgVar.getClass();
        w1jVar.getClass();
        rvfVar.getClass();
        h4dVar.getClass();
        mt7Var.getClass();
        q0bVar.getClass();
        v2jVar.getClass();
        ac3Var.getClass();
        this.a = ahdVar;
        this.b = ydiVar;
        this.c = mv9Var;
        this.d = ateVar;
        this.e = rudVar;
        this.f = wu4Var;
        this.g = jq2Var;
        this.h = ptiVar;
        this.i = sc6Var;
        this.j = jt7Var;
        this.k = ok2Var;
        this.l = m45Var;
        this.m = utgVar;
        this.n = w1jVar;
        this.o = rvfVar;
        this.p = h4dVar;
        this.q = mt7Var;
        this.r = q0bVar;
        this.s = v2jVar;
        this.t = ac3Var;
        this.u = new ef8("TraktPullRepository");
    }

    public static void a(int i, String str) throws co6 {
        throw new co6(-1, "walk incomplete", fk2.m(i, str, " still had more at page ", ", 500 pages past the count the server advertised"));
    }

    public static boolean e(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str2 == null) {
            return true;
        }
        gu3 gu3Var = gu3.a;
        return gu3.r(str, str2);
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x00b3: MOVE (r11 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:180), block:B:30:0x00b2 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object A(defpackage.ut5 r22, defpackage.gt5 r23, defpackage.vt5 r24, defpackage.ut5 r25, defpackage.ut5 r26, defpackage.gt5 r27, defpackage.gt5 r28, defpackage.ut5 r29, java.lang.String r30, boolean r31, defpackage.gt5 r32, defpackage.gt5 r33, defpackage.la3 r34) {
        /*
            Method dump skipped, instruction units count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7i.A(ut5, gt5, vt5, ut5, ut5, gt5, gt5, ut5, java.lang.String, boolean, gt5, gt5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[PHI: r1 r2 r3 r5
      0x0077: PHI (r1v4 boolean) = (r1v3 boolean), (r1v10 boolean) binds: [B:41:0x0140, B:20:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r2v6 java.util.Set) = (r2v5 java.util.Set), (r2v17 java.util.Set) binds: [B:41:0x0140, B:20:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r3v17 java.lang.Object) = (r3v16 java.lang.Object), (r3v1 java.lang.Object) binds: [B:41:0x0140, B:20:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r5v14 java.lang.String) = (r5v13 java.lang.String), (r5v26 java.lang.String) binds: [B:41:0x0140, B:20:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x012e  */
    /* JADX WARN: Code duplicated, block: B:45:0x016d  */
    /* JADX WARN: Code duplicated, block: B:49:0x018a  */
    /* JADX WARN: Code duplicated, block: B:56:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x018a, please report this as an issue */
    public final Object B(String str, Set set, boolean z, la3 la3Var) {
        b7i b7iVar;
        Object obj;
        boolean z2;
        Set set2;
        Set setL0;
        String str2;
        boolean z3;
        String str3;
        Set set3;
        Set setD1;
        Object objM0;
        String str4;
        Set set4;
        Set setD2;
        ArrayList arrayList;
        c7i c7iVar;
        int iIntValue;
        int iIntValue2;
        String str5 = str;
        if (la3Var instanceof b7i) {
            b7iVar = (b7i) la3Var;
            int i = b7iVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                b7iVar.C = i - Integer.MIN_VALUE;
            } else {
                b7iVar = new b7i(this, la3Var);
            }
        } else {
            b7iVar = new b7i(this, la3Var);
        }
        Object objN = b7iVar.A;
        int i2 = b7iVar.C;
        w1j w1jVar = this.n;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objN);
            if (z) {
                b7iVar.v = str5;
                b7iVar.w = set;
                b7iVar.z = z;
                b7iVar.C = 1;
                Object objM1 = leg.M0(b7iVar, new n90(str5, ja3Var, (byte) 23), this.f.a, true, false);
                if (objM1 != jc3Var) {
                    obj = objM1;
                    z2 = z;
                    set2 = set;
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i2 == 1) {
            boolean z4 = b7iVar.z;
            set2 = b7iVar.w;
            String str6 = b7iVar.v;
            d26.N(objN);
            z2 = z4;
            str5 = str6;
            obj = objN;
        } else {
            if (i2 == 2) {
                z3 = b7iVar.z;
                setL0 = b7iVar.x;
                Set set5 = b7iVar.w;
                str2 = b7iVar.v;
                d26.N(objN);
                if (!((Boolean) objN).booleanValue()) {
                    b7iVar.v = str2;
                    b7iVar.w = null;
                    b7iVar.x = setL0;
                    b7iVar.z = z3;
                    b7iVar.C = 3;
                    objN = w1jVar.n(str2, b7iVar);
                    if (objN != jc3Var) {
                        str3 = str2;
                        set3 = setL0;
                        setD1 = ql2.D1((Iterable) objN);
                        b7iVar.v = str3;
                        b7iVar.w = null;
                        b7iVar.x = set3;
                        b7iVar.y = setD1;
                        b7iVar.z = z3;
                        b7iVar.C = 4;
                        objM0 = leg.M0(b7iVar, new sse(str3, ja3Var, (byte) 29), w1jVar.a, true, false);
                        if (objM0 != jc3Var) {
                            str4 = str3;
                            set4 = setD1;
                            objN = objM0;
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            }
            if (i2 == 3) {
                z3 = b7iVar.z;
                setL0 = b7iVar.x;
                Set set6 = b7iVar.w;
                str2 = b7iVar.v;
                d26.N(objN);
                str3 = str2;
                set3 = setL0;
                setD1 = ql2.D1((Iterable) objN);
                b7iVar.v = str3;
                b7iVar.w = null;
                b7iVar.x = set3;
                b7iVar.y = setD1;
                b7iVar.z = z3;
                b7iVar.C = 4;
                objM0 = leg.M0(b7iVar, new sse(str3, ja3Var, (byte) 29), w1jVar.a, true, false);
                if (objM0 != jc3Var) {
                    str4 = str3;
                    set4 = setD1;
                    objN = objM0;
                }
                return jc3Var;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Set set7 = b7iVar.y;
                Set set8 = b7iVar.x;
                Set set9 = b7iVar.w;
                d26.N(objN);
                return woiVar;
            }
            z3 = b7iVar.z;
            set4 = b7iVar.y;
            set3 = b7iVar.x;
            Set set10 = b7iVar.w;
            str4 = b7iVar.v;
            d26.N(objN);
        }
        setD2 = ql2.D1((Iterable) objN);
        arrayList = new ArrayList();
        for (Object obj2 : set3) {
            k3b k3bVar = (k3b) obj2;
            iIntValue = ((Number) k3bVar.q).intValue();
            iIntValue2 = ((Number) k3bVar.t).intValue();
            if (setD2.contains(iIntValue + ":" + iIntValue2)) {
                if (!set4.contains(iIntValue + ":" + iIntValue2)) {
                    arrayList.add(obj2);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.size();
            c7iVar = new c7i(arrayList, this, str4, (ja3) null);
            b7iVar.v = null;
            b7iVar.w = null;
            b7iVar.x = null;
            b7iVar.y = null;
            b7iVar.z = z3;
            b7iVar.C = 5;
            if (this.a.a(b7iVar, c7iVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        Iterable<lv4> iterable = (Iterable) obj;
        ArrayList arrayList2 = new ArrayList(rl2.t0(iterable, 10));
        for (lv4 lv4Var : iterable) {
            arrayList2.add(new k3b(new Integer(lv4Var.c), new Integer(lv4Var.d)));
        }
        setL0 = cce.l0(ql2.D1(arrayList2), set2);
        if (!setL0.isEmpty()) {
            b7iVar.v = str5;
            b7iVar.w = null;
            b7iVar.x = setL0;
            b7iVar.z = z2;
            b7iVar.C = 2;
            Object objA = this.r.a(b7iVar, str5, false);
            if (objA != jc3Var) {
                str2 = str5;
                z3 = z2;
                objN = objA;
                if (!((Boolean) objN).booleanValue()) {
                    b7iVar.v = str2;
                    b7iVar.w = null;
                    b7iVar.x = setL0;
                    b7iVar.z = z3;
                    b7iVar.C = 3;
                    objN = w1jVar.n(str2, b7iVar);
                    if (objN != jc3Var) {
                        str3 = str2;
                        set3 = setL0;
                        setD1 = ql2.D1((Iterable) objN);
                        b7iVar.v = str3;
                        b7iVar.w = null;
                        b7iVar.x = set3;
                        b7iVar.y = setD1;
                        b7iVar.z = z3;
                        b7iVar.C = 4;
                        objM0 = leg.M0(b7iVar, new sse(str3, ja3Var, (byte) 29), w1jVar.a, true, false);
                        if (objM0 != jc3Var) {
                            str4 = str3;
                            set4 = setD1;
                            objN = objM0;
                            setD2 = ql2.D1((Iterable) objN);
                            arrayList = new ArrayList();
                            while (r5.hasNext()) {
                                k3b k3bVar2 = (k3b) obj2;
                                iIntValue = ((Number) k3bVar2.q).intValue();
                                iIntValue2 = ((Number) k3bVar2.t).intValue();
                                if (setD2.contains(iIntValue + ":" + iIntValue2)) {
                                    if (!set4.contains(iIntValue + ":" + iIntValue2)) {
                                        arrayList.add(obj2);
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                arrayList.size();
                                c7iVar = new c7i(arrayList, this, str4, (ja3) null);
                                b7iVar.v = null;
                                b7iVar.w = null;
                                b7iVar.x = null;
                                b7iVar.y = null;
                                b7iVar.z = z3;
                                b7iVar.C = 5;
                                if (this.a.a(b7iVar, c7iVar) == jc3Var) {
                                }
                            }
                        }
                    }
                }
            }
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(Set set, boolean z, la3 la3Var) {
        d7i d7iVar;
        Set set2;
        boolean z2;
        Set set3;
        Set set4;
        ArrayList arrayList;
        ArrayList arrayList2;
        Set setD1;
        ArrayList arrayList3;
        int size;
        e7i e7iVar;
        Object obj;
        if (la3Var instanceof d7i) {
            d7iVar = (d7i) la3Var;
            int i = d7iVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                d7iVar.B = i - Integer.MIN_VALUE;
            } else {
                d7iVar = new d7i(this, la3Var);
            }
        } else {
            d7iVar = new d7i(this, la3Var);
        }
        Object objM0 = d7iVar.z;
        int i2 = d7iVar.B;
        int i3 = 0;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            if (z) {
                d7iVar.v = set;
                d7iVar.y = z;
                d7iVar.B = 1;
                objM0 = leg.M0(d7iVar, new pse(ja3Var, (byte) 7), this.d.a, true, false);
                if (objM0 != jc3Var) {
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i2 == 1) {
            z = d7iVar.y;
            set = d7iVar.v;
            d26.N(objM0);
        } else {
            if (i2 == 2) {
                z2 = d7iVar.y;
                set3 = d7iVar.w;
                set2 = d7iVar.v;
                d26.N(objM0);
                set4 = (Set) objM0;
                Set setL0 = cce.l0(set3, set2);
                arrayList = new ArrayList();
                for (Object obj2 : setL0) {
                    if (!set4.contains((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    w5i w5iVar = new w5i(this, ja3Var, (byte) 13);
                    d7iVar.v = null;
                    d7iVar.w = null;
                    d7iVar.x = arrayList;
                    d7iVar.y = z2;
                    d7iVar.B = 3;
                    objM0 = ul8.o(arrayList, 900, w5iVar, d7iVar);
                    if (objM0 != jc3Var) {
                        arrayList2 = arrayList;
                    }
                    return jc3Var;
                }
                return woiVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Set set5 = d7iVar.w;
                Set set6 = d7iVar.v;
                d26.N(objM0);
                return woiVar;
            }
            z2 = d7iVar.y;
            arrayList2 = d7iVar.x;
            Set set7 = d7iVar.w;
            Set set8 = d7iVar.v;
            d26.N(objM0);
        }
        setD1 = ql2.D1((Iterable) objM0);
        arrayList3 = new ArrayList();
        size = arrayList2.size();
        while (i3 < size) {
            obj = arrayList2.get(i3);
            i3++;
            if (setD1.contains((String) obj)) {
                arrayList3.add(obj);
            }
        }
        if (!arrayList3.isEmpty()) {
            arrayList3.size();
            e7iVar = new e7i(arrayList3, this, null);
            d7iVar.v = null;
            d7iVar.w = null;
            d7iVar.x = null;
            d7iVar.y = z2;
            d7iVar.B = 4;
            if (this.a.a(d7iVar, e7iVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        Set setD2 = ql2.D1((Iterable) objM0);
        d7iVar.v = set;
        d7iVar.w = setD2;
        d7iVar.y = z;
        d7iVar.B = 2;
        Object objV = this.r.v(d7iVar);
        if (objV != jc3Var) {
            set2 = set;
            z2 = z;
            set3 = setD2;
            objM0 = objV;
            set4 = (Set) objM0;
            Set setL1 = cce.l0(set3, set2);
            arrayList = new ArrayList();
            while (r14.hasNext()) {
                if (!set4.contains((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                w5i w5iVar2 = new w5i(this, ja3Var, (byte) 13);
                d7iVar.v = null;
                d7iVar.w = null;
                d7iVar.x = arrayList;
                d7iVar.y = z2;
                d7iVar.B = 3;
                objM0 = ul8.o(arrayList, 900, w5iVar2, d7iVar);
                if (objM0 != jc3Var) {
                    arrayList2 = arrayList;
                    setD1 = ql2.D1((Iterable) objM0);
                    arrayList3 = new ArrayList();
                    size = arrayList2.size();
                    while (i3 < size) {
                        obj = arrayList2.get(i3);
                        i3++;
                        if (setD1.contains((String) obj)) {
                            arrayList3.add(obj);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        arrayList3.size();
                        e7iVar = new e7i(arrayList3, this, null);
                        d7iVar.v = null;
                        d7iVar.w = null;
                        d7iVar.x = null;
                        d7iVar.y = z2;
                        d7iVar.B = 4;
                        if (this.a.a(d7iVar, e7iVar) == jc3Var) {
                        }
                    }
                }
            }
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0099 A[LOOP:0: B:23:0x0093->B:25:0x0099, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable b(ArrayList arrayList, LinkedHashMap linkedHashMap, la3 la3Var) {
        v5i v5iVar;
        ArrayList arrayList2;
        Map map;
        Object objT;
        ArrayList arrayList3;
        Set set;
        HashSet hashSet;
        ArrayList arrayList4;
        int size;
        Object obj;
        ese eseVar;
        Object objA;
        if (la3Var instanceof v5i) {
            v5iVar = (v5i) la3Var;
            int i = v5iVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                v5iVar.A = i - Integer.MIN_VALUE;
            } else {
                v5iVar = new v5i(this, la3Var);
            }
        } else {
            v5iVar = new v5i(this, la3Var);
        }
        Object obj2 = v5iVar.y;
        int i2 = v5iVar.A;
        int i3 = 0;
        boolean z = false;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            arrayList2 = arrayList;
            v5iVar.v = arrayList2;
            map = linkedHashMap;
            v5iVar.w = map;
            v5iVar.A = 1;
            objT = this.r.t(v5iVar);
            if (objT != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            map = v5iVar.w;
            ArrayList arrayList5 = v5iVar.v;
            d26.N(obj2);
            objT = obj2;
            arrayList2 = arrayList5;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set = v5iVar.x;
            map = v5iVar.w;
            arrayList3 = v5iVar.v;
            d26.N(obj2);
        }
        hashSet = new HashSet();
        for (n3j n3jVar : (Iterable) obj2) {
            hashSet.add(zr4.J(n3jVar.c(), n3jVar.a(), n3jVar.b(), n3jVar.d(), n3jVar.e()));
        }
        arrayList4 = new ArrayList();
        size = arrayList3.size();
        while (i3 < size) {
            obj = arrayList3.get(i3);
            i3++;
            e4j e4jVar = (e4j) obj;
            String strValueOf = String.valueOf(e4jVar.d().c.a);
            eseVar = (ese) map.get(strValueOf);
            if (eseVar != null) {
                objA = eseVar.a();
            } else {
                objA = ja3Var;
            }
            if (objA == null || !e77.i(eseVar.a(), e4jVar.a())) {
                arrayList4.add(obj);
                break;
            }
            if (!set.contains(strValueOf)) {
                if (eseVar.b() != e4jVar.b()) {
                    arrayList4.add(obj);
                    break;
                    break;
                }
                List<a4j> listC = e4jVar.c();
                if (listC == null || !listC.isEmpty()) {
                    for (a4j a4jVar : listC) {
                        List listA = a4jVar.a();
                        if (listA == null || !listA.isEmpty()) {
                            Iterator it = listA.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    l3j l3jVar = (l3j) it.next();
                                    if (!hashSet.contains(zr4.J(a4jVar.b(), l3jVar.b(), l3jVar.c(), strValueOf, l3jVar.a()))) {
                                        arrayList4.add(obj);
                                        break;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
            ja3Var = null;
        }
        return arrayList4;
        Set set2 = (Set) objT;
        List listY1 = ql2.y1(map.keySet());
        w5i w5iVar = new w5i(this, ja3Var, z ? 1 : 0);
        v5iVar.v = arrayList2;
        v5iVar.w = map;
        v5iVar.x = set2;
        v5iVar.A = 2;
        Object objO = ul8.o(listY1, 900, w5iVar, v5iVar);
        if (objO != jc3Var) {
            arrayList3 = arrayList2;
            obj2 = objO;
            set = set2;
            hashSet = new HashSet();
            while (r1.hasNext()) {
                hashSet.add(zr4.J(n3jVar.c(), n3jVar.a(), n3jVar.b(), n3jVar.d(), n3jVar.e()));
            }
            arrayList4 = new ArrayList();
            size = arrayList3.size();
            while (i3 < size) {
                obj = arrayList3.get(i3);
                i3++;
                e4j e4jVar2 = (e4j) obj;
                String strValueOf2 = String.valueOf(e4jVar2.d().c.a);
                eseVar = (ese) map.get(strValueOf2);
                if (eseVar != null) {
                    objA = eseVar.a();
                } else {
                    objA = ja3Var;
                }
                if (objA == null) {
                    arrayList4.add(obj);
                    break;
                    break;
                }
                arrayList4.add(obj);
                break;
                break;
                ja3Var = null;
            }
            return arrayList4;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[LOOP:0: B:26:0x009e->B:36:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(LinkedHashSet linkedHashSet, la3 la3Var) {
        x5i x5iVar;
        Set set;
        Set setL0;
        Iterator it;
        List list;
        if (la3Var instanceof x5i) {
            x5iVar = (x5i) la3Var;
            int i = x5iVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                x5iVar.A = i - Integer.MIN_VALUE;
            } else {
                x5iVar = new x5i(this, la3Var);
            }
        } else {
            x5iVar = new x5i(this, la3Var);
        }
        Object objM0 = x5iVar.y;
        int i2 = x5iVar.A;
        wu4 wu4Var = this.f;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            x5iVar.v = linkedHashSet;
            x5iVar.A = 1;
            objM0 = leg.M0(x5iVar, new xc(ja3Var, (byte) 21), wu4Var.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            linkedHashSet = x5iVar.v;
            d26.N(objM0);
        } else {
            if (i2 == 2) {
                set = x5iVar.w;
                d26.N(objM0);
                setL0 = cce.l0(set, (Iterable) objM0);
                if (!setL0.isEmpty()) {
                    setL0.size();
                    it = ql2.D0(setL0, 900).iterator();
                }
                return woi.a;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = x5iVar.x;
            Set set2 = x5iVar.w;
            d26.N(objM0);
        }
        while (it.hasNext()) {
            list = (List) it.next();
            x5iVar.v = null;
            x5iVar.w = null;
            x5iVar.x = it;
            x5iVar.A = 3;
            if (wu4Var.a(list, x5iVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
        Set setL1 = cce.l0(ql2.D1((List) objM0), linkedHashSet);
        x5iVar.v = null;
        x5iVar.w = setL1;
        x5iVar.A = 2;
        objM0 = this.r.k(172800000L, x5iVar);
        if (objM0 != jc3Var) {
            set = setL1;
            setL0 = cce.l0(set, (Iterable) objM0);
            if (!setL0.isEmpty()) {
                setL0.size();
                it = ql2.D0(setL0, 900).iterator();
                while (it.hasNext()) {
                    list = (List) it.next();
                    x5iVar.v = null;
                    x5iVar.w = null;
                    x5iVar.x = it;
                    x5iVar.A = 3;
                    if (wu4Var.a(list, x5iVar) == jc3Var) {
                    }
                }
            }
            return woi.a;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object d(ut5 ut5Var, int i, String str, la3 la3Var) {
        y5i y5iVar;
        String str2 = this.u.a;
        if (la3Var instanceof y5i) {
            y5iVar = (y5i) la3Var;
            int i2 = y5iVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y5iVar.z = i2 - Integer.MIN_VALUE;
            } else {
                y5iVar = new y5i(this, la3Var);
            }
        } else {
            y5iVar = new y5i(this, la3Var);
        }
        Object objP = y5iVar.x;
        int i3 = y5iVar.z;
        try {
            if (i3 == 0) {
                d26.N(objP);
                yb3 yb3Var = y5iVar.t;
                yb3Var.getClass();
                ick.O(yb3Var);
                Object num = new Integer(i);
                y5iVar.v = str;
                y5iVar.w = i;
                y5iVar.z = 1;
                objP = ut5Var.p(num, y5iVar);
                Object obj = jc3.q;
                if (objP == obj) {
                    return obj;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = y5iVar.w;
                str = y5iVar.v;
                d26.N(objP);
            }
            pbd pbdVar = (pbd) objP;
            boolean zA = pbdVar.a();
            String str3 = pbdVar.b;
            int i4 = pbdVar.a;
            if (zA) {
                return new t5i(pbdVar);
            }
            leg.X0(str2, null, "Page " + i + " fetch failed for " + str + ": " + i4 + " " + str3, false);
            return new s5i("Error " + i4 + ": " + str3);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(str2, cg5.k(i, "Page ", " fetch exception for ", str), e2);
            return new s5i(bjb.p("Network error: ", e2.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:41:0x010a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0118  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0, types: [f7i] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x010a -> B:42:0x0111). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(java.lang.String r18, defpackage.ut5 r19, defpackage.gt5 r20, defpackage.ut5 r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7i.f(java.lang.String, ut5, gt5, ut5, la3):java.lang.Object");
    }

    public final Object g(ja3 ja3Var) {
        return i53.T(this.t, new bm1(this, null), ja3Var);
    }

    public final Object h(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new c6i(this, z, null, (byte) 0), ja3Var);
    }

    public final Object i(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new e6i(this, z, null), ja3Var);
    }

    public final Object j(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new i6i(this, z, null), ja3Var);
    }

    public final Object k(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new c6i(this, z, null, (byte) 1), ja3Var);
    }

    public final Object l(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new c6i(this, z, null, (byte) 2), ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0573 A[Catch: Exception -> 0x05d2, CancellationException -> 0x07c0, TryCatch #0 {CancellationException -> 0x07c0, blocks: (B:13:0x0042, B:158:0x0782, B:19:0x005f, B:147:0x073e, B:22:0x008b, B:135:0x06bf, B:136:0x06cc, B:138:0x06d4, B:140:0x06e3, B:142:0x06e9, B:144:0x06f1, B:28:0x00d4, B:132:0x066f, B:32:0x00fa, B:128:0x062b, B:37:0x0147, B:98:0x0487, B:106:0x056a, B:108:0x0573, B:87:0x03b7, B:89:0x03bd, B:93:0x03d4, B:95:0x03eb, B:100:0x04a5, B:102:0x0532, B:105:0x054b, B:111:0x05a5, B:62:0x02d8, B:66:0x0324, B:68:0x032c, B:122:0x05ef, B:124:0x05f5, B:129:0x0630, B:151:0x0746, B:153:0x074c, B:70:0x0364, B:72:0x0368, B:74:0x0372, B:75:0x0374, B:77:0x0386, B:83:0x0393, B:84:0x0398, B:85:0x0399, B:116:0x05d6, B:117:0x05db, B:42:0x01b7, B:47:0x0204, B:52:0x024e, B:60:0x02a8, B:55:0x0266, B:57:0x0280), top: B:175:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:89:0x03bd A[Catch: Exception -> 0x05d2, CancellationException -> 0x07c0, TryCatch #0 {CancellationException -> 0x07c0, blocks: (B:13:0x0042, B:158:0x0782, B:19:0x005f, B:147:0x073e, B:22:0x008b, B:135:0x06bf, B:136:0x06cc, B:138:0x06d4, B:140:0x06e3, B:142:0x06e9, B:144:0x06f1, B:28:0x00d4, B:132:0x066f, B:32:0x00fa, B:128:0x062b, B:37:0x0147, B:98:0x0487, B:106:0x056a, B:108:0x0573, B:87:0x03b7, B:89:0x03bd, B:93:0x03d4, B:95:0x03eb, B:100:0x04a5, B:102:0x0532, B:105:0x054b, B:111:0x05a5, B:62:0x02d8, B:66:0x0324, B:68:0x032c, B:122:0x05ef, B:124:0x05f5, B:129:0x0630, B:151:0x0746, B:153:0x074c, B:70:0x0364, B:72:0x0368, B:74:0x0372, B:75:0x0374, B:77:0x0386, B:83:0x0393, B:84:0x0398, B:85:0x0399, B:116:0x05d6, B:117:0x05db, B:42:0x01b7, B:47:0x0204, B:52:0x024e, B:60:0x02a8, B:55:0x0266, B:57:0x0280), top: B:175:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:91:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:93:0x03d4 A[Catch: Exception -> 0x05d2, CancellationException -> 0x07c0, TryCatch #0 {CancellationException -> 0x07c0, blocks: (B:13:0x0042, B:158:0x0782, B:19:0x005f, B:147:0x073e, B:22:0x008b, B:135:0x06bf, B:136:0x06cc, B:138:0x06d4, B:140:0x06e3, B:142:0x06e9, B:144:0x06f1, B:28:0x00d4, B:132:0x066f, B:32:0x00fa, B:128:0x062b, B:37:0x0147, B:98:0x0487, B:106:0x056a, B:108:0x0573, B:87:0x03b7, B:89:0x03bd, B:93:0x03d4, B:95:0x03eb, B:100:0x04a5, B:102:0x0532, B:105:0x054b, B:111:0x05a5, B:62:0x02d8, B:66:0x0324, B:68:0x032c, B:122:0x05ef, B:124:0x05f5, B:129:0x0630, B:151:0x0746, B:153:0x074c, B:70:0x0364, B:72:0x0368, B:74:0x0372, B:75:0x0374, B:77:0x0386, B:83:0x0393, B:84:0x0398, B:85:0x0399, B:116:0x05d6, B:117:0x05db, B:42:0x01b7, B:47:0x0204, B:52:0x024e, B:60:0x02a8, B:55:0x0266, B:57:0x0280), top: B:175:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:95:0x03eb A[Catch: Exception -> 0x05d2, CancellationException -> 0x07c0, TryCatch #0 {CancellationException -> 0x07c0, blocks: (B:13:0x0042, B:158:0x0782, B:19:0x005f, B:147:0x073e, B:22:0x008b, B:135:0x06bf, B:136:0x06cc, B:138:0x06d4, B:140:0x06e3, B:142:0x06e9, B:144:0x06f1, B:28:0x00d4, B:132:0x066f, B:32:0x00fa, B:128:0x062b, B:37:0x0147, B:98:0x0487, B:106:0x056a, B:108:0x0573, B:87:0x03b7, B:89:0x03bd, B:93:0x03d4, B:95:0x03eb, B:100:0x04a5, B:102:0x0532, B:105:0x054b, B:111:0x05a5, B:62:0x02d8, B:66:0x0324, B:68:0x032c, B:122:0x05ef, B:124:0x05f5, B:129:0x0630, B:151:0x0746, B:153:0x074c, B:70:0x0364, B:72:0x0368, B:74:0x0372, B:75:0x0374, B:77:0x0386, B:83:0x0393, B:84:0x0398, B:85:0x0399, B:116:0x05d6, B:117:0x05db, B:42:0x01b7, B:47:0x0204, B:52:0x024e, B:60:0x02a8, B:55:0x0266, B:57:0x0280), top: B:175:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:97:0x046f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [int] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v48, types: [int] */
    /* JADX WARN: Type inference failed for: r14v50 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v38 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ef8] */
    /* JADX WARN: Type inference failed for: r39v3 */
    /* JADX WARN: Type inference failed for: r39v5 */
    /* JADX WARN: Type inference failed for: r41v0, types: [la3] */
    /* JADX WARN: Type inference failed for: r41v1 */
    /* JADX WARN: Type inference failed for: r41v10 */
    /* JADX WARN: Type inference failed for: r41v12 */
    /* JADX WARN: Type inference failed for: r41v13 */
    /* JADX WARN: Type inference failed for: r41v14 */
    /* JADX WARN: Type inference failed for: r41v15 */
    /* JADX WARN: Type inference failed for: r41v17 */
    /* JADX WARN: Type inference failed for: r41v18 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v20 */
    /* JADX WARN: Type inference failed for: r41v21 */
    /* JADX WARN: Type inference failed for: r41v22 */
    /* JADX WARN: Type inference failed for: r41v23 */
    /* JADX WARN: Type inference failed for: r41v27 */
    /* JADX WARN: Type inference failed for: r41v28 */
    /* JADX WARN: Type inference failed for: r41v29 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /* JADX WARN: Type inference failed for: r41v30 */
    /* JADX WARN: Type inference failed for: r41v31 */
    /* JADX WARN: Type inference failed for: r41v32 */
    /* JADX WARN: Type inference failed for: r41v33 */
    /* JADX WARN: Type inference failed for: r41v34 */
    /* JADX WARN: Type inference failed for: r41v35 */
    /* JADX WARN: Type inference failed for: r41v5 */
    /* JADX WARN: Type inference failed for: r41v7 */
    /* JADX WARN: Type inference failed for: r41v8 */
    /* JADX WARN: Type inference failed for: r41v9 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v7, types: [ef8] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v30, types: [int] */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x039d -> B:87:0x03b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x046f -> B:186:0x0487). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(defpackage.de6 r36, defpackage.wh9 r37, java.lang.String r38, java.lang.String r39, boolean r40, defpackage.la3 r41) {
        /*
            Method dump skipped, instruction units count: 2010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7i.m(de6, wh9, java.lang.String, java.lang.String, boolean, la3):java.lang.Object");
    }

    public final Object n(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new k6i(this, z, null), ja3Var);
    }

    public final Object o(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new c6i(this, z, null, (byte) 3), ja3Var);
    }

    public final Object p(ja3 ja3Var) {
        return i53.T(this.t, new m6i(this, null), ja3Var);
    }

    public final Object q(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new m6i(this, z, null), ja3Var);
    }

    public final Object r(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new c6i(this, z, null, (byte) 4), ja3Var);
    }

    public final Object s(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new q6i(this, z, null), ja3Var);
    }

    public final Object t(ja3 ja3Var) {
        return i53.T(this.t, new zw4((Object) this, (ja3) null, (byte) 5), ja3Var);
    }

    public final Object u(kfa kfaVar, boolean z, ja3 ja3Var) {
        return i53.T(this.t, new k6i(this, kfaVar, z, null), ja3Var);
    }

    public final Object v(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new n8g(this, z, null), ja3Var);
    }

    public final Object w(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new r6i(this, z, null), ja3Var);
    }

    public final Object x(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new c6i(this, z, null, (byte) 6), ja3Var);
    }

    public final Object y(boolean z, ja3 ja3Var) {
        return i53.T(this.t, new w6i(this, z, null), ja3Var);
    }

    public final Object z(ja3 ja3Var) {
        return i53.T(this.t, new ij0(this, null, (byte) 9), ja3Var);
    }
}
