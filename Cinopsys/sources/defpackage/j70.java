package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class j70 implements Executor {
    public final /* synthetic */ byte q;
    public final ArrayDeque t;
    public Runnable u;
    public final Object v;
    public final Executor w;

    public j70(Executor executor) {
        this.q = (byte) 1;
        executor.getClass();
        this.w = executor;
        this.t = new ArrayDeque();
        this.v = new Object();
    }

    public final void a() {
        switch (this.q) {
            case 0:
                synchronized (this.v) {
                    Runnable runnable = (Runnable) this.t.poll();
                    this.u = runnable;
                    if (runnable != null) {
                        ((y74) this.w).execute(runnable);
                    }
                    break;
                }
                return;
            default:
                synchronized (this.v) {
                    Object objPoll = this.t.poll();
                    Runnable runnable2 = (Runnable) objPoll;
                    this.u = runnable2;
                    if (objPoll != null) {
                        this.w.execute(runnable2);
                    }
                    break;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.q) {
            case 0:
                synchronized (this.v) {
                    this.t.add(new yt(this, runnable, (byte) 1));
                    if (this.u == null) {
                        a();
                    }
                    break;
                }
                return;
            default:
                runnable.getClass();
                synchronized (this.v) {
                    this.t.offer(new xh1(runnable, this, (byte) 17));
                    if (this.u == null) {
                        a();
                    }
                    break;
                }
                return;
        }
    }

    public j70(y74 y74Var) {
        this.q = (byte) 0;
        this.v = new Object();
        this.t = new ArrayDeque();
        this.w = y74Var;
    }
}
