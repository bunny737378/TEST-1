package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qyj {
    public final mlj a;
    public final yy0 b;
    public final q0b c;
    public final ate d;
    public final rud e;
    public final wu4 f;
    public final mv9 g;
    public final sc6 h;
    public final w1j i;

    public qyj(mlj mljVar, yy0 yy0Var, q0b q0bVar, ate ateVar, rud rudVar, wu4 wu4Var, mv9 mv9Var, sc6 sc6Var, w1j w1jVar) {
        mljVar.getClass();
        yy0Var.getClass();
        q0bVar.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        sc6Var.getClass();
        w1jVar.getClass();
        this.a = mljVar;
        this.b = yy0Var;
        this.c = q0bVar;
        this.d = ateVar;
        this.e = rudVar;
        this.f = wu4Var;
        this.g = mv9Var;
        this.h = sc6Var;
        this.i = w1jVar;
        new ef8("WetrakrReconcile");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Set set, la3 la3Var) {
        myj myjVar;
        ArrayList arrayList;
        if (la3Var instanceof myj) {
            myjVar = (myj) la3Var;
            int i = myjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                myjVar.A = i - Integer.MIN_VALUE;
            } else {
                myjVar = new myj(this, la3Var);
            }
        } else {
            myjVar = new myj(this, la3Var);
        }
        Object objM0 = myjVar.y;
        int i2 = myjVar.A;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objM0);
            myjVar.v = str;
            myjVar.w = set;
            myjVar.A = 1;
            objM0 = leg.M0(myjVar, new o1j(str, ja3Var, (byte) 3), this.i.a, true, false);
            if (objM0 != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            set = myjVar.w;
            str = myjVar.v;
            d26.N(objM0);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = myjVar.x;
            Set set2 = myjVar.w;
            d26.N(objM0);
        }
        arrayList.size();
        return woiVar;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : (Iterable) objM0) {
            if (!set.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return woiVar;
        }
        myjVar.v = str;
        myjVar.w = null;
        myjVar.x = arrayList2;
        myjVar.A = 2;
        if (this.a.j(arrayList2, myjVar) != jc3Var) {
            arrayList = arrayList2;
            arrayList.size();
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x024a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:29:0x010a A[PHI: r0 r1 r6 r13
      0x010a: PHI (r0v16 java.lang.Object) = (r0v15 java.lang.Object), (r0v1 java.lang.Object) binds: [B:28:0x0108, B:18:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x010a: PHI (r1v11 java.util.List) = (r1v9 java.util.List), (r1v12 java.util.List) binds: [B:28:0x0108, B:18:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x010a: PHI (r6v10 java.util.List) = (r6v6 java.util.List), (r6v11 java.util.List) binds: [B:28:0x0108, B:18:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x010a: PHI (r13v4 java.util.Set) = (r13v2 java.util.Set), (r13v6 java.util.Set) binds: [B:28:0x0108, B:18:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x012b  */
    /* JADX WARN: Code duplicated, block: B:34:0x014b A[PHI: r0 r1 r2 r3 r6 r13
      0x014b: PHI (r0v24 java.lang.Object) = (r0v23 java.lang.Object), (r0v1 java.lang.Object) binds: [B:33:0x0149, B:16:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r1v16 java.util.List) = (r1v14 java.util.List), (r1v18 java.util.List) binds: [B:33:0x0149, B:16:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r2v6 java.util.List) = (r2v3 java.util.List), (r2v8 java.util.List) binds: [B:33:0x0149, B:16:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r3v6 java.util.List) = (r3v3 java.util.List), (r3v8 java.util.List) binds: [B:33:0x0149, B:16:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r6v16 java.util.List) = (r6v12 java.util.List), (r6v18 java.util.List) binds: [B:33:0x0149, B:16:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r13v9 java.util.Set) = (r13v7 java.util.Set), (r13v11 java.util.Set) binds: [B:33:0x0149, B:16:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x016b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0197  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x021c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0250  */
    /* JADX WARN: Code duplicated, block: B:75:0x028a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x028b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e2 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0216 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02b0, code lost:
    
        if (r0 == r12) goto L78;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x01ae, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x01e8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x021c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0250, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.util.Set r18, defpackage.la3 r19) throws defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qyj.b(java.util.Set, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Map map, la3 la3Var) {
        oyj oyjVar;
        Iterator it;
        if (la3Var instanceof oyj) {
            oyjVar = (oyj) la3Var;
            int i = oyjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                oyjVar.y = i - Integer.MIN_VALUE;
            } else {
                oyjVar = new oyj(this, la3Var);
            }
        } else {
            oyjVar = new oyj(this, la3Var);
        }
        Object obj = oyjVar.w;
        int i2 = oyjVar.y;
        if (i2 == 0) {
            d26.N(obj);
            it = map.entrySet().iterator();
        } else {
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = oyjVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            Set set = (Set) entry.getValue();
            boolean zE0 = edg.E0(str, "plays:", false);
            Object obj2 = jc3.q;
            if (zE0) {
                String strF1 = xcg.f1(str, "plays:");
                oyjVar.v = it;
                oyjVar.y = 1;
                if (a(strF1, set, oyjVar) == obj2) {
                    return obj2;
                }
            } else if (str.equals("ratings")) {
                oyjVar.v = it;
                oyjVar.y = 2;
                if (b(set, oyjVar) == obj2) {
                    return obj2;
                }
            } else {
                oyjVar.v = it;
                oyjVar.y = 3;
                if (d(str, set, oyjVar) == obj2) {
                    return obj2;
                }
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:77:0x0219  */
    /* JADX WARN: Code duplicated, block: B:82:0x0231  */
    /* JADX WARN: Code duplicated, block: B:85:0x0254  */
    /* JADX WARN: Code duplicated, block: B:88:0x0259  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x025d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x01f1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final Object d(String str, Set set, la3 la3Var) throws xvj {
        pyj pyjVar;
        String str2;
        String str3;
        boolean z;
        Set set2;
        List list;
        String str4;
        List list2;
        boolean zI;
        q0b q0bVar;
        Object objN;
        String str5;
        Set set3;
        String str6;
        Object objR;
        Set set4;
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        ArrayList arrayList3;
        Long lJ0;
        String str7;
        if (la3Var instanceof pyj) {
            pyjVar = (pyj) la3Var;
            int i = pyjVar.D;
            if ((i & Integer.MIN_VALUE) != 0) {
                pyjVar.D = i - Integer.MIN_VALUE;
            } else {
                pyjVar = new pyj(this, la3Var);
            }
        } else {
            pyjVar = new pyj(this, la3Var);
        }
        pyj pyjVar2 = pyjVar;
        Object objB = pyjVar2.B;
        int i2 = pyjVar2.D;
        int i3 = 0;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objB);
                List listM1 = xcg.m1(str, new String[]{":"}, 6);
                if (listM1.size() != 2) {
                    listM1 = null;
                }
                if (listM1 != null) {
                    str2 = (String) listM1.get(0);
                    boolean zI2 = e77.i((String) listM1.get(1), "movies");
                    if (e77.i(str2, "planning") && zI2) {
                        pyjVar2.v = str;
                        pyjVar2.w = set;
                        pyjVar2.x = str2;
                        pyjVar2.A = zI2;
                        pyjVar2.D = 1;
                        Object objH = this.g.h(pyjVar2);
                        if (objH != jc3Var) {
                            str3 = str;
                            z = zI2;
                            objB = objH;
                            set2 = set;
                            list = (List) objB;
                            str4 = str2;
                            list2 = list;
                            zI = e77.i(str4, "planning");
                            q0bVar = this.c;
                            if (zI) {
                                pyjVar2.v = str3;
                                pyjVar2.w = set2;
                                pyjVar2.x = str4;
                                pyjVar2.y = list2;
                                pyjVar2.A = z;
                                pyjVar2.D = 6;
                                objR = q0bVar.r(21600000L, pyjVar2);
                                if (objR != jc3Var) {
                                    str5 = str4;
                                    objB = objR;
                                    set3 = set2;
                                    str6 = str3;
                                    set4 = (Set) objB;
                                    Set set5 = set4;
                                    z2 = z;
                                    arrayList = new ArrayList();
                                    while (r3.hasNext()) {
                                        str7 = (String) obj;
                                        if (set3.contains(str7)) {
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    while (i3 < size) {
                                        Object obj = arrayList.get(i3);
                                        i3++;
                                        lJ0 = edg.J0((String) obj);
                                        if (lJ0 != null) {
                                            arrayList2.add(lJ0);
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        wv0 wv0Var = wv0.x;
                                        aej aejVar = new aej(z2, this, str5, arrayList2, (ja3) null);
                                        pyjVar2.v = str6;
                                        pyjVar2.w = null;
                                        pyjVar2.x = null;
                                        pyjVar2.y = null;
                                        pyjVar2.z = arrayList2;
                                        pyjVar2.A = z2;
                                        pyjVar2.D = 8;
                                        objB = this.b.b(wv0Var, aejVar, pyjVar2);
                                        if (objB != jc3Var) {
                                            arrayList3 = arrayList2;
                                            if (((woi) objB) == null) {
                                                throw new xvj("Active backend changed mid-reconcile");
                                            }
                                            arrayList3.size();
                                            return woiVar;
                                        }
                                    }
                                }
                            } else {
                                pyjVar2.v = str3;
                                pyjVar2.w = set2;
                                pyjVar2.x = str4;
                                pyjVar2.y = list2;
                                pyjVar2.A = z;
                                pyjVar2.D = 7;
                                objN = q0bVar.n(21600000L, pyjVar2);
                                if (objN != jc3Var) {
                                    str5 = str4;
                                    objB = objN;
                                    set3 = set2;
                                    str6 = str3;
                                    set4 = (Set) objB;
                                    Set set6 = set4;
                                    z2 = z;
                                    arrayList = new ArrayList();
                                    while (r3.hasNext()) {
                                        str7 = (String) obj;
                                        if (set3.contains(str7)) {
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    while (i3 < size) {
                                        Object obj2 = arrayList.get(i3);
                                        i3++;
                                        lJ0 = edg.J0((String) obj2);
                                        if (lJ0 != null) {
                                            arrayList2.add(lJ0);
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        wv0 wv0Var2 = wv0.x;
                                        aej aejVar2 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                        pyjVar2.v = str6;
                                        pyjVar2.w = null;
                                        pyjVar2.x = null;
                                        pyjVar2.y = null;
                                        pyjVar2.z = arrayList2;
                                        pyjVar2.A = z2;
                                        pyjVar2.D = 8;
                                        objB = this.b.b(wv0Var2, aejVar2, pyjVar2);
                                        if (objB != jc3Var) {
                                            arrayList3 = arrayList2;
                                            if (((woi) objB) == null) {
                                                throw new xvj("Active backend changed mid-reconcile");
                                            }
                                            arrayList3.size();
                                            return woiVar;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (e77.i(str2, "planning")) {
                        pyjVar2.v = str;
                        pyjVar2.w = set;
                        pyjVar2.x = str2;
                        pyjVar2.A = zI2;
                        pyjVar2.D = 2;
                        Object objN2 = this.d.n(pyjVar2);
                        if (objN2 != jc3Var) {
                            str3 = str;
                            z = zI2;
                            objB = objN2;
                            set2 = set;
                            list = (List) objB;
                            str4 = str2;
                            list2 = list;
                            zI = e77.i(str4, "planning");
                            q0bVar = this.c;
                            if (zI) {
                                pyjVar2.v = str3;
                                pyjVar2.w = set2;
                                pyjVar2.x = str4;
                                pyjVar2.y = list2;
                                pyjVar2.A = z;
                                pyjVar2.D = 6;
                                objR = q0bVar.r(21600000L, pyjVar2);
                                if (objR != jc3Var) {
                                    str5 = str4;
                                    objB = objR;
                                    set3 = set2;
                                    str6 = str3;
                                    set4 = (Set) objB;
                                    Set set7 = set4;
                                    z2 = z;
                                    arrayList = new ArrayList();
                                    for (Object obj3 : list2) {
                                        str7 = (String) obj3;
                                        if (set3.contains(str7) && !set7.contains(str7)) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    while (i3 < size) {
                                        Object obj4 = arrayList.get(i3);
                                        i3++;
                                        lJ0 = edg.J0((String) obj4);
                                        if (lJ0 != null) {
                                            arrayList2.add(lJ0);
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        wv0 wv0Var3 = wv0.x;
                                        aej aejVar3 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                        pyjVar2.v = str6;
                                        pyjVar2.w = null;
                                        pyjVar2.x = null;
                                        pyjVar2.y = null;
                                        pyjVar2.z = arrayList2;
                                        pyjVar2.A = z2;
                                        pyjVar2.D = 8;
                                        objB = this.b.b(wv0Var3, aejVar3, pyjVar2);
                                        if (objB != jc3Var) {
                                            arrayList3 = arrayList2;
                                            if (((woi) objB) == null) {
                                                throw new xvj("Active backend changed mid-reconcile");
                                            }
                                            arrayList3.size();
                                            return woiVar;
                                        }
                                    }
                                }
                            } else {
                                pyjVar2.v = str3;
                                pyjVar2.w = set2;
                                pyjVar2.x = str4;
                                pyjVar2.y = list2;
                                pyjVar2.A = z;
                                pyjVar2.D = 7;
                                objN = q0bVar.n(21600000L, pyjVar2);
                                if (objN != jc3Var) {
                                    str5 = str4;
                                    objB = objN;
                                    set3 = set2;
                                    str6 = str3;
                                    set4 = (Set) objB;
                                    Set set8 = set4;
                                    z2 = z;
                                    arrayList = new ArrayList();
                                    while (r3.hasNext()) {
                                        str7 = (String) obj3;
                                        if (set3.contains(str7)) {
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    while (i3 < size) {
                                        Object obj5 = arrayList.get(i3);
                                        i3++;
                                        lJ0 = edg.J0((String) obj5);
                                        if (lJ0 != null) {
                                            arrayList2.add(lJ0);
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        wv0 wv0Var4 = wv0.x;
                                        aej aejVar4 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                        pyjVar2.v = str6;
                                        pyjVar2.w = null;
                                        pyjVar2.x = null;
                                        pyjVar2.y = null;
                                        pyjVar2.z = arrayList2;
                                        pyjVar2.A = z2;
                                        pyjVar2.D = 8;
                                        objB = this.b.b(wv0Var4, aejVar4, pyjVar2);
                                        if (objB != jc3Var) {
                                            arrayList3 = arrayList2;
                                            if (((woi) objB) == null) {
                                                throw new xvj("Active backend changed mid-reconcile");
                                            }
                                            arrayList3.size();
                                            return woiVar;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        boolean zI3 = e77.i(str2, "dropped");
                        sc6 sc6Var = this.h;
                        if (zI3 && zI2) {
                            wh9 wh9Var = wh9.t;
                            pyjVar2.v = str;
                            pyjVar2.w = set;
                            pyjVar2.x = str2;
                            pyjVar2.A = zI2;
                            pyjVar2.D = 3;
                            Object objG = sc6Var.g(de6.t, wh9Var, pyjVar2);
                            if (objG != jc3Var) {
                                str3 = str;
                                z = zI2;
                                objB = objG;
                                set2 = set;
                                list = (List) objB;
                                str4 = str2;
                                list2 = list;
                                zI = e77.i(str4, "planning");
                                q0bVar = this.c;
                                if (zI) {
                                    pyjVar2.v = str3;
                                    pyjVar2.w = set2;
                                    pyjVar2.x = str4;
                                    pyjVar2.y = list2;
                                    pyjVar2.A = z;
                                    pyjVar2.D = 6;
                                    objR = q0bVar.r(21600000L, pyjVar2);
                                    if (objR != jc3Var) {
                                        str5 = str4;
                                        objB = objR;
                                        set3 = set2;
                                        str6 = str3;
                                        set4 = (Set) objB;
                                        Set set9 = set4;
                                        z2 = z;
                                        arrayList = new ArrayList();
                                        while (r3.hasNext()) {
                                            str7 = (String) obj3;
                                            if (set3.contains(str7)) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        while (i3 < size) {
                                            Object obj6 = arrayList.get(i3);
                                            i3++;
                                            lJ0 = edg.J0((String) obj6);
                                            if (lJ0 != null) {
                                                arrayList2.add(lJ0);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            wv0 wv0Var5 = wv0.x;
                                            aej aejVar5 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                            pyjVar2.v = str6;
                                            pyjVar2.w = null;
                                            pyjVar2.x = null;
                                            pyjVar2.y = null;
                                            pyjVar2.z = arrayList2;
                                            pyjVar2.A = z2;
                                            pyjVar2.D = 8;
                                            objB = this.b.b(wv0Var5, aejVar5, pyjVar2);
                                            if (objB != jc3Var) {
                                                arrayList3 = arrayList2;
                                                if (((woi) objB) == null) {
                                                    throw new xvj("Active backend changed mid-reconcile");
                                                }
                                                arrayList3.size();
                                                return woiVar;
                                            }
                                        }
                                    }
                                } else {
                                    pyjVar2.v = str3;
                                    pyjVar2.w = set2;
                                    pyjVar2.x = str4;
                                    pyjVar2.y = list2;
                                    pyjVar2.A = z;
                                    pyjVar2.D = 7;
                                    objN = q0bVar.n(21600000L, pyjVar2);
                                    if (objN != jc3Var) {
                                        str5 = str4;
                                        objB = objN;
                                        set3 = set2;
                                        str6 = str3;
                                        set4 = (Set) objB;
                                        Set set10 = set4;
                                        z2 = z;
                                        arrayList = new ArrayList();
                                        while (r3.hasNext()) {
                                            str7 = (String) obj3;
                                            if (set3.contains(str7)) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        while (i3 < size) {
                                            Object obj7 = arrayList.get(i3);
                                            i3++;
                                            lJ0 = edg.J0((String) obj7);
                                            if (lJ0 != null) {
                                                arrayList2.add(lJ0);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            wv0 wv0Var6 = wv0.x;
                                            aej aejVar6 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                            pyjVar2.v = str6;
                                            pyjVar2.w = null;
                                            pyjVar2.x = null;
                                            pyjVar2.y = null;
                                            pyjVar2.z = arrayList2;
                                            pyjVar2.A = z2;
                                            pyjVar2.D = 8;
                                            objB = this.b.b(wv0Var6, aejVar6, pyjVar2);
                                            if (objB != jc3Var) {
                                                arrayList3 = arrayList2;
                                                if (((woi) objB) == null) {
                                                    throw new xvj("Active backend changed mid-reconcile");
                                                }
                                                arrayList3.size();
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (e77.i(str2, "dropped")) {
                            wh9 wh9Var2 = wh9.u;
                            pyjVar2.v = str;
                            pyjVar2.w = set;
                            pyjVar2.x = str2;
                            pyjVar2.A = zI2;
                            pyjVar2.D = 4;
                            Object objG2 = sc6Var.g(de6.v, wh9Var2, pyjVar2);
                            if (objG2 != jc3Var) {
                                str3 = str;
                                z = zI2;
                                objB = objG2;
                                set2 = set;
                                list = (List) objB;
                                str4 = str2;
                                list2 = list;
                                zI = e77.i(str4, "planning");
                                q0bVar = this.c;
                                if (zI) {
                                    pyjVar2.v = str3;
                                    pyjVar2.w = set2;
                                    pyjVar2.x = str4;
                                    pyjVar2.y = list2;
                                    pyjVar2.A = z;
                                    pyjVar2.D = 6;
                                    objR = q0bVar.r(21600000L, pyjVar2);
                                    if (objR != jc3Var) {
                                        str5 = str4;
                                        objB = objR;
                                        set3 = set2;
                                        str6 = str3;
                                        set4 = (Set) objB;
                                        Set set11 = set4;
                                        z2 = z;
                                        arrayList = new ArrayList();
                                        while (r3.hasNext()) {
                                            str7 = (String) obj3;
                                            if (set3.contains(str7)) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        while (i3 < size) {
                                            Object obj8 = arrayList.get(i3);
                                            i3++;
                                            lJ0 = edg.J0((String) obj8);
                                            if (lJ0 != null) {
                                                arrayList2.add(lJ0);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            wv0 wv0Var7 = wv0.x;
                                            aej aejVar7 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                            pyjVar2.v = str6;
                                            pyjVar2.w = null;
                                            pyjVar2.x = null;
                                            pyjVar2.y = null;
                                            pyjVar2.z = arrayList2;
                                            pyjVar2.A = z2;
                                            pyjVar2.D = 8;
                                            objB = this.b.b(wv0Var7, aejVar7, pyjVar2);
                                            if (objB != jc3Var) {
                                                arrayList3 = arrayList2;
                                                if (((woi) objB) == null) {
                                                    throw new xvj("Active backend changed mid-reconcile");
                                                }
                                                arrayList3.size();
                                                return woiVar;
                                            }
                                        }
                                    }
                                } else {
                                    pyjVar2.v = str3;
                                    pyjVar2.w = set2;
                                    pyjVar2.x = str4;
                                    pyjVar2.y = list2;
                                    pyjVar2.A = z;
                                    pyjVar2.D = 7;
                                    objN = q0bVar.n(21600000L, pyjVar2);
                                    if (objN != jc3Var) {
                                        str5 = str4;
                                        objB = objN;
                                        set3 = set2;
                                        str6 = str3;
                                        set4 = (Set) objB;
                                        Set set12 = set4;
                                        z2 = z;
                                        arrayList = new ArrayList();
                                        while (r3.hasNext()) {
                                            str7 = (String) obj3;
                                            if (set3.contains(str7)) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        while (i3 < size) {
                                            Object obj9 = arrayList.get(i3);
                                            i3++;
                                            lJ0 = edg.J0((String) obj9);
                                            if (lJ0 != null) {
                                                arrayList2.add(lJ0);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            wv0 wv0Var8 = wv0.x;
                                            aej aejVar8 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                            pyjVar2.v = str6;
                                            pyjVar2.w = null;
                                            pyjVar2.x = null;
                                            pyjVar2.y = null;
                                            pyjVar2.z = arrayList2;
                                            pyjVar2.A = z2;
                                            pyjVar2.D = 8;
                                            objB = this.b.b(wv0Var8, aejVar8, pyjVar2);
                                            if (objB != jc3Var) {
                                                arrayList3 = arrayList2;
                                                if (((woi) objB) == null) {
                                                    throw new xvj("Active backend changed mid-reconcile");
                                                }
                                                arrayList3.size();
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            wh9 wh9Var3 = wh9.u;
                            pyjVar2.v = str;
                            pyjVar2.w = set;
                            pyjVar2.x = str2;
                            pyjVar2.A = zI2;
                            pyjVar2.D = 5;
                            Object objG3 = sc6Var.g(de6.u, wh9Var3, pyjVar2);
                            if (objG3 != jc3Var) {
                                str3 = str;
                                z = zI2;
                                objB = objG3;
                                set2 = set;
                                list = (List) objB;
                                str4 = str2;
                                list2 = list;
                                zI = e77.i(str4, "planning");
                                q0bVar = this.c;
                                if (zI) {
                                    pyjVar2.v = str3;
                                    pyjVar2.w = set2;
                                    pyjVar2.x = str4;
                                    pyjVar2.y = list2;
                                    pyjVar2.A = z;
                                    pyjVar2.D = 6;
                                    objR = q0bVar.r(21600000L, pyjVar2);
                                    if (objR != jc3Var) {
                                        str5 = str4;
                                        objB = objR;
                                        set3 = set2;
                                        str6 = str3;
                                        set4 = (Set) objB;
                                        Set set13 = set4;
                                        z2 = z;
                                        arrayList = new ArrayList();
                                        while (r3.hasNext()) {
                                            str7 = (String) obj3;
                                            if (set3.contains(str7)) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        while (i3 < size) {
                                            Object obj10 = arrayList.get(i3);
                                            i3++;
                                            lJ0 = edg.J0((String) obj10);
                                            if (lJ0 != null) {
                                                arrayList2.add(lJ0);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            wv0 wv0Var9 = wv0.x;
                                            aej aejVar9 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                            pyjVar2.v = str6;
                                            pyjVar2.w = null;
                                            pyjVar2.x = null;
                                            pyjVar2.y = null;
                                            pyjVar2.z = arrayList2;
                                            pyjVar2.A = z2;
                                            pyjVar2.D = 8;
                                            objB = this.b.b(wv0Var9, aejVar9, pyjVar2);
                                            if (objB != jc3Var) {
                                                arrayList3 = arrayList2;
                                                if (((woi) objB) == null) {
                                                    throw new xvj("Active backend changed mid-reconcile");
                                                }
                                                arrayList3.size();
                                                return woiVar;
                                            }
                                        }
                                    }
                                } else {
                                    pyjVar2.v = str3;
                                    pyjVar2.w = set2;
                                    pyjVar2.x = str4;
                                    pyjVar2.y = list2;
                                    pyjVar2.A = z;
                                    pyjVar2.D = 7;
                                    objN = q0bVar.n(21600000L, pyjVar2);
                                    if (objN != jc3Var) {
                                        str5 = str4;
                                        objB = objN;
                                        set3 = set2;
                                        str6 = str3;
                                        set4 = (Set) objB;
                                        Set set14 = set4;
                                        z2 = z;
                                        arrayList = new ArrayList();
                                        while (r3.hasNext()) {
                                            str7 = (String) obj3;
                                            if (set3.contains(str7)) {
                                            }
                                        }
                                        arrayList2 = new ArrayList();
                                        size = arrayList.size();
                                        while (i3 < size) {
                                            Object obj11 = arrayList.get(i3);
                                            i3++;
                                            lJ0 = edg.J0((String) obj11);
                                            if (lJ0 != null) {
                                                arrayList2.add(lJ0);
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            wv0 wv0Var10 = wv0.x;
                                            aej aejVar10 = new aej(z2, this, str5, arrayList2, (ja3) null);
                                            pyjVar2.v = str6;
                                            pyjVar2.w = null;
                                            pyjVar2.x = null;
                                            pyjVar2.y = null;
                                            pyjVar2.z = arrayList2;
                                            pyjVar2.A = z2;
                                            pyjVar2.D = 8;
                                            objB = this.b.b(wv0Var10, aejVar10, pyjVar2);
                                            if (objB != jc3Var) {
                                                arrayList3 = arrayList2;
                                                if (((woi) objB) == null) {
                                                    throw new xvj("Active backend changed mid-reconcile");
                                                }
                                                arrayList3.size();
                                                return woiVar;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return jc3Var;
                }
                return woiVar;
            case 1:
                z = pyjVar2.A;
                str2 = pyjVar2.x;
                set2 = pyjVar2.w;
                str3 = pyjVar2.v;
                d26.N(objB);
                list = (List) objB;
                str4 = str2;
                list2 = list;
                zI = e77.i(str4, "planning");
                q0bVar = this.c;
                if (zI) {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 6;
                    objR = q0bVar.r(21600000L, pyjVar2);
                    if (objR != jc3Var) {
                        str5 = str4;
                        objB = objR;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set15 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj12 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj12);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var11 = wv0.x;
                            aej aejVar11 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var11, aejVar11, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                } else {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 7;
                    objN = q0bVar.n(21600000L, pyjVar2);
                    if (objN != jc3Var) {
                        str5 = str4;
                        objB = objN;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set16 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj13 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj13);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var12 = wv0.x;
                            aej aejVar12 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var12, aejVar12, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 2:
                z = pyjVar2.A;
                str2 = pyjVar2.x;
                set2 = pyjVar2.w;
                str3 = pyjVar2.v;
                d26.N(objB);
                list = (List) objB;
                str4 = str2;
                list2 = list;
                zI = e77.i(str4, "planning");
                q0bVar = this.c;
                if (zI) {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 6;
                    objR = q0bVar.r(21600000L, pyjVar2);
                    if (objR != jc3Var) {
                        str5 = str4;
                        objB = objR;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set17 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj14 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj14);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var13 = wv0.x;
                            aej aejVar13 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var13, aejVar13, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                } else {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 7;
                    objN = q0bVar.n(21600000L, pyjVar2);
                    if (objN != jc3Var) {
                        str5 = str4;
                        objB = objN;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set18 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj15 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj15);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var14 = wv0.x;
                            aej aejVar14 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var14, aejVar14, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 3:
                z = pyjVar2.A;
                str2 = pyjVar2.x;
                set2 = pyjVar2.w;
                str3 = pyjVar2.v;
                d26.N(objB);
                list = (List) objB;
                str4 = str2;
                list2 = list;
                zI = e77.i(str4, "planning");
                q0bVar = this.c;
                if (zI) {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 6;
                    objR = q0bVar.r(21600000L, pyjVar2);
                    if (objR != jc3Var) {
                        str5 = str4;
                        objB = objR;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set19 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj16 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj16);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var15 = wv0.x;
                            aej aejVar15 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var15, aejVar15, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                } else {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 7;
                    objN = q0bVar.n(21600000L, pyjVar2);
                    if (objN != jc3Var) {
                        str5 = str4;
                        objB = objN;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set110 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj17 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj17);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var16 = wv0.x;
                            aej aejVar16 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var16, aejVar16, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 4:
                z = pyjVar2.A;
                str2 = pyjVar2.x;
                set2 = pyjVar2.w;
                str3 = pyjVar2.v;
                d26.N(objB);
                list = (List) objB;
                str4 = str2;
                list2 = list;
                zI = e77.i(str4, "planning");
                q0bVar = this.c;
                if (zI) {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 6;
                    objR = q0bVar.r(21600000L, pyjVar2);
                    if (objR != jc3Var) {
                        str5 = str4;
                        objB = objR;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set111 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj18 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj18);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var17 = wv0.x;
                            aej aejVar17 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var17, aejVar17, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                } else {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 7;
                    objN = q0bVar.n(21600000L, pyjVar2);
                    if (objN != jc3Var) {
                        str5 = str4;
                        objB = objN;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set112 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj19 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj19);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var18 = wv0.x;
                            aej aejVar18 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var18, aejVar18, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 5:
                z = pyjVar2.A;
                str2 = pyjVar2.x;
                set2 = pyjVar2.w;
                str3 = pyjVar2.v;
                d26.N(objB);
                list = (List) objB;
                str4 = str2;
                list2 = list;
                zI = e77.i(str4, "planning");
                q0bVar = this.c;
                if (zI) {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 6;
                    objR = q0bVar.r(21600000L, pyjVar2);
                    if (objR != jc3Var) {
                        str5 = str4;
                        objB = objR;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set113 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj110 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj110);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var19 = wv0.x;
                            aej aejVar19 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var19, aejVar19, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                } else {
                    pyjVar2.v = str3;
                    pyjVar2.w = set2;
                    pyjVar2.x = str4;
                    pyjVar2.y = list2;
                    pyjVar2.A = z;
                    pyjVar2.D = 7;
                    objN = q0bVar.n(21600000L, pyjVar2);
                    if (objN != jc3Var) {
                        str5 = str4;
                        objB = objN;
                        set3 = set2;
                        str6 = str3;
                        set4 = (Set) objB;
                        Set set114 = set4;
                        z2 = z;
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            str7 = (String) obj3;
                            if (set3.contains(str7)) {
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        while (i3 < size) {
                            Object obj111 = arrayList.get(i3);
                            i3++;
                            lJ0 = edg.J0((String) obj111);
                            if (lJ0 != null) {
                                arrayList2.add(lJ0);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            wv0 wv0Var110 = wv0.x;
                            aej aejVar110 = new aej(z2, this, str5, arrayList2, (ja3) null);
                            pyjVar2.v = str6;
                            pyjVar2.w = null;
                            pyjVar2.x = null;
                            pyjVar2.y = null;
                            pyjVar2.z = arrayList2;
                            pyjVar2.A = z2;
                            pyjVar2.D = 8;
                            objB = this.b.b(wv0Var110, aejVar110, pyjVar2);
                            if (objB != jc3Var) {
                                arrayList3 = arrayList2;
                                if (((woi) objB) == null) {
                                    throw new xvj("Active backend changed mid-reconcile");
                                }
                                arrayList3.size();
                                return woiVar;
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 6:
                z = pyjVar2.A;
                list2 = pyjVar2.y;
                str5 = pyjVar2.x;
                set3 = pyjVar2.w;
                str6 = pyjVar2.v;
                d26.N(objB);
                set4 = (Set) objB;
                Set set115 = set4;
                z2 = z;
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                    str7 = (String) obj3;
                    if (set3.contains(str7)) {
                    }
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                while (i3 < size) {
                    Object obj112 = arrayList.get(i3);
                    i3++;
                    lJ0 = edg.J0((String) obj112);
                    if (lJ0 != null) {
                        arrayList2.add(lJ0);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    wv0 wv0Var111 = wv0.x;
                    aej aejVar111 = new aej(z2, this, str5, arrayList2, (ja3) null);
                    pyjVar2.v = str6;
                    pyjVar2.w = null;
                    pyjVar2.x = null;
                    pyjVar2.y = null;
                    pyjVar2.z = arrayList2;
                    pyjVar2.A = z2;
                    pyjVar2.D = 8;
                    objB = this.b.b(wv0Var111, aejVar111, pyjVar2);
                    if (objB != jc3Var) {
                        arrayList3 = arrayList2;
                        if (((woi) objB) == null) {
                            throw new xvj("Active backend changed mid-reconcile");
                        }
                        arrayList3.size();
                        return woiVar;
                    }
                    return jc3Var;
                }
                return woiVar;
            case 7:
                z = pyjVar2.A;
                list2 = pyjVar2.y;
                str5 = pyjVar2.x;
                set3 = pyjVar2.w;
                str6 = pyjVar2.v;
                d26.N(objB);
                set4 = (Set) objB;
                Set set116 = set4;
                z2 = z;
                arrayList = new ArrayList();
                while (r3.hasNext()) {
                    str7 = (String) obj3;
                    if (set3.contains(str7)) {
                    }
                }
                arrayList2 = new ArrayList();
                size = arrayList.size();
                while (i3 < size) {
                    Object obj113 = arrayList.get(i3);
                    i3++;
                    lJ0 = edg.J0((String) obj113);
                    if (lJ0 != null) {
                        arrayList2.add(lJ0);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    wv0 wv0Var112 = wv0.x;
                    aej aejVar112 = new aej(z2, this, str5, arrayList2, (ja3) null);
                    pyjVar2.v = str6;
                    pyjVar2.w = null;
                    pyjVar2.x = null;
                    pyjVar2.y = null;
                    pyjVar2.z = arrayList2;
                    pyjVar2.A = z2;
                    pyjVar2.D = 8;
                    objB = this.b.b(wv0Var112, aejVar112, pyjVar2);
                    if (objB != jc3Var) {
                        arrayList3 = arrayList2;
                        if (((woi) objB) == null) {
                            throw new xvj("Active backend changed mid-reconcile");
                        }
                        arrayList3.size();
                        return woiVar;
                    }
                    return jc3Var;
                }
                return woiVar;
            case 8:
                arrayList3 = pyjVar2.z;
                Set set20 = pyjVar2.w;
                d26.N(objB);
                if (((woi) objB) == null) {
                    throw new xvj("Active backend changed mid-reconcile");
                }
                arrayList3.size();
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
