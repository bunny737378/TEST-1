package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class gx3 extends i05 implements Executor {
    public static final gx3 u = new gx3();
    public static final ac3 v;

    static {
        dpi dpiVar = dpi.u;
        int i = tvg.a;
        if (64 >= i) {
            i = 64;
        }
        v = dpiVar.i0(tl8.R(i, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // defpackage.ac3
    public final void N(yb3 yb3Var, Runnable runnable) {
        v.N(yb3Var, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        y(ip4.q, runnable);
    }

    @Override // defpackage.ac3
    public final ac3 i0(int i) {
        return dpi.u.i0(i);
    }

    @Override // defpackage.ac3
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        v.y(yb3Var, runnable);
    }

    @Override // defpackage.i05
    public final Executor j0() {
        return this;
    }
}
