package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: loaded from: classes2.dex */
public final class r67 extends AbstractOwnableSynchronizer implements Runnable {
    public final lji q;

    public r67(lji ljiVar) {
        this.q = ljiVar;
    }

    public static void a(r67 r67Var, Thread thread) {
        r67Var.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.q.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
