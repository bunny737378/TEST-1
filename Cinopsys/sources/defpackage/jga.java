package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jga {
    public static final ef8 g = new ef8("NotificationCheckWorker");
    public final mv9 a;
    public final wu4 b;
    public final sc6 c;
    public final csb d;
    public final l0f e;
    public final hg7 f;

    public jga(mv9 mv9Var, wu4 wu4Var, sc6 sc6Var, csb csbVar, l0f l0fVar, hg7 hg7Var) {
        mv9Var.getClass();
        wu4Var.getClass();
        sc6Var.getClass();
        csbVar.getClass();
        l0fVar.getClass();
        hg7Var.getClass();
        this.a = mv9Var;
        this.b = wu4Var;
        this.c = sc6Var;
        this.d = csbVar;
        this.e = l0fVar;
        this.f = hg7Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0146  */
    /* JADX WARN: Code duplicated, block: B:30:0x0175  */
    /* JADX WARN: Code duplicated, block: B:34:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:40:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:41:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:43:0x0201  */
    /* JADX WARN: Code duplicated, block: B:45:0x022b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0238  */
    /* JADX WARN: Code duplicated, block: B:50:0x0262  */
    /* JADX WARN: Code duplicated, block: B:55:0x0279  */
    /* JADX WARN: Code duplicated, block: B:60:0x0290  */
    /* JADX WARN: Code duplicated, block: B:62:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x02be A[PHI: r0 r1 r3 r4 r5 r12 r13 r16 r27
      0x02be: PHI (r0v12 boolean) = (r0v8 boolean), (r0v16 boolean) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r1v39 short) = (r1v33 short), (r1v47 short) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r3v18 boolean) = (r3v14 boolean), (r3v21 boolean) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r4v13 boolean) = (r4v9 boolean), (r4v16 boolean) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r5v10 java.util.ArrayList) = (r5v9 java.util.ArrayList), (r5v13 java.util.ArrayList) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r12v23 java.lang.String) = (r12v19 java.lang.String), (r12v25 java.lang.String) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r13v20 java.util.List) = (r13v16 java.util.List), (r13v22 java.util.List) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r16v13 ef8) = (r16v9 ef8), (r16v15 ef8) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]
      0x02be: PHI (r27v14 sc6) = (r27v10 sc6), (r27v16 sc6) binds: [B:59:0x028e, B:66:0x02bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:69:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x031a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0358  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0366  */
    /* JADX WARN: Code duplicated, block: B:84:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x01a5, code lost:
    
        if (r1 != r11) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v5, types: [short] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r28v0, types: [int, short] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [short] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.o37 r26, defpackage.sja r27, int r28, defpackage.la3 r29) {
        /*
            Method dump skipped, instruction units count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jga.a(o37, sja, int, la3):java.lang.Object");
    }
}
