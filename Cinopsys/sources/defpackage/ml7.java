package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ml7 implements yqd {
    public static final pq6 u = rn3.H(new hl7(0), new mn6(13));
    public boolean a;
    public xk7 b;
    public final vx c;
    public final f4b d;
    public final c3a e;
    public float f;
    public final dy3 g;
    public final boolean h;
    public ci7 i;
    public final jl7 j;
    public final lu0 k;
    public final im7 l;
    public final p26 m;
    public final zj7 n;
    public final vm7 o;
    public final e4a p;
    public final e4a q;
    public final f4b r;
    public final f4b s;
    public final pq6 t;

    public ml7(int i, int i2) {
        vx vxVar = new vx();
        vxVar.b = new c4b(i);
        vxVar.c = new c4b(i2);
        vxVar.e = new qm7(i, 90, 200);
        this.c = vxVar;
        this.d = new f4b(pl7.a, pp6.H);
        this.e = new c3a();
        this.g = new dy3(new or4(this, (byte) 20));
        this.h = true;
        this.j = new jl7(this, (byte) 0);
        this.k = new lu0();
        this.l = new im7();
        this.m = new p26((byte) 16);
        this.n = e77.H(ip7.q, new rk7(this, (byte) 1));
        this.o = new vm7();
        this.p = nal.h();
        this.q = nal.h();
        Boolean bool = Boolean.FALSE;
        this.r = tl8.B(bool);
        this.s = tl8.B(bool);
        this.t = new pq6((byte) 3);
    }

    public static Object f(ml7 ml7Var, ojg ojgVar) {
        ml7Var.getClass();
        Object objB = ml7Var.b(k4a.q, new nq6(ml7Var, null, (byte) 3), ojgVar);
        return objB == jc3.q ? objB : woi.a;
    }

    public static Object k(ml7 ml7Var, int i, ja3 ja3Var) {
        ml7Var.getClass();
        Object objB = ml7Var.b(k4a.q, new ll7(ml7Var, i, null), ja3Var);
        return objB == jc3.q ? objB : woi.a;
    }

    @Override // defpackage.yqd
    public final boolean a() {
        return this.g.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r6.g.b(r7, r8, r0) == r5) goto L22;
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
    @Override // defpackage.yqd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.k4a r7, defpackage.ut5 r8, defpackage.ja3 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.kl7
            if (r0 == 0) goto L13
            r0 = r9
            kl7 r0 = (defpackage.kl7) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            kl7 r0 = new kl7
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r9)
            goto L69
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            ojg r7 = r0.w
            r8 = r7
            ut5 r8 = (defpackage.ut5) r8
            k4a r7 = r0.v
            defpackage.d26.N(r9)
            goto L5a
        L3c:
            defpackage.d26.N(r9)
            f4b r9 = r6.d
            java.lang.Object r9 = r9.getValue()
            xk7 r1 = defpackage.pl7.a
            if (r9 != r1) goto L5a
            r0.v = r7
            r9 = r8
            ojg r9 = (defpackage.ojg) r9
            r0.w = r9
            r0.z = r4
            lu0 r9 = r6.k
            java.lang.Object r9 = r9.g(r0)
            if (r9 == r5) goto L68
        L5a:
            r0.v = r2
            r0.w = r2
            r0.z = r3
            dy3 r6 = r6.g
            java.lang.Object r6 = r6.b(r7, r8, r0)
            if (r6 != r5) goto L69
        L68:
            return r5
        L69:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml7.b(k4a, ut5, ja3):java.lang.Object");
    }

    @Override // defpackage.yqd
    public final boolean c() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final boolean d() {
        return ((Boolean) this.r.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final float e(float f) {
        return this.g.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    public final void g(xk7 xk7Var, boolean z, boolean z2) {
        Object obj;
        yk7 yk7Var;
        ym7 ym7Var = xk7Var.n;
        zk7 zk7Var = xk7Var.a;
        int i = xk7Var.b;
        if (ym7Var != null) {
            ym7Var.e = xk7Var.p.size();
        }
        int i2 = 0;
        vx vxVar = this.c;
        pq6 pq6Var = this.t;
        if (z) {
            i();
            this.a = true;
        } else if (this.a) {
            this.b = xk7Var;
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                if (pq6Var.B() && i == ((c4b) vxVar.c).h() && zk7Var != null) {
                    yk7[] yk7VarArr = zk7Var.b;
                    yk7Var = yk7VarArr.length != 0 ? yk7VarArr[0] : null;
                    if (yk7Var != null && yk7Var.a == ((c4b) vxVar.b).h()) {
                        pq6Var.K();
                    }
                }
                return;
            } finally {
                xw2.x(syfVarR, syfVarU, gt5VarE);
            }
        }
        this.f -= xk7Var.d;
        this.d.setValue(xk7Var);
        this.s.setValue(Boolean.valueOf(((zk7Var != null ? zk7Var.a : 0) == 0 && i == 0) ? false : true));
        this.r.setValue(Boolean.valueOf(xk7Var.c));
        if (z2) {
            vxVar.getClass();
            if (i < 0.0f) {
                m17.c("scrollOffset should be non-negative");
            }
            ((c4b) vxVar.c).i(i);
        } else {
            vxVar.getClass();
            if (zk7Var != null) {
                yk7[] yk7VarArr2 = zk7Var.b;
                yk7 yk7Var2 = yk7VarArr2.length == 0 ? null : yk7VarArr2[0];
                if (yk7Var2 != null) {
                    obj = yk7Var2.b;
                } else {
                    obj = null;
                }
            } else {
                obj = null;
            }
            vxVar.d = obj;
            if (vxVar.a || xk7Var.s > 0) {
                vxVar.a = true;
                if (i < 0.0f) {
                    m17.c("scrollOffset should be non-negative (" + i + ")");
                }
                if (zk7Var != null) {
                    yk7[] yk7VarArr3 = zk7Var.b;
                    yk7Var = yk7VarArr3.length != 0 ? yk7VarArr3[0] : null;
                    if (yk7Var != null) {
                        i2 = yk7Var.a;
                    }
                }
                vxVar.h(i2, i);
            }
            cl7 cl7VarI = i();
            if (cl7VarI != null && this.h) {
                cl7VarI.e((bl7) this.n.getValue(), xk7Var);
            }
        }
        if (z) {
            pq6Var.M(xk7Var.f, xk7Var.i, xk7Var.h);
        }
    }

    public final xk7 h() {
        return (xk7) this.d.getValue();
    }

    public final cl7 i() {
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            cl7 cl7Var = ((xk7) this.d.getValue()).o;
            xw2.x(syfVarR, syfVarU, gt5VarE);
            if (cl7Var == null) {
                return null;
            }
            return cl7Var;
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    public final void j(int i, int i2) {
        if (this.g.a()) {
            i53.A(((xk7) this.d.getValue()).h, null, null, new l26(this, null, (byte) 8), 3);
        }
        l(i, i2, false);
    }

    public final void l(int i, int i2, boolean z) {
        vx vxVar = this.c;
        if (((c4b) vxVar.b).h() != i || ((c4b) vxVar.c).h() != i2) {
            im7 im7Var = this.l;
            im7Var.e();
            im7Var.b = null;
            im7Var.c = -1;
            cl7 cl7VarI = i();
            xu1 xu1Var = cl7VarI instanceof xu1 ? (xu1) cl7VarI : null;
            if (xu1Var != null) {
                xu1Var.h();
            }
        }
        vxVar.h(i, i2);
        vxVar.d = null;
        if (!z) {
            nal.x(this.q);
            return;
        }
        ci7 ci7Var = this.i;
        if (ci7Var != null) {
            ci7Var.l();
        }
    }
}
