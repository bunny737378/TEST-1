package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class syf {
    public wyf a;
    public long b;
    public boolean c;
    public int d;

    public syf(long j, wyf wyfVar) {
        int iA;
        int iNumberOfTrailingZeros;
        this.a = wyfVar;
        this.b = j;
        hnd hndVar = xyf.a;
        if (j != 0) {
            wyf wyfVarD = d();
            long j2 = wyfVarD.u;
            long[] jArr = wyfVarD.v;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = wyfVarD.t;
                if (j3 != 0) {
                    iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = wyfVarD.q;
                    if (j4 != 0) {
                        j2 += 64;
                        iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = ((long) iNumberOfTrailingZeros) + j2;
            }
            synchronized (xyf.d) {
                iA = xyf.g.a(j);
            }
        } else {
            iA = -1;
        }
        this.d = iA;
    }

    public static void q(syf syfVar) {
        xyf.b.s(syfVar);
    }

    public final void a() {
        synchronized (xyf.d) {
            b();
            p();
        }
    }

    public void b() {
        xyf.e = xyf.e.d(g());
    }

    public abstract void c();

    public wyf d() {
        return this.a;
    }

    public abstract gt5 e();

    public boolean f() {
        return false;
    }

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public gt5 i() {
        return null;
    }

    public final syf j() {
        fsc fscVar = xyf.b;
        syf syfVar = (syf) fscVar.get();
        fscVar.s(this);
        return syfVar;
    }

    public void k() {
        ul8.e0();
        throw null;
    }

    public void l() {
        ul8.e0();
        throw null;
    }

    public void n(w5g w5gVar) {
        hnd hndVar = xyf.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            xyf.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(wyf wyfVar) {
        this.a = wyfVar;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract syf u(gt5 gt5Var);

    public void m() {
    }
}
