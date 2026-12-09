package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class mua {
    public final ew0 a;
    public final zsg b;
    public final hn9 c;
    public final uqi d;
    public final jck e;
    public final ef8 f;
    public final v4a g;

    public mua(ew0 ew0Var, zsg zsgVar, hn9 hn9Var, uqi uqiVar, jck jckVar) {
        ew0Var.getClass();
        zsgVar.getClass();
        hn9Var.getClass();
        uqiVar.getClass();
        jckVar.getClass();
        this.a = ew0Var;
        this.b = zsgVar;
        this.c = hn9Var;
        this.d = uqiVar;
        this.e = jckVar;
        this.f = new ef8("MirrorCapture");
        this.g = new v4a();
    }

    public final Object a(ym9 ym9Var, ja3 ja3Var) {
        Object objT = i53.T(oca.t, new ji((byte) 7, (ja3) null, (Object) this, (Object) ym9Var), ja3Var);
        return objT == jc3.q ? objT : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011b  */
    /* JADX WARN: Code duplicated, block: B:34:0x013e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0158  */
    /* JADX WARN: Code duplicated, block: B:42:0x0163  */
    /* JADX WARN: Code duplicated, block: B:52:0x0198  */
    /* JADX WARN: Code duplicated, block: B:54:0x019b  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0214  */
    /* JADX WARN: Code duplicated, block: B:65:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x013f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:? A[LOOP:0: B:30:0x0115->B:70:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0100, code lost:
    
        if (r7 != r9) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0187, code lost:
    
        if (r3 != r9) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.wv0 r26, defpackage.ym9 r27, defpackage.la3 r28) {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mua.b(wv0, ym9, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(wv0 wv0Var, la3 la3Var) {
        jua juaVar;
        if (la3Var instanceof jua) {
            juaVar = (jua) la3Var;
            int i = juaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                juaVar.x = i - Integer.MIN_VALUE;
            } else {
                juaVar = new jua(this, la3Var);
            }
        } else {
            juaVar = new jua(this, la3Var);
        }
        Object objE = juaVar.v;
        int i2 = juaVar.x;
        if (i2 == 0) {
            d26.N(objE);
            juaVar.x = 1;
            objE = e(wv0Var, juaVar);
            Object obj = jc3.q;
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        return Boolean.valueOf(!((Collection) objE).isEmpty());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:41|22|(1:24)(1:32)) */
    /* JADX WARN: Code duplicated, block: B:24:0x0073 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        r6 = r14;
        r14 = r6;
        r7 = r13;
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007e -> B:35:0x00af). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a6 -> B:34:0x00ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r12, defpackage.gt5 r13, defpackage.la3 r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof defpackage.kua
            if (r0 == 0) goto L13
            r0 = r14
            kua r0 = (defpackage.kua) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            kua r0 = new kua
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.A
            int r1 = r0.C
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L51
            if (r1 == r4) goto L3c
            if (r1 != r3) goto L36
            int r12 = r0.y
            byte r13 = r0.x
            ojg r1 = r0.w
            gt5 r1 = (defpackage.gt5) r1
            java.lang.String r6 = r0.v
            defpackage.d26.N(r14)
            goto Lab
        L36:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r2
        L3c:
            int r12 = r0.z
            int r13 = r0.y
            byte r1 = r0.x
            ojg r6 = r0.w
            gt5 r6 = (defpackage.gt5) r6
            java.lang.String r7 = r0.v
            defpackage.d26.N(r14)     // Catch: java.lang.Exception -> L4c java.util.concurrent.CancellationException -> Lb3
            return r14
        L4c:
            r14 = move-exception
            r10 = r1
            r1 = r0
            r0 = r10
            goto L7c
        L51:
            defpackage.d26.N(r14)
            r14 = 3
            r1 = 0
            r10 = r13
            r13 = r12
            r12 = r1
            r1 = r0
            r0 = r14
            r14 = r10
        L5c:
            if (r12 >= r0) goto Lb5
            r1.v = r13     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            r6 = r14
            ojg r6 = (defpackage.ojg) r6     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            r1.w = r6     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            r1.x = r0     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            r1.y = r12     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            r1.z = r12     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            r1.C = r4     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            java.lang.Object r11 = r14.j(r1)     // Catch: java.lang.Exception -> L7a java.util.concurrent.CancellationException -> Lb3
            if (r11 == r5) goto La5
            return r11
        L74:
            r7 = r6
            r6 = r14
            r14 = r7
            r7 = r13
            r13 = r12
            goto L7c
        L7a:
            r6 = move-exception
            goto L74
        L7c:
            if (r12 != r3) goto L8e
            java.lang.String r12 = " after 3 attempts"
            java.lang.String r12 = defpackage.bjb.D(r7, r12)
            ef8 r8 = r11.f
            java.lang.String r8 = r8.a
            defpackage.leg.g0(r8, r12, r14)
            r14 = r6
            r6 = r7
            goto Laf
        L8e:
            r1.v = r7
            r14 = r6
            ojg r14 = (defpackage.ojg) r14
            r1.w = r14
            r1.x = r0
            r1.y = r13
            r1.z = r12
            r1.C = r3
            r8 = 200(0xc8, double:9.9E-322)
            java.lang.Object r12 = defpackage.bf3.p(r8, r1)
            if (r12 != r5) goto La6
        La5:
            return r5
        La6:
            r12 = r13
            r13 = r0
            r0 = r1
            r1 = r6
            r6 = r7
        Lab:
            r14 = r1
            r1 = r0
            r0 = r13
            r13 = r12
        Laf:
            int r12 = r13 + 1
            r13 = r6
            goto L5c
        Lb3:
            r11 = move-exception
            throw r11
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mua.d(java.lang.String, gt5, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x009f  */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec A[PHI: r1 r8 r9 r14 r15
      0x00ec: PHI (r1v2 java.lang.Object) = (r1v4 java.lang.Object), (r1v7 java.lang.Object), (r1v10 java.lang.Object) binds: [B:32:0x00b5, B:24:0x0084, B:40:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r8v1 java.util.ArrayList) = (r8v4 java.util.ArrayList), (r8v5 java.util.ArrayList), (r8v9 java.util.ArrayList) binds: [B:32:0x00b5, B:24:0x0084, B:40:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r9v1 java.util.Iterator) = (r9v4 java.util.Iterator), (r9v5 java.util.Iterator), (r9v9 java.util.Iterator) binds: [B:32:0x00b5, B:24:0x0084, B:40:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r14v2 wv0) = (r14v8 wv0), (r14v9 wv0), (r14v14 wv0) binds: [B:32:0x00b5, B:24:0x0084, B:40:0x00e8] A[DONT_GENERATE, DONT_INLINE]
      0x00ec: PHI (r15v6 java.util.Set) = (r15v14 java.util.Set), (r15v15 java.util.Set), (r15v21 java.util.Set) binds: [B:32:0x00b5, B:24:0x0084, B:40:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d7 -> B:37:0x00dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ec -> B:42:0x00f1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(defpackage.wv0 r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mua.e(wv0, la3):java.lang.Object");
    }
}
