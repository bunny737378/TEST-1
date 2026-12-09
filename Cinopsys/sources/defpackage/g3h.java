package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g3h implements jt9 {
    public final ghe a;
    public int b = -1;
    public long c = 9205357640488583168L;
    public boolean d = true;
    public final /* synthetic */ s3h e;

    public g3h(s3h s3hVar, ghe gheVar) {
        this.e = s3hVar;
        this.a = gheVar;
    }

    @Override // defpackage.jt9
    public final boolean a(long j) {
        return true;
    }

    @Override // defpackage.jt9
    public final boolean b(long j, vm4 vm4Var, int i) {
        s3h s3hVar = this.e;
        u4h u4hVarD = s3hVar.b.d();
        if (!s3hVar.i || u4hVarD == null || s3hVar.a.f().u.length() == 0) {
            return false;
        }
        this.d = i >= 2;
        s3hVar.q.setValue(f3h.u);
        this.a.b();
        s3hVar.v = -1;
        this.b = -1;
        this.c = j;
        this.b = (int) (f(j, vm4Var, u4hVarD, true) >> 32);
        return true;
    }

    @Override // defpackage.jt9
    public final void c() {
        f3h f3hVar = f3h.q;
        s3h s3hVar = this.e;
        s3hVar.q.setValue(f3hVar);
        if (this.d) {
            s3hVar.s();
        }
    }

    @Override // defpackage.jt9
    public final boolean d(long j, vm4 vm4Var) {
        s3h s3hVar = this.e;
        w4h w4hVar = s3hVar.b;
        egi egiVar = s3hVar.a;
        u4h u4hVarD = w4hVar.d();
        if (!s3hVar.i || u4hVarD == null || egiVar.f().u.length() == 0) {
            return false;
        }
        if (h5h.c(egiVar.f().v, f(j, vm4Var, u4hVarD, false))) {
            return true;
        }
        this.d = false;
        return true;
    }

    @Override // defpackage.jt9
    public final boolean e(long j) {
        s3h s3hVar = this.e;
        u4h u4hVarD = s3hVar.b.d();
        if (!s3hVar.i || u4hVarD == null || s3hVar.a.f().u.length() == 0) {
            return false;
        }
        this.d = false;
        this.a.b();
        f(j, bgd.w, u4hVarD, false);
        return true;
    }

    public final long f(long j, vm4 vm4Var, u4h u4hVar, boolean z) {
        int length = u4hVar.a.a.t.length();
        int iE = this.b;
        s3h s3hVar = this.e;
        if (iE < 0 || iE > length) {
            iE = s3hVar.b.e(this.c, false);
        }
        int i = iE;
        long jD = s3hVar.D(s3hVar.a.f(), i, s3hVar.b.e(j, false), false, vm4Var, false, z, null);
        if (this.b == -1 && !h5h.d(jD)) {
            this.b = (int) (jD >> 32);
        }
        if (h5h.h(jD)) {
            jD = ual.c((int) (4294967295L & jD), (int) (jD >> 32));
        }
        s3hVar.a.m(jD);
        s3hVar.z(c6h.u);
        return jD;
    }
}
