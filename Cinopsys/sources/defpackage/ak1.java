package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public final class ak1 extends q0 {
    public final Thread w;
    public final ez4 x;

    public ak1(yb3 yb3Var, Thread thread, ez4 ez4Var) {
        super(yb3Var, true);
        this.w = thread;
        this.x = ez4Var;
    }

    @Override // defpackage.da7
    public final void k(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.w;
        if (e77.i(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
