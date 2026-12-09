package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xx8 {
    public final t69 a;
    public final zmh b;
    public final w59 c;
    public final qgh d;
    public final yy0 e;
    public final ql9 f;
    public final h4d g;
    public final ate h;
    public final mv9 i;
    public final rud j;
    public final wu4 k;
    public final w1j l;
    public final ef8 m;

    public xx8(t69 t69Var, zmh zmhVar, w59 w59Var, qgh qghVar, yy0 yy0Var, ql9 ql9Var, h4d h4dVar, ate ateVar, mv9 mv9Var, rud rudVar, wu4 wu4Var, w1j w1jVar) {
        t69Var.getClass();
        zmhVar.getClass();
        w59Var.getClass();
        qghVar.getClass();
        yy0Var.getClass();
        ql9Var.getClass();
        h4dVar.getClass();
        ateVar.getClass();
        mv9Var.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        w1jVar.getClass();
        this.a = t69Var;
        this.b = zmhVar;
        this.c = w59Var;
        this.d = qghVar;
        this.e = yy0Var;
        this.f = ql9Var;
        this.g = h4dVar;
        this.h = ateVar;
        this.i = mv9Var;
        this.j = rudVar;
        this.k = wu4Var;
        this.l = w1jVar;
        this.m = new ef8("MdblistMetadataRefresh");
    }

    public static boolean k(zw8 zw8Var, List list) {
        String str;
        Integer numB = zw8Var.b();
        if (list.size() < (numB != null ? numB.intValue() : 0)) {
            return true;
        }
        String strA = zw8Var.a();
        if (strA != null && !xcg.X0(strA) && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                lv4 lv4Var = (lv4) it.next();
                String str2 = lv4Var.h;
                if (str2 == null || xcg.X0(str2) || (str = lv4Var.i) == null || xcg.X0(str)) {
                    return true;
                }
                if (lv4Var.o == null && zw8Var.c() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Integer n(Integer num, String str) {
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return num;
            }
        }
        Integer numH0 = edg.H0(str);
        if (numH0 == null || numH0.intValue() <= 0) {
            return null;
        }
        return numH0;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object a(nv9 nv9Var, String str, la3 la3Var) {
        bx8 bx8Var;
        int iIntValue;
        int i;
        nv9 nv9Var2;
        Object objE;
        nv9 nv9Var3;
        Integer numI;
        Integer num;
        wv0 wv0Var;
        cx8 cx8Var;
        String str2 = str;
        if (la3Var instanceof bx8) {
            bx8Var = (bx8) la3Var;
            int i2 = bx8Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bx8Var.A = i2 - Integer.MIN_VALUE;
            } else {
                bx8Var = new bx8(this, la3Var);
            }
        } else {
            bx8Var = new bx8(this, la3Var);
        }
        bx8 bx8Var2 = bx8Var;
        Object obj = bx8Var2.y;
        int i3 = bx8Var2.A;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            Integer numN = n(gk7.B(nv9Var), nv9Var.b());
            if (numN != null) {
                iIntValue = numN.intValue();
                if (str2 == null) {
                    String strB = nv9Var.b();
                    bx8Var2.v = nv9Var;
                    bx8Var2.w = str2;
                    bx8Var2.x = iIntValue;
                    bx8Var2.A = 1;
                    objE = this.i.e(strB, bx8Var2);
                    if (objE != jc3Var) {
                        nv9Var3 = nv9Var;
                    }
                } else {
                    i = iIntValue;
                    nv9Var2 = nv9Var;
                    String str3 = str2;
                    numI = nv9Var2.i();
                    if (numI != null || numI.intValue() <= 0) {
                        num = null;
                    } else {
                        num = numI;
                    }
                    Set set = rl9.c;
                    gu3 gu3Var = gu3.a;
                    long jB = rl9.b(gu3.A(), o().a(), nv9Var2.b());
                    wv0Var = wv0.w;
                    cx8Var = new cx8(this, nv9Var2, i, num, str3, jB, (ja3) null);
                    bx8Var2.v = null;
                    bx8Var2.w = null;
                    bx8Var2.x = i;
                    bx8Var2.A = 2;
                    if (this.e.a(wv0Var, cx8Var, bx8Var2) == jc3Var) {
                    }
                }
                return jc3Var;
            }
            return woiVar;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i4 = bx8Var2.x;
        String str4 = bx8Var2.w;
        nv9Var3 = bx8Var2.v;
        d26.N(obj);
        iIntValue = i4;
        str2 = str4;
        objE = obj;
        n0a n0aVar = (n0a) objE;
        String str5 = n0aVar != null ? n0aVar.f : null;
        if (str5 != null && !xcg.X0(str5)) {
            i = iIntValue;
            nv9Var2 = nv9Var3;
            String str6 = str2;
            numI = nv9Var2.i();
            if (numI != null) {
                num = null;
            } else {
                num = null;
            }
            Set set2 = rl9.c;
            gu3 gu3Var2 = gu3.a;
            long jB2 = rl9.b(gu3.A(), o().a(), nv9Var2.b());
            wv0Var = wv0.w;
            cx8Var = new cx8(this, nv9Var2, i, num, str6, jB2, (ja3) null);
            bx8Var2.v = null;
            bx8Var2.w = null;
            bx8Var2.x = i;
            bx8Var2.A = 2;
            if (this.e.a(wv0Var, cx8Var, bx8Var2) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x011c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0127  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e  */
    /* JADX WARN: Code duplicated, block: B:69:0x014b  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:1: B:51:0x00fd->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0087, code lost:
    
        if (r3 != r12) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0099, code lost:
    
        if (defpackage.xcg.X0(r3) == false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.cte r19, java.lang.String r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.b(cte, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0373  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0156  */
    /* JADX WARN: Code duplicated, block: B:33:0x0166  */
    /* JADX WARN: Code duplicated, block: B:35:0x0170  */
    /* JADX WARN: Code duplicated, block: B:39:0x0196  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x01da  */
    /* JADX WARN: Code duplicated, block: B:48:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:99:0x0343  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x018e, code lost:
    
        if (r1.f.b(r0, r3, r10) != r5) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(boolean r33, defpackage.y59 r34, defpackage.la3 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.c(boolean, y59, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:46:0x0108 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x0117  */
    /* JADX WARN: Code duplicated, block: B:57:0x0135 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ab, code lost:
    
        if (r3 != r13) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012f, code lost:
    
        if (r3 != r13) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.n0a r18, java.util.Map r19, defpackage.ax8 r20, defpackage.yw8 r21, defpackage.la3 r22) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.d(n0a, java.util.Map, ax8, yw8, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:107:0x02de A[LOOP:3: B:106:0x02dc->B:107:0x02de, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x0320  */
    /* JADX WARN: Code duplicated, block: B:113:0x0357  */
    /* JADX WARN: Code duplicated, block: B:116:0x035d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x035e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0364  */
    /* JADX WARN: Code duplicated, block: B:128:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x02c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0131  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137  */
    /* JADX WARN: Code duplicated, block: B:47:0x014e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0157  */
    /* JADX WARN: Code duplicated, block: B:53:0x016e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x016f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:60:0x0185  */
    /* JADX WARN: Code duplicated, block: B:62:0x0191  */
    /* JADX WARN: Code duplicated, block: B:63:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x01af  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0228  */
    /* JADX WARN: Code duplicated, block: B:89:0x023f  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0253  */
    /* JADX WARN: Code duplicated, block: B:95:0x0273 A[LOOP:1: B:94:0x0271->B:95:0x0273, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x029e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v4, types: [ax8, cze, java.util.ArrayList, yw8] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v27, types: [ut5] */
    /* JADX WARN: Type inference failed for: r6v30 */
    public final Object e(cze czeVar, Map map, ax8 ax8Var, yw8 yw8Var, la3 la3Var) {
        kx8 kx8Var;
        ax8 ax8Var2;
        ?? r14;
        cze czeVar2;
        int i;
        yw8 yw8Var2;
        ArrayList arrayList;
        ojg qu4Var;
        hr hrVar;
        Object objI;
        yw8 yw8Var3;
        int i2;
        Object obj;
        cze czeVar3;
        hr hrVar2;
        pbd pbdVar;
        cnh cnhVar;
        List listI;
        Iterator it;
        ArrayList arrayList2;
        int size;
        int i3;
        int size2;
        int i4;
        int i5;
        Integer num;
        Integer numB;
        int iIntValue;
        Object obj2;
        lnh lnhVar;
        Integer numD;
        zw8 zw8Var;
        Enum enumM;
        Enum enumM2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList3;
        int size3;
        int i6;
        ArrayList arrayList4;
        int size4;
        int i7;
        ArrayList arrayList5;
        int size5;
        int i8;
        ?? r6;
        cze czeVar4;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList6;
        int i9;
        hr hrVar3;
        Object obj3;
        zw8 zw8Var2;
        List list;
        Integer num2;
        Object objV;
        List listZ;
        cze czeVar5;
        List list2;
        xx8 xx8Var = this;
        if (la3Var instanceof kx8) {
            kx8Var = (kx8) la3Var;
            int i10 = kx8Var.G;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kx8Var.G = i10 - Integer.MIN_VALUE;
            } else {
                kx8Var = new kx8(xx8Var, la3Var);
            }
        } else {
            kx8Var = new kx8(xx8Var, la3Var);
        }
        kx8 kx8Var2 = kx8Var;
        Object objC = kx8Var2.E;
        int i11 = kx8Var2.G;
        vw8 vw8Var = vw8.u;
        mp4 mp4Var = mp4.q;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        switch (i11) {
            case 0:
                d26.N(objC);
                Integer numN = n(czeVar.z(), czeVar.g());
                if (numN != null) {
                    int iIntValue2 = numN.intValue();
                    g79 g79Var = (g79) bjb.g(iIntValue2, map);
                    if (g79Var != null) {
                        hr hrVar4 = new hr(xx8Var, czeVar, g79Var, ja3Var, (byte) 4);
                        List<c79> listB = g79Var.b();
                        if (listB == null) {
                            listB = mp4Var;
                        }
                        arrayList = new ArrayList();
                        for (c79 c79Var : listB) {
                            Integer numC = c79Var.c();
                            zw8 zw8Var3 = numC != null ? new zw8(numC.intValue(), c79Var.d(), c79Var.b(), c79Var.a()) : null;
                            if (zw8Var3 != null) {
                                arrayList.add(zw8Var3);
                            }
                        }
                        xx8Var = this;
                        qu4Var = new qu4(xx8Var, czeVar, g79Var, iIntValue2, ax8Var, null);
                        i = iIntValue2;
                        hrVar = hrVar4;
                        czeVar2 = czeVar;
                        yw8Var2 = yw8Var;
                        List listN = bn1.N(czeVar2.g());
                        kx8Var2.v = czeVar2;
                        kx8Var2.w = null;
                        kx8Var2.x = yw8Var2;
                        kx8Var2.y = arrayList;
                        kx8Var2.z = qu4Var;
                        kx8Var2.A = hrVar;
                        kx8Var2.D = i;
                        kx8Var2.G = 5;
                        objI = xx8Var.k.i(listN, kx8Var2);
                        if (objI != jc3Var) {
                            yw8Var3 = yw8Var2;
                            i2 = i;
                            obj = qu4Var;
                            czeVar3 = czeVar2;
                            objC = objI;
                            hrVar2 = hrVar;
                            linkedHashMap = new LinkedHashMap();
                            for (Object obj4 : (Iterable) objC) {
                                num2 = new Integer(((lv4) obj4).c);
                                objV = linkedHashMap.get(num2);
                                if (objV == null) {
                                    objV = cg5.v(linkedHashMap, num2);
                                }
                                ((List) objV).add(obj4);
                            }
                            String strG = czeVar3.g();
                            arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                            i6 = 0;
                            for (size3 = arrayList.size(); i6 < size3; size3 = size3) {
                                arrayList3.add(new Integer(((zw8) arrayList.get(i6)).c()));
                                i6++;
                            }
                            arrayList4 = new ArrayList();
                            size4 = arrayList.size();
                            i7 = 0;
                            while (i7 < size4) {
                                int i12 = size4;
                                obj3 = arrayList.get(i7);
                                int i13 = i7 + 1;
                                zw8Var2 = (zw8) obj3;
                                ArrayList arrayList7 = arrayList3;
                                list = (List) cg5.i(zw8Var2.c(), linkedHashMap);
                                if (list == null) {
                                    list = mp4Var;
                                }
                                if (k(zw8Var2, list)) {
                                    arrayList4.add(obj3);
                                }
                                size4 = i12;
                                i7 = i13;
                                arrayList3 = arrayList7;
                            }
                            ArrayList arrayList8 = arrayList3;
                            arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                            size5 = arrayList4.size();
                            i8 = 0;
                            while (i8 < size5) {
                                Object obj5 = arrayList4.get(i8);
                                i8++;
                                arrayList5.add(new Integer(((zw8) obj5).c()));
                                arrayList4 = arrayList4;
                            }
                            un unVar = new un(yw8Var3);
                            kx8Var2.v = czeVar3;
                            kx8Var2.w = null;
                            kx8Var2.x = null;
                            kx8Var2.y = arrayList;
                            kx8Var2.z = (ojg) obj;
                            kx8Var2.A = hrVar2;
                            kx8Var2.B = linkedHashMap;
                            kx8Var2.D = i2;
                            kx8Var2.G = 6;
                            objC = xx8Var.c.c(strG, i2, arrayList8, arrayList5, unVar, kx8Var2);
                            if (objC != jc3Var) {
                                r6 = obj;
                                czeVar4 = czeVar3;
                                linkedHashMap2 = linkedHashMap;
                                arrayList6 = arrayList;
                                i9 = i2;
                                hrVar3 = hrVar2;
                                listZ = jk8.Z((Map) objC);
                                wv0 wv0Var = wv0.w;
                                lx8 lx8Var = new lx8(hrVar3, this, czeVar4, arrayList6, listZ, r6, linkedHashMap2, null);
                                kx8Var2.v = czeVar4;
                                kx8Var2.w = null;
                                kx8Var2.x = null;
                                kx8Var2.y = null;
                                kx8Var2.z = null;
                                kx8Var2.A = null;
                                kx8Var2.B = null;
                                kx8Var2.C = listZ;
                                kx8Var2.D = i9;
                                kx8Var2.G = 7;
                                objC = this.e.b(wv0Var, lx8Var, kx8Var2);
                                if (objC != jc3Var) {
                                    czeVar5 = czeVar4;
                                    list2 = listZ;
                                    if (((woi) objC) == null) {
                                        return vw8Var;
                                    }
                                    if (!list2.isEmpty()) {
                                        czeVar5.getClass();
                                        list2.size();
                                    }
                                    return vw8.q;
                                }
                            }
                        }
                    } else {
                        ax8Var2 = ax8Var;
                        r14 = 0;
                        yw8Var.b(1);
                        kx8Var2.v = czeVar;
                        kx8Var2.w = ax8Var2;
                        kx8Var2.x = yw8Var;
                        kx8Var2.D = iIntValue2;
                        kx8Var2.G = 2;
                        Object objJ = xx8Var.b.j(iIntValue2, kx8Var2, null, null);
                        if (objJ != jc3Var) {
                            czeVar2 = czeVar;
                            objC = objJ;
                            i = iIntValue2;
                            yw8Var2 = yw8Var;
                            pbdVar = (pbd) objC;
                            if (!pbdVar.a()) {
                                cnhVar = (cnh) pbdVar.d;
                                if (cnhVar == null) {
                                    String strG2 = czeVar2.g();
                                    kx8Var2.v = r14;
                                    kx8Var2.w = r14;
                                    kx8Var2.x = r14;
                                    kx8Var2.y = r14;
                                    kx8Var2.D = i;
                                    kx8Var2.G = 4;
                                    enumM = xx8Var.m(strG2, ax8Var2, kx8Var2);
                                    if (enumM != jc3Var) {
                                        return enumM;
                                    }
                                } else {
                                    listI = cnhVar.i();
                                    if (listI == null) {
                                        listI = mp4Var;
                                    }
                                    arrayList = new ArrayList();
                                    for (it = listI.iterator(); it.hasNext(); it = it) {
                                        lnhVar = (lnh) it.next();
                                        numD = lnhVar.d();
                                        if (numD != null) {
                                            zw8Var = new zw8(numD.intValue(), lnhVar.c(), lnhVar.b(), lnhVar.a());
                                        } else {
                                            zw8Var = null;
                                        }
                                        if (zw8Var != null) {
                                            arrayList.add(zw8Var);
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    size = arrayList.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        obj2 = arrayList.get(i3);
                                        i3++;
                                        if (((zw8) obj2).c() > 0) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                    size2 = arrayList2.size();
                                    i4 = 0;
                                    i5 = 0;
                                    while (i5 < size2) {
                                        Object obj6 = arrayList2.get(i5);
                                        i5++;
                                        numB = ((zw8) obj6).b();
                                        if (numB != null) {
                                            iIntValue = numB.intValue();
                                        } else {
                                            iIntValue = 0;
                                        }
                                        i4 += iIntValue;
                                    }
                                    num = new Integer(i4);
                                    if (num.intValue() <= 0) {
                                        num = null;
                                    }
                                    qu4Var = new y53((Object) xx8Var, (Object) czeVar2, (Object) cnhVar, (Object) num, (Object) ax8Var2, (ja3) null, (byte) 2);
                                    hrVar = null;
                                    List listN2 = bn1.N(czeVar2.g());
                                    kx8Var2.v = czeVar2;
                                    kx8Var2.w = null;
                                    kx8Var2.x = yw8Var2;
                                    kx8Var2.y = arrayList;
                                    kx8Var2.z = qu4Var;
                                    kx8Var2.A = hrVar;
                                    kx8Var2.D = i;
                                    kx8Var2.G = 5;
                                    objI = xx8Var.k.i(listN2, kx8Var2);
                                    if (objI != jc3Var) {
                                        yw8Var3 = yw8Var2;
                                        i2 = i;
                                        obj = qu4Var;
                                        czeVar3 = czeVar2;
                                        objC = objI;
                                        hrVar2 = hrVar;
                                        linkedHashMap = new LinkedHashMap();
                                        while (r0.hasNext()) {
                                            num2 = new Integer(((lv4) obj4).c);
                                            objV = linkedHashMap.get(num2);
                                            if (objV == null) {
                                                objV = cg5.v(linkedHashMap, num2);
                                            }
                                            ((List) objV).add(obj4);
                                        }
                                        String strG3 = czeVar3.g();
                                        arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                                        i6 = 0;
                                        while (i6 < size3) {
                                            arrayList3.add(new Integer(((zw8) arrayList.get(i6)).c()));
                                            i6++;
                                        }
                                        arrayList4 = new ArrayList();
                                        size4 = arrayList.size();
                                        i7 = 0;
                                        while (i7 < size4) {
                                            int i14 = size4;
                                            obj3 = arrayList.get(i7);
                                            int i15 = i7 + 1;
                                            zw8Var2 = (zw8) obj3;
                                            ArrayList arrayList9 = arrayList3;
                                            list = (List) cg5.i(zw8Var2.c(), linkedHashMap);
                                            if (list == null) {
                                                list = mp4Var;
                                            }
                                            if (k(zw8Var2, list)) {
                                                arrayList4.add(obj3);
                                            }
                                            size4 = i14;
                                            i7 = i15;
                                            arrayList3 = arrayList9;
                                        }
                                        ArrayList arrayList10 = arrayList3;
                                        arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                                        size5 = arrayList4.size();
                                        i8 = 0;
                                        while (i8 < size5) {
                                            Object obj7 = arrayList4.get(i8);
                                            i8++;
                                            arrayList5.add(new Integer(((zw8) obj7).c()));
                                            arrayList4 = arrayList4;
                                        }
                                        un unVar2 = new un(yw8Var3);
                                        kx8Var2.v = czeVar3;
                                        kx8Var2.w = null;
                                        kx8Var2.x = null;
                                        kx8Var2.y = arrayList;
                                        kx8Var2.z = (ojg) obj;
                                        kx8Var2.A = hrVar2;
                                        kx8Var2.B = linkedHashMap;
                                        kx8Var2.D = i2;
                                        kx8Var2.G = 6;
                                        objC = xx8Var.c.c(strG3, i2, arrayList10, arrayList5, unVar2, kx8Var2);
                                        if (objC != jc3Var) {
                                            r6 = obj;
                                            czeVar4 = czeVar3;
                                            linkedHashMap2 = linkedHashMap;
                                            arrayList6 = arrayList;
                                            i9 = i2;
                                            hrVar3 = hrVar2;
                                            listZ = jk8.Z((Map) objC);
                                            wv0 wv0Var2 = wv0.w;
                                            lx8 lx8Var2 = new lx8(hrVar3, this, czeVar4, arrayList6, listZ, r6, linkedHashMap2, null);
                                            kx8Var2.v = czeVar4;
                                            kx8Var2.w = null;
                                            kx8Var2.x = null;
                                            kx8Var2.y = null;
                                            kx8Var2.z = null;
                                            kx8Var2.A = null;
                                            kx8Var2.B = null;
                                            kx8Var2.C = listZ;
                                            kx8Var2.D = i9;
                                            kx8Var2.G = 7;
                                            objC = this.e.b(wv0Var2, lx8Var2, kx8Var2);
                                            if (objC != jc3Var) {
                                                czeVar5 = czeVar4;
                                                list2 = listZ;
                                                if (((woi) objC) == null) {
                                                    return vw8Var;
                                                }
                                                if (!list2.isEmpty()) {
                                                    czeVar5.getClass();
                                                    list2.size();
                                                }
                                                return vw8.q;
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (pbdVar.a == 404) {
                                    return vw8Var;
                                }
                                String strG4 = czeVar2.g();
                                kx8Var2.v = r14;
                                kx8Var2.w = r14;
                                kx8Var2.x = r14;
                                kx8Var2.y = r14;
                                kx8Var2.D = i;
                                kx8Var2.G = 3;
                                enumM2 = xx8Var.m(strG4, ax8Var2, kx8Var2);
                                if (enumM2 != jc3Var) {
                                    return enumM2;
                                }
                            }
                        }
                    }
                } else {
                    String strG5 = czeVar.g();
                    kx8Var2.v = null;
                    kx8Var2.w = null;
                    kx8Var2.x = null;
                    kx8Var2.G = 1;
                    Enum enumM3 = xx8Var.m(strG5, ax8Var, kx8Var2);
                    if (enumM3 != jc3Var) {
                        return enumM3;
                    }
                }
                return jc3Var;
            case 1:
                d26.N(objC);
                return objC;
            case 2:
                int i16 = kx8Var2.D;
                yw8 yw8Var4 = kx8Var2.x;
                ax8Var2 = kx8Var2.w;
                cze czeVar6 = kx8Var2.v;
                d26.N(objC);
                i = i16;
                yw8Var2 = yw8Var4;
                r14 = 0;
                czeVar2 = czeVar6;
                pbdVar = (pbd) objC;
                if (!pbdVar.a()) {
                    cnhVar = (cnh) pbdVar.d;
                    if (cnhVar == null) {
                        String strG6 = czeVar2.g();
                        kx8Var2.v = r14;
                        kx8Var2.w = r14;
                        kx8Var2.x = r14;
                        kx8Var2.y = r14;
                        kx8Var2.D = i;
                        kx8Var2.G = 4;
                        enumM = xx8Var.m(strG6, ax8Var2, kx8Var2);
                        if (enumM != jc3Var) {
                            return enumM;
                        }
                    } else {
                        listI = cnhVar.i();
                        if (listI == null) {
                            listI = mp4Var;
                        }
                        arrayList = new ArrayList();
                        while (it.hasNext()) {
                            lnhVar = (lnh) it.next();
                            numD = lnhVar.d();
                            if (numD != null) {
                                zw8Var = new zw8(numD.intValue(), lnhVar.c(), lnhVar.b(), lnhVar.a());
                            } else {
                                zw8Var = null;
                            }
                            if (zw8Var != null) {
                                arrayList.add(zw8Var);
                            }
                        }
                        arrayList2 = new ArrayList();
                        size = arrayList.size();
                        i3 = 0;
                        while (i3 < size) {
                            obj2 = arrayList.get(i3);
                            i3++;
                            if (((zw8) obj2).c() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        size2 = arrayList2.size();
                        i4 = 0;
                        i5 = 0;
                        while (i5 < size2) {
                            Object obj8 = arrayList2.get(i5);
                            i5++;
                            numB = ((zw8) obj8).b();
                            if (numB != null) {
                                iIntValue = numB.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            i4 += iIntValue;
                        }
                        num = new Integer(i4);
                        if (num.intValue() <= 0) {
                            num = null;
                        }
                        qu4Var = new y53((Object) xx8Var, (Object) czeVar2, (Object) cnhVar, (Object) num, (Object) ax8Var2, (ja3) null, (byte) 2);
                        hrVar = null;
                        List listN3 = bn1.N(czeVar2.g());
                        kx8Var2.v = czeVar2;
                        kx8Var2.w = null;
                        kx8Var2.x = yw8Var2;
                        kx8Var2.y = arrayList;
                        kx8Var2.z = qu4Var;
                        kx8Var2.A = hrVar;
                        kx8Var2.D = i;
                        kx8Var2.G = 5;
                        objI = xx8Var.k.i(listN3, kx8Var2);
                        if (objI != jc3Var) {
                            yw8Var3 = yw8Var2;
                            i2 = i;
                            obj = qu4Var;
                            czeVar3 = czeVar2;
                            objC = objI;
                            hrVar2 = hrVar;
                            linkedHashMap = new LinkedHashMap();
                            while (r0.hasNext()) {
                                num2 = new Integer(((lv4) obj4).c);
                                objV = linkedHashMap.get(num2);
                                if (objV == null) {
                                    objV = cg5.v(linkedHashMap, num2);
                                }
                                ((List) objV).add(obj4);
                            }
                            String strG7 = czeVar3.g();
                            arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                            i6 = 0;
                            while (i6 < size3) {
                                arrayList3.add(new Integer(((zw8) arrayList.get(i6)).c()));
                                i6++;
                            }
                            arrayList4 = new ArrayList();
                            size4 = arrayList.size();
                            i7 = 0;
                            while (i7 < size4) {
                                int i17 = size4;
                                obj3 = arrayList.get(i7);
                                int i18 = i7 + 1;
                                zw8Var2 = (zw8) obj3;
                                ArrayList arrayList11 = arrayList3;
                                list = (List) cg5.i(zw8Var2.c(), linkedHashMap);
                                if (list == null) {
                                    list = mp4Var;
                                }
                                if (k(zw8Var2, list)) {
                                    arrayList4.add(obj3);
                                }
                                size4 = i17;
                                i7 = i18;
                                arrayList3 = arrayList11;
                            }
                            ArrayList arrayList12 = arrayList3;
                            arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                            size5 = arrayList4.size();
                            i8 = 0;
                            while (i8 < size5) {
                                Object obj9 = arrayList4.get(i8);
                                i8++;
                                arrayList5.add(new Integer(((zw8) obj9).c()));
                                arrayList4 = arrayList4;
                            }
                            un unVar3 = new un(yw8Var3);
                            kx8Var2.v = czeVar3;
                            kx8Var2.w = null;
                            kx8Var2.x = null;
                            kx8Var2.y = arrayList;
                            kx8Var2.z = (ojg) obj;
                            kx8Var2.A = hrVar2;
                            kx8Var2.B = linkedHashMap;
                            kx8Var2.D = i2;
                            kx8Var2.G = 6;
                            objC = xx8Var.c.c(strG7, i2, arrayList12, arrayList5, unVar3, kx8Var2);
                            if (objC != jc3Var) {
                                r6 = obj;
                                czeVar4 = czeVar3;
                                linkedHashMap2 = linkedHashMap;
                                arrayList6 = arrayList;
                                i9 = i2;
                                hrVar3 = hrVar2;
                                listZ = jk8.Z((Map) objC);
                                wv0 wv0Var3 = wv0.w;
                                lx8 lx8Var3 = new lx8(hrVar3, this, czeVar4, arrayList6, listZ, r6, linkedHashMap2, null);
                                kx8Var2.v = czeVar4;
                                kx8Var2.w = null;
                                kx8Var2.x = null;
                                kx8Var2.y = null;
                                kx8Var2.z = null;
                                kx8Var2.A = null;
                                kx8Var2.B = null;
                                kx8Var2.C = listZ;
                                kx8Var2.D = i9;
                                kx8Var2.G = 7;
                                objC = this.e.b(wv0Var3, lx8Var3, kx8Var2);
                                if (objC != jc3Var) {
                                    czeVar5 = czeVar4;
                                    list2 = listZ;
                                    if (((woi) objC) == null) {
                                        return vw8Var;
                                    }
                                    if (!list2.isEmpty()) {
                                        czeVar5.getClass();
                                        list2.size();
                                    }
                                    return vw8.q;
                                }
                            }
                        }
                    }
                } else {
                    if (pbdVar.a == 404) {
                        return vw8Var;
                    }
                    String strG8 = czeVar2.g();
                    kx8Var2.v = r14;
                    kx8Var2.w = r14;
                    kx8Var2.x = r14;
                    kx8Var2.y = r14;
                    kx8Var2.D = i;
                    kx8Var2.G = 3;
                    enumM2 = xx8Var.m(strG8, ax8Var2, kx8Var2);
                    if (enumM2 != jc3Var) {
                        return enumM2;
                    }
                }
                return jc3Var;
            case 3:
            case 4:
                d26.N(objC);
                return objC;
            case 5:
                int i19 = kx8Var2.D;
                hr hrVar5 = kx8Var2.A;
                ut5 ut5Var = (ut5) kx8Var2.z;
                ArrayList arrayList13 = kx8Var2.y;
                yw8Var3 = kx8Var2.x;
                czeVar3 = kx8Var2.v;
                d26.N(objC);
                obj = ut5Var;
                arrayList = arrayList13;
                i2 = i19;
                hrVar2 = hrVar5;
                linkedHashMap = new LinkedHashMap();
                while (r0.hasNext()) {
                    num2 = new Integer(((lv4) obj4).c);
                    objV = linkedHashMap.get(num2);
                    if (objV == null) {
                        objV = cg5.v(linkedHashMap, num2);
                    }
                    ((List) objV).add(obj4);
                }
                String strG9 = czeVar3.g();
                arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                i6 = 0;
                while (i6 < size3) {
                    arrayList3.add(new Integer(((zw8) arrayList.get(i6)).c()));
                    i6++;
                }
                arrayList4 = new ArrayList();
                size4 = arrayList.size();
                i7 = 0;
                while (i7 < size4) {
                    int i110 = size4;
                    obj3 = arrayList.get(i7);
                    int i111 = i7 + 1;
                    zw8Var2 = (zw8) obj3;
                    ArrayList arrayList14 = arrayList3;
                    list = (List) cg5.i(zw8Var2.c(), linkedHashMap);
                    if (list == null) {
                        list = mp4Var;
                    }
                    if (k(zw8Var2, list)) {
                        arrayList4.add(obj3);
                    }
                    size4 = i110;
                    i7 = i111;
                    arrayList3 = arrayList14;
                }
                ArrayList arrayList15 = arrayList3;
                arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                size5 = arrayList4.size();
                i8 = 0;
                while (i8 < size5) {
                    Object obj10 = arrayList4.get(i8);
                    i8++;
                    arrayList5.add(new Integer(((zw8) obj10).c()));
                    arrayList4 = arrayList4;
                }
                un unVar4 = new un(yw8Var3);
                kx8Var2.v = czeVar3;
                kx8Var2.w = null;
                kx8Var2.x = null;
                kx8Var2.y = arrayList;
                kx8Var2.z = (ojg) obj;
                kx8Var2.A = hrVar2;
                kx8Var2.B = linkedHashMap;
                kx8Var2.D = i2;
                kx8Var2.G = 6;
                objC = xx8Var.c.c(strG9, i2, arrayList15, arrayList5, unVar4, kx8Var2);
                if (objC != jc3Var) {
                    r6 = obj;
                    czeVar4 = czeVar3;
                    linkedHashMap2 = linkedHashMap;
                    arrayList6 = arrayList;
                    i9 = i2;
                    hrVar3 = hrVar2;
                    listZ = jk8.Z((Map) objC);
                    wv0 wv0Var4 = wv0.w;
                    lx8 lx8Var4 = new lx8(hrVar3, this, czeVar4, arrayList6, listZ, r6, linkedHashMap2, null);
                    kx8Var2.v = czeVar4;
                    kx8Var2.w = null;
                    kx8Var2.x = null;
                    kx8Var2.y = null;
                    kx8Var2.z = null;
                    kx8Var2.A = null;
                    kx8Var2.B = null;
                    kx8Var2.C = listZ;
                    kx8Var2.D = i9;
                    kx8Var2.G = 7;
                    objC = this.e.b(wv0Var4, lx8Var4, kx8Var2);
                    if (objC != jc3Var) {
                        czeVar5 = czeVar4;
                        list2 = listZ;
                        if (((woi) objC) == null) {
                            return vw8Var;
                        }
                        if (!list2.isEmpty()) {
                            czeVar5.getClass();
                            list2.size();
                        }
                        return vw8.q;
                    }
                }
                return jc3Var;
            case 6:
                int i20 = kx8Var2.D;
                LinkedHashMap linkedHashMap3 = kx8Var2.B;
                hrVar3 = kx8Var2.A;
                ut5 ut5Var2 = (ut5) kx8Var2.z;
                ArrayList arrayList16 = kx8Var2.y;
                cze czeVar7 = kx8Var2.v;
                d26.N(objC);
                i9 = i20;
                arrayList6 = arrayList16;
                linkedHashMap2 = linkedHashMap3;
                czeVar4 = czeVar7;
                r6 = ut5Var2;
                listZ = jk8.Z((Map) objC);
                wv0 wv0Var5 = wv0.w;
                lx8 lx8Var5 = new lx8(hrVar3, this, czeVar4, arrayList6, listZ, r6, linkedHashMap2, null);
                kx8Var2.v = czeVar4;
                kx8Var2.w = null;
                kx8Var2.x = null;
                kx8Var2.y = null;
                kx8Var2.z = null;
                kx8Var2.A = null;
                kx8Var2.B = null;
                kx8Var2.C = listZ;
                kx8Var2.D = i9;
                kx8Var2.G = 7;
                objC = this.e.b(wv0Var5, lx8Var5, kx8Var2);
                if (objC != jc3Var) {
                    czeVar5 = czeVar4;
                    list2 = listZ;
                    if (((woi) objC) == null) {
                        return vw8Var;
                    }
                    if (!list2.isEmpty()) {
                        czeVar5.getClass();
                        list2.size();
                    }
                    return vw8.q;
                }
                return jc3Var;
            case 7:
                list2 = kx8Var2.C;
                czeVar5 = kx8Var2.v;
                d26.N(objC);
                if (((woi) objC) == null) {
                    return vw8Var;
                }
                if (!list2.isEmpty()) {
                    czeVar5.getClass();
                    list2.size();
                }
                return vw8.q;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0125  */
    /* JADX WARN: Code duplicated, block: B:32:0x0136  */
    /* JADX WARN: Code duplicated, block: B:34:0x0140  */
    /* JADX WARN: Code duplicated, block: B:38:0x0166  */
    /* JADX WARN: Code duplicated, block: B:39:0x0177  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x0313  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x015e, code lost:
    
        if (r1.f.b(r0, r2, r10) != r11) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(boolean r33, defpackage.y59 r34, defpackage.la3 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.f(boolean, y59, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00df  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:52:0x0127  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00a2 -> B:26:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(java.util.ArrayList r12, defpackage.la3 r13) throws defpackage.o71 {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.g(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object h(n0a n0aVar, ax8 ax8Var, la3 la3Var) {
        ox8 ox8Var;
        if (la3Var instanceof ox8) {
            ox8Var = (ox8) la3Var;
            int i = ox8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ox8Var.x = i - Integer.MIN_VALUE;
            } else {
                ox8Var = new ox8(this, la3Var);
            }
        } else {
            ox8Var = new ox8(this, la3Var);
        }
        ox8 ox8Var2 = ox8Var;
        Object obj = ox8Var2.v;
        int i2 = ox8Var2.x;
        if (i2 == 0) {
            d26.N(obj);
            Set set = rl9.c;
            gu3 gu3Var = gu3.a;
            long jC = rl9.c(gu3.A(), ax8Var.a(), ax8Var.b(), n0aVar.q);
            wv0 wv0Var = wv0.w;
            px8 px8Var = new px8((byte) 0, jC, null, this, n0aVar);
            ox8Var2.x = 1;
            Object objA = this.e.a(wv0Var, px8Var, ox8Var2);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object i(cze czeVar, ax8 ax8Var, la3 la3Var) {
        qx8 qx8Var;
        if (la3Var instanceof qx8) {
            qx8Var = (qx8) la3Var;
            int i = qx8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qx8Var.x = i - Integer.MIN_VALUE;
            } else {
                qx8Var = new qx8(this, la3Var);
            }
        } else {
            qx8Var = new qx8(this, la3Var);
        }
        qx8 qx8Var2 = qx8Var;
        Object obj = qx8Var2.v;
        int i2 = qx8Var2.x;
        if (i2 == 0) {
            d26.N(obj);
            Set set = rl9.c;
            gu3 gu3Var = gu3.a;
            long jD = rl9.d(gu3.A(), ax8Var.a(), ax8Var.b(), czeVar.x());
            wv0 wv0Var = wv0.w;
            px8 px8Var = new px8((byte) 1, jD, null, this, czeVar);
            qx8Var2.x = 1;
            Object objA = this.e.a(wv0Var, px8Var, qx8Var2);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:132:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:134:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:144:0x050c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0565  */
    /* JADX WARN: Code duplicated, block: B:169:0x0590  */
    /* JADX WARN: Code duplicated, block: B:176:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:177:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:180:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:190:0x0608  */
    /* JADX WARN: Code duplicated, block: B:191:0x060b  */
    /* JADX WARN: Code duplicated, block: B:208:0x0689  */
    /* JADX WARN: Code duplicated, block: B:209:0x068c  */
    /* JADX WARN: Code duplicated, block: B:51:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0302  */
    /* JADX WARN: Code duplicated, block: B:55:0x0347  */
    /* JADX WARN: Code duplicated, block: B:56:0x034a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0374  */
    /* JADX WARN: Code duplicated, block: B:60:0x0398  */
    /* JADX WARN: Code duplicated, block: B:61:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:75:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v43, types: [cng, gt5, java.util.List, ol9, ut5, vt5, yw8, z25] */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v23, types: [cng, gt5, java.util.Iterator, java.util.List, ol9, ut5, vt5, yw8, z25] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:209:0x068c -> B:210:0x069c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object j(defpackage.ww8 r25, defpackage.vt5 r26, defpackage.gt5 r27, defpackage.yw8 r28, defpackage.gt5 r29, defpackage.z25 r30, defpackage.ut5 r31, defpackage.ut5 r32, defpackage.la3 r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.j(ww8, vt5, gt5, yw8, gt5, z25, ut5, ut5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum l(String str, ax8 ax8Var, la3 la3Var) {
        tx8 tx8Var;
        if (la3Var instanceof tx8) {
            tx8Var = (tx8) la3Var;
            int i = tx8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tx8Var.x = i - Integer.MIN_VALUE;
            } else {
                tx8Var = new tx8(this, la3Var);
            }
        } else {
            tx8Var = new tx8(this, la3Var);
        }
        Object obj = tx8Var.v;
        int i2 = tx8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.w;
            ux8 ux8Var = new ux8(this, str, ax8Var, null, (byte) 0);
            tx8Var.x = 1;
            Object objA = this.e.a(wv0Var, ux8Var, tx8Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return vw8.t;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum m(String str, ax8 ax8Var, la3 la3Var) {
        vx8 vx8Var;
        if (la3Var instanceof vx8) {
            vx8Var = (vx8) la3Var;
            int i = vx8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vx8Var.x = i - Integer.MIN_VALUE;
            } else {
                vx8Var = new vx8(this, la3Var);
            }
        } else {
            vx8Var = new vx8(this, la3Var);
        }
        Object obj = vx8Var.v;
        int i2 = vx8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            wv0 wv0Var = wv0.w;
            ux8 ux8Var = new ux8(this, str, ax8Var, null, (byte) 1);
            vx8Var.x = 1;
            Object objA = this.e.a(wv0Var, ux8Var, vx8Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return vw8.t;
    }

    public final ax8 o() {
        h4d h4dVar = this.g;
        return new ax8(h4dVar.c(), h4dVar.b());
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:24:0x00a9->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a1, code lost:
    
        if (r0.l(r1, r3) != r8) goto L23;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(defpackage.la3 r28, java.lang.String r29, java.util.ArrayList r30) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx8.p(la3, java.lang.String, java.util.ArrayList):java.lang.Object");
    }
}
