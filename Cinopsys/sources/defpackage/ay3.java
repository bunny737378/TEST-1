package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ay3 extends i05 {
    public static final ay3 v;
    public gc3 u;

    static {
        int i = qyg.c;
        int i2 = qyg.d;
        long j = qyg.e;
        String str = qyg.a;
        ay3 ay3Var = new ay3();
        ay3Var.u = new gc3(i, i2, j, str);
        v = ay3Var;
    }

    @Override // defpackage.ac3
    public final void N(yb3 yb3Var, Runnable runnable) {
        gc3.i(this.u, runnable, 2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        s06.s(i);
        return i >= qyg.c ? this : super.i0(i);
    }

    @Override // defpackage.i05
    public final Executor j0() {
        return this.u;
    }

    @Override // defpackage.ac3
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        gc3.i(this.u, runnable, 6);
    }
}
