package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class poj {
    public final erj a;
    public final mrj b;
    public final j4e c;
    public final ixj d;
    public final x58 e;
    public final guj f;
    public final ya8 g;
    public final am5 h;
    public final ef8 i;

    public poj(erj erjVar, mrj mrjVar, j4e j4eVar, ixj ixjVar, x58 x58Var, guj gujVar, ya8 ya8Var, am5 am5Var) {
        erjVar.getClass();
        mrjVar.getClass();
        j4eVar.getClass();
        ixjVar.getClass();
        x58Var.getClass();
        gujVar.getClass();
        ya8Var.getClass();
        am5Var.getClass();
        this.a = erjVar;
        this.b = mrjVar;
        this.c = j4eVar;
        this.d = ixjVar;
        this.e = x58Var;
        this.f = gujVar;
        this.g = ya8Var;
        this.h = am5Var;
        this.i = new ef8("WetrakrListOps");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x013f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x013f -> B:49:0x0145). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.vtg r20, java.util.List r21, java.util.Set r22, java.lang.String r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.a(vtg, java.util.List, java.util.Set, java.lang.String, la3):java.lang.Object");
    }

    public final Object b(long j, la3 la3Var, String str, String str2) {
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(j);
        String strI = wnj.i(j);
        if (str2 == null) {
            gu3 gu3Var = gu3.a;
            str2 = gu3.B();
        }
        Object objH = this.g.h(str, strValueOf, strValueOf2, strI, str2, la3Var);
        return objH == jc3.q ? objH : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a4 A[PHI: r15
      0x00a4: PHI (r15v7 java.lang.Long) = (r15v6 java.lang.Long), (r15v11 java.lang.Long) binds: [B:34:0x00a2, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        if (r12.g(r5, "CREATE_LIST returned no id", r15) != r14) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b2, code lost:
    
        if (r12.f(r0, r5) == r14) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.vtg r16, java.lang.String r17, defpackage.kmj r18, defpackage.la3 r19) {
        /*
            r15 = this;
            r0 = r19
            boolean r1 = r0 instanceof defpackage.coj
            if (r1 == 0) goto L16
            r1 = r0
            coj r1 = (defpackage.coj) r1
            int r2 = r1.z
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.z = r2
        L14:
            r5 = r1
            goto L1c
        L16:
            coj r1 = new coj
            r1.<init>(r15, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r5.x
            int r1 = r5.z
            r8 = 0
            r9 = 4
            r10 = 3
            r2 = 2
            r11 = 1
            mrj r12 = r15.b
            r13 = 0
            jc3 r14 = defpackage.jc3.q
            if (r1 == 0) goto L51
            if (r1 == r11) goto L4d
            if (r1 == r2) goto L45
            if (r1 == r10) goto L3f
            if (r1 != r9) goto L39
            defpackage.d26.N(r0)
            goto Lb5
        L39:
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r15)
            return r13
        L3f:
            java.lang.Long r15 = r5.w
            defpackage.d26.N(r0)
            goto La4
        L45:
            java.lang.Long r15 = r5.w
            vtg r1 = r5.v
            defpackage.d26.N(r0)
            goto L92
        L4d:
            defpackage.d26.N(r0)
            goto L70
        L51:
            defpackage.d26.N(r0)
            if (r18 == 0) goto L5b
            java.lang.Long r0 = r18.d()
            goto L5c
        L5b:
            r0 = r13
        L5c:
            if (r0 != 0) goto L78
            java.util.List r15 = defpackage.bn1.N(r16)
            r5.v = r13
            r5.w = r13
            r5.z = r11
            java.lang.String r0 = "CREATE_LIST returned no id"
            java.lang.Object r15 = r12.g(r5, r0, r15)
            if (r15 == r14) goto Lb4
        L70:
            stj r15 = new stj
            r0 = 13
            r15.<init>(r8, r11, r0)
            return r15
        L78:
            long r3 = r0.longValue()
            java.lang.String r7 = r18.h()
            r1 = r16
            r5.v = r1
            r5.w = r0
            r5.z = r2
            r2 = r15
            r6 = r17
            java.lang.Object r15 = r2.b(r3, r5, r6, r7)
            if (r15 == r14) goto Lb4
            r15 = r0
        L92:
            utg r0 = r12.b
            long r1 = r1.g()
            r5.v = r13
            r5.w = r15
            r5.z = r10
            java.lang.Object r0 = r0.d(r1, r5)
            if (r0 == r14) goto Lb4
        La4:
            long r0 = r15.longValue()
            r5.v = r13
            r5.w = r13
            r5.z = r9
            java.lang.Object r15 = r12.f(r0, r5)
            if (r15 != r14) goto Lb5
        Lb4:
            return r14
        Lb5:
            stj r15 = new stj
            r0 = 14
            r15.<init>(r11, r8, r0)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.c(vtg, java.lang.String, kmj, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115 A[PHI: r0 r13 r14 r15
      0x0115: PHI (r0v5 vtg) = (r0v4 vtg), (r0v6 vtg) binds: [B:38:0x0113, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r13v8 boolean) = (r13v2 boolean), (r13v12 boolean) binds: [B:38:0x0113, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r14v6 z48) = (r14v3 z48), (r14v8 z48) binds: [B:38:0x0113, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x0115: PHI (r15v18 java.lang.Object) = (r15v16 java.lang.Object), (r15v1 java.lang.Object) binds: [B:38:0x0113, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0119  */
    /* JADX WARN: Code duplicated, block: B:51:0x0139  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r15.v(r0, r3, "Missing payload") != r9) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ba, code lost:
    
        if (r1.v(r10, r3, r15) == r9) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f0, code lost:
    
        if (r1.v(r10, r3, r15) == r9) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014c, code lost:
    
        if (r12.d(r14, r3) == r9) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.vtg r13, boolean r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.d(vtg, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a A[PHI: r0 r1 r13
      0x004a: PHI (r0v24 java.lang.Object) = (r0v22 java.lang.Object), (r0v3 java.lang.Object) binds: [B:42:0x011a, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r1v5 long) = (r1v4 long), (r1v7 long) binds: [B:42:0x011a, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r13v7 vtg) = (r13v1 vtg), (r13v8 vtg) binds: [B:42:0x011a, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x0101  */
    /* JADX WARN: Code duplicated, block: B:46:0x0135 A[PHI: r0 r2 r3 r13
      0x0135: PHI (r0v26 java.lang.Object) = (r0v25 java.lang.Object), (r0v3 java.lang.Object) binds: [B:45:0x0133, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r2v6 poj) = (r2v5 poj), (r2v7 poj) binds: [B:45:0x0133, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r3v10 long) = (r3v9 long), (r3v11 long) binds: [B:45:0x0133, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x0135: PHI (r13v9 vtg) = (r13v7 vtg), (r13v12 vtg) binds: [B:45:0x0133, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x013d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0150 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0151  */
    /* JADX WARN: Code duplicated, block: B:53:0x0155  */
    /* JADX WARN: Code duplicated, block: B:55:0x0164  */
    /* JADX WARN: Code duplicated, block: B:60:0x017f  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x018e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0192  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r0.v(r1, r14, "Missing payload") == r9) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b6, code lost:
    
        if (r2.v(r3, r14, r0) == r9) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e8, code lost:
    
        if (r2.v(r3, r14, r0) != r9) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a1, code lost:
    
        if (r12.d(r0, r14) == r9) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.vtg r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.e(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(vtg vtgVar, la3 la3Var) {
        foj fojVar;
        if (la3Var instanceof foj) {
            fojVar = (foj) la3Var;
            int i = fojVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fojVar.x = i - Integer.MIN_VALUE;
            } else {
                fojVar = new foj(this, la3Var);
            }
        } else {
            fojVar = new foj(this, la3Var);
        }
        Object obj = fojVar.v;
        int i2 = fojVar.x;
        if (i2 == 0) {
            d26.N(obj);
            utg utgVar = this.b.b;
            long jG = vtgVar.g();
            fojVar.x = 1;
            Object objD = utgVar.d(jG, fojVar);
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return new stj(1, 0, 14);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x012e  */
    /* JADX WARN: Code duplicated, block: B:53:0x014d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0151 A[PHI: r0 r3 r5
      0x0151: PHI (r0v19 boolean) = (r0v11 boolean), (r0v11 boolean), (r0v22 boolean) binds: [B:50:0x012c, B:54:0x014f, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r3v11 long) = (r3v9 long), (r3v9 long), (r3v12 long) binds: [B:50:0x012c, B:54:0x014f, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r5v12 vtg) = (r5v9 vtg), (r5v9 vtg), (r5v13 vtg) binds: [B:50:0x012c, B:54:0x014f, B:13:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x017c, code lost:
    
        if (r1.d(r2, r8) == r14) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.vtg r18, boolean r19, defpackage.la3 r20) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.g(vtg, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:49:0x0112 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012a, code lost:
    
        if (r1.d(r2, r8) == r11) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(defpackage.vtg r15, boolean r16, defpackage.la3 r17) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.h(vtg, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008d, code lost:
    
        if (r10.x(r0, "error_wetrakr_plan_limit", r9) == r6) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.vtg r9, defpackage.la3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.joj
            if (r0 == 0) goto L13
            r0 = r10
            joj r0 = (defpackage.joj) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            joj r0 = new joj
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.y
            int r1 = r0.A
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L44
            if (r1 == r4) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2e
            defpackage.d26.N(r10)
            goto L90
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r5
        L34:
            vtg r9 = r0.v
            defpackage.d26.N(r10)
            goto L72
        L3a:
            wv0 r9 = r0.x
            j4e r1 = r0.w
            vtg r4 = r0.v
            defpackage.d26.N(r10)
            goto L5f
        L44:
            defpackage.d26.N(r10)
            wv0 r10 = defpackage.wv0.x
            r0.v = r9
            j4e r1 = r8.c
            r0.w = r1
            r0.x = r10
            r0.A = r4
            ixj r4 = r8.d
            java.lang.Object r4 = r4.q(r0)
            if (r4 == r6) goto L8f
            r7 = r4
            r4 = r9
            r9 = r10
            r10 = r7
        L5f:
            java.util.List r10 = defpackage.bn1.N(r10)
            r0.v = r4
            r0.w = r5
            r0.x = r5
            r0.A = r3
            java.lang.Object r9 = r1.f(r9, r10, r0)
            if (r9 == r6) goto L8f
            r9 = r4
        L72:
            mrj r10 = r8.b
            utg r10 = r10.b
            long r3 = r9.g()
            java.lang.Long r9 = new java.lang.Long
            r9.<init>(r3)
            java.util.List r9 = defpackage.bn1.N(r9)
            r0.v = r5
            r0.A = r2
            java.lang.String r1 = "error_wetrakr_plan_limit"
            java.lang.Object r9 = r10.x(r0, r1, r9)
            if (r9 != r6) goto L90
        L8f:
            return r6
        L90:
            java.lang.String r9 = "CREATE_LIST parked: the plan's list allowance is spent"
            ef8 r8 = r8.i
            java.lang.String r8 = r8.a
            r10 = 0
            defpackage.leg.X0(r8, r5, r9, r10)
            stj r8 = new stj
            r9 = 7
            r8.<init>(r10, r10, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.i(vtg, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(la3 la3Var) {
        koj kojVar;
        if (la3Var instanceof koj) {
            kojVar = (koj) la3Var;
            int i = kojVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kojVar.x = i - Integer.MIN_VALUE;
            } else {
                kojVar = new koj(this, la3Var);
            }
        } else {
            kojVar = new koj(this, la3Var);
        }
        Object objA = kojVar.v;
        int i2 = kojVar.x;
        ja3 ja3Var = null;
        mrj mrjVar = this.b;
        if (i2 == 0) {
            d26.N(objA);
            d31 d31Var = new d31(this, ja3Var, (byte) 12);
            kojVar.x = 1;
            objA = mrjVar.a(d31Var, kojVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objA);
        }
        pcj pcjVar = (pcj) objA;
        if (!(pcjVar instanceof ocj)) {
            pcjVar.getClass();
            pbd pbdVarA = ((ncj) pcjVar).a();
            mrjVar.getClass();
            uij uijVarC = mrj.c(pbdVarA);
            if (uijVarC == null) {
                List list = (List) pbdVarA.d;
                if (list == null) {
                    list = mp4.q;
                }
                return new ynj(list);
            }
            if (uijVarC instanceof qij) {
                return znj.a;
            }
        }
        return xnj.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(vtg vtgVar, aoj aojVar, la3 la3Var) {
        loj lojVar;
        if (la3Var instanceof loj) {
            lojVar = (loj) la3Var;
            int i = lojVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lojVar.x = i - Integer.MIN_VALUE;
            } else {
                lojVar = new loj(this, la3Var);
            }
        } else {
            lojVar = new loj(this, la3Var);
        }
        Object obj = lojVar.v;
        int i2 = lojVar.x;
        if (i2 == 0) {
            d26.N(obj);
            if (e77.i(aojVar, znj.a)) {
                return new stj(0, 0, 11);
            }
            List listN = bn1.N(vtgVar);
            lojVar.x = 1;
            Object objG = this.b.g(lojVar, "CREATE_LIST probe failed", listN);
            jc3 jc3Var = jc3.q;
            if (objG == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return new stj(0, 1, 13);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(la3 la3Var, pbd pbdVar, vtg vtgVar, String str) {
        moj mojVar;
        Object obj;
        if (la3Var instanceof moj) {
            mojVar = (moj) la3Var;
            int i = mojVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                mojVar.y = i - Integer.MIN_VALUE;
            } else {
                mojVar = new moj(this, la3Var);
            }
        } else {
            mojVar = new moj(this, la3Var);
        }
        Object objI = mojVar.w;
        int i2 = mojVar.y;
        Object obj2 = jc3.q;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(objI);
                } else if (i2 == 3) {
                    obj = mojVar.v;
                    d26.N(objI);
                } else if (i2 != 4) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this.e.a.l("error_list_limit_reached_backend");
                return (stj) obj;
            }
            d26.N(objI);
            return objI;
        }
        d26.N(objI);
        mrj mrjVar = this.b;
        mrjVar.getClass();
        uij uijVarC = mrj.c(pbdVar);
        if (uijVarC == null) {
            kmj kmjVar = (kmj) pbdVar.d;
            mojVar.y = 1;
            Object objC = c(vtgVar, str, kmjVar, mojVar);
            if (objC != obj2) {
                return objC;
            }
        } else if (uijVarC instanceof pij) {
            mojVar.y = 2;
            objI = i(vtgVar, mojVar);
            if (objI != obj2) {
            }
        } else {
            List listN = bn1.N(vtgVar);
            mojVar.y = 4;
            Object objD = mrjVar.d(listN, uijVarC, "CREATE_LIST", mojVar);
            if (objD != obj2) {
                return objD;
            }
        }
        return obj2;
        mojVar.v = objI;
        mojVar.y = 3;
        if (this.f.a(mojVar) != obj2) {
            obj = objI;
            this.e.a.l("error_list_limit_reached_backend");
            return (stj) obj;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[PHI: r1 r2 r3 r4 r12
      0x0044: PHI (r1v13 java.lang.Object) = (r1v12 java.lang.Object), (r1v1 java.lang.Object) binds: [B:35:0x00ee, B:14:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r2v14 nmj) = (r2v12 nmj), (r2v17 nmj) binds: [B:35:0x00ee, B:14:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r3v8 z48) = (r3v6 z48), (r3v12 z48) binds: [B:35:0x00ee, B:14:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r4v12 vtg) = (r4v10 vtg), (r4v14 vtg) binds: [B:35:0x00ee, B:14:0x003a] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r12v4 noj) = (r5v0 noj), (r12v5 noj) binds: [B:35:0x00ee, B:14:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:39:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x0130 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0135  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Type inference failed for: r4v15, types: [nmj, vtg, z48, za8] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    public final Object m(vtg vtgVar, z48 z48Var, za8 za8Var, la3 la3Var) {
        noj nojVar;
        Object objJ;
        vtg vtgVar2;
        z48 z48Var2;
        za8 za8Var2;
        aoj aojVar;
        Object objA;
        vtg vtgVar3;
        z48 z48Var3;
        za8 za8Var3;
        Object objK;
        stj stjVar;
        nmj nmjVarA;
        z48 z48Var4;
        vtg vtgVar4;
        ja3 ja3Var;
        z48 z48Var5;
        vtg vtgVar5;
        ?? r4;
        pcj pcjVar;
        Object objL;
        Object objI;
        if (la3Var instanceof noj) {
            nojVar = (noj) la3Var;
            int i = nojVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                nojVar.B = i - Integer.MIN_VALUE;
            } else {
                nojVar = new noj(this, la3Var);
            }
        } else {
            nojVar = new noj(this, la3Var);
        }
        noj nojVar2 = nojVar;
        Object objE = nojVar2.z;
        int i2 = nojVar2.B;
        mrj mrjVar = this.b;
        Object obj = jc3.q;
        switch (i2) {
            case 0:
                d26.N(objE);
                nojVar2.v = vtgVar;
                nojVar2.w = z48Var;
                nojVar2.x = za8Var;
                nojVar2.B = 1;
                objJ = j(nojVar2);
                if (objJ != obj) {
                    vtgVar2 = vtgVar;
                    z48Var2 = z48Var;
                    za8Var2 = za8Var;
                    aojVar = (aoj) objJ;
                    if (aojVar instanceof ynj) {
                        List listA = ((ynj) aojVar).a();
                        Set setF1 = ze0.f1(new String[]{z48Var2.g(), za8Var2.e});
                        String strF = z48Var2.f();
                        nojVar2.v = vtgVar2;
                        nojVar2.w = z48Var2;
                        nojVar2.x = za8Var2;
                        nojVar2.B = 3;
                        objA = a(vtgVar2, listA, setF1, strF, nojVar2);
                        if (objA != obj) {
                            vtgVar3 = vtgVar2;
                            objE = objA;
                            z48Var3 = z48Var2;
                            za8Var3 = za8Var2;
                            stjVar = (stj) objE;
                            if (stjVar != null) {
                                return stjVar;
                            }
                            nmjVarA = wnj.a(za8Var3);
                            String strC = mrjVar.a.c(nmj.Companion.serializer(), nmjVarA);
                            List listN = bn1.N(vtgVar3);
                            nojVar2.v = vtgVar3;
                            nojVar2.w = z48Var3;
                            nojVar2.x = null;
                            nojVar2.y = nmjVarA;
                            nojVar2.B = 4;
                            objE = mrjVar.e(nojVar2, "list.create", strC, listN);
                            if (objE != obj) {
                                z48Var4 = z48Var3;
                                vtgVar4 = vtgVar3;
                                ja3Var = null;
                                hr hrVar = new hr(this, nmjVarA, (String) objE, ja3Var, (byte) 18);
                                nojVar2.v = vtgVar4;
                                nojVar2.w = z48Var4;
                                nojVar2.x = null;
                                nojVar2.y = null;
                                nojVar2.B = 5;
                                objE = mrjVar.a(hrVar, nojVar2);
                                if (objE != obj) {
                                    z48Var5 = z48Var4;
                                    vtgVar5 = vtgVar4;
                                    r4 = ja3Var;
                                    pcjVar = (pcj) objE;
                                    if (pcjVar instanceof ocj) {
                                        nojVar2.v = r4;
                                        nojVar2.w = r4;
                                        nojVar2.x = r4;
                                        nojVar2.y = r4;
                                        nojVar2.B = 6;
                                        objI = mrjVar.i(bn1.N(vtgVar5), (ocj) pcjVar, "CREATE_LIST", nojVar2);
                                        if (objI != obj) {
                                            return objI;
                                        }
                                    } else {
                                        if (!(pcjVar instanceof ncj)) {
                                            qp3.c();
                                            return null;
                                        }
                                        String strF2 = z48Var5.f();
                                        pbd pbdVarA = ((ncj) pcjVar).a();
                                        nojVar2.v = r4;
                                        nojVar2.w = r4;
                                        nojVar2.x = r4;
                                        nojVar2.y = r4;
                                        nojVar2.B = 7;
                                        objL = l(nojVar2, pbdVarA, vtgVar5, strF2);
                                        if (objL != obj) {
                                            return objL;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        nojVar2.v = null;
                        nojVar2.w = null;
                        nojVar2.x = null;
                        nojVar2.B = 2;
                        objK = k(vtgVar2, aojVar, nojVar2);
                        if (objK != obj) {
                            return objK;
                        }
                    }
                }
                return obj;
            case 1:
                za8 za8Var4 = nojVar2.x;
                z48 z48Var6 = nojVar2.w;
                vtg vtgVar6 = nojVar2.v;
                d26.N(objE);
                objJ = objE;
                vtgVar2 = vtgVar6;
                za8Var2 = za8Var4;
                z48Var2 = z48Var6;
                aojVar = (aoj) objJ;
                if (aojVar instanceof ynj) {
                    nojVar2.v = null;
                    nojVar2.w = null;
                    nojVar2.x = null;
                    nojVar2.B = 2;
                    objK = k(vtgVar2, aojVar, nojVar2);
                    if (objK != obj) {
                        return objK;
                    }
                } else {
                    List listA2 = ((ynj) aojVar).a();
                    Set setF2 = ze0.f1(new String[]{z48Var2.g(), za8Var2.e});
                    String strF3 = z48Var2.f();
                    nojVar2.v = vtgVar2;
                    nojVar2.w = z48Var2;
                    nojVar2.x = za8Var2;
                    nojVar2.B = 3;
                    objA = a(vtgVar2, listA2, setF2, strF3, nojVar2);
                    if (objA != obj) {
                        vtgVar3 = vtgVar2;
                        objE = objA;
                        z48Var3 = z48Var2;
                        za8Var3 = za8Var2;
                        stjVar = (stj) objE;
                        if (stjVar != null) {
                            return stjVar;
                        }
                        nmjVarA = wnj.a(za8Var3);
                        String strC2 = mrjVar.a.c(nmj.Companion.serializer(), nmjVarA);
                        List listN2 = bn1.N(vtgVar3);
                        nojVar2.v = vtgVar3;
                        nojVar2.w = z48Var3;
                        nojVar2.x = null;
                        nojVar2.y = nmjVarA;
                        nojVar2.B = 4;
                        objE = mrjVar.e(nojVar2, "list.create", strC2, listN2);
                        if (objE != obj) {
                            z48Var4 = z48Var3;
                            vtgVar4 = vtgVar3;
                            ja3Var = null;
                            hr hrVar2 = new hr(this, nmjVarA, (String) objE, ja3Var, (byte) 18);
                            nojVar2.v = vtgVar4;
                            nojVar2.w = z48Var4;
                            nojVar2.x = null;
                            nojVar2.y = null;
                            nojVar2.B = 5;
                            objE = mrjVar.a(hrVar2, nojVar2);
                            if (objE != obj) {
                                z48Var5 = z48Var4;
                                vtgVar5 = vtgVar4;
                                r4 = ja3Var;
                                pcjVar = (pcj) objE;
                                if (pcjVar instanceof ocj) {
                                    nojVar2.v = r4;
                                    nojVar2.w = r4;
                                    nojVar2.x = r4;
                                    nojVar2.y = r4;
                                    nojVar2.B = 6;
                                    objI = mrjVar.i(bn1.N(vtgVar5), (ocj) pcjVar, "CREATE_LIST", nojVar2);
                                    if (objI != obj) {
                                        return objI;
                                    }
                                } else {
                                    if (!(pcjVar instanceof ncj)) {
                                        qp3.c();
                                        return null;
                                    }
                                    String strF4 = z48Var5.f();
                                    pbd pbdVarA2 = ((ncj) pcjVar).a();
                                    nojVar2.v = r4;
                                    nojVar2.w = r4;
                                    nojVar2.x = r4;
                                    nojVar2.y = r4;
                                    nojVar2.B = 7;
                                    objL = l(nojVar2, pbdVarA2, vtgVar5, strF4);
                                    if (objL != obj) {
                                        return objL;
                                    }
                                }
                            }
                        }
                    }
                }
                return obj;
            case 2:
            case 6:
            case 7:
                d26.N(objE);
                return objE;
            case 3:
                za8Var3 = nojVar2.x;
                z48Var3 = nojVar2.w;
                vtgVar3 = nojVar2.v;
                d26.N(objE);
                stjVar = (stj) objE;
                if (stjVar != null) {
                    return stjVar;
                }
                nmjVarA = wnj.a(za8Var3);
                String strC3 = mrjVar.a.c(nmj.Companion.serializer(), nmjVarA);
                List listN3 = bn1.N(vtgVar3);
                nojVar2.v = vtgVar3;
                nojVar2.w = z48Var3;
                nojVar2.x = null;
                nojVar2.y = nmjVarA;
                nojVar2.B = 4;
                objE = mrjVar.e(nojVar2, "list.create", strC3, listN3);
                if (objE != obj) {
                    z48Var4 = z48Var3;
                    vtgVar4 = vtgVar3;
                    ja3Var = null;
                    hr hrVar3 = new hr(this, nmjVarA, (String) objE, ja3Var, (byte) 18);
                    nojVar2.v = vtgVar4;
                    nojVar2.w = z48Var4;
                    nojVar2.x = null;
                    nojVar2.y = null;
                    nojVar2.B = 5;
                    objE = mrjVar.a(hrVar3, nojVar2);
                    if (objE != obj) {
                        z48Var5 = z48Var4;
                        vtgVar5 = vtgVar4;
                        r4 = ja3Var;
                        pcjVar = (pcj) objE;
                        if (pcjVar instanceof ocj) {
                            nojVar2.v = r4;
                            nojVar2.w = r4;
                            nojVar2.x = r4;
                            nojVar2.y = r4;
                            nojVar2.B = 6;
                            objI = mrjVar.i(bn1.N(vtgVar5), (ocj) pcjVar, "CREATE_LIST", nojVar2);
                            if (objI != obj) {
                                return objI;
                            }
                        } else {
                            if (!(pcjVar instanceof ncj)) {
                                qp3.c();
                                return null;
                            }
                            String strF5 = z48Var5.f();
                            pbd pbdVarA3 = ((ncj) pcjVar).a();
                            nojVar2.v = r4;
                            nojVar2.w = r4;
                            nojVar2.x = r4;
                            nojVar2.y = r4;
                            nojVar2.B = 7;
                            objL = l(nojVar2, pbdVarA3, vtgVar5, strF5);
                            if (objL != obj) {
                                return objL;
                            }
                        }
                    }
                }
                return obj;
            case 4:
                nmjVarA = nojVar2.y;
                z48Var3 = nojVar2.w;
                vtgVar3 = nojVar2.v;
                d26.N(objE);
                nojVar2 = nojVar2;
                z48Var4 = z48Var3;
                vtgVar4 = vtgVar3;
                ja3Var = null;
                hr hrVar4 = new hr(this, nmjVarA, (String) objE, ja3Var, (byte) 18);
                nojVar2.v = vtgVar4;
                nojVar2.w = z48Var4;
                nojVar2.x = null;
                nojVar2.y = null;
                nojVar2.B = 5;
                objE = mrjVar.a(hrVar4, nojVar2);
                if (objE != obj) {
                    z48Var5 = z48Var4;
                    vtgVar5 = vtgVar4;
                    r4 = ja3Var;
                    pcjVar = (pcj) objE;
                    if (pcjVar instanceof ocj) {
                        nojVar2.v = r4;
                        nojVar2.w = r4;
                        nojVar2.x = r4;
                        nojVar2.y = r4;
                        nojVar2.B = 6;
                        objI = mrjVar.i(bn1.N(vtgVar5), (ocj) pcjVar, "CREATE_LIST", nojVar2);
                        if (objI != obj) {
                            return objI;
                        }
                    } else {
                        if (!(pcjVar instanceof ncj)) {
                            qp3.c();
                            return null;
                        }
                        String strF6 = z48Var5.f();
                        pbd pbdVarA4 = ((ncj) pcjVar).a();
                        nojVar2.v = r4;
                        nojVar2.w = r4;
                        nojVar2.x = r4;
                        nojVar2.y = r4;
                        nojVar2.B = 7;
                        objL = l(nojVar2, pbdVarA4, vtgVar5, strF6);
                        if (objL != obj) {
                            return objL;
                        }
                    }
                }
                return obj;
            case 5:
                z48Var5 = nojVar2.w;
                vtgVar5 = nojVar2.v;
                d26.N(objE);
                nojVar2 = nojVar2;
                r4 = 0;
                pcjVar = (pcj) objE;
                if (pcjVar instanceof ocj) {
                    nojVar2.v = r4;
                    nojVar2.w = r4;
                    nojVar2.x = r4;
                    nojVar2.y = r4;
                    nojVar2.B = 6;
                    objI = mrjVar.i(bn1.N(vtgVar5), (ocj) pcjVar, "CREATE_LIST", nojVar2);
                    if (objI != obj) {
                        return objI;
                    }
                } else {
                    if (!(pcjVar instanceof ncj)) {
                        qp3.c();
                        return null;
                    }
                    String strF7 = z48Var5.f();
                    pbd pbdVarA5 = ((ncj) pcjVar).a();
                    nojVar2.v = r4;
                    nojVar2.w = r4;
                    nojVar2.x = r4;
                    nojVar2.y = r4;
                    nojVar2.B = 7;
                    objL = l(nojVar2, pbdVarA5, vtgVar5, strF7);
                    if (objL != obj) {
                        return objL;
                    }
                }
                return obj;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0134  */
    /* JADX WARN: Code duplicated, block: B:41:0x013d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0154  */
    /* JADX WARN: Code duplicated, block: B:46:0x015d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0166  */
    /* JADX WARN: Code duplicated, block: B:51:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0180  */
    /* JADX WARN: Code duplicated, block: B:57:0x0189  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:71:0x020e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x020f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0213  */
    /* JADX WARN: Code duplicated, block: B:76:0x0222  */
    /* JADX WARN: Code duplicated, block: B:78:0x0234 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0235  */
    /* JADX WARN: Code duplicated, block: B:81:0x023d  */
    /* JADX WARN: Code duplicated, block: B:85:0x026c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0282 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0283  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code duplicated, block: B:90:0x0287 A[PHI: r2
      0x0287: PHI (r2v14 vtg) = (r2v10 vtg), (r2v15 vtg) binds: [B:50:0x0167, B:60:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ab, code lost:
    
        if (r0.v(r3, r7, "Missing payload") == r14) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f5, code lost:
    
        if (r4.v(r8, r7, r0) == r14) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x012d, code lost:
    
        if (r4.v(r8, r7, r0) != r14) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019c, code lost:
    
        if (r12.h(r7, "error_waiting_for_list_creation", r0) == r14) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x024d, code lost:
    
        if (r0 != r14) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x029a, code lost:
    
        if (r0.d(r1, r7) == r14) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(defpackage.vtg r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.poj.n(vtg, la3):java.lang.Object");
    }
}
