package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: loaded from: classes2.dex */
public final class s67 extends AbstractOwnableSynchronizer implements Runnable {
    public final kji q;

    public s67(kji kjiVar) {
        this.q = kjiVar;
    }

    public final void a(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.q.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
