package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class exk implements gxk {
    public static final fxk t = new fxk(exk.class);
    public final Object q;

    public exk(Object obj) {
        this.q = obj;
    }

    @Override // defpackage.gxk
    public final void b(Runnable runnable, Executor executor) {
        if (executor == null) {
            vbd.s("Executor was null.");
            return;
        }
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            t.a().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", cg5.n("RuntimeException while executing runnable ", runnable.toString(), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.q;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.q.toString() + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.q;
    }
}
