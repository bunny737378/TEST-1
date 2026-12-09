package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h3h implements o0h {
    public final ghe a;
    public int b = -1;
    public long c = 9205357640488583168L;
    public long d = 0;
    public y66 e = y66.u;
    public boolean f = true;
    public vm4 g = bgd.w;
    public final /* synthetic */ s3h h;

    public h3h(s3h s3hVar, ghe gheVar) {
        this.h = s3hVar;
        this.a = gheVar;
    }

    @Override // defpackage.o0h
    public final void a(long j, vm4 vm4Var) {
        s3h s3hVar = this.h;
        boolean z = s3hVar.i;
        egi egiVar = s3hVar.a;
        w4h w4hVar = s3hVar.b;
        if (z) {
            s3hVar.C(this.e, j);
            s3hVar.y(false);
            s3hVar.q.setValue(f3h.t);
            this.c = j;
            this.d = 0L;
            s3hVar.v = -1;
            this.f = true;
            this.g = vm4Var;
            if (w4hVar.d() != null) {
                if (w4hVar.g(j)) {
                    if (egiVar.f().u.length() == 0) {
                        return;
                    }
                    int iE = w4hVar.e(j, true);
                    long jD = s3hVar.D(new r0h(s3hVar.a.f(), h5h.b, null, null, null, null, null, 124), iE, iE, false, this.g, false, false, new m76(0));
                    egiVar.m(jD);
                    s3hVar.z(c6h.u);
                    this.b = (int) (jD >> 32);
                    return;
                }
                int iE2 = w4hVar.e(j, true);
                l76 l76Var = s3hVar.j;
                if (l76Var != null) {
                    l76Var.a(0);
                }
                egiVar.getClass();
                egiVar.m(ual.c(iE2, iE2));
                s3hVar.y(true);
                this.f = false;
                s3hVar.z(c6h.t);
            }
        }
    }

    @Override // defpackage.o0h
    public final void b() {
        f();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x010a A[PHI: r16
      0x010a: PHI (r16v3 long) = (r16v5 long), (r16v6 long) binds: [B:53:0x0108, B:48:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.o0h
    public final void e(long j) {
        int iIntValue;
        int iE;
        vm4 vm4Var;
        b40 b40Var;
        long j2;
        s3h s3hVar = this.h;
        boolean z = s3hVar.i;
        egi egiVar = s3hVar.a;
        w4h w4hVar = s3hVar.b;
        if (!z || w4hVar.d() == null || egiVar.f().u.length() == 0) {
            return;
        }
        long jI = rma.i(this.d, j);
        this.d = jI;
        long jI2 = rma.i(this.c, jI);
        if (this.b >= 0 || w4hVar.g(jI2)) {
            u4h u4hVarD = w4hVar.d();
            int length = (u4hVarD == null || (b40Var = u4hVarD.a.a) == null) ? 0 : b40Var.t.length();
            int i = this.b;
            Integer numValueOf = Integer.valueOf(i);
            if (i < 0 || i > length) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : w4hVar.e(this.c, false);
            iE = w4hVar.e(jI2, false);
            if (this.b < 0 && iIntValue == iE) {
                return;
            }
            vm4Var = this.g;
            s3hVar.z(c6h.u);
        } else {
            iIntValue = w4hVar.e(this.c, true);
            iE = w4hVar.e(jI2, true);
            vm4Var = iIntValue == iE ? bgd.w : this.g;
        }
        vm4 vm4Var2 = vm4Var;
        int i2 = iIntValue;
        int i3 = iE;
        long j3 = egiVar.f().v;
        long jD = s3hVar.D(s3hVar.a.f(), i2, i3, false, vm4Var2, false, false, new m76(9));
        if (this.b == -1 && !h5h.d(jD)) {
            this.b = (int) (jD >> 32);
        }
        if (h5h.h(jD)) {
            jD = ual.c((int) (jD & 4294967295L), (int) (jD >> 32));
        }
        if (h5h.c(jD, j3)) {
            j2 = j3;
        } else {
            int i4 = (int) (jD >> 32);
            int i5 = (int) (j3 >> 32);
            y66 y66Var = y66.u;
            y66 y66Var2 = y66.t;
            if (i4 != i5) {
                j2 = j3;
                if (((int) (jD & 4294967295L)) == ((int) (j2 & 4294967295L))) {
                    y66Var = y66Var2;
                }
                this.e = y66Var;
                this.f = false;
            } else {
                j2 = j3;
                if (((int) (jD & 4294967295L)) == ((int) (j2 & 4294967295L))) {
                }
                this.e = y66Var;
                this.f = false;
            }
            if ((i4 + ((int) (jD & 4294967295L))) / 2.0f <= (i5 + ((int) (j2 & 4294967295L))) / 2.0f) {
                y66Var = y66Var2;
            }
            this.e = y66Var;
            this.f = false;
        }
        if (h5h.d(j2) || !h5h.d(jD)) {
            egiVar.m(jD);
        }
        s3hVar.C(this.e, jI2);
    }

    public final void f() {
        if ((this.c & 9223372034707292159L) != 9205357640488583168L) {
            s3h s3hVar = this.h;
            s3hVar.b();
            this.b = -1;
            this.c = 9205357640488583168L;
            this.d = 0L;
            s3hVar.v = -1;
            this.g = bgd.w;
            s3hVar.q.setValue(f3h.q);
            this.a.b();
            if (this.f) {
                s3hVar.s();
            }
        }
    }

    @Override // defpackage.o0h
    public final void onCancel() {
        f();
    }

    @Override // defpackage.o0h
    public final void c() {
    }

    @Override // defpackage.o0h
    public final void d() {
    }
}
