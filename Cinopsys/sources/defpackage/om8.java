package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class om8 implements xv0 {
    public final pm8 a;
    public final h79 b;
    public final i8j c;
    public final pae d;
    public final hp8 e;
    public final q29 f;
    public final qn8 g;
    public final jt8 h;
    public final l99 i;
    public final i9a j;
    public final gbb k;

    public om8(pm8 pm8Var, h79 h79Var, i8j i8jVar, pae paeVar, hp8 hp8Var, q29 q29Var, qn8 qn8Var, jt8 jt8Var, l99 l99Var, i9a i9aVar, gbb gbbVar) {
        pm8Var.getClass();
        h79Var.getClass();
        i8jVar.getClass();
        paeVar.getClass();
        hp8Var.getClass();
        q29Var.getClass();
        qn8Var.getClass();
        jt8Var.getClass();
        l99Var.getClass();
        i9aVar.getClass();
        gbbVar.getClass();
        this.a = pm8Var;
        this.b = h79Var;
        this.c = i8jVar;
        this.d = paeVar;
        this.e = hp8Var;
        this.f = q29Var;
        this.g = qn8Var;
        this.h = jt8Var;
        this.i = l99Var;
        this.j = i9aVar;
        this.k = gbbVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005b A[Catch: Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:23:0x0043, B:33:0x007d, B:24:0x0047, B:29:0x0057, B:31:0x005b, B:27:0x004f), top: B:57:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
    
        if (r12 != r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        if (r8.c(r6) != r10) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0093, code lost:
    
        if (r12.a(r0, r6) != r10) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009e, code lost:
    
        if (r12.a(r6) != r10) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00db, code lost:
    
        if (r12.a(r6) != r10) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e6, code lost:
    
        if (r11.b(r6) == r10) goto L47;
     */
    @Override // defpackage.xv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r12) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om8.a(la3):java.lang.Object");
    }

    @Override // defpackage.xv0
    public final boolean b(String str) {
        return this.k.c(wv0.w, str);
    }

    @Override // defpackage.xv0
    public final String c() {
        String string = bn1.Y().toString();
        String strB = jib.b();
        this.k.a(wv0.w, string, strB);
        this.j.getClass();
        return "https://mdblist.com/oauth/authorize/?".concat(ql2.R0(bn1.O(new k3b("client_id", "3VvyGbulEvaQjDKX9L3gPm9Fdz4DtlPSirhdxlNL"), new k3b("redirect_uri", "https://cinopsysapp.com/auth/mdblist"), new k3b("response_type", "code"), new k3b("scope", "write"), new k3b("state", string), new k3b("code_challenge", jib.a(strB)), new k3b("code_challenge_method", "S256")), "&", null, null, new il8((byte) 1), 30));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.xv0
    public final Object d(String str, la3 la3Var) {
        km8 km8Var;
        if (la3Var instanceof km8) {
            km8Var = (km8) la3Var;
            int i = km8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                km8Var.x = i - Integer.MIN_VALUE;
            } else {
                km8Var = new km8(this, la3Var);
            }
        } else {
            km8Var = new km8(this, la3Var);
        }
        Object objE = km8Var.v;
        int i2 = km8Var.x;
        if (i2 == 0) {
            d26.N(objE);
            km8Var.x = 1;
            objE = e(str, km8Var);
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

    /* JADX WARN: Code duplicated, block: B:52:0x00cc A[Catch: Exception -> 0x013d, all -> 0x0159, Merged into TryCatch #1 {all -> 0x0159, Exception -> 0x013d, blocks: (B:17:0x0040, B:65:0x013e, B:22:0x004d, B:56:0x010b, B:25:0x0058, B:54:0x00ee, B:28:0x0061, B:50:0x00c5, B:52:0x00cc, B:29:0x0067, B:39:0x0090, B:42:0x009e, B:44:0x00a4, B:47:0x00b1, B:61:0x0124, B:32:0x006e, B:34:0x0076, B:37:0x0081), top: B:71:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee A[Catch: Exception -> 0x013d, all -> 0x0159, Merged into TryCatch #1 {all -> 0x0159, Exception -> 0x013d, blocks: (B:17:0x0040, B:65:0x013e, B:22:0x004d, B:56:0x010b, B:25:0x0058, B:54:0x00ee, B:28:0x0061, B:50:0x00c5, B:52:0x00cc, B:29:0x0067, B:39:0x0090, B:42:0x009e, B:44:0x00a4, B:47:0x00b1, B:61:0x0124, B:32:0x006e, B:34:0x0076, B:37:0x0081), top: B:71:0x0032 }, PHI: r2 r4 r5
      0x00ee: PHI (r2v10 java.lang.Object) = (r2v9 java.lang.Object), (r2v15 java.lang.Object) binds: [B:53:0x00ec, B:25:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v13 java.lang.String) binds: [B:53:0x00ec, B:25:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r5v9 k79) = (r5v8 k79), (r5v11 k79) binds: [B:53:0x00ec, B:25:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x010b A[Catch: Exception -> 0x013d, all -> 0x0159, Merged into TryCatch #1 {all -> 0x0159, Exception -> 0x013d, blocks: (B:17:0x0040, B:65:0x013e, B:22:0x004d, B:56:0x010b, B:25:0x0058, B:54:0x00ee, B:28:0x0061, B:50:0x00c5, B:52:0x00cc, B:29:0x0067, B:39:0x0090, B:42:0x009e, B:44:0x00a4, B:47:0x00b1, B:61:0x0124, B:32:0x006e, B:34:0x0076, B:37:0x0081), top: B:71:0x0032 }, PHI: r2
      0x010b: PHI (r2v11 java.lang.Object) = (r2v10 java.lang.Object), (r2v16 java.lang.Object) binds: [B:55:0x0109, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0121  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object e(String str, la3 la3Var) {
        lm8 lm8Var;
        Object yl0Var;
        String str2;
        k79 k79Var;
        i8j i8jVar;
        wv0 wv0Var;
        String strA;
        String str3;
        h79 h79Var;
        String strC;
        long jA;
        pae paeVar;
        wv0 wv0Var2;
        Object obj;
        i9a i9aVar = this.j;
        if (la3Var instanceof lm8) {
            lm8Var = (lm8) la3Var;
            int i = lm8Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                lm8Var.A = i - Integer.MIN_VALUE;
            } else {
                lm8Var = new lm8(this, la3Var);
            }
        } else {
            lm8Var = new lm8(this, la3Var);
        }
        lm8 lm8Var2 = lm8Var;
        Object objA = lm8Var2.y;
        int i2 = lm8Var2.A;
        gbb gbbVar = this.k;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objA);
                wv0 wv0Var3 = wv0.w;
                String strD = gbbVar.d(wv0Var3);
                if (strD == null) {
                    yl0 yl0Var2 = new yl0("MDBList token exchange without prior authorize call");
                    gbbVar.b(wv0Var3);
                    return yl0Var2;
                }
                pm8 pm8Var = this.a;
                i9aVar.getClass();
                lm8Var2.A = 1;
                objA = pm8.a(pm8Var, str, strD, lm8Var2);
                if (objA != obj2) {
                }
                return obj2;
            }
            if (i2 == 1) {
                d26.N(objA);
            } else {
                if (i2 == 2) {
                    String str4 = lm8Var2.w;
                    k79 k79Var2 = lm8Var2.v;
                    d26.N(objA);
                    k79Var = k79Var2;
                    str2 = str4;
                    yl0Var = (am0) objA;
                    if (yl0Var instanceof zl0) {
                        i8jVar = this.c;
                        wv0Var = wv0.w;
                        strA = ((f89) ((zl0) yl0Var).a()).a();
                        lm8Var2.v = k79Var;
                        lm8Var2.w = str2;
                        lm8Var2.x = (zl0) yl0Var;
                        lm8Var2.A = 3;
                        if (i8jVar.a(wv0Var, strA, lm8Var2) != obj2) {
                            str3 = str2;
                            h79Var = this.b;
                            strC = k79Var.c();
                            jA = k79Var.a();
                            lm8Var2.v = null;
                            lm8Var2.w = null;
                            lm8Var2.x = (zl0) yl0Var;
                            lm8Var2.A = 4;
                            if (h79Var.m(jA, lm8Var2, strC, str3) != obj2) {
                                paeVar = this.d;
                                wv0Var2 = wv0.w;
                                lm8Var2.v = null;
                                lm8Var2.w = null;
                                lm8Var2.x = (zl0) yl0Var;
                                lm8Var2.A = 5;
                                if (paeVar.b(wv0Var2, lm8Var2) != obj2) {
                                    obj = yl0Var;
                                }
                            }
                        }
                        return obj2;
                    }
                    gbbVar.b(wv0.w);
                    return yl0Var;
                }
                if (i2 == 3) {
                    yl0Var = lm8Var2.x;
                    str2 = lm8Var2.w;
                    k79Var = lm8Var2.v;
                    d26.N(objA);
                    str3 = str2;
                    h79Var = this.b;
                    strC = k79Var.c();
                    jA = k79Var.a();
                    lm8Var2.v = null;
                    lm8Var2.w = null;
                    lm8Var2.x = (zl0) yl0Var;
                    lm8Var2.A = 4;
                    if (h79Var.m(jA, lm8Var2, strC, str3) != obj2) {
                        paeVar = this.d;
                        wv0Var2 = wv0.w;
                        lm8Var2.v = null;
                        lm8Var2.w = null;
                        lm8Var2.x = (zl0) yl0Var;
                        lm8Var2.A = 5;
                        if (paeVar.b(wv0Var2, lm8Var2) != obj2) {
                            obj = yl0Var;
                        }
                    }
                    return obj2;
                }
                if (i2 == 4) {
                    yl0Var = lm8Var2.x;
                    d26.N(objA);
                    paeVar = this.d;
                    wv0Var2 = wv0.w;
                    lm8Var2.v = null;
                    lm8Var2.w = null;
                    lm8Var2.x = (zl0) yl0Var;
                    lm8Var2.A = 5;
                    if (paeVar.b(wv0Var2, lm8Var2) != obj2) {
                        obj = yl0Var;
                    }
                    return obj2;
                }
                if (i2 != 5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                obj = lm8Var2.x;
                d26.N(objA);
            }
            yl0Var = obj;
            gbbVar.b(wv0.w);
            return yl0Var;
            pbd pbdVar = (pbd) objA;
            k79 k79Var3 = (k79) pbdVar.d;
            if (pbdVar.a() && k79Var3 != null) {
                String strB = k79Var3.b();
                if (strB == null) {
                    yl0 yl0Var3 = new yl0("MDBList token response carried no refresh_token");
                    gbbVar.b(wv0.w);
                    return yl0Var3;
                }
                String strC2 = k79Var3.c();
                lm8Var2.v = k79Var3;
                lm8Var2.w = strB;
                lm8Var2.A = 2;
                Object objF = f(strC2, lm8Var2);
                if (objF != obj2) {
                    str2 = strB;
                    objA = objF;
                    k79Var = k79Var3;
                    yl0Var = (am0) objA;
                    if (yl0Var instanceof zl0) {
                        i8jVar = this.c;
                        wv0Var = wv0.w;
                        strA = ((f89) ((zl0) yl0Var).a()).a();
                        lm8Var2.v = k79Var;
                        lm8Var2.w = str2;
                        lm8Var2.x = (zl0) yl0Var;
                        lm8Var2.A = 3;
                        if (i8jVar.a(wv0Var, strA, lm8Var2) != obj2) {
                            str3 = str2;
                            h79Var = this.b;
                            strC = k79Var.c();
                            jA = k79Var.a();
                            lm8Var2.v = null;
                            lm8Var2.w = null;
                            lm8Var2.x = (zl0) yl0Var;
                            lm8Var2.A = 4;
                            if (h79Var.m(jA, lm8Var2, strC, str3) != obj2) {
                                paeVar = this.d;
                                wv0Var2 = wv0.w;
                                lm8Var2.v = null;
                                lm8Var2.w = null;
                                lm8Var2.x = (zl0) yl0Var;
                                lm8Var2.A = 5;
                                if (paeVar.b(wv0Var2, lm8Var2) != obj2) {
                                    obj = yl0Var;
                                    yl0Var = obj;
                                }
                            }
                        }
                    }
                }
                return obj2;
            }
            yl0Var = new yl0("Failed to exchange MDBList code: " + pbdVar.a);
            gbbVar.b(wv0.w);
            return yl0Var;
        } catch (Exception e) {
            return new yl0("Network error: " + e.getMessage(), e);
        } finally {
            gbbVar.b(wv0.w);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:4|(1:6)(1:7))(1:7)|8|(4:(2:114|(1:(4:(1:(2:15|131)(2:16|17))(5:18|123|19|20|84)|85|107|(7:117|40|41|127|42|(4:44|112|45|(8:75|115|76|(2:86|87)(4:80|81|121|82)|88|89|69|(2:101|102)(2:103|(4:106|85|107|(6:117|40|41|127|42|(4:44|112|45|(6:75|115|76|(1:78)|86|87)(6:75|115|76|(1:78)|86|87)))(2:108|109))))(4:110|48|(1:50)|(4:52|119|53|(1:55))))|105)(2:108|109))(2:25|26))(5:28|29|119|53|(1:55)))(8:33|125|34|35|112|45|(6:75|115|76|(1:78)|86|87)(6:75|115|76|(1:78)|86|87)|105)|23|24|(2:101|102)(3:103|(4:106|85|107|(6:117|40|41|127|42|(4:44|112|45|(6:75|115|76|(1:78)|86|87)(6:75|115|76|(1:78)|86|87)))(2:108|109))|105))(2:38|(7:117|40|41|127|42|(4:44|112|45|(6:75|115|76|(1:78)|86|87)(6:75|115|76|(1:78)|86|87))|105)(2:108|109))|57|(1:61)|62|63|129|64|65) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:110|48|(1:50)|(4:52|119|53|(1:55))) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:44|112|45|(6:75|115|76|(1:78)|86|87)(6:75|115|76|(1:78)|86|87)) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:52|119|53|(1:55)) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:80|81|121|82) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:117|40|41|127|42|(4:44|112|45|(6:75|115|76|(1:78)|86|87)(6:75|115|76|(1:78)|86|87))) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:75|115|76|(1:78)|86|87) */
    /* JADX WARN: Code duplicated, block: B:101:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:103:0x0201  */
    /* JADX WARN: Code duplicated, block: B:106:0x021b  */
    /* JADX WARN: Code duplicated, block: B:108:0x022a  */
    /* JADX WARN: Code duplicated, block: B:117:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:55:0x0140  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0141, code lost:
    
        if (r0 != r4) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0181, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0182, code lost:
    
        r11 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0183, code lost:
    
        r6 = 4;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0187, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0188, code lost:
    
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018b, code lost:
    
        r6 = r11;
        r11 = r10;
        r10 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0190, code lost:
    
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b5, code lost:
    
        if (defpackage.bf3.p(r12, r2) != r4) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01db, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01dc, code lost:
    
        r6 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01de, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01df, code lost:
    
        r21 = r8;
        r6 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e3, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e5, code lost:
    
        r11 = r2;
        r3 = r7;
        r2 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ea, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01eb, code lost:
    
        r23 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ed, code lost:
    
        r21 = r8;
        r6 = r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00ee -> B:112:0x00f3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r26, defpackage.la3 r27) {
        /*
            Method dump skipped, instruction units count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om8.f(java.lang.String, la3):java.lang.Object");
    }
}
