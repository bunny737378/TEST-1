package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w8a extends rr9 implements uhi, p8a {
    public p8a G;
    public s8a H;
    public w8a I;
    public final String J;

    public w8a(p8a p8aVar, s8a s8aVar) {
        this.G = p8aVar;
        this.H = s8aVar == null ? new s8a() : s8aVar;
        this.J = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // defpackage.p8a
    public final long K0(int i, long j, long j2) {
        long jK0 = this.G.K0(i, j, j2);
        w8a w8aVarU1 = this.F ? u1() : null;
        return rma.i(jK0, w8aVarU1 != null ? w8aVarU1.K0(i, rma.i(j, jK0), rma.h(j2, jK0)) : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.p8a
    public final Object O(long j, long j2, ja3 ja3Var) {
        u8a u8aVar;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (ja3Var instanceof u8a) {
            u8aVar = (u8a) ja3Var;
            int i = u8aVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                u8aVar.A = i - Integer.MIN_VALUE;
            } else {
                u8aVar = new u8a(this, (la3) ja3Var);
            }
        } else {
            u8aVar = new u8a(this, (la3) ja3Var);
        }
        u8a u8aVar2 = u8aVar;
        Object objO = u8aVar2.y;
        int i2 = u8aVar2.A;
        w8a w8aVarU1 = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objO);
            p8a p8aVar = this.G;
            u8aVar2.v = j;
            u8aVar2.w = j2;
            u8aVar2.A = 1;
            objO = p8aVar.O(j, j2, u8aVar2);
            if (objO != jc3Var) {
                j3 = j;
                j4 = j2;
            }
            return jc3Var;
        }
        if (i2 == 1) {
            j4 = u8aVar2.w;
            j3 = u8aVar2.v;
            d26.N(objO);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j7 = u8aVar2.x;
            d26.N(objO);
        }
        j6 = ((qxi) objO).j();
        j5 = j7;
        return qxi.a(qxi.g(j5, j6));
        j5 = ((qxi) objO).j();
        boolean z = this.F;
        if (!z) {
            w8aVarU1 = this.I;
        } else if (z) {
            w8aVarU1 = u1();
        }
        if (w8aVarU1 != null) {
            long jG = qxi.g(j3, j5);
            long jF = qxi.f(j4, j5);
            u8aVar2.v = j3;
            u8aVar2.w = j4;
            u8aVar2.x = j5;
            u8aVar2.A = 2;
            objO = w8aVarU1.O(jG, jF, u8aVar2);
            if (objO != jc3Var) {
                j7 = j5;
                j6 = ((qxi) objO).j();
                j5 = j7;
            }
            return jc3Var;
        }
        j6 = 0;
        return qxi.a(qxi.g(j5, j6));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r11 != r5) goto L22;
     */
    @Override // defpackage.p8a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object P0(long r9, defpackage.ja3 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.v8a
            if (r0 == 0) goto L13
            r0 = r11
            v8a r0 = (defpackage.v8a) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L1a
        L13:
            v8a r0 = new v8a
            la3 r11 = (defpackage.la3) r11
            r0.<init>(r8, r11)
        L1a:
            java.lang.Object r11 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3b
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2f
            long r8 = r0.w
            defpackage.d26.N(r11)
            goto L6f
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L35:
            long r9 = r0.v
            defpackage.d26.N(r11)
            goto L52
        L3b:
            defpackage.d26.N(r11)
            boolean r11 = r8.F
            if (r11 == 0) goto L46
            w8a r2 = r8.u1()
        L46:
            if (r2 == 0) goto L59
            r0.v = r9
            r0.z = r4
            java.lang.Object r11 = r2.P0(r9, r0)
            if (r11 == r5) goto L6d
        L52:
            qxi r11 = (defpackage.qxi) r11
            long r1 = r11.j()
            goto L5b
        L59:
            r1 = 0
        L5b:
            p8a r8 = r8.G
            long r6 = defpackage.qxi.f(r9, r1)
            r0.v = r9
            r0.w = r1
            r0.z = r3
            java.lang.Object r11 = r8.P0(r6, r0)
            if (r11 != r5) goto L6e
        L6d:
            return r5
        L6e:
            r8 = r1
        L6f:
            qxi r11 = (defpackage.qxi) r11
            long r10 = r11.j()
            long r8 = defpackage.qxi.g(r8, r10)
            qxi r8 = defpackage.qxi.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w8a.P0(long, ja3):java.lang.Object");
    }

    @Override // defpackage.p8a
    public final long c0(int i, long j) {
        w8a w8aVarU1 = this.F ? u1() : null;
        long jC0 = w8aVarU1 != null ? w8aVarU1.c0(i, j) : 0L;
        return rma.i(jC0, this.G.c0(i, rma.h(j, jC0)));
    }

    @Override // defpackage.rr9
    public final void l1() {
        s8a s8aVar = this.H;
        s8aVar.a = this;
        s8aVar.b = null;
        this.I = null;
        s8aVar.c = new qs7(this, (byte) 6);
        s8aVar.d = h1();
    }

    @Override // defpackage.rr9
    public final void m1() {
        za7 za7Var = x8a.a;
        o1d o1dVar = new o1d();
        ick.I0(this, new os(o1dVar, (byte) 5));
        w8a w8aVar = (w8a) ((uhi) o1dVar.q);
        this.I = w8aVar;
        s8a s8aVar = this.H;
        s8aVar.b = w8aVar;
        if (s8aVar.a == this) {
            s8aVar.a = null;
            s8aVar.d = null;
            s8aVar.c = x8a.a;
        }
    }

    public final hc3 t1() {
        w8a w8aVarU1 = u1();
        hc3 hc3VarT1 = w8aVarU1 != null ? w8aVarU1.t1() : null;
        return (hc3VarT1 == null || !bv3.C(hc3VarT1)) ? this.H.d : hc3VarT1;
    }

    public final w8a u1() {
        aca acaVar;
        uhi uhiVar = null;
        if (!this.F) {
            return null;
        }
        if (!this.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var = this.q.w;
        ci7 ci7VarS = rn3.S(this);
        loop0: while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 262144) != 0) {
                while (rr9Var != null) {
                    if ((rr9Var.u & 262144) != 0) {
                        rr9 rr9VarK = rr9Var;
                        h4a h4aVar = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof uhi) {
                                uhi uhiVar2 = (uhi) rr9VarK;
                                if (e77.i(this.J, uhiVar2.v()) && w8a.class == uhiVar2.getClass()) {
                                    uhiVar = uhiVar2;
                                    break loop0;
                                }
                            }
                            if ((rr9VarK.u & 262144) != 0 && (rr9VarK instanceof sz3)) {
                                int i = 0;
                                for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                    if ((rr9Var2.u & 262144) != 0) {
                                        i++;
                                        if (i == 1) {
                                            rr9VarK = rr9Var2;
                                        } else {
                                            if (h4aVar == null) {
                                                h4aVar = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar.b(rr9Var2);
                                        }
                                    }
                                }
                                if (i != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar);
                        }
                    }
                    rr9Var = rr9Var.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
        return (w8a) uhiVar;
    }

    @Override // defpackage.uhi
    public final Object v() {
        return this.J;
    }
}
