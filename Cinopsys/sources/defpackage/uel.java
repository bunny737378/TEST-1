package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class uel implements gxk {
    public final WeakReference q;
    public final cel t = new cel(this);

    public uel(ocl oclVar) {
        this.q = new WeakReference(oclVar);
    }

    @Override // defpackage.gxk
    public final void b(Runnable runnable, Executor executor) {
        this.t.b(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ocl oclVar = (ocl) this.q.get();
        boolean zCancel = this.t.cancel(z);
        if (!zCancel || oclVar == null) {
            return zCancel;
        }
        oclVar.a = null;
        oclVar.b = null;
        oclVar.c.i(null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.t.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.t.q instanceof txk;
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
