package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a25 {
    public final wv0 a;
    public final int b;
    public final ne4 c;
    public final hc3 d;
    public final ef8 e;
    public final v4a f;
    public final v4a g;
    public volatile String h;
    public volatile long i;
    public volatile boolean j;

    public a25(wv0 wv0Var, long j, ne4 ne4Var, hc3 hc3Var, ef8 ef8Var) {
        hc3Var.getClass();
        this.a = wv0Var;
        this.b = (int) j;
        this.c = ne4Var;
        this.d = hc3Var;
        this.e = ef8Var;
        this.f = new v4a();
        this.g = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(a25 a25Var, la3 la3Var) {
        p15 p15Var;
        if (la3Var instanceof p15) {
            p15Var = (p15) la3Var;
            int i = p15Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                p15Var.y = i - Integer.MIN_VALUE;
            } else {
                p15Var = new p15(a25Var, la3Var);
            }
        } else {
            p15Var = new p15(a25Var, la3Var);
        }
        Object obj = p15Var.w;
        jc3 jc3Var = jc3.q;
        int i2 = p15Var.y;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            p15Var.v = a25Var;
            p15Var.y = 1;
            if (a25Var.e(p15Var) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            a25Var = p15Var.v;
            d26.N(obj);
        }
        if (a25Var.i > 0 && gu3.A() >= a25Var.i - ((long) a25Var.b)) {
            i53.A(a25Var.d, null, null, new k6((Object) a25Var, ja3Var, (byte) 22), 3);
        }
        return a25Var.h;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[Catch: all -> 0x00cc, PHI: r10 r11 r12
      0x00a0: PHI (r10v4 v4a) = (r10v3 v4a), (r10v10 v4a) binds: [B:39:0x009e, B:24:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r11v6 a25) = (r11v16 a25), (r11v17 a25) binds: [B:39:0x009e, B:24:0x0048] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r12v8 java.lang.Object) = (r12v6 java.lang.Object), (r12v1 java.lang.Object) binds: [B:39:0x009e, B:24:0x0048] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00cc, blocks: (B:16:0x0032, B:48:0x00c5, B:21:0x003f, B:44:0x00b2, B:24:0x0048, B:40:0x00a0, B:42:0x00a4, B:45:0x00b6, B:33:0x0083, B:35:0x0087, B:37:0x008f, B:38:0x0092), top: B:54:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4 A[Catch: all -> 0x00cc, TryCatch #0 {all -> 0x00cc, blocks: (B:16:0x0032, B:48:0x00c5, B:21:0x003f, B:44:0x00b2, B:24:0x0048, B:40:0x00a0, B:42:0x00a4, B:45:0x00b6, B:33:0x0083, B:35:0x0087, B:37:0x008f, B:38:0x0092), top: B:54:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[Catch: all -> 0x00cc, TryCatch #0 {all -> 0x00cc, blocks: (B:16:0x0032, B:48:0x00c5, B:21:0x003f, B:44:0x00b2, B:24:0x0048, B:40:0x00a0, B:42:0x00a4, B:45:0x00b6, B:33:0x0083, B:35:0x0087, B:37:0x008f, B:38:0x0092), top: B:54:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b0, code lost:
    
        if (r12 != r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
    
        if (r12 == r1) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object i(defpackage.a25 r10, java.lang.String r11, defpackage.la3 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a25.i(a25, java.lang.String, la3):java.lang.Object");
    }

    public abstract Object b(abg abgVar, w15 w15Var);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) throws Throwable {
        q15 q15Var;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof q15) {
            q15Var = (q15) la3Var;
            int i = q15Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                q15Var.y = i - Integer.MIN_VALUE;
            } else {
                q15Var = new q15(this, la3Var);
            }
        } else {
            q15Var = new q15(this, la3Var);
        }
        Object obj = q15Var.w;
        int i2 = q15Var.y;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                v4aVar = this.g;
                q15Var.v = v4aVar;
                q15Var.y = 1;
                if (v4aVar.c(q15Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = q15Var.v;
                try {
                    d26.N(obj);
                    woi woiVar = woi.a;
                    v4aVar2.g(null);
                    return woiVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = q15Var.v;
            d26.N(obj);
            v4aVar = v4aVar3;
            q15Var.v = v4aVar;
            q15Var.y = 2;
            if (o(q15Var) != obj2) {
                v4aVar2 = v4aVar;
                woi woiVar2 = woi.a;
                v4aVar2.g(null);
                return woiVar2;
            }
            return obj2;
        } catch (Throwable th3) {
            v4a v4aVar4 = v4aVar;
            th = th3;
            v4aVar2 = v4aVar4;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, la3 la3Var) {
        r15 r15Var;
        if (la3Var instanceof r15) {
            r15Var = (r15) la3Var;
            int i = r15Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r15Var.x = i - Integer.MIN_VALUE;
            } else {
                r15Var = new r15(this, la3Var);
            }
        } else {
            r15Var = new r15(this, la3Var);
        }
        Object obj = r15Var.v;
        int i2 = r15Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            this.e.b(str);
            r15Var.x = 1;
            Object objO = o(r15Var);
            Object obj2 = jc3.q;
            if (objO == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        pae paeVar = (pae) this.c.getValue();
        i53.A(paeVar.b, null, null, new lbc((byte) 29, ja3Var, (Object) this.a, (Object) paeVar), 3);
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:14:0x0030, B:36:0x0083, B:38:0x0087, B:40:0x008c), top: B:52:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(la3 la3Var) throws Throwable {
        s15 s15Var;
        v4a v4aVar;
        v4a v4aVar2;
        v4a v4aVar3;
        a25 a25Var;
        a25 a25Var2;
        abg abgVar;
        long j;
        woi woiVar = woi.a;
        if (la3Var instanceof s15) {
            s15Var = (s15) la3Var;
            int i = s15Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                s15Var.z = i - Integer.MIN_VALUE;
            } else {
                s15Var = new s15(this, la3Var);
            }
        } else {
            s15Var = new s15(this, la3Var);
        }
        Object objH = s15Var.x;
        jc3 jc3Var = jc3.q;
        int i2 = s15Var.z;
        try {
            if (i2 == 0) {
                d26.N(objH);
                if (this.j) {
                    return woiVar;
                }
                v4aVar = this.f;
                s15Var.v = v4aVar;
                s15Var.z = 1;
                if (v4aVar.c(s15Var) != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    a25Var2 = s15Var.w;
                    v4aVar2 = s15Var.v;
                    try {
                        d26.N(objH);
                        abgVar = (abg) objH;
                        if (abgVar != null) {
                            j = abgVar.c;
                        } else {
                            j = 0;
                        }
                        a25Var2.i = j;
                        this.j = true;
                        v4aVar = v4aVar2;
                        v4aVar.g(null);
                        return woiVar;
                    } catch (Throwable th) {
                        th = th;
                        v4aVar2.g(null);
                        throw th;
                    }
                }
                a25Var = s15Var.w;
                v4aVar3 = s15Var.v;
                try {
                    d26.N(objH);
                    a25Var.h = (String) objH;
                    s15Var.v = v4aVar3;
                    s15Var.w = this;
                    s15Var.z = 3;
                    objH = h(s15Var);
                    if (objH != jc3Var) {
                        a25Var2 = this;
                        v4aVar2 = v4aVar3;
                        abgVar = (abg) objH;
                        if (abgVar != null) {
                            j = abgVar.c;
                        } else {
                            j = 0;
                        }
                        a25Var2.i = j;
                        this.j = true;
                        v4aVar = v4aVar2;
                        v4aVar.g(null);
                        return woiVar;
                    }
                    return jc3Var;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2 = v4aVar3;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar4 = s15Var.v;
            d26.N(objH);
            v4aVar = v4aVar4;
            if (!this.j) {
                s15Var.v = v4aVar;
                s15Var.w = this;
                s15Var.z = 2;
                Object objG = g(s15Var);
                if (objG != jc3Var) {
                    v4aVar3 = v4aVar;
                    objH = objG;
                    a25Var = this;
                    a25Var.h = (String) objH;
                    s15Var.v = v4aVar3;
                    s15Var.w = this;
                    s15Var.z = 3;
                    objH = h(s15Var);
                    if (objH != jc3Var) {
                        a25Var2 = this;
                        v4aVar2 = v4aVar3;
                        abgVar = (abg) objH;
                        if (abgVar != null) {
                            j = abgVar.c;
                        } else {
                            j = 0;
                        }
                        a25Var2.i = j;
                        this.j = true;
                        v4aVar = v4aVar2;
                    }
                }
                return jc3Var;
            }
            v4aVar.g(null);
            return woiVar;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    public Object f(ja3 ja3Var) {
        return null;
    }

    public abstract Object g(ja3 ja3Var);

    public abstract Object h(la3 la3Var);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (k(r0) == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.la3 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.u15
            if (r0 == 0) goto L13
            r0 = r6
            u15 r0 = (defpackage.u15) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            u15 r0 = new u15
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r6)
            goto L49
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L31:
            defpackage.d26.N(r6)
            goto L40
        L35:
            defpackage.d26.N(r6)
            r0.x = r3
            java.lang.Object r6 = r5.e(r0)
            if (r6 == r4) goto L48
        L40:
            r0.x = r2
            java.lang.Object r5 = r5.k(r0)
            if (r5 != r4) goto L49
        L48:
            return r4
        L49:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a25.j(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        if (r15 == r3) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(defpackage.la3 r15) {
        /*
            r14 = this;
            woi r0 = defpackage.woi.a
            v4a r1 = r14.g
            boolean r2 = r15 instanceof defpackage.v15
            if (r2 == 0) goto L17
            r2 = r15
            v15 r2 = (defpackage.v15) r2
            int r3 = r2.y
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.y = r3
            goto L1c
        L17:
            v15 r2 = new v15
            r2.<init>(r14, r15)
        L1c:
            java.lang.Object r15 = r2.w
            jc3 r3 = defpackage.jc3.q
            int r4 = r2.y
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L3b
            if (r4 == r6) goto L35
            if (r4 != r5) goto L2f
            defpackage.d26.N(r15)     // Catch: java.lang.Throwable -> L7f
            goto L79
        L2f:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r7
        L35:
            a25 r14 = r2.v
            defpackage.d26.N(r15)     // Catch: java.lang.Throwable -> L7f
            goto L6a
        L3b:
            defpackage.d26.N(r15)
            boolean r15 = r1.f()
            if (r15 != 0) goto L45
            return r0
        L45:
            long r8 = r14.i     // Catch: java.lang.Throwable -> L7f
            r10 = 0
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 <= 0) goto L5d
            long r8 = defpackage.gu3.A()     // Catch: java.lang.Throwable -> L7f
            long r10 = r14.i     // Catch: java.lang.Throwable -> L7f
            int r15 = r14.b     // Catch: java.lang.Throwable -> L7f
            long r12 = (long) r15     // Catch: java.lang.Throwable -> L7f
            long r10 = r10 - r12
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 < 0) goto L5d
            r15 = r6
            goto L5e
        L5d:
            r15 = 0
        L5e:
            if (r15 == 0) goto L7b
            r2.v = r14     // Catch: java.lang.Throwable -> L7f
            r2.y = r6     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r15 = r14.h(r2)     // Catch: java.lang.Throwable -> L7f
            if (r15 == r3) goto L78
        L6a:
            abg r15 = (defpackage.abg) r15     // Catch: java.lang.Throwable -> L7f
            if (r15 == 0) goto L7b
            r2.v = r7     // Catch: java.lang.Throwable -> L7f
            r2.y = r5     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r15 = r14.l(r15, r2)     // Catch: java.lang.Throwable -> L7f
            if (r15 != r3) goto L79
        L78:
            return r3
        L79:
            java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> L7f
        L7b:
            r1.g(r7)
            return r0
        L7f:
            r14 = move-exception
            r1.g(r7)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a25.k(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object l(abg abgVar, la3 la3Var) {
        w15 w15Var;
        String strA;
        w1d w1dVar;
        if (la3Var instanceof w15) {
            w15Var = (w15) la3Var;
            int i = w15Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                w15Var.z = i - Integer.MIN_VALUE;
            } else {
                w15Var = new w15(this, la3Var);
            }
        } else {
            w15Var = new w15(this, la3Var);
        }
        w15 w15Var2 = w15Var;
        Object objB = w15Var2.x;
        int i2 = w15Var2.z;
        ef8 ef8Var = this.e;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objB);
                w15Var2.v = abgVar;
                w15Var2.z = 1;
                objB = b(abgVar, w15Var2);
                if (objB != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                abgVar = w15Var2.v;
                d26.N(objB);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        d26.N(objB);
                        return null;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w1dVar = w15Var2.w;
                d26.N(objB);
            }
            return w1dVar.c();
            pbd pbdVar = (pbd) objB;
            w1d w1dVar2 = (w1d) pbdVar.d;
            if (!pbdVar.a() || w1dVar2 == null) {
                int i3 = pbdVar.a;
                v1 v1Var = pbdVar.e;
                String strX1 = (v1Var == null || (strA = v1Var.a()) == null) ? "" : xcg.x1(200, strA);
                ef8Var.b("Token refresh failed: HTTP " + i3 + " - " + strX1);
                if (i3 == 401 || (i3 == 400 && xcg.K0(strX1, "invalid_grant", false))) {
                    w15Var2.v = null;
                    w15Var2.w = null;
                    w15Var2.z = 3;
                    if (d("Refresh token rejected, logging out", w15Var2) == jc3Var) {
                    }
                }
                return null;
            }
            String strC = w1dVar2.c();
            String strB = w1dVar2.b();
            if (strB == null) {
                strB = abgVar.b;
            }
            long jA = w1dVar2.a();
            w15Var2.v = null;
            w15Var2.w = w1dVar2;
            w15Var2.z = 2;
            if (n(jA, w15Var2, strC, strB) != jc3Var) {
                w1dVar = w1dVar2;
                return w1dVar.c();
            }
            return jc3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            ef8Var.b("Token refresh exception: " + r1d.a(e2.getClass()).d() + " - " + e2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object m(long j, la3 la3Var, String str, String str2) throws Throwable {
        x15 x15Var;
        v4a v4aVar;
        Throwable th;
        v4a v4aVar2;
        if (la3Var instanceof x15) {
            x15Var = (x15) la3Var;
            int i = x15Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                x15Var.B = i - Integer.MIN_VALUE;
            } else {
                x15Var = new x15(this, la3Var);
            }
        } else {
            x15Var = new x15(this, la3Var);
        }
        x15 x15Var2 = x15Var;
        Object obj = x15Var2.z;
        int i2 = x15Var2.B;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                x15Var2.v = str;
                x15Var2.w = str2;
                v4a v4aVar3 = this.g;
                x15Var2.x = v4aVar3;
                x15Var2.y = j;
                x15Var2.B = 1;
                if (v4aVar3.c(x15Var2) != obj2) {
                    v4aVar = v4aVar3;
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = x15Var2.x;
                try {
                    d26.N(obj);
                    woi woiVar = woi.a;
                    v4aVar2.g(null);
                    return woiVar;
                } catch (Throwable th2) {
                    th = th2;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            j = x15Var2.y;
            v4a v4aVar4 = x15Var2.x;
            str2 = x15Var2.w;
            String str3 = x15Var2.v;
            d26.N(obj);
            v4aVar = v4aVar4;
            str = str3;
            x15Var2.v = null;
            x15Var2.w = null;
            x15Var2.x = v4aVar;
            x15Var2.y = j;
            x15Var2.B = 2;
            if (n(j, x15Var2, str, str2) != obj2) {
                v4aVar2 = v4aVar;
                woi woiVar2 = woi.a;
                v4aVar2.g(null);
                return woiVar2;
            }
            return obj2;
        } catch (Throwable th3) {
            th = th3;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(long j, la3 la3Var, String str, String str2) {
        y15 y15Var;
        String str3;
        long j2;
        if (la3Var instanceof y15) {
            y15Var = (y15) la3Var;
            int i = y15Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                y15Var.z = i - Integer.MIN_VALUE;
            } else {
                y15Var = new y15(this, la3Var);
            }
        } else {
            y15Var = new y15(this, la3Var);
        }
        Object obj = y15Var.x;
        jc3 jc3Var = jc3.q;
        int i2 = y15Var.z;
        if (i2 == 0) {
            d26.N(obj);
            y15Var.v = str;
            y15Var.w = j;
            y15Var.z = 1;
            if (q(str, str2, j, y15Var) == jc3Var) {
                return jc3Var;
            }
            str3 = str;
            j2 = j;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = y15Var.w;
            str3 = y15Var.v;
            d26.N(obj);
        }
        this.h = str3;
        this.i = j2;
        this.j = true;
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(la3 la3Var) {
        z15 z15Var;
        if (la3Var instanceof z15) {
            z15Var = (z15) la3Var;
            int i = z15Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z15Var.x = i - Integer.MIN_VALUE;
            } else {
                z15Var = new z15(this, la3Var);
            }
        } else {
            z15Var = new z15(this, la3Var);
        }
        Object obj = z15Var.v;
        jc3 jc3Var = jc3.q;
        int i2 = z15Var.x;
        if (i2 == 0) {
            d26.N(obj);
            z15Var.x = 1;
            if (p(z15Var) == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        this.h = null;
        this.i = 0L;
        this.j = true;
        return woi.a;
    }

    public abstract Object p(z15 z15Var);

    public abstract Object q(String str, String str2, long j, y15 y15Var);
}
