package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ox1 implements h78 {
    public final WeakReference q;
    public final nx1 t = new nx1(this);

    public ox1(lx1 lx1Var) {
        this.q = new WeakReference(lx1Var);
    }

    @Override // defpackage.h78
    public final void a(Runnable runnable, Executor executor) {
        this.t.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        lx1 lx1Var = (lx1) this.q.get();
        boolean zCancel = this.t.cancel(z);
        if (zCancel && lx1Var != null) {
            lx1Var.a = null;
            lx1Var.b = null;
            lx1Var.c.k(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.t.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.t.q instanceof c3;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.t.isDone();
    }

    public final String toString() {
        return this.t.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.t.get(j, timeUnit);
    }
}
