package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public final class kji extends AtomicReference implements Runnable {
    public static final hik v = new hik((byte) 2);
    public static final hik w = new hik((byte) 2);
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ nji t;
    public final Object u;

    public kji(nji njiVar, Callable callable) {
        this.t = njiVar;
        callable.getClass();
        this.u = callable;
    }

    public final void a(Object obj) {
        byte b = this.q;
        nji njiVar = this.t;
        switch (b) {
            case 0:
                njiVar.p((h78) obj);
                break;
            default:
                njiVar.n(obj);
                break;
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        s67 s67Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof s67;
            hik hikVar = w;
            if (!z2) {
                if (runnable != hikVar) {
                    break;
                }
            } else {
                s67Var = (s67) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == hikVar || compareAndSet(runnable, hikVar)) {
                z = Thread.interrupted() || z;
                LockSupport.park(s67Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsDone;
        Thread threadCurrentThread = Thread.currentThread();
        Object objCall = null;
        if (compareAndSet(null, threadCurrentThread)) {
            byte b = this.q;
            nji njiVar = this.t;
            switch (b) {
                case 0:
                    zIsDone = njiVar.isDone();
                    break;
                default:
                    zIsDone = njiVar.isDone();
                    break;
            }
            hik hikVar = v;
            if (!zIsDone) {
                Object obj = this.u;
                try {
                    switch (b) {
                        case 0:
                            vmb vmbVar = (vmb) obj;
                            Callable callable = (Callable) vmbVar.t;
                            x74 x74Var = x74.q;
                            nji njiVarT = nji.t(callable);
                            x74Var.execute(njiVarT);
                            qgl.w(njiVarT, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", vmbVar);
                            objCall = njiVarT;
                            break;
                        default:
                            objCall = ((Callable) obj).call();
                            break;
                    }
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(threadCurrentThread, hikVar)) {
                            b(threadCurrentThread);
                        }
                        switch (b) {
                            case 0:
                                njiVar.o(th);
                                return;
                            default:
                                njiVar.o(th);
                                return;
                        }
                    } catch (Throwable th2) {
                        if (!compareAndSet(threadCurrentThread, hikVar)) {
                            b(threadCurrentThread);
                        }
                        a(objCall);
                        throw th2;
                    }
                }
            }
            if (!compareAndSet(threadCurrentThread, hikVar)) {
                b(threadCurrentThread);
            }
            if (zIsDone) {
                return;
            }
            a(objCall);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        String string;
        Runnable runnable = (Runnable) get();
        if (runnable == v) {
            str = "running=[DONE]";
        } else if (runnable instanceof s67) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(", ");
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                string = ((vmb) obj).toString();
                break;
            default:
                string = ((Callable) obj).toString();
                break;
        }
        sb.append(string);
        return sb.toString();
    }

    public kji(nji njiVar, vmb vmbVar) {
        this.t = njiVar;
        this.u = vmbVar;
    }
}
