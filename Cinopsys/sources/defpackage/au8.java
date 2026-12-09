package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class au8 {
    public final t69 a;
    public final yy0 b;
    public final ate c;
    public final rud d;
    public final wu4 e;
    public final mv9 f;
    public final ef8 g;

    public au8(t69 t69Var, yy0 yy0Var, ate ateVar, rud rudVar, wu4 wu4Var, mv9 mv9Var) {
        t69Var.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        this.a = t69Var;
        this.b = yy0Var;
        this.c = ateVar;
        this.d = rudVar;
        this.e = wu4Var;
        this.f = mv9Var;
        this.g = new ef8("MdblistJournalReplayer");
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0223  */
    /* JADX WARN: Code duplicated, block: B:85:0x0238  */
    /* JADX WARN: Code duplicated, block: B:87:0x025c  */
    /* JADX WARN: Code duplicated, block: B:89:0x025f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.String, java.util.ArrayList, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r4v17, types: [ja3] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30, types: [ja3, java.lang.String, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x025f -> B:90:0x0262). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x0269 -> B:92:0x026a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.util.List r43, defpackage.la3 r44) {
        /*
            Method dump skipped, instruction units count: 1083
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au8.a(java.util.List, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(gt5 gt5Var, la3 la3Var) throws o71 {
        xt8 xt8Var;
        if (la3Var instanceof xt8) {
            xt8Var = (xt8) la3Var;
            int i = xt8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xt8Var.x = i - Integer.MIN_VALUE;
            } else {
                xt8Var = new xt8(this, la3Var);
            }
        } else {
            xt8Var = new xt8(this, la3Var);
        }
        Object objB = xt8Var.v;
        int i2 = xt8Var.x;
        if (i2 == 0) {
            d26.N(objB);
            wv0 wv0Var = wv0.w;
            xt8Var.x = 1;
            objB = this.b.b(wv0Var, gt5Var, xt8Var);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        if (objB != null) {
            return objB;
        }
        throw new o71((byte) 3, "Active backend changed mid-replay", false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:25:0x0091 A[PHI: r10 r11
      0x0091: PHI (r10v7 java.util.List) = (r10v5 java.util.List), (r10v8 java.util.List) binds: [B:24:0x008f, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]
      0x0091: PHI (r11v5 java.lang.String) = (r11v3 java.lang.String), (r11v6 java.lang.String) binds: [B:24:0x008f, B:15:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9 A[PHI: r10 r11
      0x00c9: PHI (r10v9 java.util.List) = (r10v7 java.util.List), (r10v10 java.util.List) binds: [B:41:0x00c7, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r11v7 java.lang.String) = (r11v5 java.lang.String), (r11v8 java.lang.String) binds: [B:41:0x00c7, B:14:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:62:0x0151  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0189  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[LOOP:0: B:60:0x014b->B:83:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0114, code lost:
    
        if (r4.P(r11, r12, r0) != r6) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r11, defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au8.c(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:35:0x0103  */
    /* JADX WARN: Code duplicated, block: B:37:0x010f  */
    /* JADX WARN: Code duplicated, block: B:39:0x012c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0136  */
    /* JADX WARN: Code duplicated, block: B:43:0x013a  */
    /* JADX WARN: Code duplicated, block: B:44:0x013c  */
    /* JADX WARN: Code duplicated, block: B:47:0x014b  */
    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
    /* JADX WARN: Code duplicated, block: B:55:0x018d  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01de  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:75:0x0213  */
    /* JADX WARN: Code duplicated, block: B:79:0x021f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0226  */
    /* JADX WARN: Code duplicated, block: B:83:0x0231  */
    /* JADX WARN: Code duplicated, block: B:85:0x0234 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x023c  */
    /* JADX WARN: Code duplicated, block: B:90:0x023f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0245  */
    /* JADX WARN: Code duplicated, block: B:94:0x024b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [au8] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r12v5, types: [eu8, java.lang.String, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x018d -> B:56:0x0198). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01a8 -> B:57:0x01a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(defpackage.la3 r26, java.lang.String r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au8.d(la3, java.lang.String, boolean):java.lang.Object");
    }
}
