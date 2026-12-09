package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class lji extends AtomicReference implements Runnable {
    public static final hik u = new hik((byte) 1);
    public static final hik v = new hik((byte) 1);
    public final Callable q;
    public final /* synthetic */ mji t;

    public lji(mji mjiVar, Callable callable) {
        this.t = mjiVar;
        callable.getClass();
        this.q = callable;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        r67 r67Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof r67;
            hik hikVar = v;
            if (!z2) {
                if (runnable != hikVar) {
                    break;
                }
            } else {
                r67Var = (r67) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable != hikVar) {
                while (true) {
                    if (compareAndSet(runnable, hikVar)) {
                        if (!Thread.interrupted() || z) {
                            z = true;
                        } else {
                            z = false;
                        }
                        LockSupport.park(r67Var);
                    } else if (get() != runnable) {
                    }
                }
            } else {
                if (Thread.interrupted()) {
                    z = true;
                } else {
                    z = true;
                }
                LockSupport.park(r67Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object objCall;
        Thread threadCurrentThread = Thread.currentThread();
        while (!compareAndSet(null, threadCurrentThread)) {
            if (get() != null) {
                return;
            }
        }
        mji mjiVar = this.t;
        boolean zIsDone = mjiVar.isDone();
        hik hikVar = u;
        if (zIsDone) {
            objCall = null;
        } else {
            try {
                objCall = this.q.call();
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    while (!zCompareAndSet) {
                        if (obj != threadCurrentThread) {
                            break;
                        }
                    }
                    if (zIsDone) {
                        return;
                    }
                    boolean zR = s1.x.r(mjiVar, null, new a1(th));
                    if (zR) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    while (!compareAndSet(threadCurrentThread, hikVar)) {
                        if (get() != threadCurrentThread) {
                            a(threadCurrentThread);
                            break;
                        }
                    }
                    if (!zIsDone) {
                        if (s1.x.r(mjiVar, null, s1.v)) {
                            h1.i(mjiVar);
                        }
                    }
                }
            }
        }
        while (!compareAndSet(threadCurrentThread, hikVar)) {
            if (get() != threadCurrentThread) {
                a(threadCurrentThread);
                break;
            }
        }
        if (zIsDone) {
            return;
        }
        if (objCall == null) {
            objCall = s1.v;
        }
        if (s1.x.r(mjiVar, null, objCall)) {
            h1.i(mjiVar);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == u) {
            str = "running=[DONE]";
        } else if (runnable instanceof r67) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + this.q.toString();
    }
}
