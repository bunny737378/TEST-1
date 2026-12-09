package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ubj implements xv0 {
    public final vbj a;
    public final b3k b;
    public final i8j c;
    public final pae d;
    public final i9a e;
    public final ehj f;
    public final pxj g;
    public final gbb h;
    public final guj i;

    public ubj(vbj vbjVar, b3k b3kVar, i8j i8jVar, pae paeVar, i9a i9aVar, ehj ehjVar, pxj pxjVar, gbb gbbVar, guj gujVar) {
        vbjVar.getClass();
        b3kVar.getClass();
        i8jVar.getClass();
        paeVar.getClass();
        i9aVar.getClass();
        ehjVar.getClass();
        pxjVar.getClass();
        gbbVar.getClass();
        gujVar.getClass();
        this.a = vbjVar;
        this.b = b3kVar;
        this.c = i8jVar;
        this.d = paeVar;
        this.e = i9aVar;
        this.f = ehjVar;
        this.g = pxjVar;
        this.h = gbbVar;
        this.i = gujVar;
    }

    public static yl0 f(Object obj, Exception exc) {
        return new yl0(bjb.o("Failed to fetch WeTrakr account: ", obj), exc);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (j(r0) != r6) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r8.c(r0) != r6) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r8.a(r1, r0) == r6) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        return r6;
     */
    @Override // defpackage.xv0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.rbj
            if (r0 == 0) goto L13
            r0 = r8
            rbj r0 = (defpackage.rbj) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            rbj r0 = new rbj
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L38
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> L5e
            goto L5e
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L34:
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> L51
            goto L51
        L38:
            defpackage.d26.N(r8)     // Catch: java.lang.Exception -> L47
            goto L47
        L3c:
            defpackage.d26.N(r8)
            r0.x = r5     // Catch: java.lang.Exception -> L47
            java.lang.Object r8 = r7.j(r0)     // Catch: java.lang.Exception -> L47
            if (r8 == r6) goto L5d
        L47:
            b3k r8 = r7.b     // Catch: java.lang.Exception -> L51
            r0.x = r4     // Catch: java.lang.Exception -> L51
            java.lang.Object r8 = r8.c(r0)     // Catch: java.lang.Exception -> L51
            if (r8 == r6) goto L5d
        L51:
            pae r8 = r7.d     // Catch: java.lang.Exception -> L5e
            wv0 r1 = defpackage.wv0.x     // Catch: java.lang.Exception -> L5e
            r0.x = r3     // Catch: java.lang.Exception -> L5e
            java.lang.Object r8 = r8.a(r1, r0)     // Catch: java.lang.Exception -> L5e
            if (r8 != r6) goto L5e
        L5d:
            return r6
        L5e:
            ehj r8 = r7.f
            n5g r8 = r8.a
            r8.j(r2)
            pxj r7 = r7.g
            pe8 r7 = r7.e
            java.lang.Object r7 = r7.t
            n5g r7 = (defpackage.n5g) r7
            r0 = 0
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            r7.n(r2, r8)
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ubj.a(la3):java.lang.Object");
    }

    @Override // defpackage.xv0
    public final boolean b(String str) {
        return this.h.c(wv0.x, str);
    }

    @Override // defpackage.xv0
    public final String c() {
        String string = bn1.Y().toString();
        String strB = jib.b();
        this.h.a(wv0.x, string, strB);
        this.e.getClass();
        return "https://api.wetrakr.com/oauth/authorize?".concat(ql2.R0(bn1.O(new k3b("client_id", "3ad887f906190ffab2081b3de74fa6c3"), new k3b("redirect_uri", "https://cinopsysapp.com/auth/wetrakr"), new k3b("code_challenge", jib.a(strB)), new k3b("code_challenge_method", "S256"), new k3b("state", string)), "&", null, null, new ryi((byte) 5), 30));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // defpackage.xv0
    public final Object d(String str, la3 la3Var) {
        pbj pbjVar;
        Object acdVar;
        if (la3Var instanceof pbj) {
            pbjVar = (pbj) la3Var;
            int i = pbjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pbjVar.x = i - Integer.MIN_VALUE;
            } else {
                pbjVar = new pbj(this, la3Var);
            }
        } else {
            pbjVar = new pbj(this, la3Var);
        }
        Object objG = pbjVar.v;
        int i2 = pbjVar.x;
        gbb gbbVar = this.h;
        try {
            try {
                if (i2 == 0) {
                    d26.N(objG);
                    pbjVar.x = 1;
                    objG = g(str, pbjVar);
                    Object obj = jc3.q;
                    if (objG == obj) {
                        return obj;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(objG);
                }
                acdVar = (am0) objG;
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            Throwable thA = dcd.a(acdVar);
            if (thA != null) {
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                acdVar = new yl0("WeTrakr sign-in failed: " + thA.getMessage(), thA);
            }
            gbbVar.b(wv0.x);
            return acdVar;
        } catch (Throwable th2) {
            gbbVar.b(wv0.x);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, la3 la3Var) {
        nbj nbjVar;
        if (la3Var instanceof nbj) {
            nbjVar = (nbj) la3Var;
            int i = nbjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nbjVar.x = i - Integer.MIN_VALUE;
            } else {
                nbjVar = new nbj(this, la3Var);
            }
        } else {
            nbjVar = new nbj(this, la3Var);
        }
        Object objT = nbjVar.v;
        int i2 = nbjVar.x;
        if (i2 == 0) {
            d26.N(objT);
            oca ocaVar = oca.t;
            ii iiVar = new ii(this, str2, str, null, (byte) 28);
            nbjVar.x = 1;
            objT = i53.T(ocaVar, iiVar, nbjVar);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        return ((dcd) objT).q;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00db, code lost:
    
        if (r15 != r12) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [ubj] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2, types: [h3k] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r14, defpackage.la3 r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ubj.g(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, la3 la3Var) {
        qbj qbjVar;
        if (la3Var instanceof qbj) {
            qbjVar = (qbj) la3Var;
            int i = qbjVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qbjVar.x = i - Integer.MIN_VALUE;
            } else {
                qbjVar = new qbj(this, la3Var);
            }
        } else {
            qbjVar = new qbj(this, la3Var);
        }
        Object objA = qbjVar.v;
        int i2 = qbjVar.x;
        try {
            if (i2 == 0) {
                d26.N(objA);
                vbj vbjVar = this.a;
                qbjVar.x = 1;
                objA = vbjVar.a(str, qbjVar);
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
            pbd pbdVar = (pbd) objA;
            w9j w9jVar = (w9j) pbdVar.d;
            if (pbdVar.a()) {
                if ((w9jVar != null ? w9jVar.a() : null) != null) {
                    return new zl0(w9jVar);
                }
            }
            return pbdVar.a() ? new yl0("WeTrakr account settings carried no id") : f(new Integer(pbdVar.a), null);
        } catch (IOException e) {
            return f(e.getMessage(), e);
        } catch (IllegalArgumentException e2) {
            return f(e2.getMessage(), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9 A[PHI: r5
      0x00c9: PHI (r5v3 sbj) = (r5v2 sbj), (r5v0 sbj) binds: [B:34:0x00c7, B:20:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec A[PHI: r5
      0x00ec: PHI (r5v4 sbj) = (r5v3 sbj), (r5v0 sbj) binds: [B:36:0x00ea, B:19:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00fe, code lost:
    
        if (r13.d.b(r14, r5) == r12) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.h3k r14, java.lang.String r15, defpackage.w9j r16, defpackage.la3 r17) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ubj.i(h3k, java.lang.String, w9j, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object j(la3 la3Var) {
        tbj tbjVar;
        String str;
        String str2;
        String str3;
        bm2 bm2Var;
        h3k h3kVar;
        String strB;
        if (la3Var instanceof tbj) {
            tbjVar = (tbj) la3Var;
            int i = tbjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                tbjVar.y = i - Integer.MIN_VALUE;
            } else {
                tbjVar = new tbj(this, la3Var);
            }
        } else {
            tbjVar = new tbj(this, la3Var);
        }
        tbj tbjVar2 = tbjVar;
        Object objH = tbjVar2.w;
        int i2 = tbjVar2.y;
        vbj vbjVar = this.a;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objH);
            tbjVar2.y = 1;
            objH = this.b.h(tbjVar2);
            if (objH != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objH);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objH);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str3 = tbjVar2.v;
            d26.N(objH);
        }
        h3kVar = (h3k) ((pbd) objH).d;
        if (h3kVar != null) {
            String strC = h3kVar.c();
            strB = h3kVar.b();
            if (strB != null) {
                str3 = strB;
            }
            str2 = str3;
            str = strC;
            tbjVar2.v = null;
            tbjVar2.y = 3;
            bm2Var = vbjVar.a;
            if (bm2Var.e(qo6.c, "oauth/logout", new rdi(str, str2, (byte) 5), new xdi(bm2Var, (byte) 11), tbjVar2) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        abg abgVar = (abg) objH;
        if (abgVar != null) {
            str = abgVar.a;
            str2 = abgVar.b;
            if (gu3.A() >= abgVar.c - 300000) {
                tbjVar2.v = str2;
                tbjVar2.y = 2;
                bm2 bm2Var2 = vbjVar.a;
                objH = bm2Var2.e(qo6.c, "oauth/token/refresh", new i9i(str2, (byte) 24), new xdi(bm2Var2, (byte) 12), tbjVar2);
                if (objH != jc3Var) {
                    str3 = str2;
                    h3kVar = (h3k) ((pbd) objH).d;
                    if (h3kVar != null) {
                        String strC2 = h3kVar.c();
                        strB = h3kVar.b();
                        if (strB != null) {
                            str3 = strB;
                        }
                        str2 = str3;
                        str = strC2;
                        tbjVar2.v = null;
                        tbjVar2.y = 3;
                        bm2Var = vbjVar.a;
                        if (bm2Var.e(qo6.c, "oauth/logout", new rdi(str, str2, (byte) 5), new xdi(bm2Var, (byte) 11), tbjVar2) == jc3Var) {
                        }
                    }
                }
            } else {
                tbjVar2.v = null;
                tbjVar2.y = 3;
                bm2Var = vbjVar.a;
                if (bm2Var.e(qo6.c, "oauth/logout", new rdi(str, str2, (byte) 5), new xdi(bm2Var, (byte) 11), tbjVar2) == jc3Var) {
                }
            }
            return jc3Var;
        }
        return woiVar;
    }
}
