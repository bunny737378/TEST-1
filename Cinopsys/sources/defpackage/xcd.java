package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xcd implements w04 {
    public float B;
    public float C;
    public boolean G;
    public ik1 M;
    public uua O;
    public int q;
    public float w;
    public float x;
    public float y;
    public float t = 1.0f;
    public float u = 1.0f;
    public float v = 1.0f;
    public long z = -72057594037927936L;
    public long A = -72057594037927936L;
    public float D = 8.0f;
    public long E = v7h.I(0.5f, 0.5f);
    public fje F = qt.e;
    public byte H = 0;
    public long I = 9205357640488583168L;
    public og7 J = og7.a;
    public w04 K = bv3.b(1.0f);
    public eh7 L = eh7.q;
    public byte N = 3;

    public final void D(float f) {
        if (this.x == f) {
            return;
        }
        this.q |= 16;
        this.x = f;
    }

    public final void a() {
        o(1.0f);
        p(1.0f);
        c(1.0f);
        w(0.0f);
        D(0.0f);
        r(0.0f);
        d(-72057594037927936L);
        u(-72057594037927936L);
        k(0.0f);
        m(0.0f);
        e(8.0f);
        v(v7h.I(0.5f, 0.5f));
        s(qt.e);
        f(false);
        h(null);
        if (this.N != 3) {
            this.q |= 524288;
            this.N = (byte) 3;
        }
        g(0);
        og7 og7Var = og7.a;
        if (!e77.i(this.J, og7Var)) {
            this.q |= 1048576;
            this.J = og7Var;
        }
        this.I = 9205357640488583168L;
        this.O = null;
        this.q = 0;
    }

    @Override // defpackage.w04
    public final float b() {
        return this.K.b();
    }

    public final void c(float f) {
        if (this.v == f) {
            return;
        }
        this.q |= 4;
        this.v = f;
    }

    public final void d(long j) {
        if (ili.a(this.z, j)) {
            return;
        }
        this.q |= 64;
        this.z = j;
    }

    public final void e(float f) {
        if (this.D == f) {
            return;
        }
        this.q |= 2048;
        this.D = f;
    }

    public final void f(boolean z) {
        if (this.G != z) {
            this.q |= 16384;
            this.G = z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i) {
        if (this.H == i) {
            return;
        }
        this.q |= 32768;
        this.H = i;
    }

    public final void h(ik1 ik1Var) {
        if (e77.i(this.M, ik1Var)) {
            return;
        }
        this.q |= 131072;
        this.M = ik1Var;
    }

    public final void k(float f) {
        if (this.B == f) {
            return;
        }
        this.q |= 256;
        this.B = f;
    }

    public final void m(float f) {
        if (this.C == f) {
            return;
        }
        this.q |= 1024;
        this.C = f;
    }

    public final void o(float f) {
        if (this.t == f) {
            return;
        }
        this.q |= 1;
        this.t = f;
    }

    public final void p(float f) {
        if (this.u == f) {
            return;
        }
        this.q |= 2;
        this.u = f;
    }

    public final void r(float f) {
        if (this.y == f) {
            return;
        }
        this.q |= 32;
        this.y = f;
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.K.r0();
    }

    public final void s(fje fjeVar) {
        if (e77.i(this.F, fjeVar)) {
            return;
        }
        this.q |= 8192;
        this.F = fjeVar;
    }

    public final void u(long j) {
        if (ili.a(this.A, j)) {
            return;
        }
        this.q |= 128;
        this.A = j;
    }

    public final void v(long j) {
        if (yfi.b(this.E, j)) {
            return;
        }
        this.q |= 4096;
        this.E = j;
    }

    public final void w(float f) {
        if (this.w == f) {
            return;
        }
        this.q |= 8;
        this.w = f;
    }
}
