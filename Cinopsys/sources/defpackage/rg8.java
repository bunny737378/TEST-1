package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rg8 implements dh7 {
    public final qg8 q;

    public rg8(qg8 qg8Var) {
        this.q = qg8Var;
    }

    @Override // defpackage.dh7
    public final long F(long j) {
        return this.q.M.F(rma.i(j, b()));
    }

    @Override // defpackage.dh7
    public final long K(long j) {
        return rma.i(this.q.M.K(j), b());
    }

    @Override // defpackage.dh7
    public final dh7 P() {
        qg8 qg8VarO1;
        if (!w()) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        gca gcaVar = ((gca) this.q.M.M.Y.e).Q;
        if (gcaVar == null || (qg8VarO1 = gcaVar.o1()) == null) {
            return null;
        }
        return qg8VarO1.P;
    }

    @Override // defpackage.dh7
    public final long S(dh7 dh7Var, long j) {
        return c0(dh7Var, j, true);
    }

    @Override // defpackage.dh7
    public final long T(long j) {
        return rma.i(this.q.M.T(j), b());
    }

    @Override // defpackage.dh7
    public final b1d W(dh7 dh7Var, boolean z) {
        return this.q.M.W(dh7Var, z);
    }

    @Override // defpackage.dh7
    public final long Y(long j) {
        return this.q.M.Y(rma.i(j, b()));
    }

    @Override // defpackage.dh7
    public final long a() {
        qg8 qg8Var = this.q;
        return (((long) qg8Var.q) << 32) | (((long) qg8Var.t) & 4294967295L);
    }

    public final long b() {
        qg8 qg8Var = this.q;
        qg8 qg8VarQ0 = xg7.q0(qg8Var);
        return rma.h(c0(qg8VarQ0.P, 0L, true), qg8Var.M.c0(qg8VarQ0.M, 0L, true));
    }

    @Override // defpackage.dh7
    public final long c0(dh7 dh7Var, long j, boolean z) {
        boolean z2 = dh7Var instanceof rg8;
        qg8 qg8Var = this.q;
        if (!z2) {
            qg8 qg8VarQ0 = xg7.q0(qg8Var);
            dh7 dh7Var2 = qg8VarQ0.M;
            long jC0 = c0(qg8VarQ0.P, j, z);
            long j2 = qg8VarQ0.N;
            long jH = rma.h(jC0, (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L));
            dh7 dh7VarM = dh7Var2.m();
            if (dh7VarM != null) {
                dh7Var2 = dh7VarM;
            }
            return rma.i(jH, ((gca) dh7Var2).c0(dh7Var, 0L, z));
        }
        qg8 qg8Var2 = ((rg8) dh7Var).q;
        gca gcaVar = qg8Var2.M;
        gcaVar.A1();
        qg8 qg8VarO1 = qg8Var.M.m1(gcaVar).o1();
        if (qg8VarO1 != null) {
            boolean z3 = !z;
            long jC = r47.c(r47.d(qg8Var2.i1(qg8VarO1, z3), bv3.J(j)), qg8Var.i1(qg8VarO1, z3));
            return (((long) Float.floatToRawIntBits((int) (jC >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jC & 4294967295L))) & 4294967295L);
        }
        qg8 qg8VarQ1 = xg7.q0(qg8Var2);
        boolean z4 = !z;
        long jD = r47.d(r47.d(qg8Var2.i1(qg8VarQ1, z4), qg8VarQ1.N), bv3.J(j));
        qg8 qg8VarQ2 = xg7.q0(qg8Var);
        long jC2 = r47.c(jD, r47.d(qg8Var.i1(qg8VarQ2, z4), qg8VarQ2.N));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (jC2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jC2 & 4294967295L))) & 4294967295L);
        gca gcaVar2 = qg8VarQ2.M.Q;
        gcaVar2.getClass();
        gca gcaVar3 = qg8VarQ1.M.Q;
        gcaVar3.getClass();
        return gcaVar2.c0(gcaVar3, jFloatToRawIntBits, z);
    }

    @Override // defpackage.dh7
    public final long e(long j) {
        return this.q.M.e(rma.i(j, b()));
    }

    @Override // defpackage.dh7
    public final boolean f() {
        return this.q.D;
    }

    @Override // defpackage.dh7
    public final dh7 m() {
        qg8 qg8VarO1;
        if (!w()) {
            j17.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        gca gcaVar = this.q.M.Q;
        if (gcaVar == null || (qg8VarO1 = gcaVar.o1()) == null) {
            return null;
        }
        return qg8VarO1.P;
    }

    @Override // defpackage.dh7
    public final void r(float[] fArr) {
        this.q.M.r(fArr);
    }

    @Override // defpackage.dh7
    public final void s(dh7 dh7Var, float[] fArr) {
        this.q.M.s(dh7Var, fArr);
    }

    @Override // defpackage.dh7
    public final boolean w() {
        return this.q.M.q1().F;
    }
}
