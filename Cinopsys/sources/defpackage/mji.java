package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class mji extends h1 implements RunnableFuture {
    public volatile lji y;

    public mji(Callable callable) {
        this.y = new lji(this, callable);
    }

    @Override // defpackage.h1
    public final void g() {
        lji ljiVar;
        Object obj = this.q;
        if ((obj instanceof w0) && ((w0) obj).a && (ljiVar = this.y) != null) {
            Runnable runnable = (Runnable) ljiVar.get();
            if (runnable instanceof Thread) {
                r67 r67Var = new r67(ljiVar);
                r67.a(r67Var, Thread.currentThread());
                while (!ljiVar.compareAndSet(runnable, r67Var)) {
                    if (ljiVar.get() != runnable) {
                    }
                }
                try {
                    ((Thread) runnable).interrupt();
                    if (((Runnable) ljiVar.getAndSet(lji.u)) == lji.v) {
                        LockSupport.unpark((Thread) runnable);
                    }
                } catch (Throwable th) {
                    if (((Runnable) ljiVar.getAndSet(lji.u)) == lji.v) {
                        LockSupport.unpark((Thread) runnable);
                    }
                    throw th;
                }
            }
        }
        this.y = null;
    }

    @Override // defpackage.s1, java.util.concurrent.Future
    public final Object get() {
        return c();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.q instanceof w0;
    }

    @Override // defpackage.h1
    public final String k() {
        lji ljiVar = this.y;
        if (ljiVar == null) {
            return super.k();
        }
        return "task=[" + ljiVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        lji ljiVar = this.y;
        if (ljiVar != null) {
            ljiVar.run();
        }
        this.y = null;
    }

    @Override // defpackage.s1, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return d(j, timeUnit);
    }
}
