package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class gj2 {
    public int a;
    public int b;
    public Object c;

    public static gj2 G(InputStream inputStream) {
        if (inputStream != null) {
            return new qnk(inputStream);
        }
        pnk pnkVar = new pnk(qok.a);
        try {
            pnkVar.g0(0);
            return pnkVar;
        } catch (vok e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract int A();

    public abstract boolean B();

    public abstract int C();

    public abstract byte[] D(int i);

    public abstract int E(byte[] bArr, int i, int i2);

    public abstract void F(int i);

    public final void H() {
        if (this.a + this.b < 100) {
            return;
        }
        vbd.v("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public final void I() {
        boolean zL;
        do {
            int iJ = J();
            if (iJ == 0) {
                return;
            }
            H();
            this.b++;
            zL = L(iJ);
            this.b--;
        } while (zL);
    }

    public abstract int J();

    public abstract void K(int i);

    public abstract boolean L(int i);

    public abstract double M();

    public abstract float N();

    public abstract long O();

    public abstract long P();

    public abstract int Q();

    public abstract long R();

    public abstract int S();

    public abstract boolean T();

    public abstract String U();

    public abstract String V();

    public abstract nnk W();

    public abstract byte[] X();

    public abstract int Y();

    public abstract int Z();

    public abstract void a(int i);

    public abstract int a0();

    public abstract int b();

    public abstract long b0();

    public abstract boolean c();

    public abstract int c0();

    public abstract void d(int i);

    public abstract long d0();

    public abstract int e(int i);

    public abstract int e0();

    public abstract boolean f();

    public abstract long f0();

    public abstract vt1 g();

    public abstract int g0(int i);

    public abstract double h();

    public abstract int i();

    public abstract int j();

    public abstract long k();

    public abstract float l();

    public abstract int m();

    public abstract long n();

    public abstract int o();

    public abstract long p();

    public abstract int q();

    public abstract long r();

    public abstract String s();

    public abstract String t();

    public abstract int u();

    public abstract int v();

    public abstract long w();

    public abstract boolean x(int i);

    public final void y() throws p87 {
        boolean zX;
        do {
            int iU = u();
            if (iU == 0) {
                return;
            }
            int i = this.a;
            int i2 = this.b;
            if (i + i2 >= 100) {
                throw new p87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.b = i2 + 1;
            zX = x(iU);
            this.b--;
        } while (zX);
    }

    public abstract void z(int i);
}
