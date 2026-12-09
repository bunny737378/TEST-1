package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public abstract class sbd implements Closeable {
    public static final rbd q;

    static {
        xt1 xt1Var = xt1.v;
        xt1Var.getClass();
        dp1 dp1Var = new dp1();
        dp1Var.h0(xt1Var);
        q = new rbd(dp1Var, xt1Var.q.length);
    }

    public abstract wp1 Y();

    public abstract long c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        mhk.b(Y());
    }

    public xh9 g() {
        return null;
    }
}
