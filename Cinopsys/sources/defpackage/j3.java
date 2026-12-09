package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class j3 implements h78 {
    public static final boolean v = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger w = Logger.getLogger(j3.class.getName());
    public static final zsk x;
    public static final Object y;
    public volatile Object q;
    public volatile f3 t;
    public volatile i3 u;

    static {
        zsk h3Var;
        try {
            h3Var = new g3(AtomicReferenceFieldUpdater.newUpdater(i3.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i3.class, i3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(j3.class, i3.class, "u"), AtomicReferenceFieldUpdater.newUpdater(j3.class, f3.class, "t"), AtomicReferenceFieldUpdater.newUpdater(j3.class, Object.class, "q"));
            th = null;
        } catch (Throwable th) {
            th = th;
            h3Var = new h3();
        }
        x = h3Var;
        if (th != null) {
            w.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        y = new Object();
    }

    public static void e(j3 j3Var) {
        i3 i3Var;
        f3 f3Var;
        f3 f3Var2;
        f3 f3Var3;
        do {
            i3Var = j3Var.u;
        } while (!x.o(j3Var, i3Var, i3.c));
        while (true) {
            f3Var = null;
            if (i3Var == null) {
                break;
            }
            Thread thread = i3Var.a;
            if (thread != null) {
                i3Var.a = null;
                LockSupport.unpark(thread);
            }
            i3Var = i3Var.b;
        }
        j3Var.d();
        do {
            f3Var2 = j3Var.t;
        } while (!x.m(j3Var, f3Var2, f3.d));
        while (true) {
            f3Var3 = f3Var;
            f3Var = f3Var2;
            if (f3Var == null) {
                break;
            }
            f3Var2 = f3Var.c;
            f3Var.c = f3Var3;
        }
        while (f3Var3 != null) {
            f3 f3Var4 = f3Var3.c;
            f(f3Var3.a, f3Var3.b);
            f3Var3 = f3Var4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            w.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof c3) {
            CancellationException cancellationException = ((c3) obj).b;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof e3) {
            throw new ExecutionException(((e3) obj).a);
        }
        if (obj == y) {
            return null;
        }
        return obj;
    }

    public static Object h(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.h78
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        f3 f3Var = this.t;
        f3 f3Var2 = f3.d;
        if (f3Var != f3Var2) {
            f3 f3Var3 = new f3(runnable, executor);
            do {
                f3Var3.c = f3Var;
                if (x.m(this, f3Var, f3Var3)) {
                    return;
                } else {
                    f3Var = this.t;
                }
            } while (f3Var != f3Var2);
        }
        f(runnable, executor);
    }

    public final void c(StringBuilder sb) {
        try {
            Object objH = h(this);
            sb.append("SUCCESS, result=[");
            sb.append(objH == this ? "this future" : String.valueOf(objH));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        c3 c3Var;
        Object obj = this.q;
        if (obj != null) {
            return false;
        }
        if (v) {
            c3Var = new c3(z, new CancellationException("Future.cancel() was called."));
        } else {
            c3Var = z ? c3.c : c3.d;
        }
        if (!x.n(this, obj, c3Var)) {
            return false;
        }
        e(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        i3 i3Var = i3.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.q;
        if (obj != null) {
            return g(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i3 i3Var2 = this.u;
            if (i3Var2 != i3Var) {
                i3 i3Var3 = new i3();
                while (true) {
                    zsk zskVar = x;
                    zskVar.P(i3Var3, i3Var2);
                    if (zskVar.o(this, i3Var2, i3Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                j(i3Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.q;
                            if (obj2 != null) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(i3Var3);
                        break;
                    }
                    i3Var2 = this.u;
                    if (i3Var2 == i3Var) {
                    }
                }
            }
            return g(this.q);
        }
        while (nanos > 0) {
            Object obj3 = this.q;
            if (obj3 != null) {
                return g(obj3);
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
        StringBuilder sbU = bjb.u(j, "Waited ", " ");
        sbU.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbU.toString();
        if (nanos + 1000 < 0) {
            String strConcat = string3.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strL = b3.l(jConvert, strConcat, " ", lowerCase);
                if (z) {
                    strL = strL.concat(",");
                }
                strConcat = strL.concat(" ");
            }
            if (z) {
                strConcat = bjb.k(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(lra.p(string3, " for ", string));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.q instanceof c3;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.q != null;
    }

    public final void j(i3 i3Var) {
        i3Var.a = null;
        while (true) {
            i3 i3Var2 = this.u;
            if (i3Var2 != i3.c) {
                i3 i3Var3 = null;
                while (i3Var2 != null) {
                    i3 i3Var4 = i3Var2.b;
                    if (i3Var2.a != null) {
                        i3Var3 = i3Var2;
                    } else if (i3Var3 != null) {
                        i3Var3.b = i3Var4;
                        if (i3Var3.a == null) {
                        }
                    } else if (x.o(this, i3Var2, i3Var4)) {
                    }
                    i3Var2 = i3Var4;
                }
                return;
            }
            return;
        }
    }

    public final boolean k(Object obj) {
        if (obj == null) {
            obj = y;
        }
        if (!x.n(this, null, obj)) {
            return false;
        }
        e(this);
        return true;
    }

    public boolean l(Throwable th) {
        if (!x.n(this, null, new e3(th))) {
            return false;
        }
        e(this);
        return true;
    }

    public final String toString() {
        String strI;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.q instanceof c3) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            c(sb);
        } else {
            try {
                strI = i();
            } catch (RuntimeException e) {
                strI = "Exception thrown from implementation: " + e.getClass();
            }
            if (strI != null && !strI.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strI);
                sb.append("]");
            } else if (isDone()) {
                c(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void d() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        i3 i3Var = i3.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.q;
            if (obj2 != null) {
                return g(obj2);
            }
            i3 i3Var2 = this.u;
            if (i3Var2 != i3Var) {
                i3 i3Var3 = new i3();
                do {
                    zsk zskVar = x;
                    zskVar.P(i3Var3, i3Var2);
                    if (zskVar.o(this, i3Var2, i3Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.q;
                            } else {
                                j(i3Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return g(obj);
                    }
                    i3Var2 = this.u;
                } while (i3Var2 != i3Var);
            }
            return g(this.q);
        }
        throw new InterruptedException();
    }
}
