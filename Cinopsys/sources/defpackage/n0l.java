package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n0l extends x5l {
    public static final AtomicLong C = new AtomicLong(Long.MIN_VALUE);
    public final Object A;
    public final Semaphore B;
    public m0l u;
    public m0l v;
    public final PriorityBlockingQueue w;
    public final LinkedBlockingQueue x;
    public final k0l y;
    public final k0l z;

    public n0l(f4l f4lVar) {
        super(f4lVar);
        this.A = new Object();
        this.B = new Semaphore(2);
        this.w = new PriorityBlockingQueue();
        this.x = new LinkedBlockingQueue();
        this.y = new k0l(this, "Thread death: Uncaught exception on worker thread");
        this.z = new k0l(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // defpackage.znk
    public final void P() {
        if (Thread.currentThread() == this.u) {
            return;
        }
        ds.r("Call expected from worker thread");
    }

    public final void d0(l0l l0lVar) {
        synchronized (this.A) {
            PriorityBlockingQueue priorityBlockingQueue = this.w;
            priorityBlockingQueue.add(l0lVar);
            m0l m0lVar = this.u;
            if (m0lVar == null) {
                m0l m0lVar2 = new m0l(this, "Measurement Worker", priorityBlockingQueue);
                this.u = m0lVar2;
                m0lVar2.setUncaughtExceptionHandler(this.y);
                this.u.start();
            } else {
                Object obj = m0lVar.q;
                synchronized (obj) {
                    try {
                        obj.notifyAll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void e0() {
        if (Thread.currentThread() == this.v) {
            return;
        }
        ds.r("Call expected from network thread");
    }

    public final void f0() {
        if (Thread.currentThread() != this.u) {
            return;
        }
        ds.r("Call not expected from worker thread");
    }

    public final boolean g0() {
        return Thread.currentThread() == this.u;
    }

    public final l0l h0(Callable callable) {
        b0();
        l0l l0lVar = new l0l(this, callable, false);
        if (Thread.currentThread() != this.u) {
            d0(l0lVar);
            return l0lVar;
        }
        if (!this.w.isEmpty()) {
            k2l k2lVar = ((f4l) this.q).x;
            f4l.m(k2lVar);
            k2lVar.A.a("Callable skipped the worker queue.");
        }
        l0lVar.run();
        return l0lVar;
    }

    public final l0l i0(Callable callable) {
        b0();
        l0l l0lVar = new l0l(this, callable, true);
        if (Thread.currentThread() == this.u) {
            l0lVar.run();
            return l0lVar;
        }
        d0(l0lVar);
        return l0lVar;
    }

    public final void j0(Runnable runnable) {
        b0();
        d0(new l0l(this, runnable, false, "Task exception on worker thread"));
    }

    public final Object k0(AtomicReference atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            n0l n0lVar = ((f4l) this.q).y;
            f4l.m(n0lVar);
            n0lVar.j0(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                k2l k2lVar = ((f4l) this.q).x;
                f4l.m(k2lVar);
                h2l h2lVar = k2lVar.A;
                StringBuilder sb = new StringBuilder(str.length() + 24);
                sb.append("Interrupted waiting for ");
                sb.append(str);
                h2lVar.a(sb.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            k2l k2lVar2 = ((f4l) this.q).x;
            f4l.m(k2lVar2);
            k2lVar2.A.a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final void l0(Runnable runnable) {
        b0();
        d0(new l0l(this, runnable, true, "Task exception on worker thread"));
    }

    public final void m0(Runnable runnable) {
        b0();
        l0l l0lVar = new l0l(this, runnable, false, "Task exception on network thread");
        synchronized (this.A) {
            LinkedBlockingQueue linkedBlockingQueue = this.x;
            linkedBlockingQueue.add(l0lVar);
            m0l m0lVar = this.v;
            if (m0lVar == null) {
                m0l m0lVar2 = new m0l(this, "Measurement Network", linkedBlockingQueue);
                this.v = m0lVar2;
                m0lVar2.setUncaughtExceptionHandler(this.z);
                this.v.start();
            } else {
                Object obj = m0lVar.q;
                synchronized (obj) {
                    try {
                        obj.notifyAll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }
}
