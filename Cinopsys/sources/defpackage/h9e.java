package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class h9e implements Executor {
    public static final Logger x = Logger.getLogger(h9e.class.getName());
    public final Executor q;
    public final ArrayDeque t = new ArrayDeque();
    public int u = 1;
    public long v = 0;
    public final nz3 w = new nz3(this);

    public h9e(Executor executor) {
        ual.p(executor);
        this.q = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ual.p(runnable);
        synchronized (this.t) {
            int i = this.u;
            if (i == 4 || i == 3) {
                this.t.add(runnable);
                return;
            }
            long j = this.v;
            ujd ujdVar = new ujd(runnable, (byte) 1);
            this.t.add(ujdVar);
            this.u = 2;
            try {
                this.q.execute(this.w);
                if (this.u == 2) {
                    synchronized (this.t) {
                        if (this.v == j && this.u == 2) {
                            this.u = 3;
                        }
                    }
                }
            } catch (Error | RuntimeException e) {
                synchronized (this.t) {
                    int i2 = this.u;
                    boolean z = (i2 == 1 || i2 == 2) && this.t.removeLastOccurrence(ujdVar);
                    if (!(e instanceof RejectedExecutionException) || z) {
                        throw e;
                    }
                }
            }
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.q + "}";
    }
}
