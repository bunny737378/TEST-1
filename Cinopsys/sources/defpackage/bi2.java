package defpackage;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class bi2 implements Closeable {
    public final al0 q;
    public final Object t;
    public final gt5 u;
    public et5 v;

    public bi2(al0 al0Var, Object obj, gt5 gt5Var) {
        al0Var.getClass();
        obj.getClass();
        this.q = al0Var;
        this.t = obj;
        this.u = gt5Var;
        this.v = new wg((byte) 26);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.v.b();
    }
}
