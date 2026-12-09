package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a5f implements xv0 {
    public static final ef8 l = new ef8("SimklAuthRepository");
    public final c5f a;
    public final rpf b;
    public final i8j c;
    public final pae d;
    public final p8f e;
    public final eaf f;
    public final i9a g;
    public final gbb h;
    public final rg5 i;
    public final o4f j;
    public volatile boolean k;

    public a5f(c5f c5fVar, rpf rpfVar, i8j i8jVar, pae paeVar, p8f p8fVar, eaf eafVar, i9a i9aVar, gbb gbbVar) {
        c5fVar.getClass();
        rpfVar.getClass();
        i8jVar.getClass();
        paeVar.getClass();
        p8fVar.getClass();
        eafVar.getClass();
        i9aVar.getClass();
        gbbVar.getClass();
        this.a = c5fVar;
        this.b = rpfVar;
        this.c = i8jVar;
        this.d = paeVar;
        this.e = p8fVar;
        this.f = eafVar;
        this.g = i9aVar;
        this.h = gbbVar;
        this.i = rpfVar.n;
        this.j = rpfVar.o;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:16:0x0032, B:30:0x0067, B:32:0x006b, B:36:0x0074, B:17:0x0036, B:18:0x003a, B:23:0x004e, B:25:0x0052, B:28:0x005c, B:21:0x0044), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:16:0x0032, B:30:0x0067, B:32:0x006b, B:36:0x0074, B:17:0x0036, B:18:0x003a, B:23:0x004e, B:25:0x0052, B:28:0x005c, B:21:0x0044), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0067 A[Catch: Exception -> 0x007e, PHI: r7
      0x0067: PHI (r7v18 java.lang.Object) = (r7v16 java.lang.Object), (r7v1 java.lang.Object) binds: [B:29:0x0065, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x007e, blocks: (B:16:0x0032, B:30:0x0067, B:32:0x006b, B:36:0x0074, B:17:0x0036, B:18:0x003a, B:23:0x004e, B:25:0x0052, B:28:0x005c, B:21:0x0044), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006b A[Catch: Exception -> 0x007e, TryCatch #0 {Exception -> 0x007e, blocks: (B:16:0x0032, B:30:0x0067, B:32:0x006b, B:36:0x0074, B:17:0x0036, B:18:0x003a, B:23:0x004e, B:25:0x0052, B:28:0x005c, B:21:0x0044), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #0 {Exception -> 0x007e, blocks: (B:16:0x0032, B:30:0x0067, B:32:0x006b, B:36:0x0074, B:17:0x0036, B:18:0x003a, B:23:0x004e, B:25:0x0052, B:28:0x005c, B:21:0x0044), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088 A[Catch: Exception -> 0x0093, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0093, blocks: (B:14:0x002e, B:41:0x0088), top: B:50:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        if (r7.c(r0) != r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009e, code lost:
    
        if (r7.a(r2, r0) == r1) goto L45;
     */
    @Override // defpackage.xv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r7) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.a(la3):java.lang.Object");
    }

    @Override // defpackage.xv0
    public final boolean b(String str) {
        return this.h.c(wv0.v, str);
    }

    @Override // defpackage.xv0
    public final String c() {
        String string = bn1.Y().toString();
        String strB = jib.b();
        this.h.a(wv0.v, string, strB);
        k3b k3bVar = new k3b("response_type", "code");
        this.g.getClass();
        return "https://simkl.com/oauth2/authorize?".concat(ql2.R0(bn1.O(k3bVar, new k3b("client_id", "dbbcb942926a2d40e049a88100da1a7cd8cbc6a3615cd92f24476b52e32ff85b"), new k3b("redirect_uri", "https://cinopsysapp.com/auth/simkl"), new k3b("scope", "media:read media:write"), new k3b("code_challenge", jib.a(strB)), new k3b("code_challenge_method", "S256"), new k3b("state", string)), "&", null, null, new rne((byte) 25), 30));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xv0
    public final Object d(String str, la3 la3Var) {
        u4f u4fVar;
        if (la3Var instanceof u4f) {
            u4fVar = (u4f) la3Var;
            int i = u4fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                u4fVar.x = i - Integer.MIN_VALUE;
            } else {
                u4fVar = new u4f(this, la3Var);
            }
        } else {
            u4fVar = new u4f(this, la3Var);
        }
        Object objE = u4fVar.v;
        int i2 = u4fVar.x;
        if (i2 == 0) {
            d26.N(objE);
            u4fVar.x = 1;
            objE = e(str, u4fVar);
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
        am0 am0Var = (am0) objE;
        if (am0Var instanceof zl0) {
            return new zl0(woi.a);
        }
        if (am0Var instanceof yl0) {
            return am0Var;
        }
        qp3.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x012a A[Catch: Exception -> 0x01d0, all -> 0x01ed, Merged into TryCatch #3 {all -> 0x01ed, Exception -> 0x01d0, blocks: (B:80:0x01a8, B:82:0x01af, B:79:0x01a3, B:17:0x0046, B:86:0x01d1, B:20:0x004d, B:72:0x016c, B:23:0x0058, B:70:0x0152, B:26:0x0061, B:66:0x0123, B:68:0x012a, B:54:0x00d3, B:56:0x00d9, B:57:0x00e0, B:53:0x00ce, B:31:0x0072, B:41:0x00a0, B:44:0x00ae, B:58:0x00fb, B:60:0x0101, B:63:0x010e, B:83:0x01b7, B:34:0x0079, B:36:0x0081, B:39:0x008c), top: B:92:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0152 A[Catch: Exception -> 0x01d0, all -> 0x01ed, Merged into TryCatch #3 {all -> 0x01ed, Exception -> 0x01d0, blocks: (B:80:0x01a8, B:82:0x01af, B:79:0x01a3, B:17:0x0046, B:86:0x01d1, B:20:0x004d, B:72:0x016c, B:23:0x0058, B:70:0x0152, B:26:0x0061, B:66:0x0123, B:68:0x012a, B:54:0x00d3, B:56:0x00d9, B:57:0x00e0, B:53:0x00ce, B:31:0x0072, B:41:0x00a0, B:44:0x00ae, B:58:0x00fb, B:60:0x0101, B:63:0x010e, B:83:0x01b7, B:34:0x0079, B:36:0x0081, B:39:0x008c), top: B:92:0x0034 }, PHI: r2 r4 r5
      0x0152: PHI (r2v17 am0) = (r2v27 am0), (r2v28 am0) binds: [B:69:0x0150, B:23:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r4v11 java.lang.String) = (r4v8 java.lang.String), (r4v12 java.lang.String) binds: [B:69:0x0150, B:23:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x0152: PHI (r5v6 xpf) = (r5v8 xpf), (r5v9 xpf) binds: [B:69:0x0150, B:23:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x016c A[Catch: Exception -> 0x01d0, all -> 0x01ed, Merged into TryCatch #3 {all -> 0x01ed, Exception -> 0x01d0, blocks: (B:80:0x01a8, B:82:0x01af, B:79:0x01a3, B:17:0x0046, B:86:0x01d1, B:20:0x004d, B:72:0x016c, B:23:0x0058, B:70:0x0152, B:26:0x0061, B:66:0x0123, B:68:0x012a, B:54:0x00d3, B:56:0x00d9, B:57:0x00e0, B:53:0x00ce, B:31:0x0072, B:41:0x00a0, B:44:0x00ae, B:58:0x00fb, B:60:0x0101, B:63:0x010e, B:83:0x01b7, B:34:0x0079, B:36:0x0081, B:39:0x008c), top: B:92:0x0034 }, PHI: r2
      0x016c: PHI (r2v19 am0) = (r2v25 am0), (r2v26 am0) binds: [B:71:0x016a, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE] */
    /* JADX WARN: Code duplicated, block: B:74:0x0190  */
    /* JADX WARN: Code duplicated, block: B:75:0x0192 A[Catch: all -> 0x01a2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x01a2, blocks: (B:14:0x003f, B:75:0x0192), top: B:92:0x0034 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c9, code lost:
    
        if (h(r1, r10) == r15) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019f, code lost:
    
        if (h(r4, r10) == r15) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r17, defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.e(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:43|44|95|45|46|(1:48)|(5:50|51|(1:53)(1:54)|55|(1:57))) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:97|34|35|92|36|(3:38|39|(2:66|(2:72|73)(2:69|(1:71)(2:87|(6:97|34|35|92|36|(3:38|39|(5:41|66|(0)|72|73)(4:66|(0)|72|73)))(2:88|89))))(7:43|44|95|45|46|(1:48)|(5:50|51|(1:53)(1:54)|55|(1:57))))|86) */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ea A[Catch: Exception -> 0x01aa, TryCatch #2 {Exception -> 0x01aa, blocks: (B:39:0x00e2, B:41:0x00ea, B:43:0x00ee, B:66:0x0176, B:69:0x017e, B:72:0x0195, B:19:0x0059), top: B:94:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0147 A[Catch: Exception -> 0x0172, TryCatch #5 {Exception -> 0x0172, blocks: (B:51:0x0135, B:53:0x0147, B:55:0x0151, B:59:0x0168, B:22:0x0068, B:25:0x0077), top: B:99:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0150  */
    /* JADX WARN: Code duplicated, block: B:57:0x0165  */
    /* JADX WARN: Code duplicated, block: B:66:0x0176 A[Catch: Exception -> 0x01aa, TRY_ENTER, TryCatch #2 {Exception -> 0x01aa, blocks: (B:39:0x00e2, B:41:0x00ea, B:43:0x00ee, B:66:0x0176, B:69:0x017e, B:72:0x0195, B:19:0x0059), top: B:94:0x0059 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:97:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0166, code lost:
    
        if (r0 != r7) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0174, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01ac, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ad, code lost:
    
        r3 = r9;
        r11 = r10;
        r9 = r2;
        r10 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b1, code lost:
    
        r2 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01b5, code lost:
    
        r23 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01df, code lost:
    
        if (defpackage.bf3.p(((long) (r3 + 1)) * 1000, r2) == r7) goto L86;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0192 -> B:87:0x01e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01df -> B:87:0x01e2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.f(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce A[Catch: all -> 0x0100, PHI: r13 r14
      0x00ce: PHI (r13v2 'this' a5f) = (r13v1 'this' a5f), (r13v6 'this' a5f) binds: [B:40:0x00cc, B:22:0x0047] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r14v13 vqf) = (r14v12 vqf), (r14v23 vqf) binds: [B:40:0x00cc, B:22:0x0047] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0100, blocks: (B:16:0x0035, B:50:0x00fe, B:21:0x0044, B:41:0x00ce, B:43:0x00e2, B:45:0x00ec, B:24:0x004d, B:33:0x0089, B:35:0x0091, B:37:0x0097, B:31:0x0066), top: B:53:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:16:0x0035, B:50:0x00fe, B:21:0x0044, B:41:0x00ce, B:43:0x00e2, B:45:0x00ec, B:24:0x004d, B:33:0x0089, B:35:0x0091, B:37:0x0097, B:31:0x0066), top: B:53:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fb, code lost:
    
        if (r14 == r2) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a5f.g(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, la3 la3Var) {
        z4f z4fVar;
        if (la3Var instanceof z4f) {
            z4fVar = (z4f) la3Var;
            int i = z4fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z4fVar.x = i - Integer.MIN_VALUE;
            } else {
                z4fVar = new z4f(this, la3Var);
            }
        } else {
            z4fVar = new z4f(this, la3Var);
        }
        z4f z4fVar2 = z4fVar;
        Object obj = z4fVar2.v;
        int i2 = z4fVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            this.g.getClass();
            dmf dmfVar = new dmf(str);
            z4fVar2.x = 1;
            bm2 bm2Var = this.a.a;
            Object objE = bm2Var.e(qo6.c, "oauth2/revoke", new njc(dmfVar, (byte) 26), new s69(bm2Var, (byte) 18), z4fVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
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
}
