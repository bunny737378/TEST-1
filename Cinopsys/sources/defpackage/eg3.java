package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class eg3 implements Executor {
    public final ExecutorService q;
    public final Object t = new Object();
    public nfl u = leg.l0(null);

    public eg3(ExecutorService executorService) {
        this.q = executorService;
    }

    public final nfl a(Runnable runnable) {
        nfl nflVarF;
        synchronized (this.t) {
            nflVarF = this.u.f(this.q, new bh(runnable, (byte) 5));
            this.u = nflVarF;
        }
        return nflVarF;
    }

    public final nfl b(Callable callable) {
        nfl nflVarF;
        synchronized (this.t) {
            nflVarF = this.u.f(this.q, new bh(callable, (byte) 4));
            this.u = nflVarF;
        }
        return nflVarF;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.q.execute(runnable);
    }
}
