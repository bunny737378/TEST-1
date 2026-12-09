package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class nji extends bj5 implements RunnableFuture {
    public volatile kji A;

    public nji(Callable callable) {
        this.A = new kji(this, callable);
    }

    public static nji r(vmb vmbVar) {
        nji njiVar = new nji();
        njiVar.A = new kji(njiVar, vmbVar);
        return njiVar;
    }

    public static nji s(Runnable runnable, Object obj) {
        return new nji(Executors.callable(runnable, obj));
    }

    public static nji t(Callable callable) {
        return new nji(callable);
    }

    @Override // defpackage.i1
    public final void f() {
        kji kjiVar;
        if (q() && (kjiVar = this.A) != null) {
            hik hikVar = kji.w;
            hik hikVar2 = kji.v;
            Runnable runnable = (Runnable) kjiVar.get();
            if (runnable instanceof Thread) {
                s67 s67Var = new s67(kjiVar);
                s67Var.a(Thread.currentThread());
                if (kjiVar.compareAndSet(runnable, s67Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (((Runnable) kjiVar.getAndSet(hikVar2)) == hikVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) kjiVar.getAndSet(hikVar2)) == hikVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.A = null;
    }

    @Override // defpackage.i1
    public final String m() {
        kji kjiVar = this.A;
        if (kjiVar == null) {
            return super.m();
        }
        return "task=[" + kjiVar + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        kji kjiVar = this.A;
        if (kjiVar != null) {
            kjiVar.run();
        }
        this.A = null;
    }
}
