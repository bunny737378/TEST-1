package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class vd6 {
    public final wv0 a;
    public final sc6 b;
    public final utg c;
    public final mv9 d;
    public final ate e;
    public final rud f;
    public final bug g;
    public final ydi h;
    public final gw0 i;
    public final bg2 j;
    public final ac3 k;
    public final bsh l;
    public final mua m;
    public final w7 n;
    public final ef8 o;

    public vd6(wv0 wv0Var, sc6 sc6Var, utg utgVar, mv9 mv9Var, ate ateVar, rud rudVar, bug bugVar, ydi ydiVar, gw0 gw0Var, bg2 bg2Var, ac3 ac3Var, bsh bshVar, mua muaVar, w7 w7Var) {
        wv0Var.getClass();
        sc6Var.getClass();
        utgVar.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        bugVar.getClass();
        ydiVar.getClass();
        gw0Var.getClass();
        ac3Var.getClass();
        bshVar.getClass();
        muaVar.getClass();
        w7Var.getClass();
        this.a = wv0Var;
        this.b = sc6Var;
        this.c = utgVar;
        this.d = mv9Var;
        this.e = ateVar;
        this.f = rudVar;
        this.g = bugVar;
        this.h = ydiVar;
        this.i = gw0Var;
        this.j = bg2Var;
        this.k = ac3Var;
        this.l = bshVar;
        this.m = muaVar;
        this.n = w7Var;
        this.o = new ef8("HiddenItemsRepository");
    }

    public static Object e(vd6 vd6Var, String str, String str2, Integer num, Integer num2, String str3, Double d, la3 la3Var, int i) {
        Object objT = i53.T(vd6Var.k, new dd6(null, vd6Var, (i & 32) != 0 ? null : d, num2, num, str, str2, str3, (i & 64) != 0), la3Var);
        return objT == jc3.q ? objT : woi.a;
    }

    public static Object j(vd6 vd6Var, String str, String str2, Integer num, Integer num2, String str3, Double d, la3 la3Var, int i) {
        Object objT = i53.T(vd6Var.k, new kd6(null, vd6Var, (i & 32) != 0 ? null : d, num, num2, str, str2, str3, (i & 64) != 0), la3Var);
        return objT == jc3.q ? objT : woi.a;
    }

    public final Object a(boolean z, n0a n0aVar, Integer num, String str, Integer num2, String str2, la3 la3Var) {
        int iIntValue;
        String str3;
        if (num == null) {
            Integer num3 = n0aVar != null ? n0aVar.c : null;
            if (num3 != null) {
                iIntValue = num3.intValue();
            }
            return woi.a;
        }
        iIntValue = num.intValue();
        int i = iIntValue;
        bn9 bn9Var = bn9.x;
        if (str2 == null) {
            str3 = n0aVar != null ? n0aVar.d : null;
        } else {
            str3 = str2;
        }
        Object objA = this.m.a(new ym9(bn9Var, this.a, true, i, str, num2, str3, (Integer) null, z, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224), la3Var);
        if (objA == jc3.q) {
            return objA;
        }
        return woi.a;
    }

    public final Object b(bn9 bn9Var, boolean z, cze czeVar, Integer num, String str, Integer num2, String str2, ojg ojgVar) {
        int iIntValue;
        String strN;
        if (num == null) {
            Integer numZ = czeVar != null ? czeVar.z() : null;
            if (numZ != null) {
                iIntValue = numZ.intValue();
            }
            return woi.a;
        }
        iIntValue = num.intValue();
        int i = iIntValue;
        if (str2 == null) {
            strN = czeVar != null ? czeVar.n() : null;
        } else {
            strN = str2;
        }
        Object objA = this.m.a(new ym9(bn9Var, this.a, false, i, str, num2, strN, czeVar != null ? czeVar.A() : null, z, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, czeVar != null && czeVar.H(), 6290944), ojgVar);
        if (objA == jc3.q) {
            return objA;
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x010b A[PHI: r0 r15
      0x010b: PHI (r0v22 jc3) = (r0v5 jc3), (r0v19 jc3), (r0v24 jc3) binds: [B:39:0x0107, B:37:0x0103, B:16:0x0065] A[DONT_GENERATE, DONT_INLINE]
      0x010b: PHI (r15v3 java.lang.String) = (r15v1 java.lang.String), (r15v2 java.lang.String), (r15v4 java.lang.String) binds: [B:39:0x0107, B:37:0x0103, B:16:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x011b A[PHI: r0 r4 r5 r15
      0x011b: PHI (r0v25 jc3) = (r0v22 jc3), (r0v27 jc3) binds: [B:41:0x0119, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r4v19 java.lang.Integer) = (r15v0 java.lang.Integer), (r4v20 java.lang.Integer) binds: [B:41:0x0119, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r5v14 rmg) = (r14v0 rmg), (r5v15 rmg) binds: [B:41:0x0119, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x011b: PHI (r15v5 java.lang.String) = (r15v3 java.lang.String), (r15v6 java.lang.String) binds: [B:41:0x0119, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x012b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0140 A[PHI: r0 r4 r5 r7 r12
      0x0140: PHI (r0v32 jc3) = (r0v28 jc3), (r0v34 jc3) binds: [B:46:0x013e, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r4v25 utg) = (r4v22 utg), (r4v27 utg) binds: [B:46:0x013e, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r5v18 rmg) = (r5v16 rmg), (r5v19 rmg) binds: [B:46:0x013e, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r7v13 java.lang.String) = (r7v11 java.lang.String), (r7v14 java.lang.String) binds: [B:46:0x013e, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0140: PHI (r12v13 ??) = (r12v12 ??), (r12v14 ??) binds: [B:46:0x013e, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0175  */
    /* JADX WARN: Code duplicated, block: B:57:0x0187 A[PHI: r0 r4 r5 r7 r12
      0x0187: PHI (r0v16 jc3) = (r0v13 jc3), (r0v18 jc3) binds: [B:56:0x0185, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r4v13 utg) = (r4v10 utg), (r4v15 utg) binds: [B:56:0x0185, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r5v9 rmg) = (r5v7 rmg), (r5v10 rmg) binds: [B:56:0x0185, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r7v8 java.lang.String) = (r7v6 java.lang.String), (r7v9 java.lang.String) binds: [B:56:0x0185, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x0187: PHI (r12v9 ??) = (r12v15 ??), (r12v10 ??) binds: [B:56:0x0185, B:18:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bd A[PHI: r0
      0x01bd: PHI (r0v31 jc3) = 
      (r0v3 jc3)
      (r0v4 jc3)
      (r0v6 jc3)
      (r0v7 jc3)
      (r0v10 jc3)
      (r0v13 jc3)
      (r0v16 jc3)
      (r0v19 jc3)
      (r0v22 jc3)
      (r0v25 jc3)
      (r0v28 jc3)
      (r0v32 jc3)
     binds: [B:61:0x01a9, B:51:0x0164, B:35:0x00e1, B:64:0x01bb, B:53:0x0173, B:56:0x0185, B:58:0x0196, B:37:0x0103, B:41:0x0119, B:43:0x0129, B:46:0x013e, B:48:0x0150] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r0 != 3) goto L66;
     */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Integer, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.la3 r21, defpackage.wh9 r22, java.lang.Integer r23, java.lang.String r24) {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd6.c(la3, wh9, java.lang.Integer, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(la3 la3Var, wh9 wh9Var, String str) {
        bd6 bd6Var;
        wh9 wh9Var2;
        wh9 wh9Var3;
        if (la3Var instanceof bd6) {
            bd6Var = (bd6) la3Var;
            int i = bd6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bd6Var.y = i - Integer.MIN_VALUE;
            } else {
                bd6Var = new bd6(this, la3Var);
            }
        } else {
            bd6Var = new bd6(this, la3Var);
        }
        Object obj = bd6Var.w;
        int i2 = bd6Var.y;
        rmg rmgVar = rmg.q;
        utg utgVar = this.c;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                str = bd6Var.v;
                d26.N(obj);
                wh9Var2 = wh9.u;
                bd6Var.v = null;
                bd6Var.y = 2;
                if (utgVar.k(rmgVar, wh9Var2, str, bd6Var) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    str = bd6Var.v;
                    d26.N(obj);
                    wh9Var3 = wh9.t;
                    bd6Var.v = null;
                    bd6Var.y = 4;
                    if (utgVar.k(rmgVar, wh9Var3, str, bd6Var) == jc3Var) {
                        return jc3Var;
                    }
                    return woiVar;
                }
                if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(obj);
            return woiVar;
        }
        d26.N(obj);
        if (this.a == wv0.v) {
            int iOrdinal = wh9Var.ordinal();
            if (iOrdinal == 0) {
                bd6Var.v = str;
                bd6Var.y = 3;
                Object objM0 = leg.M0(bd6Var, new kb8(str, ja3Var, (byte) 17), this.d.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 != jc3Var) {
                    wh9Var3 = wh9.t;
                    bd6Var.v = null;
                    bd6Var.y = 4;
                    if (utgVar.k(rmgVar, wh9Var3, str, bd6Var) == jc3Var) {
                    }
                }
            } else if (iOrdinal == 1) {
                bd6Var.v = str;
                bd6Var.y = 1;
                if (ate.W(this.e, str, false, null, bd6Var) != jc3Var) {
                    wh9Var2 = wh9.u;
                    bd6Var.v = null;
                    bd6Var.y = 2;
                    if (utgVar.k(rmgVar, wh9Var2, str, bd6Var) == jc3Var) {
                    }
                }
            }
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a8 A[PHI: r1 r3 r5 r7 r8 r9 r10 r11 r12 r14
      0x00a8: PHI (r1v6 java.lang.Object) = (r1v5 java.lang.Object), (r1v1 java.lang.Object) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r3v5 boolean) = (r3v3 boolean), (r3v7 boolean) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r5v8 wh9) = (r5v6 wh9), (r5v13 wh9) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r7v4 de6) = (r7v2 de6), (r7v6 de6) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r8v4 java.lang.Double) = (r8v2 java.lang.Double), (r8v6 java.lang.Double) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r9v4 java.lang.String) = (r9v2 java.lang.String), (r9v5 java.lang.String) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r10v4 java.lang.Integer) = (r10v2 java.lang.Integer), (r10v5 java.lang.Integer) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r11v4 java.lang.Integer) = (r11v2 java.lang.Integer), (r11v5 java.lang.Integer) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r12v5 java.lang.String) = (r12v3 java.lang.String), (r12v6 java.lang.String) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r14v5 java.lang.String) = (r14v3 java.lang.String), (r14v7 java.lang.String) binds: [B:28:0x0142, B:19:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x0185  */
    /* JADX WARN: Code duplicated, block: B:35:0x0190  */
    /* JADX WARN: Code duplicated, block: B:40:0x01d0 A[DONT_INVERT, PHI: r3 r5 r7 r8 r9 r10 r11 r13
      0x01d0: PHI (r3v12 int) = (r3v10 int), (r3v13 int) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r5v18 boolean) = (r5v16 boolean), (r5v19 boolean) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r7v12 java.lang.String) = (r7v10 java.lang.String), (r7v14 java.lang.String) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r8v12 java.lang.Integer) = (r8v10 java.lang.Integer), (r8v14 java.lang.Integer) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r9v12 java.lang.Integer) = (r9v10 java.lang.Integer), (r9v14 java.lang.Integer) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r10v11 java.lang.String) = (r10v9 java.lang.String), (r10v12 java.lang.String) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r11v11 java.lang.String) = (r11v9 java.lang.String), (r11v12 java.lang.String) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x01d0: PHI (r13v8 ??) = (r13v7 ??), (r13v10 ??) binds: [B:39:0x01ce, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:43:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01ac, code lost:
    
        if (r0.n(r9, r1, r14, r2) != r15) goto L37;
     */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [de6, java.lang.Double, java.lang.String, wh9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r28, java.lang.String r29, java.lang.Integer r30, java.lang.Integer r31, java.lang.String r32, java.lang.Double r33, boolean r34, defpackage.la3 r35) {
        /*
            Method dump skipped, instruction units count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd6.f(java.lang.String, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.Double, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x012b  */
    /* JADX WARN: Code duplicated, block: B:35:0x015e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0167  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v4, types: [de6, java.lang.Integer, java.lang.String, wh9] */
    /* JADX WARN: Type inference failed for: r15v5, types: [de6, java.lang.Integer, java.lang.String, wh9] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    public final Object h(String str, int i, String str2, Integer num, Integer num2, String str3, String str4, Integer num3, la3 la3Var) {
        id6 id6Var;
        Object obj;
        String str5;
        String str6;
        Integer num4;
        wh9 wh9Var;
        de6 de6Var;
        int i2;
        int i3;
        de6 de6Var2;
        String str7;
        wh9 wh9Var2;
        wh9 wh9Var3;
        de6 de6Var3;
        int i4;
        String str8;
        ?? r15;
        int iIntValue;
        tc6 tc6Var;
        String str9;
        int i5;
        ?? r16;
        if (la3Var instanceof id6) {
            id6Var = (id6) la3Var;
            int i6 = id6Var.E;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                id6Var.E = i6 - Integer.MIN_VALUE;
            } else {
                id6Var = new id6(this, la3Var);
            }
        } else {
            id6Var = new id6(this, la3Var);
        }
        id6 id6Var2 = id6Var;
        Object objM0 = id6Var2.C;
        int i7 = id6Var2.E;
        woi woiVar = woi.a;
        ?? r7 = 0;
        Object obj2 = jc3.q;
        if (i7 == 0) {
            d26.N(objM0);
            wh9 wh9Var4 = wh9.v;
            id6Var2.v = str;
            id6Var2.w = str4;
            id6Var2.x = num3;
            de6 de6Var4 = de6.u;
            id6Var2.y = de6Var4;
            id6Var2.z = wh9Var4;
            id6Var2.A = i;
            id6Var2.E = 1;
            obj = obj2;
            if (ate.i(this.e, str, str2, num, num2, str3, null, null, null, id6Var2, 480) != obj) {
                str5 = str;
                str6 = str4;
                num4 = num3;
                wh9Var = wh9Var4;
                de6Var = de6Var4;
                i2 = i;
            }
            return obj;
        }
        if (i7 == 1) {
            int i8 = id6Var2.A;
            wh9Var = id6Var2.z;
            de6Var = id6Var2.y;
            num4 = id6Var2.x;
            str6 = id6Var2.w;
            str5 = id6Var2.v;
            d26.N(objM0);
            i2 = i8;
            obj = obj2;
        } else {
            if (i7 == 2) {
                int i9 = id6Var2.A;
                wh9 wh9Var5 = id6Var2.z;
                de6 de6Var5 = id6Var2.y;
                str7 = id6Var2.v;
                d26.N(objM0);
                i3 = i9;
                wh9Var2 = wh9Var5;
                r7 = 0;
                obj = obj2;
                de6Var2 = de6Var5;
                id6Var2.v = str7;
                id6Var2.w = r7;
                id6Var2.x = r7;
                id6Var2.y = de6Var2;
                id6Var2.z = wh9Var2;
                id6Var2.A = i3;
                id6Var2.E = 3;
                utg utgVar = this.c;
                objM0 = leg.M0(id6Var2, new otg(utgVar, rmg.K, str7, i3, null, (byte) 1), utgVar.a, false, true);
                if (objM0 != obj) {
                    de6 de6Var6 = de6Var2;
                    wh9Var3 = wh9Var2;
                    de6Var3 = de6Var6;
                    i4 = i3;
                    str8 = str7;
                    r15 = r7;
                    iIntValue = ((Number) objM0).intValue();
                    gu3 gu3Var = gu3.a;
                    tc6Var = new tc6(de6Var3, wh9Var3, str8, i4, gu3.B(), (Double) null, false, 224);
                    id6Var2.v = str8;
                    id6Var2.w = r15;
                    id6Var2.x = r15;
                    id6Var2.y = r15;
                    id6Var2.z = r15;
                    id6Var2.A = i4;
                    id6Var2.B = iIntValue;
                    id6Var2.E = 4;
                    if (this.b.o(tc6Var, id6Var2) != obj) {
                        str9 = str8;
                        i5 = i4;
                        r16 = r15;
                    }
                }
                return obj;
            }
            if (i7 == 3) {
                int i10 = id6Var2.A;
                wh9 wh9Var6 = id6Var2.z;
                de6 de6Var7 = id6Var2.y;
                str8 = id6Var2.v;
                d26.N(objM0);
                wh9Var3 = wh9Var6;
                de6Var3 = de6Var7;
                r15 = 0;
                i4 = i10;
                obj = obj2;
                iIntValue = ((Number) objM0).intValue();
                gu3 gu3Var2 = gu3.a;
                tc6Var = new tc6(de6Var3, wh9Var3, str8, i4, gu3.B(), (Double) null, false, 224);
                id6Var2.v = str8;
                id6Var2.w = r15;
                id6Var2.x = r15;
                id6Var2.y = r15;
                id6Var2.z = r15;
                id6Var2.A = i4;
                id6Var2.B = iIntValue;
                id6Var2.E = 4;
                if (this.b.o(tc6Var, id6Var2) != obj) {
                    str9 = str8;
                    i5 = i4;
                    r16 = r15;
                }
                return obj;
            }
            if (i7 != 4) {
                if (i7 == 5) {
                    d26.N(objM0);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i11 = id6Var2.B;
            i5 = id6Var2.A;
            str9 = id6Var2.v;
            d26.N(objM0);
            iIntValue = i11;
            r16 = 0;
            obj = obj2;
        }
        r(l9.t);
        if (iIntValue == 0) {
            id6Var2.v = r16;
            id6Var2.w = r16;
            id6Var2.x = r16;
            id6Var2.y = r16;
            id6Var2.z = r16;
            id6Var2.A = i5;
            id6Var2.B = iIntValue;
            id6Var2.E = 5;
            if (o(i5, id6Var2, str9) == obj) {
                return obj;
            }
        }
        return woiVar;
        id6Var2.v = str5;
        id6Var2.w = r7;
        id6Var2.x = r7;
        id6Var2.y = de6Var;
        id6Var2.z = wh9Var;
        id6Var2.A = i2;
        id6Var2.E = 2;
        int i12 = i2;
        String str10 = str5;
        i3 = i12;
        if (this.f.e(str10, i12, str6, num4, id6Var2) != obj) {
            de6Var2 = de6Var;
            str7 = str10;
            wh9Var2 = wh9Var;
            id6Var2.v = str7;
            id6Var2.w = r7;
            id6Var2.x = r7;
            id6Var2.y = de6Var2;
            id6Var2.z = wh9Var2;
            id6Var2.A = i3;
            id6Var2.E = 3;
            utg utgVar2 = this.c;
            objM0 = leg.M0(id6Var2, new otg(utgVar2, rmg.K, str7, i3, null, (byte) 1), utgVar2.a, false, true);
            if (objM0 != obj) {
                de6 de6Var8 = de6Var2;
                wh9Var3 = wh9Var2;
                de6Var3 = de6Var8;
                i4 = i3;
                str8 = str7;
                r15 = r7;
                iIntValue = ((Number) objM0).intValue();
                gu3 gu3Var3 = gu3.a;
                tc6Var = new tc6(de6Var3, wh9Var3, str8, i4, gu3.B(), (Double) null, false, 224);
                id6Var2.v = str8;
                id6Var2.w = r15;
                id6Var2.x = r15;
                id6Var2.y = r15;
                id6Var2.z = r15;
                id6Var2.A = i4;
                id6Var2.B = iIntValue;
                id6Var2.E = 4;
                if (this.b.o(tc6Var, id6Var2) != obj) {
                    str9 = str8;
                    i5 = i4;
                    r16 = r15;
                    r(l9.t);
                    if (iIntValue == 0) {
                        id6Var2.v = r16;
                        id6Var2.w = r16;
                        id6Var2.x = r16;
                        id6Var2.y = r16;
                        id6Var2.z = r16;
                        id6Var2.A = i5;
                        id6Var2.B = iIntValue;
                        id6Var2.E = 5;
                        if (o(i5, id6Var2, str9) == obj) {
                        }
                    }
                    return woiVar;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [de6, java.lang.Double, java.lang.String, wh9] */
    public final Object i(de6 de6Var, String str, String str2, Integer num, Integer num2, String str3, Double d, la3 la3Var) {
        jd6 jd6Var;
        wh9 wh9Var;
        Object obj;
        String str4;
        Double d2;
        de6 de6Var2;
        Double d3;
        String str5;
        de6 de6Var3;
        wh9 wh9Var2;
        int iIntValue;
        tc6 tc6Var;
        de6 de6Var4;
        wh9 wh9Var3;
        String str6;
        int i;
        if (la3Var instanceof jd6) {
            jd6Var = (jd6) la3Var;
            int i2 = jd6Var.C;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jd6Var.C = i2 - Integer.MIN_VALUE;
            } else {
                jd6Var = new jd6(this, la3Var);
            }
        } else {
            jd6Var = new jd6(this, la3Var);
        }
        jd6 jd6Var2 = jd6Var;
        Object objJ = jd6Var2.A;
        int i3 = jd6Var2.C;
        woi woiVar = woi.a;
        ?? r6 = 0;
        Object obj2 = jc3.q;
        if (i3 == 0) {
            d26.N(objJ);
            wh9Var = wh9.u;
            jd6Var2.v = de6Var;
            jd6Var2.w = str;
            jd6Var2.x = d;
            jd6Var2.y = wh9Var;
            jd6Var2.C = 1;
            obj = obj2;
            if (ate.i(this.e, str, str2, num, num2, str3, null, null, null, jd6Var2, 480) != obj) {
                str4 = str;
                d2 = d;
                de6Var2 = de6Var;
            }
            return obj;
        }
        if (i3 == 1) {
            wh9Var = jd6Var2.y;
            d2 = jd6Var2.x;
            str4 = jd6Var2.w;
            de6Var2 = jd6Var2.v;
            d26.N(objJ);
            obj = obj2;
        } else {
            if (i3 == 2) {
                wh9Var = jd6Var2.y;
                Double d4 = jd6Var2.x;
                str5 = jd6Var2.w;
                de6 de6Var5 = jd6Var2.v;
                d26.N(objJ);
                obj = obj2;
                de6Var3 = de6Var5;
                d3 = d4;
                wh9Var2 = wh9Var;
                iIntValue = ((Number) objJ).intValue();
                gu3 gu3Var = gu3.a;
                tc6Var = new tc6(de6Var3, wh9Var2, str5, 0, gu3.B(), d3, false, 168);
                jd6Var2.v = de6Var3;
                jd6Var2.w = str5;
                r6 = 0;
                jd6Var2.x = null;
                jd6Var2.y = wh9Var2;
                jd6Var2.z = iIntValue;
                jd6Var2.C = 3;
                if (this.b.o(tc6Var, jd6Var2) != obj) {
                    String str7 = str5;
                    de6Var4 = de6Var3;
                    wh9Var3 = wh9Var2;
                    str6 = str7;
                    i = iIntValue;
                }
                return obj;
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    d26.N(objJ);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = jd6Var2.z;
            wh9Var3 = jd6Var2.y;
            str6 = jd6Var2.w;
            de6Var4 = jd6Var2.v;
            d26.N(objJ);
            obj = obj2;
        }
        r(l9.t);
        if (i == 0) {
            jd6Var2.v = r6;
            jd6Var2.w = r6;
            jd6Var2.x = r6;
            jd6Var2.y = r6;
            jd6Var2.z = i;
            jd6Var2.C = 4;
            if (n(de6Var4, wh9Var3, str6, jd6Var2) == obj) {
                return obj;
            }
        }
        return woiVar;
        jd6Var2.v = de6Var2;
        jd6Var2.w = str4;
        jd6Var2.x = d2;
        jd6Var2.y = wh9Var;
        jd6Var2.C = 2;
        objJ = this.c.j(rmg.K, wh9Var, str4, de6Var2.name(), jd6Var2);
        if (objJ != obj) {
            String str8 = str4;
            d3 = d2;
            str5 = str8;
            de6Var3 = de6Var2;
            wh9Var2 = wh9Var;
            iIntValue = ((Number) objJ).intValue();
            gu3 gu3Var2 = gu3.a;
            tc6Var = new tc6(de6Var3, wh9Var2, str5, 0, gu3.B(), d3, false, 168);
            jd6Var2.v = de6Var3;
            jd6Var2.w = str5;
            r6 = 0;
            jd6Var2.x = null;
            jd6Var2.y = wh9Var2;
            jd6Var2.z = iIntValue;
            jd6Var2.C = 3;
            if (this.b.o(tc6Var, jd6Var2) != obj) {
                String str9 = str5;
                de6Var4 = de6Var3;
                wh9Var3 = wh9Var2;
                str6 = str9;
                i = iIntValue;
                r(l9.t);
                if (i == 0) {
                    jd6Var2.v = r6;
                    jd6Var2.w = r6;
                    jd6Var2.x = r6;
                    jd6Var2.y = r6;
                    jd6Var2.z = i;
                    jd6Var2.C = 4;
                    if (n(de6Var4, wh9Var3, str6, jd6Var2) == obj) {
                    }
                }
                return woiVar;
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, la3 la3Var) {
        ld6 ld6Var;
        boolean z;
        if (la3Var instanceof ld6) {
            ld6Var = (ld6) la3Var;
            int i = ld6Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ld6Var.z = i - Integer.MIN_VALUE;
            } else {
                ld6Var = new ld6(this, la3Var);
            }
        } else {
            ld6Var = new ld6(this, la3Var);
        }
        Object objI = ld6Var.x;
        int i2 = ld6Var.z;
        sc6 sc6Var = this.b;
        boolean z2 = true;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objI);
            ld6Var.v = str;
            ld6Var.z = 1;
            objI = sc6.i(sc6Var, de6.v, wh9.u, str, ld6Var);
            if (objI != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            str = ld6Var.v;
            d26.N(objI);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ld6Var.w;
            d26.N(objI);
        }
        boolean zBooleanValue = ((Boolean) objI).booleanValue();
        if (!z && !zBooleanValue) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
        boolean zBooleanValue2 = ((Boolean) objI).booleanValue();
        ld6Var.v = null;
        ld6Var.w = zBooleanValue2;
        ld6Var.z = 2;
        Object objI2 = sc6.i(sc6Var, de6.t, wh9.u, str, ld6Var);
        if (objI2 != jc3Var) {
            objI = objI2;
            z = zBooleanValue2;
            boolean zBooleanValue3 = ((Boolean) objI).booleanValue();
            if (!z) {
                z2 = false;
            }
            return Boolean.valueOf(z2);
        }
        return jc3Var;
    }

    public final c83 l(de6 de6Var) {
        de6Var.getClass();
        return this.b.m(de6Var, wh9.u);
    }

    public final c83 m(de6 de6Var, String str) {
        str.getClass();
        return this.b.n(de6Var, wh9.u, str, -1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object n(de6 de6Var, wh9 wh9Var, String str, la3 la3Var) {
        nd6 nd6Var;
        if (la3Var instanceof nd6) {
            nd6Var = (nd6) la3Var;
            int i = nd6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nd6Var.x = i - Integer.MIN_VALUE;
            } else {
                nd6Var = new nd6(this, la3Var);
            }
        } else {
            nd6Var = new nd6(this, la3Var);
        }
        Object obj = nd6Var.v;
        int i2 = nd6Var.x;
        if (i2 == 0) {
            d26.N(obj);
            vtg vtgVar = new vtg(rmg.J, wh9Var, str, null, null, null, null, null, null, 0L, de6Var.name(), null, null, null, false, 253937);
            nd6Var.x = 1;
            Object objB = this.g.b(this.a, vtgVar, nd6Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object o(int i, la3 la3Var, String str) {
        od6 od6Var;
        if (la3Var instanceof od6) {
            od6Var = (od6) la3Var;
            int i2 = od6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                od6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                od6Var = new od6(this, la3Var);
            }
        } else {
            od6Var = new od6(this, la3Var);
        }
        Object obj = od6Var.v;
        int i3 = od6Var.x;
        if (i3 == 0) {
            d26.N(obj);
            vtg vtgVar = new vtg(rmg.J, wh9.v, str, new Integer(i), null, null, null, null, null, 0L, "PROGRESS_WATCHED", null, null, null, false, 253921);
            od6Var.x = 1;
            Object objB = this.g.b(this.a, vtgVar, od6Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object p(int i, la3 la3Var, String str) {
        pd6 pd6Var;
        if (la3Var instanceof pd6) {
            pd6Var = (pd6) la3Var;
            int i2 = pd6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pd6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                pd6Var = new pd6(this, la3Var);
            }
        } else {
            pd6Var = new pd6(this, la3Var);
        }
        Object obj = pd6Var.v;
        int i3 = pd6Var.x;
        if (i3 == 0) {
            d26.N(obj);
            vtg vtgVar = new vtg(rmg.K, wh9.v, str, new Integer(i), null, null, null, null, null, 0L, "PROGRESS_WATCHED", null, null, null, false, 253921);
            pd6Var.x = 1;
            Object objB = this.g.b(this.a, vtgVar, pd6Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object q(de6 de6Var, wh9 wh9Var, String str, la3 la3Var) {
        qd6 qd6Var;
        if (la3Var instanceof qd6) {
            qd6Var = (qd6) la3Var;
            int i = qd6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qd6Var.x = i - Integer.MIN_VALUE;
            } else {
                qd6Var = new qd6(this, la3Var);
            }
        } else {
            qd6Var = new qd6(this, la3Var);
        }
        Object obj = qd6Var.v;
        int i2 = qd6Var.x;
        if (i2 == 0) {
            d26.N(obj);
            vtg vtgVar = new vtg(rmg.K, wh9Var, str, null, null, null, null, null, null, 0L, de6Var.name(), null, null, null, false, 253937);
            qd6Var.x = 1;
            Object objB = this.g.b(this.a, vtgVar, qd6Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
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

    public final void r(l9 l9Var) {
        this.n.g(k9.q, l9Var, ze0.f1(new u8[]{u8.q, u8.t, u8.u, u8.v}), null, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e9 A[PHI: r2 r3 r4 r8
      0x00e9: PHI (r2v8 int) = (r2v7 int), (r2v7 int), (r2v13 int) binds: [B:31:0x00d5, B:33:0x00e7, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r3v7 boolean) = (r3v6 boolean), (r3v6 boolean), (r3v13 boolean) binds: [B:31:0x00d5, B:33:0x00e7, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v5 java.lang.String), (r4v12 java.lang.String) binds: [B:31:0x00d5, B:33:0x00e7, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x00e9: PHI (r8v3 sd6) = (r8v2 sd6), (r8v2 sd6), (r8v8 sd6) binds: [B:31:0x00d5, B:33:0x00e7, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x00fd A[PHI: r1 r2 r3 r8
      0x00fd: PHI (r1v12 java.lang.Object) = (r1v11 java.lang.Object), (r1v1 java.lang.Object) binds: [B:35:0x00fb, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r2v9 int) = (r2v8 int), (r2v14 int) binds: [B:35:0x00fb, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r3v8 boolean) = (r3v7 boolean), (r3v14 boolean) binds: [B:35:0x00fb, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x00fd: PHI (r8v4 sd6) = (r8v3 sd6), (r8v9 sd6) binds: [B:35:0x00fb, B:20:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0101 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object s(la3 la3Var, String str, boolean z) {
        sd6 sd6Var;
        boolean z2;
        sd6 sd6Var2;
        de6 de6Var;
        wh9 wh9Var;
        String str2;
        int i;
        wh9 wh9Var2;
        String str3;
        de6 de6Var2;
        boolean z3;
        n0a n0aVar;
        String str4;
        Integer num;
        String str5;
        if (la3Var instanceof sd6) {
            sd6Var = (sd6) la3Var;
            int i2 = sd6Var.C;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sd6Var.C = i2 - Integer.MIN_VALUE;
            } else {
                sd6Var = new sd6(this, la3Var);
            }
        } else {
            sd6Var = new sd6(this, la3Var);
        }
        sd6 sd6Var3 = sd6Var;
        Object objE = sd6Var3.A;
        int i3 = sd6Var3.C;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i3 == 0) {
            d26.N(objE);
            wh9 wh9Var3 = wh9.t;
            sd6Var3.v = str;
            de6 de6Var3 = de6.t;
            sd6Var3.w = de6Var3;
            sd6Var3.x = wh9Var3;
            z2 = z;
            sd6Var3.y = z2;
            sd6Var3.C = 1;
            sd6Var2 = sd6Var3;
            Object objJ = this.c.j(rmg.J, wh9Var3, str, "CALENDAR", sd6Var2);
            if (objJ != obj) {
                de6Var = de6Var3;
                objE = objJ;
                wh9Var = wh9Var3;
                str2 = str;
            }
            return obj;
        }
        if (i3 == 1) {
            z2 = sd6Var3.y;
            wh9 wh9Var4 = sd6Var3.x;
            de6 de6Var4 = sd6Var3.w;
            str2 = sd6Var3.v;
            d26.N(objE);
            wh9Var = wh9Var4;
            de6Var = de6Var4;
            sd6Var2 = sd6Var3;
        } else {
            if (i3 == 2) {
                i = sd6Var3.z;
                z3 = sd6Var3.y;
                wh9 wh9Var5 = sd6Var3.x;
                de6Var2 = sd6Var3.w;
                String str6 = sd6Var3.v;
                d26.N(objE);
                wh9Var2 = wh9Var5;
                str3 = str6;
                sd6Var2 = sd6Var3;
                bsh bshVar = this.l;
                bshVar.getClass();
                bshVar.a.l(krh.a);
                r(l9.q);
                if (i == 0) {
                    sd6Var2.v = str3;
                    sd6Var2.w = null;
                    sd6Var2.x = null;
                    sd6Var2.y = z3;
                    sd6Var2.z = i;
                    sd6Var2.C = 3;
                    if (q(de6Var2, wh9Var2, str3, sd6Var2) != obj) {
                        sd6Var2.v = null;
                        sd6Var2.w = null;
                        sd6Var2.x = null;
                        sd6Var2.y = z3;
                        sd6Var2.z = i;
                        sd6Var2.C = 4;
                        objE = this.d.e(str3, sd6Var2);
                        if (objE != obj) {
                        }
                    }
                } else {
                    sd6Var2.v = null;
                    sd6Var2.w = null;
                    sd6Var2.x = null;
                    sd6Var2.y = z3;
                    sd6Var2.z = i;
                    sd6Var2.C = 4;
                    objE = this.d.e(str3, sd6Var2);
                    if (objE != obj) {
                    }
                }
                return obj;
            }
            if (i3 == 3) {
                i = sd6Var3.z;
                z3 = sd6Var3.y;
                str3 = sd6Var3.v;
                d26.N(objE);
                sd6Var2 = sd6Var3;
                sd6Var2.v = null;
                sd6Var2.w = null;
                sd6Var2.x = null;
                sd6Var2.y = z3;
                sd6Var2.z = i;
                sd6Var2.C = 4;
                objE = this.d.e(str3, sd6Var2);
                if (objE != obj) {
                }
                return obj;
            }
            if (i3 != 4) {
                if (i3 == 5) {
                    d26.N(objE);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = sd6Var3.z;
            z3 = sd6Var3.y;
            d26.N(objE);
            sd6Var2 = sd6Var3;
        }
        n0aVar = (n0a) objE;
        if (z3 && n0aVar != null) {
            str4 = n0aVar.f;
            num = n0aVar.g;
            str5 = n0aVar.d;
            sd6Var2.v = null;
            sd6Var2.w = null;
            sd6Var2.x = null;
            sd6Var2.y = z3;
            sd6Var2.z = i;
            sd6Var2.C = 5;
            if (a(false, n0aVar, null, str4, num, str5, sd6Var2) == obj) {
                return obj;
            }
        }
        return woiVar;
        int iIntValue = ((Number) objE).intValue();
        sd6Var2.v = str2;
        sd6Var2.w = de6Var;
        sd6Var2.x = wh9Var;
        sd6Var2.y = z2;
        sd6Var2.z = iIntValue;
        sd6Var2.C = 2;
        if (this.b.a(de6Var, wh9Var, str2, -1, sd6Var2) != obj) {
            boolean z4 = z2;
            i = iIntValue;
            wh9Var2 = wh9Var;
            str3 = str2;
            de6Var2 = de6Var;
            z3 = z4;
            bsh bshVar2 = this.l;
            bshVar2.getClass();
            bshVar2.a.l(krh.a);
            r(l9.q);
            if (i == 0) {
                sd6Var2.v = str3;
                sd6Var2.w = null;
                sd6Var2.x = null;
                sd6Var2.y = z3;
                sd6Var2.z = i;
                sd6Var2.C = 3;
                if (q(de6Var2, wh9Var2, str3, sd6Var2) != obj) {
                    sd6Var2.v = null;
                    sd6Var2.w = null;
                    sd6Var2.x = null;
                    sd6Var2.y = z3;
                    sd6Var2.z = i;
                    sd6Var2.C = 4;
                    objE = this.d.e(str3, sd6Var2);
                    if (objE != obj) {
                        n0aVar = (n0a) objE;
                        if (z3) {
                            str4 = n0aVar.f;
                            num = n0aVar.g;
                            str5 = n0aVar.d;
                            sd6Var2.v = null;
                            sd6Var2.w = null;
                            sd6Var2.x = null;
                            sd6Var2.y = z3;
                            sd6Var2.z = i;
                            sd6Var2.C = 5;
                            if (a(false, n0aVar, null, str4, num, str5, sd6Var2) == obj) {
                            }
                        }
                        return woiVar;
                    }
                }
            } else {
                sd6Var2.v = null;
                sd6Var2.w = null;
                sd6Var2.x = null;
                sd6Var2.y = z3;
                sd6Var2.z = i;
                sd6Var2.C = 4;
                objE = this.d.e(str3, sd6Var2);
                if (objE != obj) {
                    n0aVar = (n0a) objE;
                    if (z3) {
                        str4 = n0aVar.f;
                        num = n0aVar.g;
                        str5 = n0aVar.d;
                        sd6Var2.v = null;
                        sd6Var2.w = null;
                        sd6Var2.x = null;
                        sd6Var2.y = z3;
                        sd6Var2.z = i;
                        sd6Var2.C = 5;
                        if (a(false, n0aVar, null, str4, num, str5, sd6Var2) == obj) {
                        }
                    }
                    return woiVar;
                }
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object t(int i, la3 la3Var, String str) {
        td6 td6Var;
        int i2;
        String str2;
        de6 de6Var;
        wh9 wh9Var;
        int iIntValue;
        String str3;
        int i3;
        if (la3Var instanceof td6) {
            td6Var = (td6) la3Var;
            int i4 = td6Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                td6Var.C = i4 - Integer.MIN_VALUE;
            } else {
                td6Var = new td6(this, la3Var);
            }
        } else {
            td6Var = new td6(this, la3Var);
        }
        td6 td6Var2 = td6Var;
        Object obj = td6Var2.A;
        int i5 = td6Var2.C;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i5 == 0) {
            d26.N(obj);
            wh9 wh9Var2 = wh9.v;
            td6Var2.v = str;
            de6 de6Var2 = de6.u;
            td6Var2.w = de6Var2;
            td6Var2.x = wh9Var2;
            td6Var2.y = i;
            td6Var2.C = 1;
            utg utgVar = this.c;
            Object objM0 = leg.M0(td6Var2, new otg(utgVar, rmg.J, str, i, null, (byte) 1), utgVar.a, false, true);
            if (objM0 != obj2) {
                i2 = i;
                str2 = str;
                de6Var = de6Var2;
                wh9Var = wh9Var2;
                obj = objM0;
            }
            return obj2;
        }
        if (i5 == 1) {
            int i6 = td6Var2.y;
            wh9 wh9Var3 = td6Var2.x;
            de6 de6Var3 = td6Var2.w;
            str2 = td6Var2.v;
            d26.N(obj);
            wh9Var = wh9Var3;
            de6Var = de6Var3;
            i2 = i6;
        } else {
            if (i5 != 2) {
                if (i5 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iIntValue = td6Var2.z;
            i3 = td6Var2.y;
            str3 = td6Var2.v;
            d26.N(obj);
        }
        bsh bshVar = this.l;
        bshVar.getClass();
        bshVar.a.l(krh.a);
        r(l9.q);
        if (iIntValue == 0) {
            td6Var2.v = null;
            td6Var2.w = null;
            td6Var2.x = null;
            td6Var2.y = i3;
            td6Var2.z = iIntValue;
            td6Var2.C = 3;
            if (p(i3, td6Var2, str3) == obj2) {
                return obj2;
            }
        }
        return woiVar;
        iIntValue = ((Number) obj).intValue();
        td6Var2.v = str2;
        td6Var2.w = null;
        td6Var2.x = null;
        td6Var2.y = i2;
        td6Var2.z = iIntValue;
        td6Var2.C = 2;
        if (this.b.a(de6Var, wh9Var, str2, i2, td6Var2) != obj2) {
            str3 = str2;
            i3 = i2;
            bsh bshVar2 = this.l;
            bshVar2.getClass();
            bshVar2.a.l(krh.a);
            r(l9.q);
            if (iIntValue == 0) {
                td6Var2.v = null;
                td6Var2.w = null;
                td6Var2.x = null;
                td6Var2.y = i3;
                td6Var2.z = iIntValue;
                td6Var2.C = 3;
                if (p(i3, td6Var2, str3) == obj2) {
                }
            }
            return woiVar;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object u(de6 de6Var, String str, la3 la3Var) {
        ud6 ud6Var;
        String str2;
        wh9 wh9Var;
        de6 de6Var2;
        int i;
        String str3;
        if (la3Var instanceof ud6) {
            ud6Var = (ud6) la3Var;
            int i2 = ud6Var.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ud6Var.B = i2 - Integer.MIN_VALUE;
            } else {
                ud6Var = new ud6(this, la3Var);
            }
        } else {
            ud6Var = new ud6(this, la3Var);
        }
        ud6 ud6Var2 = ud6Var;
        Object objJ = ud6Var2.z;
        int i3 = ud6Var2.B;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i3 == 0) {
            d26.N(objJ);
            wh9 wh9Var2 = wh9.u;
            ud6Var2.v = de6Var;
            ud6Var2.w = str;
            ud6Var2.x = wh9Var2;
            ud6Var2.B = 1;
            str2 = str;
            objJ = this.c.j(rmg.J, wh9Var2, str2, de6Var.name(), ud6Var2);
            if (objJ != obj) {
                wh9Var = wh9Var2;
            }
            return obj;
        }
        if (i3 == 1) {
            wh9 wh9Var3 = ud6Var2.x;
            String str4 = ud6Var2.w;
            de6 de6Var3 = ud6Var2.v;
            d26.N(objJ);
            str2 = str4;
            wh9Var = wh9Var3;
            de6Var = de6Var3;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    d26.N(objJ);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = ud6Var2.y;
            wh9Var = ud6Var2.x;
            str3 = ud6Var2.w;
            de6Var2 = ud6Var2.v;
            d26.N(objJ);
        }
        bsh bshVar = this.l;
        bshVar.getClass();
        bshVar.a.l(krh.a);
        r(l9.q);
        if (i == 0) {
            ud6Var2.v = null;
            ud6Var2.w = null;
            ud6Var2.x = null;
            ud6Var2.y = i;
            ud6Var2.B = 3;
            if (q(de6Var2, wh9Var, str3, ud6Var2) == obj) {
                return obj;
            }
        }
        return woiVar;
        int iIntValue = ((Number) objJ).intValue();
        ud6Var2.v = de6Var;
        ud6Var2.w = str2;
        ud6Var2.x = wh9Var;
        ud6Var2.y = iIntValue;
        ud6Var2.B = 2;
        if (this.b.a(de6Var, wh9Var, str2, -1, ud6Var2) != obj) {
            de6Var2 = de6Var;
            i = iIntValue;
            str3 = str2;
            bsh bshVar2 = this.l;
            bshVar2.getClass();
            bshVar2.a.l(krh.a);
            r(l9.q);
            if (i == 0) {
                ud6Var2.v = null;
                ud6Var2.w = null;
                ud6Var2.x = null;
                ud6Var2.y = i;
                ud6Var2.B = 3;
                if (q(de6Var2, wh9Var, str3, ud6Var2) == obj) {
                }
            }
            return woiVar;
        }
        return obj;
    }
}
