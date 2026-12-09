package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mqb implements w04 {
    public final /* synthetic */ w04 q;
    public boolean t;
    public boolean u;
    public final v4a v = new v4a();

    public mqb(w04 w04Var) {
        this.q = w04Var;
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.q.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.q.N0(f);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.q.T0(j);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.q.W0(j);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.q.Z(i);
    }

    public final void a() {
        this.u = true;
        v4a v4aVar = this.v;
        if (v4aVar.e()) {
            v4aVar.g(null);
        }
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.b();
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.q.b0(f);
    }

    public final void c() {
        this.t = true;
        v4a v4aVar = this.v;
        if (v4aVar.e()) {
            v4aVar.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(la3 la3Var) {
        kqb kqbVar;
        if (la3Var instanceof kqb) {
            kqbVar = (kqb) la3Var;
            int i = kqbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kqbVar.x = i - Integer.MIN_VALUE;
            } else {
                kqbVar = new kqb(this, la3Var);
            }
        } else {
            kqbVar = new kqb(this, la3Var);
        }
        Object obj = kqbVar.v;
        int i2 = kqbVar.x;
        if (i2 == 0) {
            d26.N(obj);
            kqbVar.x = 1;
            Object objC = this.v.c(kqbVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        this.t = false;
        this.u = false;
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var) {
        lqb lqbVar;
        if (la3Var instanceof lqb) {
            lqbVar = (lqb) la3Var;
            int i = lqbVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lqbVar.x = i - Integer.MIN_VALUE;
            } else {
                lqbVar = new lqb(this, la3Var);
            }
        } else {
            lqbVar = new lqb(this, la3Var);
        }
        Object obj = lqbVar.v;
        int i2 = lqbVar.x;
        v4a v4aVar = this.v;
        if (i2 == 0) {
            d26.N(obj);
            if (!this.t && !this.u) {
                lqbVar.x = 1;
                Object objC = v4aVar.c(lqbVar);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            }
            return Boolean.valueOf(this.t);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        v4aVar.g(null);
        return Boolean.valueOf(this.t);
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.q.h0(i);
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.q.k0(f);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.r0();
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return this.q.y(f);
    }

    @Override // defpackage.w04
    public final float y0(float f) {
        return this.q.y0(f);
    }

    @Override // defpackage.w04
    public final long z(long j) {
        return this.q.z(j);
    }
}
