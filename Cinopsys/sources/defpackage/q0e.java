package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class q0e {
    public final wv0 a;
    public final zj7 b;
    public final m6f c;
    public final gnf d;
    public final ate e;
    public final rud f;
    public final wu4 g;
    public final ne4 h;
    public final ne4 i;
    public final zmh j;

    public q0e(wv0 wv0Var, zj7 zj7Var, m6f m6fVar, gnf gnfVar, ate ateVar, rud rudVar, wu4 wu4Var, ne4 ne4Var, ne4 ne4Var2, zmh zmhVar) {
        wv0Var.getClass();
        zj7Var.getClass();
        m6fVar.getClass();
        gnfVar.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        zmhVar.getClass();
        this.a = wv0Var;
        this.b = zj7Var;
        this.c = m6fVar;
        this.d = gnfVar;
        this.e = ateVar;
        this.f = rudVar;
        this.g = wu4Var;
        this.h = ne4Var;
        this.i = ne4Var2;
        this.j = zmhVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:103:0x02df  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:58:0x0164  */
    /* JADX WARN: Code duplicated, block: B:60:0x0177  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x021d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0251  */
    /* JADX WARN: Code duplicated, block: B:87:0x026e  */
    /* JADX WARN: Code duplicated, block: B:89:0x027a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0282  */
    /* JADX WARN: Code duplicated, block: B:92:0x0292  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c8  */
    public final Object a(String str, List list, boolean z, la3 la3Var) {
        i0e i0eVar;
        String str2;
        boolean z2;
        ArrayList arrayList;
        yyh yyhVar;
        Map mapA;
        Map map;
        yyh yyhVar2;
        String str3;
        Map map2;
        yyh yyhVar3;
        k3b k3bVar;
        ArrayList arrayList2;
        int size;
        int i;
        int i2;
        LinkedHashMap linkedHashMap;
        int size2;
        int i3;
        ArrayList arrayList3;
        int iIntValue;
        ArrayList arrayList4;
        o9f o9fVar;
        yyh yyhVar4;
        String strJ;
        String strA;
        rx4 rx4Var;
        String strA2;
        String strY;
        bzh bzhVar;
        Long lD;
        int iLongValue;
        Integer num;
        Object objV;
        o9f o9fVar2;
        Integer numI;
        int iIntValue2;
        Integer numC;
        iji ijiVar;
        Long lD2;
        Integer num2;
        if (la3Var instanceof i0e) {
            i0eVar = (i0e) la3Var;
            int i4 = i0eVar.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                i0eVar.D = i4 - Integer.MIN_VALUE;
            } else {
                i0eVar = new i0e(this, la3Var);
            }
        } else {
            i0eVar = new i0e(this, la3Var);
        }
        Object obj = i0eVar.B;
        int i5 = i0eVar.D;
        jc3 jc3Var = jc3.q;
        if (i5 == 0) {
            d26.N(obj);
            yyh yyhVar5 = new yyh(0, 126, null, null, null);
            ArrayList arrayListZ0 = a7e.Z0(list, z);
            i0eVar.v = str;
            i0eVar.w = yyhVar5;
            i0eVar.x = arrayListZ0;
            i0eVar.A = z;
            i0eVar.D = 1;
            Object objK = this.e.k(str, i0eVar);
            if (objK != jc3Var) {
                str2 = str;
                z2 = z;
                arrayList = arrayListZ0;
                obj = objK;
                yyhVar = yyhVar5;
            }
            return jc3Var;
        }
        if (i5 == 1) {
            z2 = i0eVar.A;
            arrayList = i0eVar.x;
            yyhVar = i0eVar.w;
            str2 = i0eVar.v;
            d26.N(obj);
        } else {
            if (i5 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            map = (Map) i0eVar.z;
            str3 = i0eVar.y;
            arrayList = i0eVar.x;
            yyhVar2 = i0eVar.w;
            d26.N(obj);
        }
        Map map3 = (Map) obj;
        mapA = map;
        map2 = map3;
        yyhVar3 = yyhVar2;
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            o9fVar2 = (o9f) obj2;
            if (edg.x0(o9fVar2.k(), "special", true)) {
                lD2 = o9fVar2.d().d();
                if (lD2 != null || (num2 = (Integer) map2.get(new Long(lD2.longValue()))) == null) {
                    ijiVar = null;
                } else {
                    ijiVar = new iji(new Integer(0), new Integer(num2.intValue()), o9fVar2);
                }
            } else {
                numI = o9fVar2.i();
                if (numI != null) {
                    iIntValue2 = numI.intValue();
                    numC = o9fVar2.c();
                    if (numC != null) {
                        ijiVar = new iji(new Integer(iIntValue2), new Integer(numC.intValue()), o9fVar2);
                    } else {
                        ijiVar = null;
                    }
                } else {
                    ijiVar = null;
                }
            }
            if (ijiVar != null) {
                arrayList2.add(ijiVar);
            }
        }
        i2 = 0;
        linkedHashMap = new LinkedHashMap();
        size2 = arrayList2.size();
        i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            num = new Integer(((Number) ((iji) obj3).q).intValue());
            objV = linkedHashMap.get(num);
            if (objV == null) {
                objV = cg5.v(linkedHashMap, num);
            }
            ((List) objV).add(obj3);
        }
        arrayList3 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            iIntValue = ((Number) entry.getKey()).intValue();
            List<iji> list2 = (List) entry.getValue();
            Integer num3 = new Integer(list2.size());
            arrayList4 = new ArrayList(rl2.t0(list2, 10));
            for (iji ijiVar2 : list2) {
                int iIntValue3 = ((Number) ijiVar2.t).intValue();
                o9fVar = (o9f) ijiVar2.u;
                if (edg.x0(o9fVar.k(), "special", true)) {
                    lD = o9fVar.d().d();
                    if (lD != null) {
                        iLongValue = (int) lD.longValue();
                    } else {
                        iLongValue = i2;
                    }
                    yyhVar4 = new yyh(iLongValue, 126, null, null, null);
                } else {
                    yyhVar4 = yyhVar3;
                }
                gu3 gu3Var = gu3.a;
                String strY2 = gu3.y(o9fVar.b(), str3);
                strJ = o9fVar.j();
                if (strJ != null) {
                    strA = wl6.a(strJ);
                } else {
                    strA = null;
                }
                Integer numH = o9fVar.h();
                rx4Var = (rx4) mapA.get(new k3b(new Integer(iIntValue), new Integer(iIntValue3)));
                if (rx4Var != null) {
                    strA2 = rx4Var.a();
                } else {
                    strA2 = null;
                }
                strY = c6e.Y(yaf.v, o9fVar.e(), zaf.v);
                if (strY != null) {
                    bzhVar = new bzh(63, null, null, bn1.N(xcg.f1(strY, "https://")));
                } else {
                    bzhVar = null;
                }
                arrayList4.add(new zwh(iIntValue, iIntValue3, strA, yyhVar4, null, numH, null, null, strY2, strA2, bzhVar, 120660));
                i2 = 0;
            }
            arrayList3.add(new p8i(iIntValue, yyhVar3, num3, null, ql2.n1(arrayList4, new fvc((byte) 16))));
            i2 = 0;
        }
        return ql2.n1(arrayList3, new fvc((byte) 15));
        cze czeVar = (cze) obj;
        String strE = czeVar != null ? czeVar.e() : null;
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj4 = arrayList.get(i6);
            i6++;
            if (!edg.x0(((o9f) obj4).k(), "special", true)) {
                arrayList5.add(obj4);
            }
        }
        Set set = w9f.a;
        ArrayList arrayList6 = new ArrayList();
        int size4 = arrayList5.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj5 = arrayList5.get(i7);
            i7++;
            o9f o9fVar3 = (o9f) obj5;
            Integer numI2 = o9fVar3.i();
            if (numI2 != null) {
                int iIntValue4 = numI2.intValue();
                Integer numC2 = o9fVar3.c();
                if (numC2 != null) {
                    k3bVar = new k3b(new Integer(iIntValue4), new Integer(numC2.intValue()));
                } else {
                    k3bVar = null;
                }
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                arrayList6.add(k3bVar);
            }
            czeVar = czeVar;
        }
        cze czeVar2 = czeVar;
        mapA = w9f.a(arrayList6, czeVar2 != null ? czeVar2.x() : null, w9f.b(arrayList5, z2));
        ArrayList arrayList7 = new ArrayList();
        int size5 = arrayList.size();
        int i8 = 0;
        while (i8 < size5) {
            Object obj6 = arrayList.get(i8);
            i8++;
            if (edg.x0(((o9f) obj6).k(), "special", true)) {
                arrayList7.add(obj6);
            }
        }
        if (!arrayList7.isEmpty()) {
            i0eVar.v = null;
            i0eVar.w = yyhVar;
            i0eVar.x = arrayList;
            i0eVar.y = strE;
            i0eVar.z = mapA;
            i0eVar.A = z2;
            i0eVar.D = 2;
            Serializable serializableA = this.d.a(i0eVar, str2, strE, arrayList7);
            if (serializableA != jc3Var) {
                obj = serializableA;
                map = mapA;
                yyhVar2 = yyhVar;
                str3 = strE;
                Map map4 = (Map) obj;
                mapA = map;
                map2 = map4;
                yyhVar3 = yyhVar2;
            }
            return jc3Var;
        }
        map2 = np4.q;
        yyhVar3 = yyhVar;
        str3 = strE;
        arrayList2 = new ArrayList();
        size = arrayList.size();
        i = 0;
        while (i < size) {
            Object obj7 = arrayList.get(i);
            i++;
            o9fVar2 = (o9f) obj7;
            if (edg.x0(o9fVar2.k(), "special", true)) {
                lD2 = o9fVar2.d().d();
                if (lD2 != null) {
                    ijiVar = null;
                } else {
                    ijiVar = null;
                }
            } else {
                numI = o9fVar2.i();
                if (numI != null) {
                    iIntValue2 = numI.intValue();
                    numC = o9fVar2.c();
                    if (numC != null) {
                        ijiVar = new iji(new Integer(iIntValue2), new Integer(numC.intValue()), o9fVar2);
                    } else {
                        ijiVar = null;
                    }
                } else {
                    ijiVar = null;
                }
            }
            if (ijiVar != null) {
                arrayList2.add(ijiVar);
            }
        }
        i2 = 0;
        linkedHashMap = new LinkedHashMap();
        size2 = arrayList2.size();
        i3 = 0;
        while (i3 < size2) {
            Object obj8 = arrayList2.get(i3);
            i3++;
            num = new Integer(((Number) ((iji) obj8).q).intValue());
            objV = linkedHashMap.get(num);
            if (objV == null) {
                objV = cg5.v(linkedHashMap, num);
            }
            ((List) objV).add(obj8);
        }
        arrayList3 = new ArrayList(linkedHashMap.size());
        while (r0.hasNext()) {
            iIntValue = ((Number) entry.getKey()).intValue();
            List<iji> list3 = (List) entry.getValue();
            Integer num4 = new Integer(list3.size());
            arrayList4 = new ArrayList(rl2.t0(list3, 10));
            while (r4.hasNext()) {
                int iIntValue5 = ((Number) ijiVar2.t).intValue();
                o9fVar = (o9f) ijiVar2.u;
                if (edg.x0(o9fVar.k(), "special", true)) {
                    lD = o9fVar.d().d();
                    if (lD != null) {
                        iLongValue = (int) lD.longValue();
                    } else {
                        iLongValue = i2;
                    }
                    yyhVar4 = new yyh(iLongValue, 126, null, null, null);
                } else {
                    yyhVar4 = yyhVar3;
                }
                gu3 gu3Var2 = gu3.a;
                String strY3 = gu3.y(o9fVar.b(), str3);
                strJ = o9fVar.j();
                if (strJ != null) {
                    strA = wl6.a(strJ);
                } else {
                    strA = null;
                }
                Integer numH2 = o9fVar.h();
                rx4Var = (rx4) mapA.get(new k3b(new Integer(iIntValue), new Integer(iIntValue5)));
                if (rx4Var != null) {
                    strA2 = rx4Var.a();
                } else {
                    strA2 = null;
                }
                strY = c6e.Y(yaf.v, o9fVar.e(), zaf.v);
                if (strY != null) {
                    bzhVar = new bzh(63, null, null, bn1.N(xcg.f1(strY, "https://")));
                } else {
                    bzhVar = null;
                }
                arrayList4.add(new zwh(iIntValue, iIntValue5, strA, yyhVar4, null, numH2, null, null, strY3, strA2, bzhVar, 120660));
                i2 = 0;
            }
            arrayList3.add(new p8i(iIntValue, yyhVar3, num4, null, ql2.n1(arrayList4, new fvc((byte) 16))));
            i2 = 0;
        }
        return ql2.n1(arrayList3, new fvc((byte) 15));
    }

    public final Object b(la3 la3Var, String str, boolean z) {
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            return ((obi) this.b.getValue()).r(str, la3Var);
        }
        byte b = 1;
        if (iOrdinal == 1) {
            return c(la3Var, str, z);
        }
        ja3 ja3Var = null;
        if (iOrdinal == 2) {
            return e(str, new sy((byte) 7), new j0e(this, ja3Var, (byte) 0), la3Var);
        }
        if (iOrdinal == 3) {
            return e(str, new sy((byte) 8), new j0e(this, ja3Var, b), la3Var);
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        if (r12 != r10) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r12 != r10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ac, code lost:
    
        if (r12 == r10) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.la3 r12, java.lang.String r13, boolean r14) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof defpackage.k0e
            if (r0 == 0) goto L14
            r0 = r12
            k0e r0 = (defpackage.k0e) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.z = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            k0e r0 = new k0e
            r0.<init>(r11, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.x
            int r0 = r6.z
            r7 = 0
            r8 = 3
            r1 = 2
            r2 = 1
            mp4 r9 = defpackage.mp4.q
            jc3 r10 = defpackage.jc3.q
            if (r0 == 0) goto L49
            if (r0 == r2) goto L41
            if (r0 == r1) goto L39
            if (r0 != r8) goto L33
            defpackage.d26.N(r12)     // Catch: java.lang.Exception -> Lb2
            goto Laf
        L33:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r7
        L39:
            boolean r14 = r6.w
            java.lang.String r13 = r6.v
            defpackage.d26.N(r12)     // Catch: java.lang.Exception -> Lb2
            goto L93
        L41:
            boolean r14 = r6.w
            java.lang.String r13 = r6.v
            defpackage.d26.N(r12)     // Catch: java.lang.Exception -> Lb2
            goto L70
        L49:
            defpackage.d26.N(r12)
            m6f r12 = r11.c     // Catch: java.lang.Exception -> Lb2
            if (r14 == 0) goto L73
            r6.v = r13     // Catch: java.lang.Exception -> Lb2
            r6.w = r14     // Catch: java.lang.Exception -> Lb2
            r6.z = r2     // Catch: java.lang.Exception -> Lb2
            bm2 r1 = r12.a     // Catch: java.lang.Exception -> Lb2
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> Lb2
            java.lang.String r3 = "anime/episodes/{id}"
            sq3 r4 = new sq3     // Catch: java.lang.Exception -> Lb2
            r12 = 13
            r4.<init>(r13, r7, r12)     // Catch: java.lang.Exception -> Lb2
            s69 r5 = new s69     // Catch: java.lang.Exception -> Lb2
            r12 = 23
            r5.<init>(r1, r12)     // Catch: java.lang.Exception -> Lb2
            java.lang.Object r12 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lb2
            if (r12 == r10) goto Lae
        L70:
            pbd r12 = (defpackage.pbd) r12     // Catch: java.lang.Exception -> Lb2
            goto L95
        L73:
            r6.v = r13     // Catch: java.lang.Exception -> Lb2
            r6.w = r14     // Catch: java.lang.Exception -> Lb2
            r6.z = r1     // Catch: java.lang.Exception -> Lb2
            bm2 r1 = r12.a     // Catch: java.lang.Exception -> Lb2
            qo6 r2 = defpackage.qo6.b     // Catch: java.lang.Exception -> Lb2
            java.lang.String r3 = "tv/episodes/{id}"
            sq3 r4 = new sq3     // Catch: java.lang.Exception -> Lb2
            r12 = 15
            r4.<init>(r13, r7, r12)     // Catch: java.lang.Exception -> Lb2
            s69 r5 = new s69     // Catch: java.lang.Exception -> Lb2
            r12 = 28
            r5.<init>(r1, r12)     // Catch: java.lang.Exception -> Lb2
            java.lang.Object r12 = r1.e(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> Lb2
            if (r12 == r10) goto Lae
        L93:
            pbd r12 = (defpackage.pbd) r12     // Catch: java.lang.Exception -> Lb2
        L95:
            boolean r0 = r12.a()     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto Lb2
            java.lang.Object r12 = r12.d     // Catch: java.lang.Exception -> Lb2
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Exception -> Lb2
            if (r12 != 0) goto La2
            r12 = r9
        La2:
            r6.v = r7     // Catch: java.lang.Exception -> Lb2
            r6.w = r14     // Catch: java.lang.Exception -> Lb2
            r6.z = r8     // Catch: java.lang.Exception -> Lb2
            java.lang.Object r12 = r11.a(r13, r12, r14, r6)     // Catch: java.lang.Exception -> Lb2
            if (r12 != r10) goto Laf
        Lae:
            return r10
        Laf:
            java.util.List r12 = (java.util.List) r12     // Catch: java.lang.Exception -> Lb2
            return r12
        Lb2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0e.c(la3, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0072 A[Catch: Exception -> 0x008e, CancellationException -> 0x008f, TryCatch #2 {CancellationException -> 0x008f, Exception -> 0x008e, blocks: (B:13:0x0029, B:32:0x0066, B:33:0x006c, B:35:0x0072, B:39:0x0081, B:41:0x0085, B:43:0x008b, B:18:0x0037, B:23:0x004c, B:25:0x0051, B:28:0x0058, B:21:0x003e), top: B:49:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(int i, la3 la3Var, String str) {
        l0e l0eVar;
        int i2;
        Iterator it;
        Object next;
        p8i p8iVar;
        yyh yyhVarE;
        if (la3Var instanceof l0e) {
            l0eVar = (l0e) la3Var;
            int i3 = l0eVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                l0eVar.z = i3 - Integer.MIN_VALUE;
            } else {
                l0eVar = new l0e(this, la3Var);
            }
        } else {
            l0eVar = new l0e(this, la3Var);
        }
        Object objK = l0eVar.x;
        int i4 = l0eVar.z;
        Object obj = jc3.q;
        try {
            if (i4 == 0) {
                d26.N(objK);
                ate ateVar = this.e;
                l0eVar.v = str;
                l0eVar.w = i;
                l0eVar.z = 1;
                objK = ateVar.k(str, l0eVar);
                if (objK != obj) {
                }
                return obj;
            }
            if (i4 == 1) {
                i = l0eVar.w;
                str = l0eVar.v;
                d26.N(objK);
            } else {
                if (i4 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = l0eVar.w;
                d26.N(objK);
            }
            it = ((Iterable) objK).iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((p8i) next).g() != i2);
            p8iVar = (p8i) next;
            if (p8iVar != null && (yyhVarE = p8iVar.e()) != null) {
                return yyhVarE.d;
            }
            return null;
            cze czeVar = (cze) objK;
            boolean z = czeVar != null && czeVar.H();
            l0eVar.v = null;
            l0eVar.w = i;
            l0eVar.z = 2;
            objK = b(l0eVar, str, z);
            if (objK != obj) {
                i2 = i;
                it = ((Iterable) objK).iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((p8i) next).g() != i2);
                p8iVar = (p8i) next;
                if (p8iVar != null) {
                    return yyhVarE.d;
                }
                return null;
            }
            return obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4 A[PHI: r1 r10
      0x00d4: PHI (r1v8 java.util.List) = (r1v4 java.util.List), (r1v10 java.util.List) binds: [B:29:0x00ad, B:35:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x00d4: PHI (r10v4 java.lang.String) = (r10v3 java.lang.String), (r10v5 java.lang.String) binds: [B:29:0x00ad, B:35:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:49:0x0113 A[LOOP:0: B:47:0x010d->B:49:0x0113, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0136  */
    /* JADX WARN: Code duplicated, block: B:55:0x014a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0179  */
    /* JADX WARN: Code duplicated, block: B:62:0x018b  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x0217  */
    /* JADX WARN: Code duplicated, block: B:94:0x0230  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
    
        if (r2 != r13) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r28v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r29v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [ut5] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [ut5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable e(java.lang.String r27, defpackage.ut5 r28, defpackage.ut5 r29, defpackage.la3 r30) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q0e.e(java.lang.String, ut5, ut5, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x0092 A[LOOP:0: B:26:0x008c->B:28:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x0102  */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x012d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:2: B:42:0x00e2->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable f(la3 la3Var, Integer num, String str) {
        n0e n0eVar;
        List<p8i> list;
        int iQ;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        boolean zIsEmpty;
        mp4 mp4Var;
        ArrayList arrayList2;
        int size;
        int i;
        p8i p8iVar;
        Integer num2;
        int iIntValue;
        List listC;
        if (la3Var instanceof n0e) {
            n0eVar = (n0e) la3Var;
            int i2 = n0eVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n0eVar.A = i2 - Integer.MIN_VALUE;
            } else {
                n0eVar = new n0e(this, la3Var);
            }
        } else {
            n0eVar = new n0e(this, la3Var);
        }
        Object objE = n0eVar.y;
        int i3 = n0eVar.A;
        byte b = 10;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objE);
            ut5 syVar = new sy((byte) 9);
            ut5 syVar2 = new sy(b);
            n0eVar.v = str;
            n0eVar.w = num;
            n0eVar.A = 1;
            objE = e(str, syVar, syVar2, n0eVar);
            if (objE != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            num = n0eVar.w;
            str = n0eVar.v;
            d26.N(objE);
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = n0eVar.x;
            num = n0eVar.w;
            d26.N(objE);
        }
        Iterable<xzd> iterable = (Iterable) objE;
        iQ = kk8.Q(rl2.t0(iterable, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        linkedHashMap = new LinkedHashMap(iQ);
        for (xzd xzdVar : iterable) {
            linkedHashMap.put(new Integer(xzdVar.h()), xzdVar.a());
        }
        arrayList = new ArrayList();
        for (Object obj : list) {
            p8i p8iVar2 = (p8i) obj;
            if (num != null || p8iVar2.g() == num.intValue()) {
                arrayList.add(obj);
            }
        }
        zIsEmpty = arrayList.isEmpty();
        mp4Var = mp4.q;
        if (!zIsEmpty) {
            if (!arrayList.isEmpty()) {
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    p8iVar = (p8i) obj2;
                    num2 = (Integer) cg5.i(p8iVar.g(), linkedHashMap);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                        listC = p8iVar.c();
                        if (listC == null) {
                            listC = mp4Var;
                        }
                        if (listC.size() >= iIntValue) {
                        }
                    }
                }
            }
            arrayList2 = new ArrayList(rl2.t0(list, 10));
            for (p8i p8iVarA : list) {
                if (cg5.i(p8iVarA.g(), linkedHashMap) == null) {
                    p8iVarA = p8i.a(p8iVarA, null, null, 16351);
                }
                arrayList2.add(p8iVarA);
            }
            return arrayList2;
        }
        return mp4Var;
        List list2 = (List) objE;
        List listN = bn1.N(str);
        n0eVar.v = null;
        n0eVar.w = num;
        n0eVar.x = list2;
        n0eVar.A = 2;
        Object objI = this.f.i(listN, n0eVar);
        if (objI != jc3Var) {
            objE = objI;
            list = list2;
            Iterable<xzd> iterable2 = (Iterable) objE;
            iQ = kk8.Q(rl2.t0(iterable2, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            linkedHashMap = new LinkedHashMap(iQ);
            while (r9.hasNext()) {
                linkedHashMap.put(new Integer(xzdVar.h()), xzdVar.a());
            }
            arrayList = new ArrayList();
            while (r11.hasNext()) {
                p8i p8iVar3 = (p8i) obj;
                if (num != null) {
                }
                arrayList.add(obj);
            }
            zIsEmpty = arrayList.isEmpty();
            mp4Var = mp4.q;
            if (!zIsEmpty) {
                if (!arrayList.isEmpty()) {
                    size = arrayList.size();
                    i = 0;
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        p8iVar = (p8i) obj3;
                        num2 = (Integer) cg5.i(p8iVar.g(), linkedHashMap);
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                            listC = p8iVar.c();
                            if (listC == null) {
                                listC = mp4Var;
                            }
                            if (listC.size() >= iIntValue) {
                            }
                        }
                    }
                }
                arrayList2 = new ArrayList(rl2.t0(list, 10));
                while (r8.hasNext()) {
                    if (cg5.i(p8iVarA.g(), linkedHashMap) == null) {
                        p8iVarA = p8i.a(p8iVarA, null, null, 16351);
                    }
                    arrayList2.add(p8iVarA);
                }
                return arrayList2;
            }
            return mp4Var;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(int i, int i2, la3 la3Var) {
        o0e o0eVar;
        if (la3Var instanceof o0e) {
            o0eVar = (o0e) la3Var;
            int i3 = o0eVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                o0eVar.x = i3 - Integer.MIN_VALUE;
            } else {
                o0eVar = new o0e(this, la3Var);
            }
        } else {
            o0eVar = new o0e(this, la3Var);
        }
        Object objH = o0eVar.v;
        int i4 = o0eVar.x;
        try {
            if (i4 == 0) {
                d26.N(objH);
                o0eVar.x = 1;
                objH = h(i, i2, o0eVar);
                Object obj = jc3.q;
                if (objH == obj) {
                    return obj;
                }
            } else {
                if (i4 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objH);
            }
            return (Integer) objH;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(int i, int i2, la3 la3Var) {
        p0e p0eVar;
        List listI;
        Object next;
        if (la3Var instanceof p0e) {
            p0eVar = (p0e) la3Var;
            int i3 = p0eVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                p0eVar.z = i3 - Integer.MIN_VALUE;
            } else {
                p0eVar = new p0e(this, la3Var);
            }
        } else {
            p0eVar = new p0e(this, la3Var);
        }
        Object objJ = p0eVar.x;
        int i4 = p0eVar.z;
        if (i4 == 0) {
            d26.N(objJ);
            p0eVar.v = i;
            p0eVar.w = i2;
            p0eVar.z = 1;
            objJ = this.j.j(i, p0eVar, null, null);
            jc3 jc3Var = jc3.q;
            if (objJ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = p0eVar.w;
            i = p0eVar.v;
            d26.N(objJ);
        }
        pbd pbdVar = (pbd) objJ;
        if (!pbdVar.a()) {
            w46.h(bjb.i(i, pbdVar.a, "TMDB show ", " answered "));
            return null;
        }
        cnh cnhVar = (cnh) pbdVar.d;
        if (cnhVar != null && (listI = cnhVar.i()) != null) {
            Iterator it = listI.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Integer numD = ((lnh) next).d();
                if (numD != null && numD.intValue() == i2) {
                    break;
                }
            }
            lnh lnhVar = (lnh) next;
            if (lnhVar != null) {
                return lnhVar.c();
            }
        }
        return null;
    }
}
