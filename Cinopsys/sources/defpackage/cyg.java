package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cyg implements w20 {
    public final dxi a;
    public final zji b;
    public Object c;
    public Object d;
    public j30 e;
    public j30 f;
    public final j30 g;
    public long h;
    public j30 i;

    public cyg(b30 b30Var, zji zjiVar, Object obj, Object obj2, j30 j30Var) {
        this.a = b30Var.a(zjiVar);
        this.b = zjiVar;
        this.c = obj2;
        this.d = obj;
        this.e = (j30) zjiVar.a.j(obj);
        gt5 gt5Var = zjiVar.a;
        this.f = (j30) gt5Var.j(obj2);
        this.g = j30Var != null ? v7h.P(j30Var) : ((j30) gt5Var.j(obj)).c();
        this.h = -1L;
    }

    public final void a(Object obj) {
        if (e77.i(obj, this.d)) {
            return;
        }
        this.d = obj;
        this.e = (j30) this.b.a.j(obj);
        this.i = null;
        this.h = -1L;
    }

    @Override // defpackage.w20
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.w20
    public final long c() {
        long j = this.h;
        if (j >= 0) {
            return j;
        }
        long jD = this.a.d(this.e, this.f, this.g);
        this.h = jD;
        return jD;
    }

    @Override // defpackage.w20
    public final zji d() {
        return this.b;
    }

    @Override // defpackage.w20
    public final j30 e(long j) {
        if (!f(j)) {
            return this.a.h(j, this.e, this.f, this.g);
        }
        j30 j30Var = this.i;
        if (j30Var != null) {
            return j30Var;
        }
        j30 j30VarL = this.a.l(this.e, this.f, this.g);
        this.i = j30VarL;
        return j30VarL;
    }

    @Override // defpackage.w20
    public final Object g(long j) {
        if (f(j)) {
            return this.c;
        }
        j30 j30VarK = this.a.k(j, this.e, this.f, this.g);
        int iB = j30VarK.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(j30VarK.a(i))) {
                ipb.b("AnimationVector cannot contain a NaN. " + j30VarK + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.j(j30VarK);
    }

    @Override // defpackage.w20
    public final Object h() {
        return this.c;
    }

    public final void i(Object obj) {
        if (e77.i(this.c, obj)) {
            return;
        }
        this.c = obj;
        this.f = (j30) this.b.a.j(obj);
        this.i = null;
        this.h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
