package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class go implements qah, w2d {
    public float A;
    public float B;
    public yz C;
    public final rah q;
    public final p1d t;
    public final f4b u = tl8.B(new cf4(0.0f));
    public final f4b v = tl8.B(Boolean.FALSE);
    public final ck5 w = new ck5();
    public final ck5 x = new ck5();
    public final ck5 y = new ck5();
    public final ck5 z = new ck5();
    public final r4a D = new r4a();

    public go(rah rahVar, p1d p1dVar) {
        this.q = rahVar;
        this.t = p1dVar;
        this.A = ((rahVar.u.h() % 12) * 0.5235988f) - 1.5707964f;
        this.B = (rahVar.v.h() * 0.10471976f) - 1.5707964f;
        this.C = bf3.a(this.A);
    }

    public static float l(float f) {
        double d = ((double) f) % 6.283185307179586d;
        if (d < 0.0d) {
            d += 6.283185307179586d;
        }
        return (float) d;
    }

    @Override // defpackage.qah
    public final int b() {
        return this.q.u.h();
    }

    @Override // defpackage.qah
    public final void c(int i) {
        this.q.c(i);
    }

    @Override // defpackage.w2d
    public final void e() {
        rah rahVar = this.q;
        this.A = ((rahVar.u.h() % 12) * 0.5235988f) - 1.5707964f;
        this.B = (rahVar.v.h() * 0.10471976f) - 1.5707964f;
        this.C = bf3.a(rahVar.f() == 0 ? this.A : this.B);
    }

    @Override // defpackage.qah
    public final int f() {
        return this.q.f();
    }

    @Override // defpackage.qah
    public final boolean g() {
        return this.q.q;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(id5 id5Var, la3 la3Var) {
        ao aoVar;
        if (la3Var instanceof ao) {
            aoVar = (ao) la3Var;
            int i = aoVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoVar.x = i - Integer.MIN_VALUE;
            } else {
                aoVar = new ao(this, la3Var);
            }
        } else {
            aoVar = new ao(this, la3Var);
        }
        Object obj = aoVar.v;
        int i2 = aoVar.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        rah rahVar = this.q;
        if ((rahVar.f() != 0 || l(((Number) this.C.f.getValue()).floatValue()) != l(this.A)) && (rahVar.f() != 1 || l(((Number) this.C.f.getValue()).floatValue()) != l(this.B))) {
            bo boVar = new bo(this, rahVar.f() == 0 ? i(this.A) : i(this.B), id5Var, null, (byte) 0);
            aoVar.x = 1;
            Object objA = this.D.a(k4a.u, boVar, aoVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    public final float i(float f) {
        float fFloatValue = ((Number) this.C.d()).floatValue() - f;
        while (fFloatValue > 3.1415927f) {
            fFloatValue -= 6.2831855f;
        }
        while (fFloatValue <= -3.1415927f) {
            fFloatValue += 6.2831855f;
        }
        return ((Number) this.C.d()).floatValue() - fFloatValue;
    }

    public final float j() {
        return ((cf4) this.u.getValue()).q;
    }

    public final int k() {
        return this.q.u.h();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(id5 id5Var, la3 la3Var) {
        co coVar;
        if (la3Var instanceof co) {
            coVar = (co) la3Var;
            int i = coVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                coVar.x = i - Integer.MIN_VALUE;
            } else {
                coVar = new co(this, la3Var);
            }
        } else {
            coVar = new co(this, la3Var);
        }
        Object obj = coVar.v;
        int i2 = coVar.x;
        if (i2 == 0) {
            d26.N(obj);
            bo boVar = new bo(this, i(this.q.f() == 0 ? this.A : this.B), id5Var, null, (byte) 1);
            coVar.x = 1;
            Object objA = this.D.a(k4a.u, boVar, coVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(float f, id5 id5Var, boolean z, la3 la3Var) {
        eo eoVar;
        if (la3Var instanceof eo) {
            eoVar = (eo) la3Var;
            int i = eoVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                eoVar.x = i - Integer.MIN_VALUE;
            } else {
                eoVar = new eo(this, la3Var);
            }
        } else {
            eoVar = new eo(this, la3Var);
        }
        Object obj = eoVar.v;
        int i2 = eoVar.x;
        if (i2 == 0) {
            d26.N(obj);
            this.t.a = Boolean.FALSE;
            fo foVar = new fo(this, f, z, id5Var, null);
            eoVar.x = 1;
            Object objA = this.D.a(k4a.t, foVar, eoVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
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

    public final void o(boolean z) {
        this.v.setValue(Boolean.valueOf(z));
    }

    public final void p(int i) {
        this.q.t.setValue(new pah(i));
    }

    @Override // defpackage.w2d
    public final void a() {
    }

    @Override // defpackage.w2d
    public final void d() {
    }
}
