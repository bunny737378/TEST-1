package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class lib {
    public int q;
    public int t;
    public long u = 0;
    public long v = h63.b(0, 0, 0, 0, 15);
    public long w = 0;

    public Object O() {
        return null;
    }

    public abstract int f0(vm vmVar);

    public int g0() {
        return (int) (this.u & 4294967295L);
    }

    public int i0() {
        return (int) (this.u >> 32);
    }

    public final void j0() {
        this.q = zsk.u((int) (this.u >> 32), g63.j(this.v), g63.h(this.v));
        int iU = zsk.u((int) (this.u & 4294967295L), g63.i(this.v), g63.g(this.v));
        this.t = iU;
        int i = this.q;
        long j = this.u;
        this.w = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (((long) ((iU - ((int) (j & 4294967295L))) / 2)) & 4294967295L);
    }

    public abstract void p0(long j, float f, gt5 gt5Var);

    public void q0(long j, float f, j56 j56Var) {
        p0(j, f, null);
    }

    public final void s0(long j) {
        if (a57.b(this.u, j)) {
            return;
        }
        this.u = j;
        j0();
    }

    public final void w0(long j) {
        if (g63.b(this.v, j)) {
            return;
        }
        this.v = j;
        j0();
    }
}
