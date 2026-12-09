package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ibl implements gxk {
    public static final boolean v = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger w = Logger.getLogger(ibl.class.getName());
    public static final rqh x;
    public static final Object y;
    public volatile Object q;
    public volatile v1l t;
    public volatile p9l u;

    static {
        rqh i8lVar;
        try {
            i8lVar = new f5l(AtomicReferenceFieldUpdater.newUpdater(p9l.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(p9l.class, p9l.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ibl.class, p9l.class, "u"), AtomicReferenceFieldUpdater.newUpdater(ibl.class, v1l.class, "t"), AtomicReferenceFieldUpdater.newUpdater(ibl.class, Object.class, "q"));
            th = null;
        } catch (Throwable th) {
            th = th;
            i8lVar = new i8l();
        }
        Throwable th2 = th;
        x = i8lVar;
        if (th2 != null) {
            w.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        y = new Object();
    }

    public static void d(ibl iblVar) {
        p9l p9lVar;
        rqh rqhVar;
        v1l v1lVar;
        v1l v1lVar2;
        v1l v1lVar3;
        do {
            p9lVar = iblVar.u;
            rqhVar = x;
        } while (!rqhVar.T(iblVar, p9lVar, p9l.c));
        while (true) {
            v1lVar = null;
            if (p9lVar == null) {
                break;
            }
            Thread thread = p9lVar.a;
            if (thread != null) {
                p9lVar.a = null;
                LockSupport.unpark(thread);
            }
            p9lVar = p9lVar.b;
        }
        do {
            v1lVar2 = iblVar.t;
        } while (!rqhVar.R(iblVar, v1lVar2, v1l.d));
        while (true) {
            v1lVar3 = v1lVar;
            v1lVar = v1lVar2;
            if (v1lVar == null) {
                break;
            }
            v1lVar2 = v1lVar.c;
            v1lVar.c = v1lVar3;
        }
        while (v1lVar3 != null) {
            Runnable runnable = v1lVar3.a;
            v1l v1lVar4 = v1lVar3.c;
            f(runnable, v1lVar3.b);
            v1lVar3 = v1lVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            w.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", cg5.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    public static final Object h(Object obj) throws ExecutionException {
        if (obj instanceof txk) {
            CancellationException cancellationException = ((txk) obj).a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof e0l) {
            throw new ExecutionException(((e0l) obj).a);
        }
        if (obj == y) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.gxk
    public final void b(Runnable runnable, Executor executor) {
        executor.getClass();
        v1l v1lVar = this.t;
        v1l v1lVar2 = v1l.d;
        if (v1lVar != v1lVar2) {
            v1l v1lVar3 = new v1l(runnable, executor);
            do {
                v1lVar3.c = v1lVar;
                if (x.R(this, v1lVar, v1lVar3)) {
                    return;
                } else {
                    v1lVar = this.t;
                }
            } while (v1lVar != v1lVar2);
        }
        f(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String c() {
        if (this instanceof ScheduledFuture) {
            return bjb.k(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        txk txkVar;
        Object obj = this.q;
        if (obj != null) {
            return false;
        }
        if (v) {
            txkVar = new txk(new CancellationException("Future.cancel() was called."));
        } else {
            txkVar = z ? txk.b : txk.c;
        }
        if (!x.S(this, obj, txkVar)) {
            return false;
        }
        d(this);
        return true;
    }

    public final void e(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    public final void g(p9l p9lVar) {
        p9lVar.a = null;
        while (true) {
            p9l p9lVar2 = this.u;
            if (p9lVar2 != p9l.c) {
                p9l p9lVar3 = null;
                while (p9lVar2 != null) {
                    p9l p9lVar4 = p9lVar2.b;
                    if (p9lVar2.a != null) {
                        p9lVar3 = p9lVar2;
                    } else if (p9lVar3 != null) {
                        p9lVar3.b = p9lVar4;
                        if (p9lVar3.a == null) {
                        }
                    } else if (x.T(this, p9lVar2, p9lVar4)) {
                    }
                    p9lVar2 = p9lVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.q;
        if (obj != null) {
            return h(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            p9l p9lVar = this.u;
            p9l p9lVar2 = p9l.c;
            if (p9lVar != p9lVar2) {
                p9l p9lVar3 = new p9l();
                while (true) {
                    rqh rqhVar = x;
                    rqhVar.O(p9lVar3, p9lVar);
                    if (rqhVar.T(this, p9lVar, p9lVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(p9lVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.q;
                            if (obj2 != null) {
                                return h(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(p9lVar3);
                        break;
                    }
                    p9lVar = this.u;
                    if (p9lVar == p9lVar2) {
                    }
                }
            }
            return h(this.q);
        }
        while (nanos > 0) {
            Object obj3 = this.q;
            if (obj3 != null) {
                return h(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strL = b3.l(j, "Waited ", " ", timeUnit.toString().toLowerCase(locale));
        if (nanos + 1000 < 0) {
            String strConcat = strL.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = true;
            if (jConvert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (jConvert > 0) {
                String strL2 = b3.l(jConvert, strConcat, " ", lowerCase);
                if (z) {
                    strL2 = strL2.concat(",");
                }
                strConcat = strL2.concat(" ");
            }
            if (z) {
                strConcat = bjb.k(nanos2, strConcat, " nanoseconds ");
            }
            strL = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strL.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(lra.p(strL, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.q instanceof txk;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.q != null;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.q instanceof txk) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                strConcat = c();
            } catch (RuntimeException e) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strConcat);
                sb.append("]");
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.q;
            if (obj2 != null) {
                return h(obj2);
            }
            p9l p9lVar = this.u;
            p9l p9lVar2 = p9l.c;
            if (p9lVar != p9lVar2) {
                p9l p9lVar3 = new p9l();
                do {
                    rqh rqhVar = x;
                    rqhVar.O(p9lVar3, p9lVar);
                    if (rqhVar.T(this, p9lVar, p9lVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.q;
                            } else {
                                g(p9lVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    p9lVar = this.u;
                } while (p9lVar != p9lVar2);
            }
            return h(this.q);
        }
        throw new InterruptedException();
    }
}
