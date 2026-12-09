package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class u2b implements yqd {
    public final jl7 A;
    public final vm7 B;
    public final e4a C;
    public final e4a D;
    public final f4b E;
    public final f4b F;
    public final f4b G;
    public final f4b H;
    public boolean a;
    public k2b b;
    public final f4b c;
    public boolean d;
    public final m2b e;
    public int f;
    public int g;
    public long h;
    public long i;
    public float j;
    public float k;
    public final dy3 l;
    public final boolean m;
    public final f4b n;
    public w04 o;
    public int p;
    public final c3a q;
    public final c4b r;
    public final c4b s;
    public final m14 t;
    public final m14 u;
    public final ym7 v;
    public final b2b w;
    public final p26 x;
    public final lu0 y;
    public final f4b z;

    public u2b(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            m17.a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.c = tl8.B(new rma(0L));
        this.e = new m2b(i, f, this);
        this.f = i;
        this.h = Long.MAX_VALUE;
        final byte b = 0;
        this.l = new dy3(new gt5(this) { // from class: p2b
            public final /* synthetic */ u2b t;

            {
                this.t = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                k2b k2bVar;
                byte b2 = b;
                k2b k2bVar2 = null;
                u2b u2bVar = this.t;
                switch (b2) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jG0 = xg7.g0(u2bVar);
                        float f2 = u2bVar.j + fFloatValue;
                        long jS = ul8.S(f2);
                        u2bVar.j = f2 - jS;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jG0 + jS;
                            long jV = zsk.v(j, u2bVar.i, u2bVar.h);
                            ?? r0 = j != jV;
                            long j2 = jV - jG0;
                            float f3 = j2;
                            u2bVar.k = f3;
                            if (Math.abs(j2) != 0) {
                                u2bVar.G.setValue(Boolean.valueOf(f3 > 0.0f));
                                u2bVar.H.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            k2b k2bVarH = ((k2b) u2bVar.n.getValue()).h(i3);
                            if (k2bVarH == null || (k2bVar = u2bVar.b) == null) {
                                k2bVar2 = k2bVarH;
                            } else {
                                k2b k2bVarH2 = k2bVar.h(i3);
                                if (k2bVarH2 != null) {
                                    u2bVar.b = k2bVarH2;
                                    k2bVar2 = k2bVarH;
                                }
                            }
                            if (k2bVar2 != null) {
                                u2bVar.h(k2bVar2, u2bVar.a, true);
                                nal.x(u2bVar.C);
                            } else {
                                m2b m2bVar = u2bVar.e;
                                u2b u2bVar2 = (u2b) m2bVar.t;
                                b4b b4bVar = (b4b) m2bVar.v;
                                b4bVar.i(b4bVar.h() + (u2bVar2.o() != 0 ? i2 / u2bVar2.o() : 0.0f));
                                ci7 ci7Var = (ci7) u2bVar.z.getValue();
                                if (ci7Var != null) {
                                    ci7Var.l();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        wm7 wm7Var = (wm7) obj;
                        syf syfVarR = xw2.r();
                        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                        syf syfVarU = xw2.u(syfVarR);
                        try {
                            wm7Var.a(u2bVar.f);
                            return woi.a;
                        } finally {
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                        }
                }
            }
        });
        final byte b2 = 1;
        this.m = true;
        this.n = new f4b(w2b.b, pp6.H);
        this.o = w2b.a;
        this.q = new c3a();
        this.r = new c4b(-1);
        this.s = new c4b(i);
        ya6 ya6Var = ya6.L;
        q2b q2bVar = new q2b(this, b);
        fsc fscVar = gzf.a;
        this.t = new m14(q2bVar, ya6Var);
        this.u = new m14(new q2b(this, b2), ya6Var);
        ym7 ym7Var = new ym7(new gt5(this) { // from class: p2b
            public final /* synthetic */ u2b t;

            {
                this.t = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.Long] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                k2b k2bVar;
                byte b3 = b2;
                k2b k2bVar2 = null;
                u2b u2bVar = this.t;
                switch (b3) {
                    case 0:
                        ?? ValueOf = (Float) obj;
                        float fFloatValue = ValueOf.floatValue();
                        long jG0 = xg7.g0(u2bVar);
                        float f2 = u2bVar.j + fFloatValue;
                        long jS = ul8.S(f2);
                        u2bVar.j = f2 - jS;
                        if (Math.abs(fFloatValue) >= 1.0E-4f) {
                            long j = jG0 + jS;
                            long jV = zsk.v(j, u2bVar.i, u2bVar.h);
                            ?? r0 = j != jV;
                            long j2 = jV - jG0;
                            float f3 = j2;
                            u2bVar.k = f3;
                            if (Math.abs(j2) != 0) {
                                u2bVar.G.setValue(Boolean.valueOf(f3 > 0.0f));
                                u2bVar.H.setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i2 = (int) j2;
                            int i3 = -i2;
                            k2b k2bVarH = ((k2b) u2bVar.n.getValue()).h(i3);
                            if (k2bVarH == null || (k2bVar = u2bVar.b) == null) {
                                k2bVar2 = k2bVarH;
                            } else {
                                k2b k2bVarH2 = k2bVar.h(i3);
                                if (k2bVarH2 != null) {
                                    u2bVar.b = k2bVarH2;
                                    k2bVar2 = k2bVarH;
                                }
                            }
                            if (k2bVar2 != null) {
                                u2bVar.h(k2bVar2, u2bVar.a, true);
                                nal.x(u2bVar.C);
                            } else {
                                m2b m2bVar = u2bVar.e;
                                u2b u2bVar2 = (u2b) m2bVar.t;
                                b4b b4bVar = (b4b) m2bVar.v;
                                b4bVar.i(b4bVar.h() + (u2bVar2.o() != 0 ? i2 / u2bVar2.o() : 0.0f));
                                ci7 ci7Var = (ci7) u2bVar.z.getValue();
                                if (ci7Var != null) {
                                    ci7Var.l();
                                }
                            }
                            if (r0 != false) {
                                ValueOf = Long.valueOf(j2);
                            }
                            fFloatValue = ValueOf.floatValue();
                        }
                        return Float.valueOf(fFloatValue);
                    default:
                        wm7 wm7Var = (wm7) obj;
                        syf syfVarR = xw2.r();
                        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                        syf syfVarU = xw2.u(syfVarR);
                        try {
                            wm7Var.a(u2bVar.f);
                            return woi.a;
                        } finally {
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                        }
                }
            }
        });
        this.v = ym7Var;
        this.w = new b2b(new ehd(this), ym7Var, new q2b(this, (byte) 2));
        this.x = new p26((byte) 16);
        this.y = new lu0();
        this.z = tl8.B(null);
        this.A = new jl7(this, b2);
        h63.b(0, 0, 0, 0, 15);
        this.B = new vm7();
        this.C = nal.h();
        this.D = nal.h();
        Boolean bool = Boolean.FALSE;
        this.E = tl8.B(bool);
        this.F = tl8.B(bool);
        this.G = tl8.B(bool);
        this.H = tl8.B(bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        if (r9.b(r7, r8, r0) == r5) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object t(defpackage.u2b r6, defpackage.k4a r7, defpackage.ut5 r8, defpackage.ja3 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.t2b
            if (r0 == 0) goto L13
            r0 = r9
            t2b r0 = (defpackage.t2b) r0
            int r1 = r0.A
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.A = r1
            goto L18
        L13:
            t2b r0 = new t2b
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.y
            int r1 = r0.A
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            u2b r6 = r0.v
            defpackage.d26.N(r9)
            goto L7c
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L33:
            ojg r6 = r0.x
            r8 = r6
            ut5 r8 = (defpackage.ut5) r8
            k4a r7 = r0.w
            u2b r6 = r0.v
            defpackage.d26.N(r9)
            goto L54
        L40:
            defpackage.d26.N(r9)
            r0.v = r6
            r0.w = r7
            r9 = r8
            ojg r9 = (defpackage.ojg) r9
            r0.x = r9
            r0.A = r4
            java.lang.Object r9 = r6.i(r0)
            if (r9 == r5) goto L7b
        L54:
            dy3 r9 = r6.l
            boolean r9 = r9.a()
            if (r9 != 0) goto L6b
            m2b r9 = r6.e
            java.lang.Object r9 = r9.u
            c4b r9 = (defpackage.c4b) r9
            int r9 = r9.h()
            c4b r1 = r6.s
            r1.i(r9)
        L6b:
            dy3 r9 = r6.l
            r0.v = r6
            r0.w = r2
            r0.x = r2
            r0.A = r3
            java.lang.Object r7 = r9.b(r7, r8, r0)
            if (r7 != r5) goto L7c
        L7b:
            return r5
        L7c:
            r7 = -1
            c4b r6 = r6.r
            r6.i(r7)
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u2b.t(u2b, k4a, ut5, ja3):java.lang.Object");
    }

    public static Object u(u2b u2bVar, int i, ojg ojgVar) {
        u2bVar.getClass();
        Object objB = u2bVar.b(k4a.q, new fl0(u2bVar, i, null, (byte) 8), ojgVar);
        return objB == jc3.q ? objB : woi.a;
    }

    @Override // defpackage.yqd
    public final boolean a() {
        return this.l.a();
    }

    @Override // defpackage.yqd
    public final Object b(k4a k4aVar, ut5 ut5Var, ja3 ja3Var) {
        return t(this, k4aVar, ut5Var, ja3Var);
    }

    @Override // defpackage.yqd
    public final boolean c() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final boolean d() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final float e(float f) {
        return this.l.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(int i, x3g x3gVar, ja3 ja3Var) {
        r2b r2bVar;
        int i2;
        x3g x3gVar2;
        if (ja3Var instanceof r2b) {
            r2bVar = (r2b) ja3Var;
            int i3 = r2bVar.z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r2bVar.z = i3 - Integer.MIN_VALUE;
            } else {
                r2bVar = new r2b(this, ja3Var);
            }
        } else {
            r2bVar = new r2b(this, ja3Var);
        }
        r2b r2bVar2 = r2bVar;
        Object obj = r2bVar2.x;
        int i4 = r2bVar2.z;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i4 == 0) {
            d26.N(obj);
            m2b m2bVar = this.e;
            if ((i != ((c4b) m2bVar.u).h() || ((b4b) m2bVar.v).h() != 0.0f) && m() != 0) {
                r2bVar2.w = x3gVar;
                r2bVar2.v = i;
                r2bVar2.z = 1;
                if (i(r2bVar2) != obj2) {
                    i2 = i;
                    x3gVar2 = x3gVar;
                }
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i5 = r2bVar2.v;
        x3g x3gVar3 = r2bVar2.w;
        d26.N(obj);
        i2 = i5;
        x3gVar2 = x3gVar3;
        ut5 s2bVar = new s2b(this, j(i2), o() * 0.0f, x3gVar2, null);
        r2bVar2.w = null;
        r2bVar2.v = i2;
        r2bVar2.z = 2;
        return b(k4a.q, s2bVar, r2bVar2) == obj2 ? obj2 : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010a A[Catch: all -> 0x015d, TryCatch #0 {all -> 0x015d, blocks: (B:42:0x00bb, B:44:0x00c3, B:46:0x00cf, B:48:0x00db, B:55:0x0110, B:53:0x010a, B:51:0x00f3), top: B:69:0x00bb }] */
    public final void h(k2b k2bVar, boolean z, boolean z2) {
        List list = k2bVar.a;
        int i = k2bVar.l;
        bb9 bb9Var = k2bVar.i;
        bb9 bb9Var2 = k2bVar.j;
        float f = k2bVar.k;
        this.v.e = list.size();
        int i2 = k2bVar.b;
        this.p = k2bVar.c + i2;
        boolean z3 = true;
        if (z) {
            this.a = true;
        } else if (this.a) {
            this.b = k2bVar;
            return;
        }
        b2b b2bVar = this.w;
        boolean z4 = this.m;
        m2b m2bVar = this.e;
        if (z2) {
            ((b4b) m2bVar.v).i(f);
        } else {
            m2bVar.getClass();
            m2bVar.w = bb9Var2 != null ? bb9Var2.d : null;
            if (m2bVar.q || !list.isEmpty()) {
                m2bVar.q = true;
                int i3 = bb9Var2 != null ? bb9Var2.a : 0;
                ((c4b) m2bVar.u).i(i3);
                ((qm7) m2bVar.x).b(i3);
                ((b4b) m2bVar.v).i(f);
            }
            if (z4) {
                ai2 ai2Var = b2bVar.c;
                ai2Var.u = k2bVar;
                ai2Var.v = b2bVar.b;
                b2bVar.a.k(ai2Var);
            }
        }
        this.n.setValue(k2bVar);
        this.E.setValue(Boolean.valueOf(k2bVar.m));
        if ((bb9Var != null ? bb9Var.a : 0) == 0 && i == 0) {
            z3 = false;
        }
        this.F.setValue(Boolean.valueOf(z3));
        if (bb9Var != null) {
            this.f = bb9Var.a;
        }
        this.g = i;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        if (z4) {
            try {
                if (k2bVar.h < m() && Math.abs(this.k) > 0.5f) {
                    float f2 = this.k;
                    if (l().e == dsa.q) {
                        if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (r() & 4294967295L)))) {
                            if (s()) {
                            }
                        }
                    } else if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (r() >> 32)))) {
                        if (s()) {
                        }
                    }
                    float f3 = this.k;
                    ai2 ai2Var2 = b2bVar.c;
                    ai2Var2.u = k2bVar;
                    ai2Var2.v = b2bVar.b;
                    b2bVar.a.j(ai2Var2, -f3);
                }
            } catch (Throwable th) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th;
            }
        }
        xw2.x(syfVarR, syfVarU, gt5VarE);
        this.h = w2b.a(k2bVar, m());
        m();
        int i4 = (int) (k2bVar.e == dsa.t ? k2bVar.i() >> 32 : k2bVar.i() & 4294967295L);
        long jU = zsk.u(k2bVar.n.q(i4, i2, -k2bVar.f, k2bVar.d), 0, i4);
        long j = this.h;
        if (jU > j) {
            jU = j;
        }
        this.i = jU;
    }

    public final Object i(ja3 ja3Var) {
        Object objG;
        return (this.n.getValue() == w2b.b && (objG = this.y.g(ja3Var)) == jc3.q) ? objG : woi.a;
    }

    public final int j(int i) {
        if (m() > 0) {
            return zsk.u(i, 0, m() - 1);
        }
        return 0;
    }

    public final int k() {
        return ((c4b) this.e.u).h();
    }

    public final k2b l() {
        return (k2b) this.n.getValue();
    }

    public abstract int m();

    public final int n() {
        return ((k2b) this.n.getValue()).b;
    }

    public final int o() {
        return ((k2b) this.n.getValue()).c + n();
    }

    public final int p() {
        return ((Number) this.t.getValue()).intValue();
    }

    public final int q() {
        return ((Number) this.u.getValue()).intValue();
    }

    public final long r() {
        return ((rma) this.c.getValue()).a;
    }

    public final boolean s() {
        return ((int) Float.intBitsToFloat((int) (r() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (r() & 4294967295L))) == 0;
    }

    public final void v(float f, int i, boolean z) {
        m2b m2bVar = this.e;
        c4b c4bVar = (c4b) m2bVar.u;
        b4b b4bVar = (b4b) m2bVar.v;
        if (c4bVar.h() != i || b4bVar.h() != f) {
            this.w.h();
        }
        ((c4b) m2bVar.u).i(i);
        ((qm7) m2bVar.x).b(i);
        b4bVar.i(f);
        m2bVar.w = null;
        if (!z) {
            nal.x(this.D);
            return;
        }
        ci7 ci7Var = (ci7) this.z.getValue();
        if (ci7Var != null) {
            ci7Var.l();
        }
    }
}
