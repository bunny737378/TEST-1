package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class bq2 {
    public final zq9 a;
    public final lq9 b;
    public final mr9 c;
    public final yj d;
    public final c83 e;
    public final c83 f;

    public bq2(zq9 zq9Var, lq9 lq9Var, mr9 mr9Var) {
        zq9Var.getClass();
        lq9Var.getClass();
        mr9Var.getClass();
        this.a = zq9Var;
        this.b = lq9Var;
        this.c = mr9Var;
        this.d = zq9Var.b;
        tgd tgdVar = lq9Var.a;
        int i = 2;
        ja3 ja3Var = null;
        this.e = jn4.D(tgdVar, new String[]{"blocked_users"}, new va8(i, ja3Var, (byte) 16));
        this.f = jn4.D(tgdVar, new String[]{"hidden_comments"}, new va8(i, ja3Var, (byte) 17));
    }

    public static HashSet b(List list) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mj1 mj1Var = (mj1) it.next();
            vl2.x0(hashSet, ze0.M0(new String[]{mj1Var.a, mj1Var.d}));
        }
        return hashSet;
    }

    public static boolean e(mj1 mj1Var, String str, List list) {
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(str + ":" + lowerCase);
        }
        return arrayList.contains(mj1Var.a) || ql2.E0(arrayList, mj1Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065 A[PHI: r1
      0x0065: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v8 java.lang.String) binds: [B:33:0x0061, B:24:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yth ythVar, String str, la3 la3Var) {
        up2 up2Var;
        String str2;
        String str3;
        String str4;
        if (la3Var instanceof up2) {
            up2Var = (up2) la3Var;
            int i = up2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                up2Var.x = i - Integer.MIN_VALUE;
            } else {
                up2Var = new up2(this, la3Var);
            }
        } else {
            up2Var = new up2(this, la3Var);
        }
        Object obj = up2Var.v;
        int i2 = up2Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            List listA = cq2.a(ythVar, str);
            oei oeiVar = ythVar.m;
            String str5 = (String) ql2.M0(listA);
            if (str5 == null) {
                return Boolean.FALSE;
            }
            if (oeiVar == null || (str2 = oeiVar.d) == null) {
                if (oeiVar != null || (str4 = oeiVar.a) == null) {
                    str2 = null;
                } else {
                    if (xcg.X0(str4)) {
                        str4 = null;
                    }
                    str2 = str4;
                }
                if (str2 == null) {
                    str3 = str5;
                } else {
                    str3 = str2;
                }
            } else {
                if (xcg.X0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    if (oeiVar != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str3 = str5;
                    } else {
                        str3 = str2;
                    }
                } else {
                    str3 = str2;
                }
            }
            String str6 = (String) ql2.N0(1, listA);
            gu3 gu3Var = gu3.a;
            mj1 mj1Var = new mj1(gu3.A(), str5, str3, str, str6);
            up2Var.x = 1;
            lq9 lq9Var = this.b;
            Object objM0 = leg.M0(up2Var, new it7((byte) 13, ja3Var, lq9Var, mj1Var), lq9Var.a, false, true);
            Object obj2 = jc3.q;
            if (objM0 != obj2) {
                objM0 = woi.a;
            }
            if (objM0 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00de  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:52:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0137  */
    /* JADX WARN: Code duplicated, block: B:59:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:1: B:57:0x013b->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Serializable c(la3 la3Var, String str, String str2, List list) {
        vp2 vp2Var;
        List list2;
        String str3;
        String str4;
        List list3;
        String str5;
        Set setB;
        String str6;
        List<yth> list4;
        HashSet hashSetW1;
        String lowerCase;
        ArrayList arrayList;
        List listA;
        Iterator it;
        oei oeiVar;
        String lowerCase2;
        String str7;
        bq2 bq2Var = this;
        if (la3Var instanceof vp2) {
            vp2Var = (vp2) la3Var;
            int i = vp2Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                vp2Var.B = i - Integer.MIN_VALUE;
            } else {
                vp2Var = new vp2(bq2Var, la3Var);
            }
        } else {
            vp2Var = new vp2(bq2Var, la3Var);
        }
        Object objV = vp2Var.z;
        int i2 = vp2Var.B;
        lq9 lq9Var = bq2Var.b;
        int i3 = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            yj yjVar = bq2Var.a.b;
            list2 = list;
            vp2Var.v = list2;
            str3 = str;
            vp2Var.w = str3;
            str4 = str2;
            vp2Var.x = str4;
            vp2Var.B = 1;
            objV = bf3.v(yjVar, vp2Var);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            String str8 = vp2Var.x;
            str3 = vp2Var.w;
            List list5 = vp2Var.v;
            d26.N(objV);
            str4 = str8;
            list2 = list5;
        } else {
            if (i2 == 2) {
                bq2Var = (bq2) vp2Var.y;
                str5 = vp2Var.x;
                str3 = vp2Var.w;
                list3 = vp2Var.v;
                d26.N(objV);
                bq2Var.getClass();
                setB = b((List) objV);
                vp2Var.v = list3;
                vp2Var.w = str3;
                vp2Var.x = str5;
                vp2Var.y = setB;
                vp2Var.B = 3;
                objV = leg.M0(vp2Var, new va8(i3, ja3Var, (byte) 15), lq9Var.a, true, false);
                if (objV != jc3Var) {
                    str6 = str3;
                    list4 = list3;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            setB = (Set) vp2Var.y;
            str5 = vp2Var.x;
            str6 = vp2Var.w;
            list4 = vp2Var.v;
            d26.N(objV);
        }
        hashSetW1 = ql2.w1((Iterable) objV);
        if (str5 != null) {
            lowerCase = str5.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        arrayList = new ArrayList();
        for (yth ythVarA : list4) {
            if (lowerCase == null && (oeiVar = ythVarA.m) != null) {
                String str9 = oeiVar.a;
                Locale locale = Locale.ROOT;
                String lowerCase3 = str9.toLowerCase(locale);
                lowerCase3.getClass();
                if (!lowerCase.equals(lowerCase3)) {
                    rei reiVar = oeiVar.h;
                    if (reiVar == null || (str7 = reiVar.a) == null) {
                        lowerCase2 = null;
                    } else {
                        lowerCase2 = str7.toLowerCase(locale);
                        lowerCase2.getClass();
                    }
                    if (!lowerCase.equals(lowerCase2)) {
                        if (hashSetW1.contains(cq2.b(ythVarA, str6))) {
                            ythVarA = null;
                        } else {
                            listA = cq2.a(ythVarA, str6);
                            if (!listA.isEmpty()) {
                                it = listA.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (setB.contains((String) it.next())) {
                                            ythVarA = null;
                                        }
                                    }
                                }
                            }
                            z1d z1dVar = vka.a;
                            ythVarA = yth.a(ythVarA, vka.a(ythVarA.b), false, 0, 0, null, null, 65533);
                        }
                    }
                }
            } else if (hashSetW1.contains(cq2.b(ythVarA, str6))) {
                listA = cq2.a(ythVarA, str6);
                if (!listA.isEmpty()) {
                    it = listA.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (setB.contains((String) it.next())) {
                                ythVarA = null;
                            }
                        }
                    }
                }
                z1d z1dVar2 = vka.a;
                ythVarA = yth.a(ythVarA, vka.a(ythVarA.b), false, 0, 0, null, null, 65533);
            } else {
                ythVarA = null;
            }
            if (ythVarA != null) {
                arrayList.add(ythVarA);
            }
        }
        return arrayList;
        if (!((Boolean) objV).booleanValue()) {
            return mp4.q;
        }
        vp2Var.v = list2;
        vp2Var.w = str3;
        vp2Var.x = str4;
        vp2Var.y = bq2Var;
        vp2Var.B = 2;
        objV = leg.M0(vp2Var, new va8(i3, ja3Var, (byte) 14), lq9Var.a, true, false);
        if (objV != jc3Var) {
            String str10 = str4;
            list3 = list2;
            str5 = str10;
            bq2Var.getClass();
            setB = b((List) objV);
            vp2Var.v = list3;
            vp2Var.w = str3;
            vp2Var.x = str5;
            vp2Var.y = setB;
            vp2Var.B = 3;
            objV = leg.M0(vp2Var, new va8(i3, ja3Var, (byte) 15), lq9Var.a, true, false);
            if (objV != jc3Var) {
                str6 = str3;
                list4 = list3;
                hashSetW1 = ql2.w1((Iterable) objV);
                if (str5 != null) {
                    lowerCase = str5.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                arrayList = new ArrayList();
                while (r2.hasNext()) {
                    if (lowerCase == null) {
                        if (hashSetW1.contains(cq2.b(ythVarA, str6))) {
                            listA = cq2.a(ythVarA, str6);
                            if (!listA.isEmpty()) {
                                it = listA.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (setB.contains((String) it.next())) {
                                            ythVarA = null;
                                        }
                                    }
                                }
                            }
                            z1d z1dVar3 = vka.a;
                            ythVarA = yth.a(ythVarA, vka.a(ythVarA.b), false, 0, 0, null, null, 65533);
                        } else {
                            ythVarA = null;
                        }
                    } else if (hashSetW1.contains(cq2.b(ythVarA, str6))) {
                        listA = cq2.a(ythVarA, str6);
                        if (!listA.isEmpty()) {
                            it = listA.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (setB.contains((String) it.next())) {
                                        ythVarA = null;
                                    }
                                }
                            }
                        }
                        z1d z1dVar4 = vka.a;
                        ythVarA = yth.a(ythVarA, vka.a(ythVarA.b), false, 0, 0, null, null, 65533);
                    } else {
                        ythVarA = null;
                    }
                    if (ythVarA != null) {
                        arrayList.add(ythVarA);
                    }
                }
                return arrayList;
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:43:0x0113  */
    /* JADX WARN: Code duplicated, block: B:48:0x0149 A[LOOP:1: B:47:0x0147->B:48:0x0149, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:2: B:30:0x00b2->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00b8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0113, please report this as an issue */
    public final Serializable d(la3 la3Var, String str, List list, List list2) {
        wp2 wp2Var;
        List list3;
        String str2;
        List list4;
        HashSet hashSetB;
        Iterator it;
        String lowerCase;
        List list5;
        String str3;
        HashSet hashSetW1;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        bq2 bq2Var = this;
        if (la3Var instanceof wp2) {
            wp2Var = (wp2) la3Var;
            int i = wp2Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                wp2Var.B = i - Integer.MIN_VALUE;
            } else {
                wp2Var = new wp2(bq2Var, la3Var);
            }
        } else {
            wp2Var = new wp2(bq2Var, la3Var);
        }
        Object objV = wp2Var.z;
        int i2 = wp2Var.B;
        int i3 = 0;
        ja3 ja3Var = null;
        lq9 lq9Var = bq2Var.b;
        int i4 = 2;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            yj yjVar = bq2Var.a.b;
            wp2Var.v = str;
            list3 = list;
            wp2Var.w = list3;
            wp2Var.x = list2;
            wp2Var.B = 1;
            objV = bf3.v(yjVar, wp2Var);
            if (objV != jc3Var) {
                str2 = str;
                list4 = list2;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            list4 = wp2Var.x;
            list3 = wp2Var.w;
            str2 = wp2Var.v;
            d26.N(objV);
        } else {
            if (i2 == 2) {
                bq2Var = wp2Var.y;
                list4 = wp2Var.x;
                list3 = wp2Var.w;
                str2 = wp2Var.v;
                d26.N(objV);
                bq2Var.getClass();
                hashSetB = b((List) objV);
                if (list3 != null || !list3.isEmpty()) {
                    it = list3.iterator();
                    while (it.hasNext()) {
                        lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (hashSetB.contains(str2 + ":" + lowerCase)) {
                            return mp4.q;
                        }
                    }
                }
                wp2Var.v = str2;
                wp2Var.w = null;
                wp2Var.x = list4;
                wp2Var.y = null;
                wp2Var.B = 3;
                objV = leg.M0(wp2Var, new va8(i4, ja3Var, (byte) 15), lq9Var.a, true, false);
                if (objV != jc3Var) {
                    list5 = list4;
                    str3 = str2;
                }
                return jc3Var;
            }
            if (i2 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list5 = wp2Var.x;
            str3 = wp2Var.v;
            d26.N(objV);
        }
        hashSetW1 = ql2.w1((Iterable) objV);
        arrayList = new ArrayList();
        for (Object obj : list5) {
            if (!hashSetW1.contains(str3 + ":" + ((qti) obj).a)) {
                arrayList.add(obj);
            }
        }
        arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        size = arrayList.size();
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            qti qtiVar = (qti) obj2;
            z1d z1dVar = vka.a;
            arrayList2.add(qti.a(qtiVar, vka.a(qtiVar.c), null, null, null, 16777211));
        }
        return arrayList2;
        if (((Boolean) objV).booleanValue()) {
            wp2Var.v = str2;
            wp2Var.w = list3;
            wp2Var.x = list4;
            wp2Var.y = bq2Var;
            wp2Var.B = 2;
            objV = leg.M0(wp2Var, new va8(i4, ja3Var, (byte) 14), lq9Var.a, true, false);
            if (objV != jc3Var) {
                bq2Var.getClass();
                hashSetB = b((List) objV);
                if (list3 != null) {
                    it = list3.iterator();
                    while (it.hasNext()) {
                        lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (hashSetB.contains(str2 + ":" + lowerCase)) {
                        }
                    }
                } else {
                    it = list3.iterator();
                    while (it.hasNext()) {
                        lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        if (hashSetB.contains(str2 + ":" + lowerCase)) {
                        }
                    }
                }
                wp2Var.v = str2;
                wp2Var.w = null;
                wp2Var.x = list4;
                wp2Var.y = null;
                wp2Var.B = 3;
                objV = leg.M0(wp2Var, new va8(i4, ja3Var, (byte) 15), lq9Var.a, true, false);
                if (objV != jc3Var) {
                    list5 = list4;
                    str3 = str2;
                    hashSetW1 = ql2.w1((Iterable) objV);
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (!hashSetW1.contains(str3 + ":" + ((qti) obj).a)) {
                            arrayList.add(obj);
                        }
                    }
                    arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    size = arrayList.size();
                    while (i3 < size) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        qti qtiVar2 = (qti) obj3;
                        z1d z1dVar2 = vka.a;
                        arrayList2.add(qti.a(qtiVar2, vka.a(qtiVar2.c), null, null, null, 16777211));
                    }
                    return arrayList2;
                }
            }
            return jc3Var;
        }
        return mp4.q;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
    
        if (r10 != r3) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.la3 r10, java.lang.String r11, java.util.List r12) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.aq2
            if (r0 == 0) goto L13
            r0 = r10
            aq2 r0 = (defpackage.aq2) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            aq2 r0 = new aq2
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.y
            int r1 = r0.A
            r2 = 0
            jc3 r3 = defpackage.jc3.q
            lq9 r9 = r9.b
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L3e
            if (r1 == r5) goto L36
            if (r1 != r4) goto L30
            java.util.Iterator r11 = r0.x
            defpackage.d26.N(r10)
            goto L7d
        L30:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r6
        L36:
            java.util.List r12 = r0.w
            java.lang.String r11 = r0.v
            defpackage.d26.N(r10)
            goto L56
        L3e:
            defpackage.d26.N(r10)
            r0.v = r11
            r0.w = r12
            r0.A = r5
            tgd r10 = r9.a
            va8 r1 = new va8
            r7 = 14
            r1.<init>(r4, r6, r7)
            java.lang.Object r10 = defpackage.leg.M0(r0, r1, r10, r5, r2)
            if (r10 == r3) goto La6
        L56:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r10 = r10.iterator()
        L61:
            boolean r7 = r10.hasNext()
            if (r7 == 0) goto L78
            java.lang.Object r7 = r10.next()
            r8 = r7
            mj1 r8 = (defpackage.mj1) r8
            boolean r8 = e(r8, r11, r12)
            if (r8 == 0) goto L61
            r1.add(r7)
            goto L61
        L78:
            java.util.Iterator r10 = r1.iterator()
            r11 = r10
        L7d:
            boolean r10 = r11.hasNext()
            woi r12 = defpackage.woi.a
            if (r10 == 0) goto La7
            java.lang.Object r10 = r11.next()
            mj1 r10 = (defpackage.mj1) r10
            java.lang.String r10 = r10.a
            r0.v = r6
            r0.w = r6
            r0.x = r11
            r0.A = r4
            tgd r1 = r9.a
            kb8 r7 = new kb8
            r8 = 3
            r7.<init>(r10, r6, r8)
            java.lang.Object r10 = defpackage.leg.M0(r0, r7, r1, r2, r5)
            if (r10 != r3) goto La4
            r12 = r10
        La4:
            if (r12 != r3) goto L7d
        La6:
            return r3
        La7:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq2.f(la3, java.lang.String, java.util.List):java.lang.Object");
    }

    public final Object g(String str, ojg ojgVar) {
        Object objM0 = leg.M0(ojgVar, new kb8(str, null, (byte) 4), this.b.a, false, true);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var ? objM0 : woiVar;
    }
}
