package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class l9e implements Executor {
    public static final String w = df8.g("SerialExecutorImpl");
    public final Executor t;
    public Runnable u;
    public final ArrayDeque q = new ArrayDeque();
    public final Object v = new Object();

    public l9e(Executor executor) {
        this.t = executor;
    }

    public final void a() {
        Runnable runnable = (Runnable) this.q.poll();
        this.u = runnable;
        if (runnable != null) {
            try {
                this.t.execute(runnable);
            } catch (Throwable th) {
                df8.e().d(w, "Delegate executor failed to execute", th);
                this.u = null;
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.v) {
            this.q.add(new nz3(this, runnable, false, (byte) 3));
            if (this.u == null) {
                a();
            }
        }
    }
}
