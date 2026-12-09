package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class o5e extends znk {
    public static final f30 K = new f30(0.0f);
    public static final f30 L = new f30(1.0f);
    public final b4b A;
    public fy1 B;
    public final v4a C;
    public final s4a D;
    public long E;
    public final p3a F;
    public f5e G;
    public final e5e H;
    public float I;
    public final e5e J;
    public final f4b t;
    public final f4b u;
    public Object v;
    public qgi w;
    public long x;
    public final qs7 y;
    public pzf z;

    /* JADX WARN: Type inference failed for: r3v6, types: [e5e] */
    /* JADX WARN: Type inference failed for: r3v7, types: [e5e] */
    public o5e(Object obj) {
        super((byte) 5);
        this.t = tl8.B(obj);
        this.u = tl8.B(obj);
        this.v = obj;
        this.y = new qs7(this, (byte) 23);
        this.A = new b4b(0.0f);
        this.C = new v4a();
        this.D = new s4a();
        this.E = Long.MIN_VALUE;
        this.F = new p3a();
        final byte b = 0;
        this.H = new gt5(this) { // from class: e5e
            public final /* synthetic */ o5e t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj2) {
                byte b2 = b;
                woi woiVar = woi.a;
                o5e o5eVar = this.t;
                long jLongValue = ((Long) obj2).longValue();
                switch (b2) {
                    case 0:
                        o5eVar.E = jLongValue;
                        break;
                    default:
                        long j = o5eVar.E;
                        p3a p3aVar = o5eVar.F;
                        long jS = 0;
                        long j2 = j == Long.MIN_VALUE ? 0L : jLongValue - j;
                        o5eVar.E = jLongValue;
                        float f = o5eVar.I;
                        if (f > 0.0f && !Float.isNaN(f)) {
                            jS = ul8.S(j2 / ((double) o5eVar.I));
                        }
                        if (p3aVar.k()) {
                            Object[] objArr = p3aVar.a;
                            int i = p3aVar.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                f5e f5eVar = (f5e) objArr[i3];
                                o5e.e0(f5eVar, jS);
                                f5eVar.j(true);
                            }
                            qgi qgiVar = o5eVar.w;
                            if (qgiVar != null) {
                                qgiVar.q();
                            }
                            int i4 = p3aVar.b;
                            Object[] objArr2 = p3aVar.a;
                            u47 u47VarB0 = zsk.b0(0, i4);
                            int i5 = u47VarB0.q;
                            int i6 = u47VarB0.t;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((f5e) objArr2[i5]).h()) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            ze0.H0(i4 - i2, i4, null, objArr2);
                            p3aVar.b -= i2;
                        }
                        f5e f5eVar2 = o5eVar.G;
                        if (f5eVar2 != null) {
                            f5eVar2.k(o5eVar.x);
                            o5e.e0(f5eVar2, jS);
                            o5eVar.i0(f5eVar2.g());
                            if (f5eVar2.g() == 1.0f) {
                                o5eVar.G = null;
                            }
                            o5eVar.h0();
                        }
                        break;
                }
                return woiVar;
            }
        };
        final byte b2 = 1;
        this.J = new gt5(this) { // from class: e5e
            public final /* synthetic */ o5e t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj2) {
                byte b3 = b2;
                woi woiVar = woi.a;
                o5e o5eVar = this.t;
                long jLongValue = ((Long) obj2).longValue();
                switch (b3) {
                    case 0:
                        o5eVar.E = jLongValue;
                        break;
                    default:
                        long j = o5eVar.E;
                        p3a p3aVar = o5eVar.F;
                        long jS = 0;
                        long j2 = j == Long.MIN_VALUE ? 0L : jLongValue - j;
                        o5eVar.E = jLongValue;
                        float f = o5eVar.I;
                        if (f > 0.0f && !Float.isNaN(f)) {
                            jS = ul8.S(j2 / ((double) o5eVar.I));
                        }
                        if (p3aVar.k()) {
                            Object[] objArr = p3aVar.a;
                            int i = p3aVar.b;
                            int i2 = 0;
                            for (int i3 = 0; i3 < i; i3++) {
                                f5e f5eVar = (f5e) objArr[i3];
                                o5e.e0(f5eVar, jS);
                                f5eVar.j(true);
                            }
                            qgi qgiVar = o5eVar.w;
                            if (qgiVar != null) {
                                qgiVar.q();
                            }
                            int i4 = p3aVar.b;
                            Object[] objArr2 = p3aVar.a;
                            u47 u47VarB0 = zsk.b0(0, i4);
                            int i5 = u47VarB0.q;
                            int i6 = u47VarB0.t;
                            if (i5 <= i6) {
                                while (true) {
                                    objArr2[i5 - i2] = objArr2[i5];
                                    if (((f5e) objArr2[i5]).h()) {
                                        i2++;
                                    }
                                    if (i5 != i6) {
                                        i5++;
                                    }
                                }
                            }
                            ze0.H0(i4 - i2, i4, null, objArr2);
                            p3aVar.b -= i2;
                        }
                        f5e f5eVar2 = o5eVar.G;
                        if (f5eVar2 != null) {
                            f5eVar2.k(o5eVar.x);
                            o5e.e0(f5eVar2, jS);
                            o5eVar.i0(f5eVar2.g());
                            if (f5eVar2.g() == 1.0f) {
                                o5eVar.G = null;
                            }
                            o5eVar.h0();
                        }
                        break;
                }
                return woiVar;
            }
        };
    }

    public static void e0(f5e f5eVar, long j) {
        float fA;
        long jE = f5eVar.e() + j;
        f5eVar.l(jE);
        long jB = f5eVar.b();
        if (jB <= 0 || jE >= jB) {
            f5eVar.m(1.0f);
            return;
        }
        dxi dxiVarA = f5eVar.a();
        if (dxiVarA != null) {
            f30 f30VarF = f5eVar.f();
            f30 f30VarD = f5eVar.d();
            if (f30VarD == null) {
                f30VarD = K;
            }
            fA = ((f30) dxiVarA.k(jE, f30VarF, L, f30VarD)).a(0);
        } else {
            float f = jE / jB;
            fA = ((1.0f - f) * f5eVar.f().a(0)) + (f * 1.0f);
        }
        f5eVar.m(Float.isNaN(fA) ? 1.0f : zsk.t(fA, 0.0f, 1.0f));
    }

    public final Object a0(la3 la3Var) {
        float fH = v76.H(la3Var.s());
        woi woiVar = woi.a;
        if (fH <= 0.0f || Float.isNaN(fH)) {
            c0();
            return woiVar;
        }
        this.I = fH;
        long j = this.E;
        jc3 jc3Var = jc3.q;
        if (j == Long.MIN_VALUE) {
            Object objK = rn3.B(la3Var.s()).K(la3Var, this.H);
            if (objK == jc3Var) {
                return objK;
            }
        } else {
            Object objK2 = rn3.B(la3Var.s()).K(la3Var, this.J);
            if (objK2 == jc3Var) {
                return objK2;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b0(Object obj, la3 la3Var) {
        g5e g5eVar;
        if (la3Var instanceof g5e) {
            g5eVar = (g5e) la3Var;
            int i = g5eVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                g5eVar.x = i - Integer.MIN_VALUE;
            } else {
                g5eVar = new g5e(this, la3Var);
            }
        } else {
            g5eVar = new g5e(this, la3Var);
        }
        Object obj2 = g5eVar.v;
        int i2 = g5eVar.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj2);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj2);
        qgi qgiVar = this.w;
        if (qgiVar != null) {
            h5e h5eVar = new h5e(this, obj, qgiVar, null, (byte) 0);
            g5eVar.x = 1;
            Object objA = s4a.a(this.D, h5eVar, g5eVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public final void c0() {
        qgi qgiVar = this.w;
        if (qgiVar != null) {
            qgiVar.c();
        }
        this.F.e();
        if (this.G != null) {
            this.G = null;
            i0(1.0f);
            h0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0060  */
    public final void d0() {
        qgi qgiVar = this.w;
        if (qgiVar == null) {
            return;
        }
        f5e f5eVar = this.G;
        if (f5eVar == null) {
            if (this.x > 0) {
                b4b b4bVar = this.A;
                if (b4bVar.h() == 1.0f || e77.i(this.u.getValue(), this.t.getValue())) {
                    f5eVar = null;
                } else {
                    f5e f5eVar2 = new f5e();
                    f5eVar2.m(b4bVar.h());
                    long j = this.x;
                    f5eVar2.k(j);
                    f5eVar2.i(ul8.S((1.0d - ((double) b4bVar.h())) * j));
                    f5eVar2.f().e(0, b4bVar.h());
                    f5eVar = f5eVar2;
                }
            } else {
                f5eVar = null;
            }
        }
        if (f5eVar != null) {
            f5eVar.k(this.x);
            this.F.b(f5eVar);
            qgiVar.n(f5eVar);
        }
        this.G = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (defpackage.rn3.B(r13).K(r0, r12.H) != r9) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f0(defpackage.la3 r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof defpackage.i5e
            if (r0 == 0) goto L13
            r0 = r13
            i5e r0 = (defpackage.i5e) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            i5e r0 = new i5e
            r0.<init>(r12, r13)
        L18:
            yb3 r13 = r0.t
            java.lang.Object r1 = r0.w
            int r2 = r0.y
            p3a r3 = r12.F
            r4 = 2
            r5 = 1
            r6 = -9223372036854775808
            woi r8 = defpackage.woi.a
            jc3 r9 = defpackage.jc3.q
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 == r4) goto L35
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            r12 = 0
            return r12
        L35:
            float r13 = r0.v
            defpackage.d26.N(r1)
            goto L75
        L3b:
            defpackage.d26.N(r1)
            boolean r1 = r3.j()
            if (r1 == 0) goto L49
            f5e r1 = r12.G
            if (r1 != 0) goto L49
            return r8
        L49:
            r13.getClass()
            float r1 = defpackage.v76.H(r13)
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 <= 0) goto L8d
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 != 0) goto L8d
            long r10 = r12.E
            int r2 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r2 != 0) goto L74
            r0.v = r1
            r0.y = r5
            r13.getClass()
            xr9 r13 = defpackage.rn3.B(r13)
            e5e r2 = r12.H
            java.lang.Object r13 = r13.K(r0, r2)
            if (r13 == r9) goto L8c
        L74:
            r13 = r1
        L75:
            boolean r1 = r3.k()
            if (r1 != 0) goto L82
            f5e r1 = r12.G
            if (r1 != 0) goto L82
            r12.E = r6
            return r8
        L82:
            r0.v = r13
            r0.y = r4
            java.lang.Object r1 = r12.a0(r0)
            if (r1 != r9) goto L75
        L8c:
            return r9
        L8d:
            r12.c0()
            r12.E = r6
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o5e.f0(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g0(float f, Object obj, la3 la3Var) {
        j5e j5eVar;
        if (la3Var instanceof j5e) {
            j5eVar = (j5e) la3Var;
            int i = j5eVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j5eVar.x = i - Integer.MIN_VALUE;
            } else {
                j5eVar = new j5e(this, la3Var);
            }
        } else {
            j5eVar = new j5e(this, la3Var);
        }
        Object obj2 = j5eVar.v;
        int i2 = j5eVar.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj2);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj2);
        if (0.0f > f || f > 1.0f) {
            ipb.a("Expecting fraction between 0 and 1. Got " + f);
        }
        qgi qgiVar = this.w;
        if (qgiVar != null) {
            k5e k5eVar = new k5e(obj, this.t.getValue(), this, qgiVar, f, null);
            j5eVar.x = 1;
            Object objA = s4a.a(this.D, k5eVar, j5eVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public final void h0() {
        qgi qgiVar = this.w;
        if (qgiVar == null) {
            return;
        }
        qgiVar.m(ul8.S(((double) this.A.h()) * ((Number) qgiVar.l.getValue()).longValue()));
    }

    public final void i0(float f) {
        this.A.i(f);
    }

    public final void j0(pzf pzfVar) {
        if (e77.i(this.z, pzfVar)) {
            return;
        }
        pzf pzfVar2 = this.z;
        if (pzfVar2 != null) {
            pzfVar2.b(this);
        }
        pzf pzfVar3 = this.z;
        if (pzfVar3 != null) {
            pzfVar3.f();
        }
        this.z = pzfVar;
        if (pzfVar != null) {
            pzfVar.e();
        }
        pzf pzfVar4 = this.z;
        if (pzfVar4 != null) {
            pzfVar4.d(this, bki.d, this.y);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k0(Object obj, la3 la3Var) {
        l5e l5eVar;
        if (la3Var instanceof l5e) {
            l5eVar = (l5e) la3Var;
            int i = l5eVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l5eVar.x = i - Integer.MIN_VALUE;
            } else {
                l5eVar = new l5e(this, la3Var);
            }
        } else {
            l5eVar = new l5e(this, la3Var);
        }
        Object obj2 = l5eVar.v;
        int i2 = l5eVar.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj2);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj2);
        qgi qgiVar = this.w;
        if (qgiVar != null && (!e77.i(this.u.getValue(), obj) || !e77.i(this.t.getValue(), obj))) {
            h5e h5eVar = new h5e(this, obj, qgiVar, null, (byte) 1);
            l5eVar.x = 1;
            Object objA = s4a.a(this.D, h5eVar, l5eVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:26:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l0(la3 la3Var) {
        m5e m5eVar;
        Object value;
        Object obj;
        if (la3Var instanceof m5e) {
            m5eVar = (m5e) la3Var;
            int i = m5eVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                m5eVar.y = i - Integer.MIN_VALUE;
            } else {
                m5eVar = new m5e(this, la3Var);
            }
        } else {
            m5eVar = new m5e(this, la3Var);
        }
        Object obj2 = m5eVar.w;
        int i2 = m5eVar.y;
        v4a v4aVar = this.C;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            value = this.t.getValue();
            m5eVar.v = value;
            m5eVar.y = 1;
            if (v4aVar.c(m5eVar) != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            Object obj3 = m5eVar.v;
            d26.N(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = m5eVar.v;
            d26.N(obj2);
        }
        if (e77.i(obj2, obj)) {
            return woi.a;
        }
        this.E = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        m5eVar.v = value;
        m5eVar.y = 2;
        fy1 fy1Var = new fy1(1, ayc.J(m5eVar));
        fy1Var.w();
        this.B = fy1Var;
        v4aVar.g(null);
        Object objT = fy1Var.t();
        if (objT != jc3Var) {
            obj = value;
            obj2 = objT;
            if (e77.i(obj2, obj)) {
                return woi.a;
            }
            this.E = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x0083, please report this as an issue */
    public final Object m0(la3 la3Var) {
        n5e n5eVar;
        Object value;
        Object obj;
        if (la3Var instanceof n5e) {
            n5eVar = (n5e) la3Var;
            int i = n5eVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                n5eVar.y = i - Integer.MIN_VALUE;
            } else {
                n5eVar = new n5e(this, la3Var);
            }
        } else {
            n5eVar = new n5e(this, la3Var);
        }
        Object obj2 = n5eVar.w;
        int i2 = n5eVar.y;
        v4a v4aVar = this.C;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            value = this.t.getValue();
            n5eVar.v = value;
            n5eVar.y = 1;
            if (v4aVar.c(n5eVar) != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            Object obj3 = n5eVar.v;
            d26.N(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = n5eVar.v;
            d26.N(obj2);
        }
        if (!e77.i(obj2, obj)) {
            this.E = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return woi.a;
        if (!e77.i(value, this.v)) {
            n5eVar.v = value;
            n5eVar.y = 2;
            fy1 fy1Var = new fy1(1, ayc.J(n5eVar));
            fy1Var.w();
            this.B = fy1Var;
            v4aVar.g(null);
            Object objT = fy1Var.t();
            if (objT != jc3Var) {
                obj = value;
                obj2 = objT;
                if (!e77.i(obj2, obj)) {
                    this.E = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return jc3Var;
        }
        v4aVar.g(null);
        return woi.a;
    }

    @Override // defpackage.znk
    public final Object q() {
        return this.u.getValue();
    }

    @Override // defpackage.znk
    public final Object s() {
        return this.t.getValue();
    }

    @Override // defpackage.znk
    public final void x(Object obj) {
        this.u.setValue(obj);
    }

    @Override // defpackage.znk
    public final void y(qgi qgiVar) {
        qgi qgiVar2 = this.w;
        if (qgiVar2 != null && !qgiVar.equals(qgiVar2)) {
            ipb.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.w + ", new instance: " + qgiVar);
        }
        this.w = qgiVar;
    }

    @Override // defpackage.znk
    public final void z() {
        this.w = null;
        pzf pzfVar = this.z;
        if (pzfVar != null) {
            pzfVar.b(this);
        }
    }
}
