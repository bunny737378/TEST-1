package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class os5 implements xl5 {
    public final x9i a;
    public final sci b;
    public final w0g c;
    public final zr5 d;
    public final lth e;
    public final ha7 f;
    public final ock g;
    public final ac3 h;
    public final ef8 i;
    public final n5g j;
    public final oyc k;
    public final v4a l;
    public long m;
    public boolean n;
    public long o;
    public String p;

    public os5(x9i x9iVar, sci sciVar, w0g w0gVar, zr5 zr5Var, lth lthVar, ha7 ha7Var, ock ockVar, da3 da3Var, ac3 ac3Var) {
        x9iVar.getClass();
        sciVar.getClass();
        w0gVar.getClass();
        zr5Var.getClass();
        lthVar.getClass();
        ha7Var.getClass();
        ockVar.getClass();
        da3Var.getClass();
        ac3Var.getClass();
        this.a = x9iVar;
        this.b = sciVar;
        this.c = w0gVar;
        this.d = zr5Var;
        this.e = lthVar;
        this.f = ha7Var;
        this.g = ockVar;
        this.h = ac3Var;
        this.i = new ef8("FriendActivityRepository");
        n5g n5gVarA = o5g.a(new gs5());
        this.j = n5gVarA;
        rg5 rg5Var = lthVar.l;
        ja3 ja3Var = null;
        this.k = rn3.W(new c83(di5.b(rg5Var, new wi(ja3Var, (Object) this, (byte) 4)), n5gVarA, new qw0(3, ja3Var, (byte) 5), (byte) 1), da3Var, new a5g(5000L), new fs5());
        this.l = new v4a();
    }

    public static String j() {
        gu3 gu3Var = gu3.a;
        ea8 ea8VarN = gu3.N();
        eu3.Companion.getClass();
        return tl8.z(ea8VarN, 30, eu3.a) + "T00:00:00.000Z";
    }

    @Override // defpackage.xl5
    public final oyc a() {
        return this.k;
    }

    @Override // defpackage.xl5
    public final Object b(ja3 ja3Var) {
        Object objT = i53.T(this.h, new ns5(this, null), ja3Var);
        return objT == jc3.q ? objT : woi.a;
    }

    @Override // defpackage.xl5
    public final Object c(ja3 ja3Var) {
        gs5 gs5Var = new gs5();
        n5g n5gVar = this.j;
        n5gVar.getClass();
        n5gVar.n(null, gs5Var);
        this.m = 0L;
        this.n = false;
        this.o = 0L;
        this.p = null;
        Object objM0 = leg.M0(ja3Var, new mu4(null, (byte) 15), this.d.a, false, true);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objM0 != jc3Var) {
            objM0 = woiVar;
        }
        return objM0 == jc3Var ? objM0 : woiVar;
    }

    @Override // defpackage.xl5
    public final Object d(lg0 lg0Var) {
        return i53.T(this.h, new k6((Object) this, (ja3) null, (byte) 27), lg0Var);
    }

    @Override // defpackage.xl5
    public final Object e(lg0 lg0Var) {
        return i53.T(this.h, new k62(this, null, (byte) 4), lg0Var);
    }

    public final bs5 f(as5 as5Var) {
        Object acdVar;
        try {
            ha7 ha7Var = this.f;
            String strF = as5Var.f();
            ha7Var.getClass();
            acdVar = (mui) ha7Var.b(mui.Companion.serializer(), strF);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            acdVar = null;
        }
        mui muiVar = (mui) acdVar;
        if (muiVar == null) {
            return null;
        }
        return new bs5(new o85(as5Var.g(), as5Var.h(), as5Var.b(), as5Var.a(), as5Var.j()), muiVar);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
    
        if ((r3 - r17.m) >= 86400000) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os5.g(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r8 == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable h(defpackage.la3 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.is5
            if (r0 == 0) goto L13
            r0 = r8
            is5 r0 = (defpackage.is5) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            is5 r0 = new is5
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r8)
            goto L4f
        L2a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L31:
            defpackage.d26.N(r8)
            goto L40
        L35:
            defpackage.d26.N(r8)
            r0.x = r3
            java.lang.Object r8 = r7.g(r0)
            if (r8 == r4) goto L4e
        L40:
            w0g r7 = r7.c
            c83 r7 = r7.e()
            r0.x = r2
            java.lang.Object r8 = defpackage.bf3.v(r7, r0)
            if (r8 != r4) goto L4f
        L4e:
            return r4
        L4f:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            r7 = 25
            java.util.List r7 = defpackage.ql2.q1(r8, r7)
            java.util.ArrayList r8 = new java.util.ArrayList
            r0 = 10
            int r0 = defpackage.rl2.t0(r7, r0)
            r8.<init>(r0)
            java.util.Iterator r7 = r7.iterator()
        L66:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r7.next()
            x0g r0 = (defpackage.x0g) r0
            o85 r1 = new o85
            java.lang.String r2 = r0.f()
            java.lang.String r3 = r0.g()
            java.lang.String r4 = r0.c()
            java.lang.String r5 = r0.a()
            r6 = 1
            r1.<init>(r2, r3, r4, r5, r6)
            r8.add(r1)
            goto L66
        L8c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os5.h(la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[Catch: Exception -> 0x00db, CancellationException -> 0x00f2, TryCatch #1 {CancellationException -> 0x00f2, blocks: (B:14:0x002e, B:30:0x0090, B:32:0x0098, B:34:0x00a0, B:35:0x00a2, B:37:0x00ae, B:39:0x00b4, B:41:0x00be, B:43:0x00c6, B:45:0x00cd, B:25:0x006b, B:26:0x0077), top: B:62:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0 A[Catch: Exception -> 0x00db, CancellationException -> 0x00f2, TryCatch #1 {CancellationException -> 0x00f2, blocks: (B:14:0x002e, B:30:0x0090, B:32:0x0098, B:34:0x00a0, B:35:0x00a2, B:37:0x00ae, B:39:0x00b4, B:41:0x00be, B:43:0x00c6, B:45:0x00cd, B:25:0x006b, B:26:0x0077), top: B:62:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae A[Catch: Exception -> 0x00db, CancellationException -> 0x00f2, TryCatch #1 {CancellationException -> 0x00f2, blocks: (B:14:0x002e, B:30:0x0090, B:32:0x0098, B:34:0x00a0, B:35:0x00a2, B:37:0x00ae, B:39:0x00b4, B:41:0x00be, B:43:0x00c6, B:45:0x00cd, B:25:0x006b, B:26:0x0077), top: B:62:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b4 A[Catch: Exception -> 0x00db, CancellationException -> 0x00f2, TryCatch #1 {CancellationException -> 0x00f2, blocks: (B:14:0x002e, B:30:0x0090, B:32:0x0098, B:34:0x00a0, B:35:0x00a2, B:37:0x00ae, B:39:0x00b4, B:41:0x00be, B:43:0x00c6, B:45:0x00cd, B:25:0x006b, B:26:0x0077), top: B:62:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object i(int i, int i2, ja3 ja3Var, String str) {
        js5 js5Var;
        int i3;
        String str2;
        String str3;
        bm2 bm2Var;
        pbd pbdVar;
        String strA;
        long jLongValue;
        Long lI0;
        List list;
        if (ja3Var instanceof js5) {
            js5Var = (js5) ja3Var;
            int i4 = js5Var.A;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                js5Var.A = i4 - Integer.MIN_VALUE;
            } else {
                js5Var = new js5(this, ja3Var);
            }
        } else {
            js5Var = new js5(this, ja3Var);
        }
        js5 js5Var2 = js5Var;
        Object objE = js5Var2.y;
        int i5 = js5Var2.A;
        j85 j85Var = j85.a;
        k85 k85Var = k85.a;
        jc3 jc3Var = jc3.q;
        try {
            try {
                try {
                    if (i5 == 0) {
                        d26.N(objE);
                        gu3 gu3Var = gu3.a;
                        if (gu3.A() < this.o) {
                            return k85Var;
                        }
                        js5Var2.v = str;
                        js5Var2.w = i;
                        js5Var2.x = i2;
                        js5Var2.A = 1;
                        if (bf3.p(150L, js5Var2) != jc3Var) {
                            i3 = i2;
                            str2 = str;
                        }
                        return jc3Var;
                    }
                    if (i5 != 1) {
                        if (i5 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        str3 = js5Var2.v;
                        try {
                            d26.N(objE);
                            pbdVar = (pbd) objE;
                            if (pbdVar.a()) {
                                list = (List) pbdVar.d;
                                if (list == null) {
                                    list = mp4.q;
                                }
                                return new l85(list, ayc.z(pbdVar).b());
                            }
                            if (pbdVar.a == 429) {
                                return j85Var;
                            }
                            strA = pbdVar.c.a("Retry-After");
                            if (strA != null || (lI0 = edg.I0(10, strA)) == null) {
                                jLongValue = 60;
                            } else {
                                jLongValue = lI0.longValue();
                            }
                            gu3 gu3Var2 = gu3.a;
                            this.o = (jLongValue * 1000) + gu3.A();
                            return k85Var;
                        } catch (Exception e) {
                            e = e;
                            leg.g0(this.i.a, bjb.p("history fetch failed for ", str3), e);
                            return j85Var;
                        }
                    }
                    int i6 = js5Var2.x;
                    int i7 = js5Var2.w;
                    String str4 = js5Var2.v;
                    d26.N(objE);
                    i3 = i6;
                    i = i7;
                    str2 = str4;
                    objE = bm2Var.e(qo6.b, "users/{id}/history", new vmh(str2, i, i3, (byte) 6), new v9i(bm2Var, (byte) 8), js5Var2);
                    if (objE != jc3Var) {
                        pbdVar = (pbd) objE;
                        if (pbdVar.a()) {
                            list = (List) pbdVar.d;
                            if (list == null) {
                                list = mp4.q;
                            }
                            return new l85(list, ayc.z(pbdVar).b());
                        }
                        if (pbdVar.a == 429) {
                            return j85Var;
                        }
                        strA = pbdVar.c.a("Retry-After");
                        if (strA != null) {
                            jLongValue = 60;
                        } else {
                            jLongValue = 60;
                        }
                        gu3 gu3Var3 = gu3.a;
                        this.o = (jLongValue * 1000) + gu3.A();
                        return k85Var;
                    }
                    return jc3Var;
                } catch (Exception e2) {
                    e = e2;
                    str3 = str2;
                    leg.g0(this.i.a, bjb.p("history fetch failed for ", str3), e);
                    return j85Var;
                }
                x9i x9iVar = this.a;
                js5Var2.v = str2;
                js5Var2.w = i;
                js5Var2.x = i3;
                js5Var2.A = 2;
                bm2Var = x9iVar.a;
            } catch (Exception e3) {
                e = e3;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final as5 k(bs5 bs5Var, String str, long j) {
        return new as5(str, bs5Var.a().a, bs5Var.b().c(), bs5Var.b().d(), bs5Var.b().b(), bs5Var.b().a(), bs5Var.b().e(), bs5Var.a().b, j, this.f.c(mui.Companion.serializer(), bs5Var.a()));
    }
}
