package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class do7 implements yqd {
    public static final pq6 w = rn3.H(new qj3((byte) 29), new et6(18));
    public boolean a;
    public wn7 b;
    public boolean c;
    public final zn7 d;
    public final f4b e;
    public final c3a f;
    public float g;
    public boolean h;
    public final dy3 i;
    public final boolean j;
    public ci7 k;
    public final bo7 l;
    public final lu0 m;
    public final im7 n;
    public final p26 o;
    public final vjk p;
    public final vm7 q;
    public final e4a r;
    public final f4b s;
    public final f4b t;
    public final e4a u;
    public final pq6 v;

    public do7(int i, int i2) {
        zn7 zn7Var = new zn7();
        zn7Var.b = new c4b(i);
        zn7Var.c = new c4b(i2);
        zn7Var.e = new qm7(i, 30, 100);
        this.d = zn7Var;
        this.e = new f4b(fo7.a, pp6.H);
        this.f = new c3a();
        this.i = new dy3(new h52(this, (byte) 1));
        this.j = true;
        this.l = new bo7(this, (byte) 0);
        this.m = new lu0();
        this.n = new im7();
        this.o = new p26((byte) 16);
        this.p = new vjk(this);
        this.q = new vm7();
        this.r = nal.h();
        Boolean bool = Boolean.FALSE;
        this.s = tl8.B(bool);
        this.t = tl8.B(bool);
        this.u = nal.h();
        this.v = new pq6((byte) 3);
    }

    public static Object k(do7 do7Var, int i, ojg ojgVar) {
        do7Var.getClass();
        Object objB = do7Var.b(k4a.q, new cl(do7Var, i, null, (byte) 1), ojgVar);
        return objB == jc3.q ? objB : woi.a;
    }

    @Override // defpackage.yqd
    public final boolean a() {
        return this.i.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r6.i.b(r7, r8, r0) == r5) goto L22;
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
            boolean r0 = r9 instanceof defpackage.co7
            if (r0 == 0) goto L13
            r0 = r9
            co7 r0 = (defpackage.co7) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            co7 r0 = new co7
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
            f4b r9 = r6.e
            java.lang.Object r9 = r9.getValue()
            wn7 r1 = defpackage.fo7.a
            if (r9 != r1) goto L5a
            r0.v = r7
            r9 = r8
            ojg r9 = (defpackage.ojg) r9
            r0.w = r9
            r0.z = r4
            lu0 r9 = r6.m
            java.lang.Object r9 = r9.g(r0)
            if (r9 == r5) goto L68
        L5a:
            r0.v = r2
            r0.w = r2
            r0.z = r3
            dy3 r6 = r6.i
            java.lang.Object r6 = r6.b(r7, r8, r0)
            if (r6 != r5) goto L69
        L68:
            return r5
        L69:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do7.b(k4a, ut5, ja3):java.lang.Object");
    }

    @Override // defpackage.yqd
    public final boolean c() {
        return ((Boolean) this.t.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final boolean d() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final float e(float f) {
        return this.i.e(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(int i, int i2, ja3 ja3Var) throws Throwable {
        ao7 ao7Var;
        do7 do7Var;
        Throwable th;
        if (ja3Var instanceof ao7) {
            ao7Var = (ao7) ja3Var;
            int i3 = ao7Var.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ao7Var.x = i3 - Integer.MIN_VALUE;
            } else {
                ao7Var = new ao7(this, ja3Var);
            }
        } else {
            ao7Var = new ao7(this, ja3Var);
        }
        Object obj = ao7Var.v;
        int i4 = ao7Var.x;
        if (i4 != 0) {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            try {
                d26.N(obj);
                do7Var = this;
                do7Var.h = false;
                return woi.a;
            } catch (Throwable th2) {
                th = th2;
                do7Var = this;
                do7Var.h = false;
                throw th;
            }
        }
        d26.N(obj);
        try {
            this.h = true;
            do7Var = this;
            try {
                k44 k44Var = new k44((Object) do7Var, i, i2, (ja3) null, (byte) 2);
                ao7Var.x = 1;
                try {
                    Object objB = do7Var.b(k4a.q, k44Var, ao7Var);
                    jc3 jc3Var = jc3.q;
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                    do7Var.h = false;
                    return woi.a;
                } catch (Throwable th3) {
                    th = th3;
                    do7Var.h = false;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                do7Var.h = false;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            do7Var = this;
        }
    }

    public final void g(wn7 wn7Var, boolean z, boolean z2) {
        ym7 ym7Var = wn7Var.l;
        List list = wn7Var.n;
        int i = wn7Var.b;
        xn7 xn7Var = wn7Var.a;
        if (ym7Var != null) {
            ym7Var.e = list.size();
        }
        pq6 pq6Var = this.v;
        zn7 zn7Var = this.d;
        if (z) {
            jn7 jn7VarI = i();
            jn7 jn7Var = jn7VarI instanceof xu1 ? jn7VarI : null;
            if (jn7Var != null) {
                jn7Var.a();
            }
            this.a = true;
        } else if (this.a) {
            this.b = wn7Var;
            syf syfVarR = xw2.r();
            gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
            syf syfVarU = xw2.u(syfVarR);
            try {
                if (pq6Var.B() && xn7Var != null && xn7Var.a == ((c4b) zn7Var.b).h() && i == ((c4b) zn7Var.c).h()) {
                    pq6Var.K();
                }
                return;
            } finally {
                xw2.x(syfVarR, syfVarU, gt5VarE);
            }
        }
        this.t.setValue(Boolean.valueOf(((xn7Var != null ? xn7Var.a : 0) == 0 && i == 0) ? false : true));
        this.s.setValue(Boolean.valueOf(wn7Var.c));
        this.g -= wn7Var.d;
        this.e.setValue(wn7Var);
        if (z2) {
            zn7Var.getClass();
            if (i < 0.0f) {
                m17.c("scrollOffset should be non-negative");
            }
            ((c4b) zn7Var.c).i(i);
        } else {
            xn7 xn7Var2 = (xn7) ql2.M0(list);
            xn7 xn7Var3 = (xn7) ql2.T0(list);
            ry.w("firstVisibleItem:index", xn7Var2 != null ? xn7Var2.a : -1L);
            ry.w("lastVisibleItem:index", xn7Var3 != null ? xn7Var3.a : -1L);
            zn7Var.getClass();
            zn7Var.d = xn7Var != null ? xn7Var.k : null;
            if (zn7Var.a || wn7Var.q > 0) {
                zn7Var.a = true;
                if (i < 0.0f) {
                    m17.c("scrollOffset should be non-negative");
                }
                zn7Var.m(xn7Var != null ? xn7Var.a : 0, i);
            }
            jn7 jn7VarI2 = i();
            if (jn7VarI2 != null && this.j) {
                oj8 oj8Var = jn7VarI2.b;
                oj8Var.t = wn7Var;
                oj8Var.u = this.p;
                jn7VarI2.a.k(oj8Var);
            }
        }
        if (z) {
            pq6Var.M(wn7Var.f, wn7Var.i, wn7Var.h);
        }
    }

    public final wn7 h() {
        return (wn7) this.e.getValue();
    }

    public final jn7 i() {
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            jn7 jn7Var = ((wn7) this.e.getValue()).m;
            xw2.x(syfVarR, syfVarU, gt5VarE);
            if (jn7Var == null) {
                return null;
            }
            return jn7Var;
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    public final void j(int i, int i2) {
        if (this.i.a()) {
            i53.A(((wn7) this.e.getValue()).h, null, null, new os3(this, null, (byte) 2), 3);
        }
        l(i, i2, false);
    }

    public final void l(int i, int i2, boolean z) {
        zn7 zn7Var = this.d;
        if (((c4b) zn7Var.b).h() != i || ((c4b) zn7Var.c).h() != i2) {
            im7 im7Var = this.n;
            im7Var.e();
            im7Var.b = null;
            im7Var.c = -1;
            jn7 jn7VarI = i();
            jn7 jn7Var = jn7VarI instanceof xu1 ? jn7VarI : null;
            if (jn7Var != null) {
                jn7Var.h();
            }
        }
        zn7Var.m(i, i2);
        zn7Var.d = null;
        if (!z) {
            nal.x(this.r);
            return;
        }
        ci7 ci7Var = this.k;
        if (ci7Var != null) {
            ci7Var.l();
        }
    }
}
