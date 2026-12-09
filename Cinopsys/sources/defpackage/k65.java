package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class k65 {
    public final /* synthetic */ vgl a;
    public final wv0 b;
    public final m45 c;
    public final mv9 d;
    public final ate e;
    public final jbb f;
    public final x9i g;
    public final utg h;
    public final bug i;
    public final gw0 j;
    public final ahd k;
    public final bsh l;
    public final h4d m;
    public final mua n;

    public k65(wv0 wv0Var, m45 m45Var, mv9 mv9Var, ate ateVar, jbb jbbVar, x9i x9iVar, utg utgVar, bug bugVar, gw0 gw0Var, ahd ahdVar, bsh bshVar, h4d h4dVar, mua muaVar) {
        wv0Var.getClass();
        m45Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        jbbVar.getClass();
        x9iVar.getClass();
        utgVar.getClass();
        bugVar.getClass();
        gw0Var.getClass();
        ahdVar.getClass();
        bshVar.getClass();
        h4dVar.getClass();
        muaVar.getClass();
        this.a = new vgl(m45Var);
        this.b = wv0Var;
        this.c = m45Var;
        this.d = mv9Var;
        this.e = ateVar;
        this.f = jbbVar;
        this.g = x9iVar;
        this.h = utgVar;
        this.i = bugVar;
        this.j = gw0Var;
        this.k = ahdVar;
        this.l = bshVar;
        this.m = h4dVar;
        this.n = muaVar;
    }

    public static /* synthetic */ Object c(k65 k65Var, String str, String str2, Integer num, Integer num2, String str3, Integer num3, Double d, String str4, la3 la3Var, int i) {
        if ((i & 32) != 0) {
            num3 = null;
        }
        if ((i & 64) != 0) {
            d = null;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        return k65Var.b(str, str2, num, num2, str3, num3, d, str4, (i & 256) != 0, la3Var);
    }

    public static /* synthetic */ Object f(k65 k65Var, String str, String str2, Integer num, String str3, Integer num2, Integer num3, String str4, Integer num4, Double d, la3 la3Var, int i) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            num2 = null;
        }
        if ((i & 128) != 0) {
            num4 = null;
        }
        if ((i & 256) != 0) {
            d = null;
        }
        return k65Var.e(str, str2, num, str3, num2, num3, str4, num4, d, (i & 512) != 0, la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
    
        if (r1.l(defpackage.rmg.U, r0, r11, r5, r6) == r7) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.wh9 r9, java.lang.String r10, defpackage.ash r11, defpackage.la3 r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof defpackage.x55
            if (r0 == 0) goto L14
            r0 = r12
            x55 r0 = (defpackage.x55) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.B = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            x55 r0 = new x55
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.z
            int r0 = r6.B
            r1 = 3
            r2 = 2
            r3 = 0
            r4 = 1
            jc3 r7 = defpackage.jc3.q
            if (r0 == 0) goto L55
            if (r0 == r4) goto L47
            if (r0 == r2) goto L39
            if (r0 != r1) goto L33
            ash r9 = r6.x
            defpackage.d26.N(r12)
            goto Lb1
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r3
        L39:
            java.lang.String r9 = r6.y
            ash r10 = r6.x
            java.lang.String r11 = r6.w
            wh9 r0 = r6.v
            defpackage.d26.N(r12)
            r5 = r9
            r9 = r10
            goto L90
        L47:
            java.lang.String r9 = r6.y
            ash r11 = r6.x
            java.lang.String r10 = r6.w
            wh9 r0 = r6.v
            defpackage.d26.N(r12)
            r12 = r9
            r9 = r0
            goto L77
        L55:
            defpackage.d26.N(r12)
            gu3 r12 = defpackage.gu3.a
            java.lang.String r12 = defpackage.gu3.B()
            n45 r0 = new n45
            r5 = 120(0x78, float:1.68E-43)
            r0.<init>(r10, r9, r12, r5)
            r6.v = r9
            r6.w = r10
            r6.x = r11
            r6.y = r12
            r6.B = r4
            m45 r5 = r8.c
            java.lang.Object r0 = r5.d(r0, r6)
            if (r0 == r7) goto Lb0
        L77:
            r6.v = r9
            r6.w = r10
            r6.x = r11
            r6.y = r12
            r6.B = r2
            utg r0 = r8.h
            rmg r2 = defpackage.rmg.V
            java.lang.Object r0 = r0.k(r2, r9, r10, r6)
            if (r0 == r7) goto Lb0
            r5 = r12
            r12 = r0
            r0 = r9
            r9 = r11
            r11 = r10
        L90:
            java.lang.Number r12 = (java.lang.Number) r12
            int r10 = r12.intValue()
            if (r10 > 0) goto L99
            r4 = 0
        L99:
            if (r4 != 0) goto Lb1
            r6.v = r3
            r6.w = r3
            r6.x = r9
            r6.y = r3
            r6.B = r1
            rmg r2 = defpackage.rmg.U
            r1 = r8
            r4 = r11
            r3 = r0
            java.lang.Object r8 = r1.l(r2, r3, r4, r5, r6)
            if (r8 != r7) goto Lb2
        Lb0:
            return r7
        Lb1:
            r1 = r8
        Lb2:
            bsh r8 = r1.l
            r8.a(r9)
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k65.a(wh9, java.lang.String, ash, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[PHI: r1 r2 r4 r7 r10 r11 r12 r13
      0x0059: PHI (r1v11 boolean) = (r1v9 boolean), (r1v14 boolean) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r2v19 java.lang.Object) = (r2v18 java.lang.Object), (r2v1 java.lang.Object) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r4v12 java.lang.String) = (r4v10 java.lang.String), (r4v14 java.lang.String) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r7v10 java.lang.String) = (r7v8 java.lang.String), (r7v12 java.lang.String) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r10v13 java.lang.Integer) = (r10v11 java.lang.Integer), (r10v15 java.lang.Integer) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r11v18 java.lang.Integer) = (r11v16 java.lang.Integer), (r11v20 java.lang.Integer) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r12v11 java.lang.String) = (r12v9 java.lang.String), (r12v15 java.lang.String) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r13v11 java.lang.String) = (r13v9 java.lang.String), (r13v12 java.lang.String) binds: [B:52:0x021b, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0106  */
    /* JADX WARN: Code duplicated, block: B:28:0x010b  */
    /* JADX WARN: Code duplicated, block: B:30:0x010f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0114  */
    /* JADX WARN: Code duplicated, block: B:33:0x0118  */
    /* JADX WARN: Code duplicated, block: B:34:0x011d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0121  */
    /* JADX WARN: Code duplicated, block: B:37:0x0126  */
    /* JADX WARN: Code duplicated, block: B:39:0x012a  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:43:0x016c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0177  */
    /* JADX WARN: Code duplicated, block: B:47:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f9 A[PHI: r1 r4 r7 r10 r11 r12 r13
      0x01f9: PHI (r1v9 boolean) = (r1v6 boolean), (r1v10 boolean) binds: [B:50:0x01f7, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x01f9: PHI (r4v10 java.lang.String) = (r4v7 java.lang.String), (r4v11 java.lang.String) binds: [B:50:0x01f7, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x01f9: PHI (r7v8 java.lang.String) = (r7v5 java.lang.String), (r7v9 java.lang.String) binds: [B:50:0x01f7, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x01f9: PHI (r10v11 java.lang.Integer) = (r10v8 java.lang.Integer), (r10v12 java.lang.Integer) binds: [B:50:0x01f7, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x01f9: PHI (r11v16 java.lang.Integer) = (r11v13 java.lang.Integer), (r11v17 java.lang.Integer) binds: [B:50:0x01f7, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x01f9: PHI (r12v9 java.lang.String) = (r12v6 java.lang.String), (r12v10 java.lang.String) binds: [B:50:0x01f7, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x01f9: PHI (r13v9 java.lang.String) = (r13v6 java.lang.String), (r13v10 java.lang.String) binds: [B:50:0x01f7, B:17:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x0227  */
    /* JADX WARN: Code duplicated, block: B:57:0x0229  */
    /* JADX WARN: Code duplicated, block: B:59:0x022c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0264 A[PHI: r2 r4 r6 r7 r10 r11
      0x0264: PHI (r2v26 boolean) = (r2v23 boolean), (r2v27 boolean) binds: [B:58:0x022a, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0264: PHI (r4v16 boolean) = (r4v13 boolean), (r4v17 boolean) binds: [B:58:0x022a, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0264: PHI (r6v18 java.lang.String) = (r6v14 java.lang.String), (r6v19 java.lang.String) binds: [B:58:0x022a, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0264: PHI (r7v14 java.lang.Integer) = (r7v11 java.lang.Integer), (r7v15 java.lang.Integer) binds: [B:58:0x022a, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0264: PHI (r10v18 java.lang.Integer) = (r10v14 java.lang.Integer), (r10v19 java.lang.Integer) binds: [B:58:0x022a, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x0264: PHI (r11v23 java.lang.String) = (r11v19 java.lang.String), (r11v24 java.lang.String) binds: [B:58:0x022a, B:14:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0274 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x02c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(String str, String str2, Integer num, Integer num2, String str3, Integer num3, Double d, String str4, boolean z, la3 la3Var) {
        y55 y55Var;
        String str5;
        String str6;
        boolean z2;
        Integer num4;
        String str7;
        String str8;
        Integer num5;
        Integer num6;
        Double d2;
        String str9;
        n0a n0aVar;
        Integer num7;
        String str10;
        String str11;
        Integer num8;
        String str12;
        Integer num9;
        Integer num10;
        String str13;
        Integer num11;
        Double d3;
        String str14;
        n45 n45Var;
        String str15;
        boolean z3;
        String str16;
        Integer num12;
        Integer num13;
        String str17;
        boolean z4;
        wh9 wh9Var;
        k65 k65Var;
        String str18;
        Integer num14;
        String str19;
        ym9 ym9Var;
        if (la3Var instanceof y55) {
            y55Var = (y55) la3Var;
            int i = y55Var.I;
            if ((i & Integer.MIN_VALUE) != 0) {
                y55Var.I = i - Integer.MIN_VALUE;
            } else {
                y55Var = new y55(this, la3Var);
            }
        } else {
            y55Var = new y55(this, la3Var);
        }
        Object objI = y55Var.G;
        int i2 = y55Var.I;
        woi woiVar = woi.a;
        mv9 mv9Var = this.d;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objI);
                gu3 gu3Var = gu3.a;
                String strB = gu3.B();
                y55Var.v = str;
                y55Var.w = str2;
                y55Var.x = num;
                y55Var.y = num2;
                str5 = str3;
                y55Var.z = str5;
                y55Var.A = num3;
                y55Var.B = d;
                y55Var.C = str4;
                y55Var.D = strB;
                y55Var.E = z;
                y55Var.I = 1;
                Object objE = mv9Var.e(str, y55Var);
                if (objE != jc3Var) {
                    str6 = str;
                    z2 = z;
                    num4 = num2;
                    str7 = str2;
                    str8 = strB;
                    objI = objE;
                    num5 = num;
                    num6 = num3;
                    d2 = d;
                    str9 = str4;
                    n0aVar = (n0a) objI;
                    if (n0aVar != null) {
                        if (num4 == null) {
                            num10 = n0aVar.c;
                        } else {
                            num10 = num4;
                        }
                        if (str5 == null) {
                            str13 = n0aVar.d;
                        } else {
                            str13 = str5;
                        }
                        if (num6 == null) {
                            num11 = n0aVar.o;
                        } else {
                            num11 = num6;
                        }
                        if (d2 == null) {
                            d3 = n0aVar.p;
                        } else {
                            d3 = d2;
                        }
                        if (str9 == null) {
                            str14 = n0aVar.q;
                        } else {
                            str14 = str9;
                        }
                        n0a n0aVarA = n0a.a(n0aVar, num10, str13, null, null, null, null, null, null, 0L, num11, d3, str14, 0, false, false, 1982451);
                        y55Var.v = str6;
                        y55Var.w = str7;
                        y55Var.x = num5;
                        y55Var.y = num4;
                        y55Var.z = str5;
                        y55Var.A = null;
                        y55Var.B = null;
                        y55Var.C = null;
                        y55Var.D = str8;
                        y55Var.E = z2;
                        y55Var.I = 2;
                        objI = mv9Var.I(n0aVarA, y55Var);
                        if (objI != jc3Var) {
                            str10 = str6;
                            str11 = str7;
                            str12 = str5;
                            num9 = num4;
                            num8 = num5;
                            ((Number) objI).longValue();
                            n45Var = new n45(str10, wh9.t, str8, 120);
                            y55Var.v = str10;
                            y55Var.w = str11;
                            y55Var.x = num8;
                            y55Var.y = num9;
                            y55Var.z = str12;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = str8;
                            y55Var.E = z2;
                            y55Var.I = 4;
                            if (this.c.d(n45Var, y55Var) != jc3Var) {
                                wh9 wh9Var2 = wh9.t;
                                y55Var.v = str10;
                                y55Var.w = str11;
                                y55Var.x = num8;
                                y55Var.y = num9;
                                y55Var.z = str12;
                                y55Var.A = null;
                                y55Var.B = null;
                                y55Var.C = null;
                                y55Var.D = str8;
                                y55Var.E = z2;
                                y55Var.I = 5;
                                objI = this.h.k(rmg.V, wh9Var2, str10, y55Var);
                                if (objI != jc3Var) {
                                    str15 = str8;
                                    z3 = z2;
                                    str16 = str12;
                                    num12 = num9;
                                    num13 = num8;
                                    str17 = str11;
                                    if (((Number) objI).intValue() > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        k65Var = this;
                                    } else {
                                        wh9Var = wh9.t;
                                        y55Var.v = null;
                                        y55Var.w = str17;
                                        y55Var.x = num13;
                                        y55Var.y = num12;
                                        y55Var.z = str16;
                                        y55Var.A = null;
                                        y55Var.B = null;
                                        y55Var.C = null;
                                        y55Var.D = null;
                                        y55Var.E = z3;
                                        y55Var.F = z4;
                                        y55Var.I = 6;
                                        k65Var = this;
                                        if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                                        }
                                    }
                                    str18 = str16;
                                    num14 = num13;
                                    str19 = str17;
                                    bsh bshVar = k65Var.l;
                                    bshVar.getClass();
                                    bshVar.a.l(nrh.a);
                                    if (z3 && num12 != null) {
                                        ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                                        y55Var.v = null;
                                        y55Var.w = null;
                                        y55Var.x = null;
                                        y55Var.y = null;
                                        y55Var.z = null;
                                        y55Var.A = null;
                                        y55Var.B = null;
                                        y55Var.C = null;
                                        y55Var.D = null;
                                        y55Var.E = z3;
                                        y55Var.F = z4;
                                        y55Var.I = 7;
                                        if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                                        }
                                    }
                                    return woiVar;
                                }
                            }
                        }
                    } else {
                        String str20 = str6;
                        String str21 = str7;
                        num7 = num4;
                        Integer num15 = num5;
                        n0a n0aVar2 = new n0a(str20, num7, str5, (String) null, str21, num15, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, num6, d2, str9, (Long) null, 0, false, false, 1982353);
                        str10 = str20;
                        str11 = str21;
                        num8 = num15;
                        y55Var.v = str10;
                        y55Var.w = str11;
                        y55Var.x = num8;
                        y55Var.y = num7;
                        y55Var.z = str5;
                        y55Var.A = null;
                        y55Var.B = null;
                        y55Var.C = null;
                        y55Var.D = str8;
                        y55Var.E = z2;
                        y55Var.I = 3;
                        objI = mv9Var.I(n0aVar2, y55Var);
                        if (objI != jc3Var) {
                            str12 = str5;
                            num9 = num7;
                            ((Number) objI).longValue();
                            n45Var = new n45(str10, wh9.t, str8, 120);
                            y55Var.v = str10;
                            y55Var.w = str11;
                            y55Var.x = num8;
                            y55Var.y = num9;
                            y55Var.z = str12;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = str8;
                            y55Var.E = z2;
                            y55Var.I = 4;
                            if (this.c.d(n45Var, y55Var) != jc3Var) {
                                wh9 wh9Var3 = wh9.t;
                                y55Var.v = str10;
                                y55Var.w = str11;
                                y55Var.x = num8;
                                y55Var.y = num9;
                                y55Var.z = str12;
                                y55Var.A = null;
                                y55Var.B = null;
                                y55Var.C = null;
                                y55Var.D = str8;
                                y55Var.E = z2;
                                y55Var.I = 5;
                                objI = this.h.k(rmg.V, wh9Var3, str10, y55Var);
                                if (objI != jc3Var) {
                                    str15 = str8;
                                    z3 = z2;
                                    str16 = str12;
                                    num12 = num9;
                                    num13 = num8;
                                    str17 = str11;
                                    if (((Number) objI).intValue() > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4) {
                                        wh9Var = wh9.t;
                                        y55Var.v = null;
                                        y55Var.w = str17;
                                        y55Var.x = num13;
                                        y55Var.y = num12;
                                        y55Var.z = str16;
                                        y55Var.A = null;
                                        y55Var.B = null;
                                        y55Var.C = null;
                                        y55Var.D = null;
                                        y55Var.E = z3;
                                        y55Var.F = z4;
                                        y55Var.I = 6;
                                        k65Var = this;
                                        if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                                        }
                                    } else {
                                        k65Var = this;
                                    }
                                    str18 = str16;
                                    num14 = num13;
                                    str19 = str17;
                                    bsh bshVar2 = k65Var.l;
                                    bshVar2.getClass();
                                    bshVar2.a.l(nrh.a);
                                    if (z3) {
                                        ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                                        y55Var.v = null;
                                        y55Var.w = null;
                                        y55Var.x = null;
                                        y55Var.y = null;
                                        y55Var.z = null;
                                        y55Var.A = null;
                                        y55Var.B = null;
                                        y55Var.C = null;
                                        y55Var.D = null;
                                        y55Var.E = z3;
                                        y55Var.F = z4;
                                        y55Var.I = 7;
                                        if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                                        }
                                    }
                                    return woiVar;
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                z2 = y55Var.E;
                str8 = y55Var.D;
                String str22 = y55Var.C;
                Double d4 = y55Var.B;
                Integer num16 = y55Var.A;
                String str23 = y55Var.z;
                num4 = y55Var.y;
                num5 = y55Var.x;
                str7 = y55Var.w;
                str6 = y55Var.v;
                d26.N(objI);
                str9 = str22;
                d2 = d4;
                num6 = num16;
                str5 = str23;
                n0aVar = (n0a) objI;
                if (n0aVar != null) {
                    if (num4 == null) {
                        num10 = n0aVar.c;
                    } else {
                        num10 = num4;
                    }
                    if (str5 == null) {
                        str13 = n0aVar.d;
                    } else {
                        str13 = str5;
                    }
                    if (num6 == null) {
                        num11 = n0aVar.o;
                    } else {
                        num11 = num6;
                    }
                    if (d2 == null) {
                        d3 = n0aVar.p;
                    } else {
                        d3 = d2;
                    }
                    if (str9 == null) {
                        str14 = n0aVar.q;
                    } else {
                        str14 = str9;
                    }
                    n0a n0aVarA2 = n0a.a(n0aVar, num10, str13, null, null, null, null, null, null, 0L, num11, d3, str14, 0, false, false, 1982451);
                    y55Var.v = str6;
                    y55Var.w = str7;
                    y55Var.x = num5;
                    y55Var.y = num4;
                    y55Var.z = str5;
                    y55Var.A = null;
                    y55Var.B = null;
                    y55Var.C = null;
                    y55Var.D = str8;
                    y55Var.E = z2;
                    y55Var.I = 2;
                    objI = mv9Var.I(n0aVarA2, y55Var);
                    if (objI != jc3Var) {
                        str10 = str6;
                        str11 = str7;
                        str12 = str5;
                        num9 = num4;
                        num8 = num5;
                        ((Number) objI).longValue();
                        n45Var = new n45(str10, wh9.t, str8, 120);
                        y55Var.v = str10;
                        y55Var.w = str11;
                        y55Var.x = num8;
                        y55Var.y = num9;
                        y55Var.z = str12;
                        y55Var.A = null;
                        y55Var.B = null;
                        y55Var.C = null;
                        y55Var.D = str8;
                        y55Var.E = z2;
                        y55Var.I = 4;
                        if (this.c.d(n45Var, y55Var) != jc3Var) {
                            wh9 wh9Var4 = wh9.t;
                            y55Var.v = str10;
                            y55Var.w = str11;
                            y55Var.x = num8;
                            y55Var.y = num9;
                            y55Var.z = str12;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = str8;
                            y55Var.E = z2;
                            y55Var.I = 5;
                            objI = this.h.k(rmg.V, wh9Var4, str10, y55Var);
                            if (objI != jc3Var) {
                                str15 = str8;
                                z3 = z2;
                                str16 = str12;
                                num12 = num9;
                                num13 = num8;
                                str17 = str11;
                                if (((Number) objI).intValue() > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    wh9Var = wh9.t;
                                    y55Var.v = null;
                                    y55Var.w = str17;
                                    y55Var.x = num13;
                                    y55Var.y = num12;
                                    y55Var.z = str16;
                                    y55Var.A = null;
                                    y55Var.B = null;
                                    y55Var.C = null;
                                    y55Var.D = null;
                                    y55Var.E = z3;
                                    y55Var.F = z4;
                                    y55Var.I = 6;
                                    k65Var = this;
                                    if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                                    }
                                } else {
                                    k65Var = this;
                                }
                                str18 = str16;
                                num14 = num13;
                                str19 = str17;
                                bsh bshVar3 = k65Var.l;
                                bshVar3.getClass();
                                bshVar3.a.l(nrh.a);
                                if (z3) {
                                    ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                                    y55Var.v = null;
                                    y55Var.w = null;
                                    y55Var.x = null;
                                    y55Var.y = null;
                                    y55Var.z = null;
                                    y55Var.A = null;
                                    y55Var.B = null;
                                    y55Var.C = null;
                                    y55Var.D = null;
                                    y55Var.E = z3;
                                    y55Var.F = z4;
                                    y55Var.I = 7;
                                    if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                } else {
                    String str24 = str6;
                    String str25 = str7;
                    num7 = num4;
                    Integer num17 = num5;
                    n0a n0aVar3 = new n0a(str24, num7, str5, (String) null, str25, num17, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, num6, d2, str9, (Long) null, 0, false, false, 1982353);
                    str10 = str24;
                    str11 = str25;
                    num8 = num17;
                    y55Var.v = str10;
                    y55Var.w = str11;
                    y55Var.x = num8;
                    y55Var.y = num7;
                    y55Var.z = str5;
                    y55Var.A = null;
                    y55Var.B = null;
                    y55Var.C = null;
                    y55Var.D = str8;
                    y55Var.E = z2;
                    y55Var.I = 3;
                    objI = mv9Var.I(n0aVar3, y55Var);
                    if (objI != jc3Var) {
                        str12 = str5;
                        num9 = num7;
                        ((Number) objI).longValue();
                        n45Var = new n45(str10, wh9.t, str8, 120);
                        y55Var.v = str10;
                        y55Var.w = str11;
                        y55Var.x = num8;
                        y55Var.y = num9;
                        y55Var.z = str12;
                        y55Var.A = null;
                        y55Var.B = null;
                        y55Var.C = null;
                        y55Var.D = str8;
                        y55Var.E = z2;
                        y55Var.I = 4;
                        if (this.c.d(n45Var, y55Var) != jc3Var) {
                            wh9 wh9Var5 = wh9.t;
                            y55Var.v = str10;
                            y55Var.w = str11;
                            y55Var.x = num8;
                            y55Var.y = num9;
                            y55Var.z = str12;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = str8;
                            y55Var.E = z2;
                            y55Var.I = 5;
                            objI = this.h.k(rmg.V, wh9Var5, str10, y55Var);
                            if (objI != jc3Var) {
                                str15 = str8;
                                z3 = z2;
                                str16 = str12;
                                num12 = num9;
                                num13 = num8;
                                str17 = str11;
                                if (((Number) objI).intValue() > 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (z4) {
                                    wh9Var = wh9.t;
                                    y55Var.v = null;
                                    y55Var.w = str17;
                                    y55Var.x = num13;
                                    y55Var.y = num12;
                                    y55Var.z = str16;
                                    y55Var.A = null;
                                    y55Var.B = null;
                                    y55Var.C = null;
                                    y55Var.D = null;
                                    y55Var.E = z3;
                                    y55Var.F = z4;
                                    y55Var.I = 6;
                                    k65Var = this;
                                    if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                                    }
                                } else {
                                    k65Var = this;
                                }
                                str18 = str16;
                                num14 = num13;
                                str19 = str17;
                                bsh bshVar4 = k65Var.l;
                                bshVar4.getClass();
                                bshVar4.a.l(nrh.a);
                                if (z3) {
                                    ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                                    y55Var.v = null;
                                    y55Var.w = null;
                                    y55Var.x = null;
                                    y55Var.y = null;
                                    y55Var.z = null;
                                    y55Var.A = null;
                                    y55Var.B = null;
                                    y55Var.C = null;
                                    y55Var.D = null;
                                    y55Var.E = z3;
                                    y55Var.F = z4;
                                    y55Var.I = 7;
                                    if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                z2 = y55Var.E;
                str8 = y55Var.D;
                str12 = y55Var.z;
                num9 = y55Var.y;
                num8 = y55Var.x;
                str11 = y55Var.w;
                str10 = y55Var.v;
                d26.N(objI);
                ((Number) objI).longValue();
                n45Var = new n45(str10, wh9.t, str8, 120);
                y55Var.v = str10;
                y55Var.w = str11;
                y55Var.x = num8;
                y55Var.y = num9;
                y55Var.z = str12;
                y55Var.A = null;
                y55Var.B = null;
                y55Var.C = null;
                y55Var.D = str8;
                y55Var.E = z2;
                y55Var.I = 4;
                if (this.c.d(n45Var, y55Var) != jc3Var) {
                    wh9 wh9Var6 = wh9.t;
                    y55Var.v = str10;
                    y55Var.w = str11;
                    y55Var.x = num8;
                    y55Var.y = num9;
                    y55Var.z = str12;
                    y55Var.A = null;
                    y55Var.B = null;
                    y55Var.C = null;
                    y55Var.D = str8;
                    y55Var.E = z2;
                    y55Var.I = 5;
                    objI = this.h.k(rmg.V, wh9Var6, str10, y55Var);
                    if (objI != jc3Var) {
                        str15 = str8;
                        z3 = z2;
                        str16 = str12;
                        num12 = num9;
                        num13 = num8;
                        str17 = str11;
                        if (((Number) objI).intValue() > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            wh9Var = wh9.t;
                            y55Var.v = null;
                            y55Var.w = str17;
                            y55Var.x = num13;
                            y55Var.y = num12;
                            y55Var.z = str16;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = null;
                            y55Var.E = z3;
                            y55Var.F = z4;
                            y55Var.I = 6;
                            k65Var = this;
                            if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                            }
                        } else {
                            k65Var = this;
                        }
                        str18 = str16;
                        num14 = num13;
                        str19 = str17;
                        bsh bshVar5 = k65Var.l;
                        bshVar5.getClass();
                        bshVar5.a.l(nrh.a);
                        if (z3) {
                            ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                            y55Var.v = null;
                            y55Var.w = null;
                            y55Var.x = null;
                            y55Var.y = null;
                            y55Var.z = null;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = null;
                            y55Var.E = z3;
                            y55Var.F = z4;
                            y55Var.I = 7;
                            if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 3:
                z2 = y55Var.E;
                str8 = y55Var.D;
                str12 = y55Var.z;
                num9 = y55Var.y;
                num8 = y55Var.x;
                str11 = y55Var.w;
                str10 = y55Var.v;
                d26.N(objI);
                ((Number) objI).longValue();
                n45Var = new n45(str10, wh9.t, str8, 120);
                y55Var.v = str10;
                y55Var.w = str11;
                y55Var.x = num8;
                y55Var.y = num9;
                y55Var.z = str12;
                y55Var.A = null;
                y55Var.B = null;
                y55Var.C = null;
                y55Var.D = str8;
                y55Var.E = z2;
                y55Var.I = 4;
                if (this.c.d(n45Var, y55Var) != jc3Var) {
                    wh9 wh9Var7 = wh9.t;
                    y55Var.v = str10;
                    y55Var.w = str11;
                    y55Var.x = num8;
                    y55Var.y = num9;
                    y55Var.z = str12;
                    y55Var.A = null;
                    y55Var.B = null;
                    y55Var.C = null;
                    y55Var.D = str8;
                    y55Var.E = z2;
                    y55Var.I = 5;
                    objI = this.h.k(rmg.V, wh9Var7, str10, y55Var);
                    if (objI != jc3Var) {
                        str15 = str8;
                        z3 = z2;
                        str16 = str12;
                        num12 = num9;
                        num13 = num8;
                        str17 = str11;
                        if (((Number) objI).intValue() > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            wh9Var = wh9.t;
                            y55Var.v = null;
                            y55Var.w = str17;
                            y55Var.x = num13;
                            y55Var.y = num12;
                            y55Var.z = str16;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = null;
                            y55Var.E = z3;
                            y55Var.F = z4;
                            y55Var.I = 6;
                            k65Var = this;
                            if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                            }
                        } else {
                            k65Var = this;
                        }
                        str18 = str16;
                        num14 = num13;
                        str19 = str17;
                        bsh bshVar6 = k65Var.l;
                        bshVar6.getClass();
                        bshVar6.a.l(nrh.a);
                        if (z3) {
                            ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                            y55Var.v = null;
                            y55Var.w = null;
                            y55Var.x = null;
                            y55Var.y = null;
                            y55Var.z = null;
                            y55Var.A = null;
                            y55Var.B = null;
                            y55Var.C = null;
                            y55Var.D = null;
                            y55Var.E = z3;
                            y55Var.F = z4;
                            y55Var.I = 7;
                            if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 4:
                z2 = y55Var.E;
                str8 = y55Var.D;
                str12 = y55Var.z;
                num9 = y55Var.y;
                num8 = y55Var.x;
                str11 = y55Var.w;
                str10 = y55Var.v;
                d26.N(objI);
                wh9 wh9Var8 = wh9.t;
                y55Var.v = str10;
                y55Var.w = str11;
                y55Var.x = num8;
                y55Var.y = num9;
                y55Var.z = str12;
                y55Var.A = null;
                y55Var.B = null;
                y55Var.C = null;
                y55Var.D = str8;
                y55Var.E = z2;
                y55Var.I = 5;
                objI = this.h.k(rmg.V, wh9Var8, str10, y55Var);
                if (objI != jc3Var) {
                    str15 = str8;
                    z3 = z2;
                    str16 = str12;
                    num12 = num9;
                    num13 = num8;
                    str17 = str11;
                    if (((Number) objI).intValue() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        wh9Var = wh9.t;
                        y55Var.v = null;
                        y55Var.w = str17;
                        y55Var.x = num13;
                        y55Var.y = num12;
                        y55Var.z = str16;
                        y55Var.A = null;
                        y55Var.B = null;
                        y55Var.C = null;
                        y55Var.D = null;
                        y55Var.E = z3;
                        y55Var.F = z4;
                        y55Var.I = 6;
                        k65Var = this;
                        if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                        }
                    } else {
                        k65Var = this;
                    }
                    str18 = str16;
                    num14 = num13;
                    str19 = str17;
                    bsh bshVar7 = k65Var.l;
                    bshVar7.getClass();
                    bshVar7.a.l(nrh.a);
                    if (z3) {
                        ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                        y55Var.v = null;
                        y55Var.w = null;
                        y55Var.x = null;
                        y55Var.y = null;
                        y55Var.z = null;
                        y55Var.A = null;
                        y55Var.B = null;
                        y55Var.C = null;
                        y55Var.D = null;
                        y55Var.E = z3;
                        y55Var.F = z4;
                        y55Var.I = 7;
                        if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 5:
                z2 = y55Var.E;
                str8 = y55Var.D;
                str12 = y55Var.z;
                num9 = y55Var.y;
                num8 = y55Var.x;
                str11 = y55Var.w;
                str10 = y55Var.v;
                d26.N(objI);
                str15 = str8;
                z3 = z2;
                str16 = str12;
                num12 = num9;
                num13 = num8;
                str17 = str11;
                if (((Number) objI).intValue() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    wh9Var = wh9.t;
                    y55Var.v = null;
                    y55Var.w = str17;
                    y55Var.x = num13;
                    y55Var.y = num12;
                    y55Var.z = str16;
                    y55Var.A = null;
                    y55Var.B = null;
                    y55Var.C = null;
                    y55Var.D = null;
                    y55Var.E = z3;
                    y55Var.F = z4;
                    y55Var.I = 6;
                    k65Var = this;
                    if (l(rmg.U, wh9Var, str10, str15, y55Var) != jc3Var) {
                    }
                    return jc3Var;
                }
                k65Var = this;
                str18 = str16;
                num14 = num13;
                str19 = str17;
                bsh bshVar8 = k65Var.l;
                bshVar8.getClass();
                bshVar8.a.l(nrh.a);
                if (z3) {
                    ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                    y55Var.v = null;
                    y55Var.w = null;
                    y55Var.x = null;
                    y55Var.y = null;
                    y55Var.z = null;
                    y55Var.A = null;
                    y55Var.B = null;
                    y55Var.C = null;
                    y55Var.D = null;
                    y55Var.E = z3;
                    y55Var.F = z4;
                    y55Var.I = 7;
                    if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 6:
                boolean z5 = y55Var.F;
                z3 = y55Var.E;
                str16 = y55Var.z;
                num12 = y55Var.y;
                num13 = y55Var.x;
                str17 = y55Var.w;
                d26.N(objI);
                z4 = z5;
                k65Var = this;
                str18 = str16;
                num14 = num13;
                str19 = str17;
                bsh bshVar9 = k65Var.l;
                bshVar9.getClass();
                bshVar9.a.l(nrh.a);
                if (z3) {
                    ym9Var = new ym9(bn9.z, k65Var.b, true, num12.intValue(), str19, num14, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388480);
                    y55Var.v = null;
                    y55Var.w = null;
                    y55Var.x = null;
                    y55Var.y = null;
                    y55Var.z = null;
                    y55Var.A = null;
                    y55Var.B = null;
                    y55Var.C = null;
                    y55Var.D = null;
                    y55Var.E = z3;
                    y55Var.F = z4;
                    y55Var.I = 7;
                    if (k65Var.n.a(ym9Var, y55Var) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 7:
                d26.N(objI);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (r0.a(r9, r2) != r8) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.la3 r20, java.lang.Integer r21, java.lang.String r22, java.lang.String r23, java.lang.String r24) throws java.lang.Throwable {
        /*
            r19 = this;
            r1 = r19
            r0 = r20
            boolean r2 = r0 instanceof defpackage.z55
            if (r2 == 0) goto L17
            r2 = r0
            z55 r2 = (defpackage.z55) r2
            int r3 = r2.y
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.y = r3
            goto L1c
        L17:
            z55 r2 = new z55
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.w
            int r3 = r2.y
            woi r4 = defpackage.woi.a
            r5 = 2
            r6 = 1
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r3 == 0) goto L41
            if (r3 == r6) goto L37
            if (r3 != r5) goto L31
            defpackage.d26.N(r0)
            return r4
        L31:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r7
        L37:
            java.lang.String r3 = r2.v
            defpackage.d26.N(r0)     // Catch: java.lang.Throwable -> L3e
            r10 = r3
            goto L65
        L3e:
            r0 = move-exception
            r10 = r3
            goto L6c
        L41:
            defpackage.d26.N(r0)
            jbb r0 = r1.f     // Catch: java.lang.Throwable -> L69
            jgb r9 = new jgb     // Catch: java.lang.Throwable -> L69
            r17 = 0
            r18 = 409(0x199, float:5.73E-43)
            r12 = 0
            r13 = 0
            r16 = 0
            r11 = r21
            r10 = r22
            r14 = r23
            r15 = r24
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L67
            r2.v = r10     // Catch: java.lang.Throwable -> L67
            r2.y = r6     // Catch: java.lang.Throwable -> L67
            java.lang.Object r0 = r0.a(r9, r2)     // Catch: java.lang.Throwable -> L67
            if (r0 == r8) goto L8a
        L65:
            r3 = r4
            goto L71
        L67:
            r0 = move-exception
            goto L6c
        L69:
            r0 = move-exception
            r10 = r22
        L6c:
            acd r3 = new acd
            r3.<init>(r0)
        L71:
            java.lang.Throwable r0 = defpackage.dcd.a(r3)
            if (r0 == 0) goto L7c
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L7c
            throw r0
        L7c:
            wh9 r0 = defpackage.wh9.z
            r2.v = r7
            r2.y = r5
            rrh r3 = defpackage.rrh.a
            java.lang.Object r0 = r1.a(r0, r10, r3, r2)
            if (r0 != r8) goto L8b
        L8a:
            return r8
        L8b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k65.d(la3, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:32:0x0225 A[PHI: r1 r2 r4 r7 r11 r12 r13 r14 r15 r16
      0x0225: PHI (r1v15 boolean) = (r1v13 boolean), (r1v17 boolean) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r2v14 k65) = (r2v13 k65), (r2v15 k65) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r4v9 cze) = (r4v7 cze), (r4v11 cze) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r7v5 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r11v10 java.lang.String) = (r11v8 java.lang.String), (r11v11 java.lang.String) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r12v8 java.lang.Integer) = (r12v6 java.lang.Integer), (r12v9 java.lang.Integer) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r13v9 java.lang.Integer) = (r13v7 java.lang.Integer), (r13v10 java.lang.Integer) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r14v8 java.lang.String) = (r14v6 java.lang.String), (r14v9 java.lang.String) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r15v10 java.lang.String) = (r15v8 java.lang.String), (r15v11 java.lang.String) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0225: PHI (r16v6 woi) = (r16v4 woi), (r16v7 woi) binds: [B:31:0x0223, B:16:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x024d  */
    /* JADX WARN: Code duplicated, block: B:37:0x025a  */
    /* JADX WARN: Code duplicated, block: B:38:0x025c  */
    /* JADX WARN: Code duplicated, block: B:40:0x025f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0297  */
    /* JADX WARN: Code duplicated, block: B:45:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:48:0x02b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(String str, String str2, Integer num, String str3, Integer num2, Integer num3, String str4, Integer num4, Double d, boolean z, la3 la3Var) {
        a65 a65Var;
        String strB;
        Integer num5;
        boolean z2;
        String str5;
        Integer num6;
        String str6;
        Integer num7;
        String str7;
        Integer num8;
        Double d2;
        String str8;
        cze czeVar;
        String str9;
        String str10;
        Integer num9;
        String str11;
        Integer num10;
        Integer num11;
        Double d3;
        Integer num12;
        List listN;
        String str12;
        Integer num13;
        String str13;
        cze czeVar2;
        String str14;
        boolean z3;
        Integer num14;
        Integer num15;
        String str15;
        String str16;
        String str17;
        n45 n45Var;
        k65 k65Var;
        Object objK;
        boolean z4;
        cze czeVar3;
        boolean z5;
        a65 a65Var2;
        k65 k65Var2;
        Object objL;
        cze czeVar4;
        boolean z6;
        String str18;
        Integer num16;
        String str19;
        ym9 ym9Var;
        boolean z7;
        String str20 = str;
        if (la3Var instanceof a65) {
            a65Var = (a65) la3Var;
            int i = a65Var.K;
            if ((i & Integer.MIN_VALUE) != 0) {
                a65Var.K = i - Integer.MIN_VALUE;
            } else {
                a65Var = new a65(this, la3Var);
            }
        } else {
            a65Var = new a65(this, la3Var);
        }
        Object objK2 = a65Var.I;
        int i2 = a65Var.K;
        woi woiVar = woi.a;
        ate ateVar = this.e;
        jc3 jc3Var = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objK2);
                gu3 gu3Var = gu3.a;
                strB = gu3.B();
                a65Var.v = str20;
                a65Var.w = str2;
                a65Var.x = num;
                a65Var.y = str3;
                a65Var.z = num2;
                num5 = num3;
                a65Var.A = num5;
                a65Var.B = str4;
                a65Var.C = num4;
                a65Var.D = d;
                a65Var.E = strB;
                z2 = z;
                a65Var.G = z2;
                a65Var.K = 1;
                objK2 = ateVar.k(str20, a65Var);
                if (objK2 != jc3Var) {
                    str5 = str2;
                    num6 = num;
                    str6 = str3;
                    num7 = num2;
                    str7 = str4;
                    num8 = num4;
                    d2 = d;
                    str8 = str20;
                    Integer num17 = num5;
                    czeVar = (cze) objK2;
                    str9 = str7;
                    str10 = str5;
                    num9 = num6;
                    str11 = str6;
                    num10 = num7;
                    num11 = num8;
                    d3 = d2;
                    num12 = num17;
                    listN = bn1.N(new cze(str8, num17, str7, null, null, str5, num6, str6, false, false, null, null, num7, null, 0, null, null, null, null, 0L, null, num8, d2, 0, null, null, null, false, -201458511, 3));
                    a65Var.v = str8;
                    a65Var.w = str10;
                    a65Var.x = num9;
                    a65Var.y = str11;
                    a65Var.z = num10;
                    a65Var.A = num12;
                    a65Var.B = str9;
                    a65Var.C = num11;
                    a65Var.D = d3;
                    a65Var.E = strB;
                    a65Var.F = czeVar;
                    a65Var.G = z2;
                    a65Var.K = 2;
                    if (ateVar.u(listN, a65Var) != jc3Var) {
                        str12 = str8;
                        num13 = num11;
                        str13 = strB;
                        czeVar2 = czeVar;
                        a65Var.v = str12;
                        a65Var.w = str10;
                        a65Var.x = num9;
                        a65Var.y = null;
                        a65Var.z = null;
                        a65Var.A = num12;
                        a65Var.B = str9;
                        a65Var.C = null;
                        a65Var.D = null;
                        a65Var.E = str13;
                        a65Var.F = czeVar2;
                        a65Var.G = z2;
                        a65Var.K = 3;
                        if (ateVar.U(str12, str10, num9, str11, num10, num12, str9, num13, d3, a65Var) != jc3Var) {
                            boolean z8 = z2;
                            str14 = str12;
                            z3 = z8;
                            num14 = num12;
                            num15 = num9;
                            str15 = str13;
                            str16 = str9;
                            str17 = str10;
                            n45Var = new n45(str14, wh9.u, str15, 120);
                            a65Var.v = str14;
                            a65Var.w = str17;
                            a65Var.x = num15;
                            a65Var.y = null;
                            a65Var.z = null;
                            a65Var.A = num14;
                            a65Var.B = str16;
                            a65Var.C = null;
                            a65Var.D = null;
                            a65Var.E = str15;
                            a65Var.F = czeVar2;
                            a65Var.G = z3;
                            a65Var.K = 4;
                            k65Var = this;
                            if (k65Var.c.d(n45Var, a65Var) != jc3Var) {
                                wh9 wh9Var = wh9.u;
                                a65Var.v = str14;
                                a65Var.w = str17;
                                a65Var.x = num15;
                                a65Var.y = null;
                                a65Var.z = null;
                                a65Var.A = num14;
                                a65Var.B = str16;
                                a65Var.C = null;
                                a65Var.D = null;
                                a65Var.E = str15;
                                a65Var.F = czeVar2;
                                a65Var.G = z3;
                                a65Var.K = 5;
                                objK = k65Var.h.k(rmg.V, wh9Var, str14, a65Var);
                                if (objK != jc3Var) {
                                    cze czeVar5 = czeVar2;
                                    z4 = z3;
                                    czeVar3 = czeVar5;
                                    if (((Number) objK).intValue() > 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (!z5) {
                                        a65Var2 = a65Var;
                                        k65Var2 = k65Var;
                                        str18 = str16;
                                        num16 = num15;
                                        str19 = str17;
                                        bsh bshVar = k65Var2.l;
                                        bshVar.getClass();
                                        bshVar.a.l(wrh.a);
                                        if (z4) {
                                            bn9 bn9Var = bn9.z;
                                            int iIntValue = num14.intValue();
                                            if (czeVar3 == null) {
                                                z7 = false;
                                            } else {
                                                z7 = false;
                                            }
                                            ym9Var = new ym9(bn9Var, k65Var2.b, false, iIntValue, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                            a65Var2.v = null;
                                            a65Var2.w = null;
                                            a65Var2.x = null;
                                            a65Var2.y = null;
                                            a65Var2.z = null;
                                            a65Var2.A = null;
                                            a65Var2.B = null;
                                            a65Var2.C = null;
                                            a65Var2.D = null;
                                            a65Var2.E = null;
                                            a65Var2.F = null;
                                            a65Var2.G = z4;
                                            a65Var2.H = z5;
                                            a65Var2.K = 7;
                                            if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                            }
                                        }
                                        return woiVar;
                                    }
                                    wh9 wh9Var2 = wh9.u;
                                    a65Var.v = null;
                                    a65Var.w = str17;
                                    a65Var.x = num15;
                                    a65Var.y = null;
                                    a65Var.z = null;
                                    a65Var.A = num14;
                                    a65Var.B = str16;
                                    a65Var.C = null;
                                    a65Var.D = null;
                                    a65Var.E = null;
                                    a65Var.F = czeVar3;
                                    a65Var.G = z4;
                                    a65Var.H = z5;
                                    a65Var.K = 6;
                                    k65 k65Var3 = k65Var;
                                    a65 a65Var3 = a65Var;
                                    objL = k65Var3.l(rmg.U, wh9Var2, str14, str15, a65Var3);
                                    k65Var2 = k65Var3;
                                    a65Var2 = a65Var3;
                                    if (objL != jc3Var) {
                                        czeVar4 = czeVar3;
                                        z6 = z5;
                                        z5 = z6;
                                        czeVar3 = czeVar4;
                                        str18 = str16;
                                        num16 = num15;
                                        str19 = str17;
                                        bsh bshVar2 = k65Var2.l;
                                        bshVar2.getClass();
                                        bshVar2.a.l(wrh.a);
                                        if (z4 && num14 != null) {
                                            bn9 bn9Var2 = bn9.z;
                                            int iIntValue2 = num14.intValue();
                                            if (czeVar3 == null && czeVar3.H()) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            ym9Var = new ym9(bn9Var2, k65Var2.b, false, iIntValue2, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                            a65Var2.v = null;
                                            a65Var2.w = null;
                                            a65Var2.x = null;
                                            a65Var2.y = null;
                                            a65Var2.z = null;
                                            a65Var2.A = null;
                                            a65Var2.B = null;
                                            a65Var2.C = null;
                                            a65Var2.D = null;
                                            a65Var2.E = null;
                                            a65Var2.F = null;
                                            a65Var2.G = z4;
                                            a65Var2.H = z5;
                                            a65Var2.K = 7;
                                            if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                            }
                                        }
                                        return woiVar;
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                boolean z9 = a65Var.G;
                strB = a65Var.E;
                Double d4 = a65Var.D;
                Integer num18 = a65Var.C;
                String str21 = a65Var.B;
                num5 = a65Var.A;
                Integer num19 = a65Var.z;
                String str22 = a65Var.y;
                Integer num20 = a65Var.x;
                String str23 = a65Var.w;
                str20 = a65Var.v;
                d26.N(objK2);
                d2 = d4;
                num8 = num18;
                str7 = str21;
                num7 = num19;
                str6 = str22;
                num6 = num20;
                str5 = str23;
                z2 = z9;
                str8 = str20;
                Integer num110 = num5;
                czeVar = (cze) objK2;
                str9 = str7;
                str10 = str5;
                num9 = num6;
                str11 = str6;
                num10 = num7;
                num11 = num8;
                d3 = d2;
                num12 = num110;
                listN = bn1.N(new cze(str8, num110, str7, null, null, str5, num6, str6, false, false, null, null, num7, null, 0, null, null, null, null, 0L, null, num8, d2, 0, null, null, null, false, -201458511, 3));
                a65Var.v = str8;
                a65Var.w = str10;
                a65Var.x = num9;
                a65Var.y = str11;
                a65Var.z = num10;
                a65Var.A = num12;
                a65Var.B = str9;
                a65Var.C = num11;
                a65Var.D = d3;
                a65Var.E = strB;
                a65Var.F = czeVar;
                a65Var.G = z2;
                a65Var.K = 2;
                if (ateVar.u(listN, a65Var) != jc3Var) {
                    str12 = str8;
                    num13 = num11;
                    str13 = strB;
                    czeVar2 = czeVar;
                    a65Var.v = str12;
                    a65Var.w = str10;
                    a65Var.x = num9;
                    a65Var.y = null;
                    a65Var.z = null;
                    a65Var.A = num12;
                    a65Var.B = str9;
                    a65Var.C = null;
                    a65Var.D = null;
                    a65Var.E = str13;
                    a65Var.F = czeVar2;
                    a65Var.G = z2;
                    a65Var.K = 3;
                    if (ateVar.U(str12, str10, num9, str11, num10, num12, str9, num13, d3, a65Var) != jc3Var) {
                        boolean z10 = z2;
                        str14 = str12;
                        z3 = z10;
                        num14 = num12;
                        num15 = num9;
                        str15 = str13;
                        str16 = str9;
                        str17 = str10;
                        n45Var = new n45(str14, wh9.u, str15, 120);
                        a65Var.v = str14;
                        a65Var.w = str17;
                        a65Var.x = num15;
                        a65Var.y = null;
                        a65Var.z = null;
                        a65Var.A = num14;
                        a65Var.B = str16;
                        a65Var.C = null;
                        a65Var.D = null;
                        a65Var.E = str15;
                        a65Var.F = czeVar2;
                        a65Var.G = z3;
                        a65Var.K = 4;
                        k65Var = this;
                        if (k65Var.c.d(n45Var, a65Var) != jc3Var) {
                            wh9 wh9Var3 = wh9.u;
                            a65Var.v = str14;
                            a65Var.w = str17;
                            a65Var.x = num15;
                            a65Var.y = null;
                            a65Var.z = null;
                            a65Var.A = num14;
                            a65Var.B = str16;
                            a65Var.C = null;
                            a65Var.D = null;
                            a65Var.E = str15;
                            a65Var.F = czeVar2;
                            a65Var.G = z3;
                            a65Var.K = 5;
                            objK = k65Var.h.k(rmg.V, wh9Var3, str14, a65Var);
                            if (objK != jc3Var) {
                                cze czeVar6 = czeVar2;
                                z4 = z3;
                                czeVar3 = czeVar6;
                                if (((Number) objK).intValue() > 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (!z5) {
                                    a65Var2 = a65Var;
                                    k65Var2 = k65Var;
                                    str18 = str16;
                                    num16 = num15;
                                    str19 = str17;
                                    bsh bshVar3 = k65Var2.l;
                                    bshVar3.getClass();
                                    bshVar3.a.l(wrh.a);
                                    if (z4) {
                                        bn9 bn9Var3 = bn9.z;
                                        int iIntValue3 = num14.intValue();
                                        if (czeVar3 == null) {
                                            z7 = false;
                                        } else {
                                            z7 = false;
                                        }
                                        ym9Var = new ym9(bn9Var3, k65Var2.b, false, iIntValue3, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                        a65Var2.v = null;
                                        a65Var2.w = null;
                                        a65Var2.x = null;
                                        a65Var2.y = null;
                                        a65Var2.z = null;
                                        a65Var2.A = null;
                                        a65Var2.B = null;
                                        a65Var2.C = null;
                                        a65Var2.D = null;
                                        a65Var2.E = null;
                                        a65Var2.F = null;
                                        a65Var2.G = z4;
                                        a65Var2.H = z5;
                                        a65Var2.K = 7;
                                        if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                        }
                                    }
                                    return woiVar;
                                }
                                wh9 wh9Var4 = wh9.u;
                                a65Var.v = null;
                                a65Var.w = str17;
                                a65Var.x = num15;
                                a65Var.y = null;
                                a65Var.z = null;
                                a65Var.A = num14;
                                a65Var.B = str16;
                                a65Var.C = null;
                                a65Var.D = null;
                                a65Var.E = null;
                                a65Var.F = czeVar3;
                                a65Var.G = z4;
                                a65Var.H = z5;
                                a65Var.K = 6;
                                k65 k65Var4 = k65Var;
                                a65 a65Var4 = a65Var;
                                objL = k65Var4.l(rmg.U, wh9Var4, str14, str15, a65Var4);
                                k65Var2 = k65Var4;
                                a65Var2 = a65Var4;
                                if (objL != jc3Var) {
                                    czeVar4 = czeVar3;
                                    z6 = z5;
                                    z5 = z6;
                                    czeVar3 = czeVar4;
                                    str18 = str16;
                                    num16 = num15;
                                    str19 = str17;
                                    bsh bshVar4 = k65Var2.l;
                                    bshVar4.getClass();
                                    bshVar4.a.l(wrh.a);
                                    if (z4) {
                                        bn9 bn9Var4 = bn9.z;
                                        int iIntValue4 = num14.intValue();
                                        if (czeVar3 == null) {
                                            z7 = false;
                                        } else {
                                            z7 = false;
                                        }
                                        ym9Var = new ym9(bn9Var4, k65Var2.b, false, iIntValue4, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                        a65Var2.v = null;
                                        a65Var2.w = null;
                                        a65Var2.x = null;
                                        a65Var2.y = null;
                                        a65Var2.z = null;
                                        a65Var2.A = null;
                                        a65Var2.B = null;
                                        a65Var2.C = null;
                                        a65Var2.D = null;
                                        a65Var2.E = null;
                                        a65Var2.F = null;
                                        a65Var2.G = z4;
                                        a65Var2.H = z5;
                                        a65Var2.K = 7;
                                        if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                        }
                                    }
                                    return woiVar;
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                boolean z11 = a65Var.G;
                czeVar2 = a65Var.F;
                str13 = a65Var.E;
                d3 = a65Var.D;
                Integer num21 = a65Var.C;
                str9 = a65Var.B;
                Integer num22 = a65Var.A;
                Integer num23 = a65Var.z;
                String str24 = a65Var.y;
                num9 = a65Var.x;
                String str25 = a65Var.w;
                str12 = a65Var.v;
                d26.N(objK2);
                num13 = num21;
                num12 = num22;
                z2 = z11;
                str11 = str24;
                num10 = num23;
                str10 = str25;
                a65Var.v = str12;
                a65Var.w = str10;
                a65Var.x = num9;
                a65Var.y = null;
                a65Var.z = null;
                a65Var.A = num12;
                a65Var.B = str9;
                a65Var.C = null;
                a65Var.D = null;
                a65Var.E = str13;
                a65Var.F = czeVar2;
                a65Var.G = z2;
                a65Var.K = 3;
                if (ateVar.U(str12, str10, num9, str11, num10, num12, str9, num13, d3, a65Var) != jc3Var) {
                    boolean z12 = z2;
                    str14 = str12;
                    z3 = z12;
                    num14 = num12;
                    num15 = num9;
                    str15 = str13;
                    str16 = str9;
                    str17 = str10;
                    n45Var = new n45(str14, wh9.u, str15, 120);
                    a65Var.v = str14;
                    a65Var.w = str17;
                    a65Var.x = num15;
                    a65Var.y = null;
                    a65Var.z = null;
                    a65Var.A = num14;
                    a65Var.B = str16;
                    a65Var.C = null;
                    a65Var.D = null;
                    a65Var.E = str15;
                    a65Var.F = czeVar2;
                    a65Var.G = z3;
                    a65Var.K = 4;
                    k65Var = this;
                    if (k65Var.c.d(n45Var, a65Var) != jc3Var) {
                        wh9 wh9Var5 = wh9.u;
                        a65Var.v = str14;
                        a65Var.w = str17;
                        a65Var.x = num15;
                        a65Var.y = null;
                        a65Var.z = null;
                        a65Var.A = num14;
                        a65Var.B = str16;
                        a65Var.C = null;
                        a65Var.D = null;
                        a65Var.E = str15;
                        a65Var.F = czeVar2;
                        a65Var.G = z3;
                        a65Var.K = 5;
                        objK = k65Var.h.k(rmg.V, wh9Var5, str14, a65Var);
                        if (objK != jc3Var) {
                            cze czeVar7 = czeVar2;
                            z4 = z3;
                            czeVar3 = czeVar7;
                            if (((Number) objK).intValue() > 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (!z5) {
                                a65Var2 = a65Var;
                                k65Var2 = k65Var;
                                str18 = str16;
                                num16 = num15;
                                str19 = str17;
                                bsh bshVar5 = k65Var2.l;
                                bshVar5.getClass();
                                bshVar5.a.l(wrh.a);
                                if (z4) {
                                    bn9 bn9Var5 = bn9.z;
                                    int iIntValue5 = num14.intValue();
                                    if (czeVar3 == null) {
                                        z7 = false;
                                    } else {
                                        z7 = false;
                                    }
                                    ym9Var = new ym9(bn9Var5, k65Var2.b, false, iIntValue5, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                    a65Var2.v = null;
                                    a65Var2.w = null;
                                    a65Var2.x = null;
                                    a65Var2.y = null;
                                    a65Var2.z = null;
                                    a65Var2.A = null;
                                    a65Var2.B = null;
                                    a65Var2.C = null;
                                    a65Var2.D = null;
                                    a65Var2.E = null;
                                    a65Var2.F = null;
                                    a65Var2.G = z4;
                                    a65Var2.H = z5;
                                    a65Var2.K = 7;
                                    if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                    }
                                }
                                return woiVar;
                            }
                            wh9 wh9Var6 = wh9.u;
                            a65Var.v = null;
                            a65Var.w = str17;
                            a65Var.x = num15;
                            a65Var.y = null;
                            a65Var.z = null;
                            a65Var.A = num14;
                            a65Var.B = str16;
                            a65Var.C = null;
                            a65Var.D = null;
                            a65Var.E = null;
                            a65Var.F = czeVar3;
                            a65Var.G = z4;
                            a65Var.H = z5;
                            a65Var.K = 6;
                            k65 k65Var5 = k65Var;
                            a65 a65Var5 = a65Var;
                            objL = k65Var5.l(rmg.U, wh9Var6, str14, str15, a65Var5);
                            k65Var2 = k65Var5;
                            a65Var2 = a65Var5;
                            if (objL != jc3Var) {
                                czeVar4 = czeVar3;
                                z6 = z5;
                                z5 = z6;
                                czeVar3 = czeVar4;
                                str18 = str16;
                                num16 = num15;
                                str19 = str17;
                                bsh bshVar6 = k65Var2.l;
                                bshVar6.getClass();
                                bshVar6.a.l(wrh.a);
                                if (z4) {
                                    bn9 bn9Var6 = bn9.z;
                                    int iIntValue6 = num14.intValue();
                                    if (czeVar3 == null) {
                                        z7 = false;
                                    } else {
                                        z7 = false;
                                    }
                                    ym9Var = new ym9(bn9Var6, k65Var2.b, false, iIntValue6, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                    a65Var2.v = null;
                                    a65Var2.w = null;
                                    a65Var2.x = null;
                                    a65Var2.y = null;
                                    a65Var2.z = null;
                                    a65Var2.A = null;
                                    a65Var2.B = null;
                                    a65Var2.C = null;
                                    a65Var2.D = null;
                                    a65Var2.E = null;
                                    a65Var2.F = null;
                                    a65Var2.G = z4;
                                    a65Var2.H = z5;
                                    a65Var2.K = 7;
                                    if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                    }
                                }
                                return woiVar;
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                z3 = a65Var.G;
                czeVar2 = a65Var.F;
                str15 = a65Var.E;
                str16 = a65Var.B;
                num14 = a65Var.A;
                num15 = a65Var.x;
                str17 = a65Var.w;
                str14 = a65Var.v;
                d26.N(objK2);
                woiVar = woiVar;
                n45Var = new n45(str14, wh9.u, str15, 120);
                a65Var.v = str14;
                a65Var.w = str17;
                a65Var.x = num15;
                a65Var.y = null;
                a65Var.z = null;
                a65Var.A = num14;
                a65Var.B = str16;
                a65Var.C = null;
                a65Var.D = null;
                a65Var.E = str15;
                a65Var.F = czeVar2;
                a65Var.G = z3;
                a65Var.K = 4;
                k65Var = this;
                if (k65Var.c.d(n45Var, a65Var) != jc3Var) {
                    wh9 wh9Var7 = wh9.u;
                    a65Var.v = str14;
                    a65Var.w = str17;
                    a65Var.x = num15;
                    a65Var.y = null;
                    a65Var.z = null;
                    a65Var.A = num14;
                    a65Var.B = str16;
                    a65Var.C = null;
                    a65Var.D = null;
                    a65Var.E = str15;
                    a65Var.F = czeVar2;
                    a65Var.G = z3;
                    a65Var.K = 5;
                    objK = k65Var.h.k(rmg.V, wh9Var7, str14, a65Var);
                    if (objK != jc3Var) {
                        cze czeVar8 = czeVar2;
                        z4 = z3;
                        czeVar3 = czeVar8;
                        if (((Number) objK).intValue() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!z5) {
                            a65Var2 = a65Var;
                            k65Var2 = k65Var;
                            str18 = str16;
                            num16 = num15;
                            str19 = str17;
                            bsh bshVar7 = k65Var2.l;
                            bshVar7.getClass();
                            bshVar7.a.l(wrh.a);
                            if (z4) {
                                bn9 bn9Var7 = bn9.z;
                                int iIntValue7 = num14.intValue();
                                if (czeVar3 == null) {
                                    z7 = false;
                                } else {
                                    z7 = false;
                                }
                                ym9Var = new ym9(bn9Var7, k65Var2.b, false, iIntValue7, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                a65Var2.v = null;
                                a65Var2.w = null;
                                a65Var2.x = null;
                                a65Var2.y = null;
                                a65Var2.z = null;
                                a65Var2.A = null;
                                a65Var2.B = null;
                                a65Var2.C = null;
                                a65Var2.D = null;
                                a65Var2.E = null;
                                a65Var2.F = null;
                                a65Var2.G = z4;
                                a65Var2.H = z5;
                                a65Var2.K = 7;
                                if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                }
                            }
                            return woiVar;
                        }
                        wh9 wh9Var8 = wh9.u;
                        a65Var.v = null;
                        a65Var.w = str17;
                        a65Var.x = num15;
                        a65Var.y = null;
                        a65Var.z = null;
                        a65Var.A = num14;
                        a65Var.B = str16;
                        a65Var.C = null;
                        a65Var.D = null;
                        a65Var.E = null;
                        a65Var.F = czeVar3;
                        a65Var.G = z4;
                        a65Var.H = z5;
                        a65Var.K = 6;
                        k65 k65Var6 = k65Var;
                        a65 a65Var6 = a65Var;
                        objL = k65Var6.l(rmg.U, wh9Var8, str14, str15, a65Var6);
                        k65Var2 = k65Var6;
                        a65Var2 = a65Var6;
                        if (objL != jc3Var) {
                            czeVar4 = czeVar3;
                            z6 = z5;
                            z5 = z6;
                            czeVar3 = czeVar4;
                            str18 = str16;
                            num16 = num15;
                            str19 = str17;
                            bsh bshVar8 = k65Var2.l;
                            bshVar8.getClass();
                            bshVar8.a.l(wrh.a);
                            if (z4) {
                                bn9 bn9Var8 = bn9.z;
                                int iIntValue8 = num14.intValue();
                                if (czeVar3 == null) {
                                    z7 = false;
                                } else {
                                    z7 = false;
                                }
                                ym9Var = new ym9(bn9Var8, k65Var2.b, false, iIntValue8, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                                a65Var2.v = null;
                                a65Var2.w = null;
                                a65Var2.x = null;
                                a65Var2.y = null;
                                a65Var2.z = null;
                                a65Var2.A = null;
                                a65Var2.B = null;
                                a65Var2.C = null;
                                a65Var2.D = null;
                                a65Var2.E = null;
                                a65Var2.F = null;
                                a65Var2.G = z4;
                                a65Var2.H = z5;
                                a65Var2.K = 7;
                                if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                                }
                            }
                            return woiVar;
                        }
                    }
                }
                return jc3Var;
            case 4:
                z3 = a65Var.G;
                czeVar2 = a65Var.F;
                str15 = a65Var.E;
                str16 = a65Var.B;
                num14 = a65Var.A;
                num15 = a65Var.x;
                str17 = a65Var.w;
                str14 = a65Var.v;
                d26.N(objK2);
                k65Var = this;
                woiVar = woiVar;
                wh9 wh9Var9 = wh9.u;
                a65Var.v = str14;
                a65Var.w = str17;
                a65Var.x = num15;
                a65Var.y = null;
                a65Var.z = null;
                a65Var.A = num14;
                a65Var.B = str16;
                a65Var.C = null;
                a65Var.D = null;
                a65Var.E = str15;
                a65Var.F = czeVar2;
                a65Var.G = z3;
                a65Var.K = 5;
                objK = k65Var.h.k(rmg.V, wh9Var9, str14, a65Var);
                if (objK != jc3Var) {
                    cze czeVar9 = czeVar2;
                    z4 = z3;
                    czeVar3 = czeVar9;
                    if (((Number) objK).intValue() > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5) {
                        a65Var2 = a65Var;
                        k65Var2 = k65Var;
                        str18 = str16;
                        num16 = num15;
                        str19 = str17;
                        bsh bshVar9 = k65Var2.l;
                        bshVar9.getClass();
                        bshVar9.a.l(wrh.a);
                        if (z4) {
                            bn9 bn9Var9 = bn9.z;
                            int iIntValue9 = num14.intValue();
                            if (czeVar3 == null) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            ym9Var = new ym9(bn9Var9, k65Var2.b, false, iIntValue9, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                            a65Var2.v = null;
                            a65Var2.w = null;
                            a65Var2.x = null;
                            a65Var2.y = null;
                            a65Var2.z = null;
                            a65Var2.A = null;
                            a65Var2.B = null;
                            a65Var2.C = null;
                            a65Var2.D = null;
                            a65Var2.E = null;
                            a65Var2.F = null;
                            a65Var2.G = z4;
                            a65Var2.H = z5;
                            a65Var2.K = 7;
                            if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                            }
                        }
                        return woiVar;
                    }
                    wh9 wh9Var10 = wh9.u;
                    a65Var.v = null;
                    a65Var.w = str17;
                    a65Var.x = num15;
                    a65Var.y = null;
                    a65Var.z = null;
                    a65Var.A = num14;
                    a65Var.B = str16;
                    a65Var.C = null;
                    a65Var.D = null;
                    a65Var.E = null;
                    a65Var.F = czeVar3;
                    a65Var.G = z4;
                    a65Var.H = z5;
                    a65Var.K = 6;
                    k65 k65Var7 = k65Var;
                    a65 a65Var7 = a65Var;
                    objL = k65Var7.l(rmg.U, wh9Var10, str14, str15, a65Var7);
                    k65Var2 = k65Var7;
                    a65Var2 = a65Var7;
                    if (objL != jc3Var) {
                        czeVar4 = czeVar3;
                        z6 = z5;
                        z5 = z6;
                        czeVar3 = czeVar4;
                        str18 = str16;
                        num16 = num15;
                        str19 = str17;
                        bsh bshVar10 = k65Var2.l;
                        bshVar10.getClass();
                        bshVar10.a.l(wrh.a);
                        if (z4) {
                            bn9 bn9Var10 = bn9.z;
                            int iIntValue10 = num14.intValue();
                            if (czeVar3 == null) {
                                z7 = false;
                            } else {
                                z7 = false;
                            }
                            ym9Var = new ym9(bn9Var10, k65Var2.b, false, iIntValue10, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                            a65Var2.v = null;
                            a65Var2.w = null;
                            a65Var2.x = null;
                            a65Var2.y = null;
                            a65Var2.z = null;
                            a65Var2.A = null;
                            a65Var2.B = null;
                            a65Var2.C = null;
                            a65Var2.D = null;
                            a65Var2.E = null;
                            a65Var2.F = null;
                            a65Var2.G = z4;
                            a65Var2.H = z5;
                            a65Var2.K = 7;
                            if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                            }
                        }
                        return woiVar;
                    }
                }
                return jc3Var;
            case 5:
                boolean z13 = a65Var.G;
                cze czeVar10 = a65Var.F;
                str15 = a65Var.E;
                str16 = a65Var.B;
                num14 = a65Var.A;
                num15 = a65Var.x;
                str17 = a65Var.w;
                str14 = a65Var.v;
                d26.N(objK2);
                k65Var = this;
                objK = objK2;
                z4 = z13;
                czeVar3 = czeVar10;
                woiVar = woiVar;
                if (((Number) objK).intValue() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    a65Var2 = a65Var;
                    k65Var2 = k65Var;
                    str18 = str16;
                    num16 = num15;
                    str19 = str17;
                    bsh bshVar11 = k65Var2.l;
                    bshVar11.getClass();
                    bshVar11.a.l(wrh.a);
                    if (z4) {
                        bn9 bn9Var11 = bn9.z;
                        int iIntValue11 = num14.intValue();
                        if (czeVar3 == null) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        ym9Var = new ym9(bn9Var11, k65Var2.b, false, iIntValue11, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                        a65Var2.v = null;
                        a65Var2.w = null;
                        a65Var2.x = null;
                        a65Var2.y = null;
                        a65Var2.z = null;
                        a65Var2.A = null;
                        a65Var2.B = null;
                        a65Var2.C = null;
                        a65Var2.D = null;
                        a65Var2.E = null;
                        a65Var2.F = null;
                        a65Var2.G = z4;
                        a65Var2.H = z5;
                        a65Var2.K = 7;
                        if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
                wh9 wh9Var11 = wh9.u;
                a65Var.v = null;
                a65Var.w = str17;
                a65Var.x = num15;
                a65Var.y = null;
                a65Var.z = null;
                a65Var.A = num14;
                a65Var.B = str16;
                a65Var.C = null;
                a65Var.D = null;
                a65Var.E = null;
                a65Var.F = czeVar3;
                a65Var.G = z4;
                a65Var.H = z5;
                a65Var.K = 6;
                k65 k65Var8 = k65Var;
                a65 a65Var8 = a65Var;
                objL = k65Var8.l(rmg.U, wh9Var11, str14, str15, a65Var8);
                k65Var2 = k65Var8;
                a65Var2 = a65Var8;
                if (objL != jc3Var) {
                    czeVar4 = czeVar3;
                    z6 = z5;
                    z5 = z6;
                    czeVar3 = czeVar4;
                    str18 = str16;
                    num16 = num15;
                    str19 = str17;
                    bsh bshVar12 = k65Var2.l;
                    bshVar12.getClass();
                    bshVar12.a.l(wrh.a);
                    if (z4) {
                        bn9 bn9Var12 = bn9.z;
                        int iIntValue12 = num14.intValue();
                        if (czeVar3 == null) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        ym9Var = new ym9(bn9Var12, k65Var2.b, false, iIntValue12, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                        a65Var2.v = null;
                        a65Var2.w = null;
                        a65Var2.x = null;
                        a65Var2.y = null;
                        a65Var2.z = null;
                        a65Var2.A = null;
                        a65Var2.B = null;
                        a65Var2.C = null;
                        a65Var2.D = null;
                        a65Var2.E = null;
                        a65Var2.F = null;
                        a65Var2.G = z4;
                        a65Var2.H = z5;
                        a65Var2.K = 7;
                        if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                        }
                    }
                    return woiVar;
                }
                return jc3Var;
            case 6:
                z6 = a65Var.H;
                z4 = a65Var.G;
                czeVar4 = a65Var.F;
                str16 = a65Var.B;
                num14 = a65Var.A;
                num15 = a65Var.x;
                str17 = a65Var.w;
                d26.N(objK2);
                woiVar = woiVar;
                a65Var2 = a65Var;
                k65Var2 = this;
                z5 = z6;
                czeVar3 = czeVar4;
                str18 = str16;
                num16 = num15;
                str19 = str17;
                bsh bshVar13 = k65Var2.l;
                bshVar13.getClass();
                bshVar13.a.l(wrh.a);
                if (z4) {
                    bn9 bn9Var13 = bn9.z;
                    int iIntValue13 = num14.intValue();
                    if (czeVar3 == null) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    ym9Var = new ym9(bn9Var13, k65Var2.b, false, iIntValue13, str19, num16, str18, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, z7, 6291328);
                    a65Var2.v = null;
                    a65Var2.w = null;
                    a65Var2.x = null;
                    a65Var2.y = null;
                    a65Var2.z = null;
                    a65Var2.A = null;
                    a65Var2.B = null;
                    a65Var2.C = null;
                    a65Var2.D = null;
                    a65Var2.E = null;
                    a65Var2.F = null;
                    a65Var2.G = z4;
                    a65Var2.H = z5;
                    a65Var2.K = 7;
                    if (k65Var2.n.a(ym9Var, a65Var2) == jc3Var) {
                        return jc3Var;
                    }
                }
                return woiVar;
            case 7:
                d26.N(objK2);
                return woiVar;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object g(String str, String str2, String str3, String str4, la3 la3Var) {
        b65 b65Var;
        String str5;
        if (la3Var instanceof b65) {
            b65Var = (b65) la3Var;
            int i = b65Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                b65Var.y = i - Integer.MIN_VALUE;
            } else {
                b65Var = new b65(this, la3Var);
            }
        } else {
            b65Var = new b65(this, la3Var);
        }
        b65 b65Var2 = b65Var;
        Object objA = b65Var2.w;
        int i2 = b65Var2.y;
        if (i2 == 0) {
            d26.N(objA);
            wv0 wv0Var = wv0.u;
            wv0 wv0Var2 = this.b;
            if (wv0Var2 == wv0Var) {
                Set set = gw0.b;
                if (this.j.b(wv0Var2, ty1.T, null)) {
                    int iF = this.m.f();
                    c65 c65Var = new c65(this, str, str2, str3, str4, null);
                    b65Var2.v = str;
                    b65Var2.y = 1;
                    objA = ayc.A(iF, c65Var, b65Var2);
                    jc3 jc3Var = jc3.q;
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                    str5 = str;
                }
            }
            return mp4.q;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str5 = b65Var2.v;
        d26.N(objA);
        z1b z1bVar = (z1b) objA;
        if (z1bVar instanceof y1b) {
            return ((y1b) z1bVar).a();
        }
        if (!(z1bVar instanceof x1b)) {
            qp3.c();
            return null;
        }
        throw ((x1b) z1bVar).c("getUserFavourites failed for " + str5);
    }

    public final c83 h() {
        return jn4.D(((m45) this.a.t).a, new String[]{"favourite_items", "episodes", "shows"}, new mu4(null, (byte) 7));
    }

    public final c83 i() {
        m45 m45Var = (m45) this.a.t;
        return jn4.D(m45Var.a, new String[]{"favourite_items", "movies"}, new i45(m45Var, null, (byte) 2));
    }

    public final c83 j() {
        return jn4.D(((m45) this.a.t).a, new String[]{"favourite_items", "seasons", "shows"}, new mu4(null, (byte) 9));
    }

    public final c83 k() {
        return jn4.D(((m45) this.a.t).a, new String[]{"favourite_items", "shows"}, new mu4(null, (byte) 10));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(rmg rmgVar, wh9 wh9Var, String str, String str2, la3 la3Var) {
        d65 d65Var;
        if (la3Var instanceof d65) {
            d65Var = (d65) la3Var;
            int i = d65Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d65Var.x = i - Integer.MIN_VALUE;
            } else {
                d65Var = new d65(this, la3Var);
            }
        } else {
            d65Var = new d65(this, la3Var);
        }
        Object obj = d65Var.v;
        int i2 = d65Var.x;
        if (i2 == 0) {
            d26.N(obj);
            vtg vtgVar = new vtg(rmgVar, wh9Var, str, null, null, null, null, str2, null, 0L, null, null, null, null, false, 261873);
            d65Var.x = 1;
            bug bugVar = this.i;
            Object objB = bugVar.b(bugVar.a, vtgVar, d65Var);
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(wh9 wh9Var, String str, ash ashVar, la3 la3Var) {
        e65 e65Var;
        k65 k65Var;
        if (la3Var instanceof e65) {
            e65Var = (e65) la3Var;
            int i = e65Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                e65Var.y = i - Integer.MIN_VALUE;
            } else {
                e65Var = new e65(this, la3Var);
            }
        } else {
            e65Var = new e65(this, la3Var);
        }
        Object obj = e65Var.w;
        int i2 = e65Var.y;
        if (i2 == 0) {
            d26.N(obj);
            k65Var = this;
            f65 f65Var = new f65(k65Var, str, wh9Var, null, (byte) 0);
            e65Var.v = ashVar;
            e65Var.y = 1;
            Object objA = k65Var.k.a(e65Var, f65Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ashVar = e65Var.v;
            d26.N(obj);
            k65Var = this;
        }
        k65Var.l.a(ashVar);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object n(la3 la3Var, String str, boolean z) {
        g65 g65Var;
        boolean z2;
        Object objE;
        n0a n0aVar;
        boolean z3;
        Integer num;
        ym9 ym9Var;
        String str2 = str;
        if (la3Var instanceof g65) {
            g65Var = (g65) la3Var;
            int i = g65Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                g65Var.A = i - Integer.MIN_VALUE;
            } else {
                g65Var = new g65(this, la3Var);
            }
        } else {
            g65Var = new g65(this, la3Var);
        }
        Object obj = g65Var.y;
        int i2 = g65Var.A;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            g65Var.v = str2;
            z2 = z;
            g65Var.x = z2;
            g65Var.A = 1;
            objE = this.d.e(str2, g65Var);
            if (objE != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            boolean z4 = g65Var.x;
            String str3 = g65Var.v;
            d26.N(obj);
            objE = obj;
            z2 = z4;
            str2 = str3;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = g65Var.x;
            n0aVar = g65Var.w;
            d26.N(obj);
        }
        bsh bshVar = this.l;
        bshVar.getClass();
        bshVar.a.l(nrh.a);
        if (n0aVar != null) {
            num = n0aVar.c;
        } else {
            num = null;
        }
        if (z3 && num != null) {
            ym9Var = new ym9(bn9.z, this.b, true, num.intValue(), n0aVar.f, n0aVar.g, n0aVar.d, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
            g65Var.v = null;
            g65Var.w = null;
            g65Var.x = z3;
            g65Var.A = 3;
            if (this.n.a(ym9Var, g65Var) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        n0aVar = (n0a) objE;
        h65 h65Var = new h65(this, str2, ja3Var, (byte) 0);
        g65Var.v = null;
        g65Var.w = n0aVar;
        g65Var.x = z2;
        g65Var.A = 2;
        if (this.k.a(g65Var, h65Var) != jc3Var) {
            z3 = z2;
            bsh bshVar2 = this.l;
            bshVar2.getClass();
            bshVar2.a.l(nrh.a);
            if (n0aVar != null) {
                num = n0aVar.c;
            } else {
                num = null;
            }
            if (z3) {
                ym9Var = new ym9(bn9.z, this.b, true, num.intValue(), n0aVar.f, n0aVar.g, n0aVar.d, (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, false, 8388224);
                g65Var.v = null;
                g65Var.w = null;
                g65Var.x = z3;
                g65Var.A = 3;
                if (this.n.a(ym9Var, g65Var) == jc3Var) {
                }
            }
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object o(la3 la3Var, String str, boolean z) {
        i65 i65Var;
        boolean z2;
        Object objK;
        cze czeVar;
        boolean z3;
        Integer numZ;
        ym9 ym9Var;
        String str2 = str;
        if (la3Var instanceof i65) {
            i65Var = (i65) la3Var;
            int i = i65Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                i65Var.A = i - Integer.MIN_VALUE;
            } else {
                i65Var = new i65(this, la3Var);
            }
        } else {
            i65Var = new i65(this, la3Var);
        }
        Object obj = i65Var.y;
        int i2 = i65Var.A;
        woi woiVar = woi.a;
        byte b = 1;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            i65Var.v = str2;
            z2 = z;
            i65Var.x = z2;
            i65Var.A = 1;
            objK = this.e.k(str2, i65Var);
            if (objK != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            boolean z4 = i65Var.x;
            String str3 = i65Var.v;
            d26.N(obj);
            objK = obj;
            z2 = z4;
            str2 = str3;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = i65Var.x;
            czeVar = i65Var.w;
            d26.N(obj);
        }
        bsh bshVar = this.l;
        bshVar.getClass();
        bshVar.a.l(wrh.a);
        if (czeVar != null) {
            numZ = czeVar.z();
        } else {
            numZ = null;
        }
        if (z3 && numZ != null) {
            ym9Var = new ym9(bn9.z, this.b, false, numZ.intValue(), czeVar.y(), czeVar.G(), czeVar.n(), (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, czeVar.H(), 6291072);
            i65Var.v = null;
            i65Var.w = null;
            i65Var.x = z3;
            i65Var.A = 3;
            if (this.n.a(ym9Var, i65Var) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        czeVar = (cze) objK;
        h65 h65Var = new h65(this, str2, ja3Var, b);
        i65Var.v = null;
        i65Var.w = czeVar;
        i65Var.x = z2;
        i65Var.A = 2;
        if (this.k.a(i65Var, h65Var) != jc3Var) {
            z3 = z2;
            bsh bshVar2 = this.l;
            bshVar2.getClass();
            bshVar2.a.l(wrh.a);
            if (czeVar != null) {
                numZ = czeVar.z();
            } else {
                numZ = null;
            }
            if (z3) {
                ym9Var = new ym9(bn9.z, this.b, false, numZ.intValue(), czeVar.y(), czeVar.G(), czeVar.n(), (Integer) null, false, (Double) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (Long) null, (Integer) null, (Long) null, false, (List) null, false, (String) null, czeVar.H(), 6291072);
                i65Var.v = null;
                i65Var.w = null;
                i65Var.x = z3;
                i65Var.A = 3;
                if (this.n.a(ym9Var, i65Var) == jc3Var) {
                }
            }
            return woiVar;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object p(v2 v2Var, la3 la3Var) {
        j65 j65Var;
        vtg vtgVar;
        if (la3Var instanceof j65) {
            j65Var = (j65) la3Var;
            int i = j65Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j65Var.x = i - Integer.MIN_VALUE;
            } else {
                j65Var = new j65(this, la3Var);
            }
        } else {
            j65Var = new j65(this, la3Var);
        }
        Object obj = j65Var.v;
        int i2 = j65Var.x;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        byte b = 3;
        ja3 ja3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            vtgVar = new vtg(rmg.W, wh9.t, "0", null, null, null, null, null, null, 0L, null, null, null, null, false, 262129);
            j65Var.x = 3;
            if (this.i.b(this.b, vtgVar, j65Var) != jc3Var) {
                return jc3Var;
            }
            return woiVar;
        }
        d26.N(obj);
        byte b2 = 10;
        ArrayList arrayList = new ArrayList(rl2.t0(v2Var, 10));
        int i3 = 0;
        for (Object obj2 : v2Var) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                bn1.b0();
                throw null;
            }
            w35 w35Var = (w35) obj2;
            arrayList.add(new iji(w35Var.b(), w35Var.d(), new Integer(i4)));
            i3 = i4;
        }
        j65Var.x = 1;
        m45 m45Var = this.c;
        Object objL0 = leg.L0(j65Var, new c8(b2, ja3Var, m45Var, arrayList), m45Var.a);
        if (objL0 != jc3Var) {
            objL0 = woiVar;
        }
        if (objL0 != jc3Var) {
        }
        return jc3Var;
        j65Var.x = 2;
        if (leg.M0(j65Var, new db8(ja3Var, b), this.h.a, false, true) != jc3Var) {
            vtgVar = new vtg(rmg.W, wh9.t, "0", null, null, null, null, null, null, 0L, null, null, null, null, false, 262129);
            j65Var.x = 3;
            if (this.i.b(this.b, vtgVar, j65Var) != jc3Var) {
                return woiVar;
            }
        }
        return jc3Var;
    }
}
