package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class duf extends rr9 implements qh7 {
    public final f4b G;
    public final f4b H;
    public g63 I;
    public long J = -9223372034707292160L;

    public duf(znd zndVar, et5 et5Var) {
        this.G = tl8.B(zndVar);
        this.H = tl8.B(et5Var);
    }

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        return (og8Var.u0() || !bv3.D(this.J)) ? sa9Var.e0(i) : (int) (this.J & 4294967295L);
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        return (og8Var.u0() || !bv3.D(this.J)) ? sa9Var.u(i) : (int) (this.J >> 32);
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI;
        if (ab9Var.u0()) {
            this.I = new g63(j);
        }
        boolean zBooleanValue = ((Boolean) ((et5) this.H.getValue()).b()).booleanValue();
        np4 np4Var = np4.q;
        if (!zBooleanValue) {
            lib libVarI2 = sa9Var.I(j);
            return ab9Var.a0(libVarI2.q, libVarI2.t, np4Var, new r20(libVarI2, (byte) 11));
        }
        if (ab9Var.u0()) {
            libVarI = sa9Var.I(j);
            this.J = (((long) libVarI.q) << 32) | (((long) libVarI.t) & 4294967295L);
        } else {
            g63 g63Var = this.I;
            g63Var.getClass();
            libVarI = sa9Var.I(g63Var.a);
        }
        long jD = h63.d(j, this.J);
        return ab9Var.a0((int) (jD >> 32), (int) (4294967295L & jD), np4Var, new wo7(this, libVarI, jD, ab9Var, (byte) 2));
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        return (og8Var.u0() || !bv3.D(this.J)) ? sa9Var.D(i) : (int) (this.J >> 32);
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        return (og8Var.u0() || !bv3.D(this.J)) ? sa9Var.d(i) : (int) (this.J & 4294967295L);
    }
}
