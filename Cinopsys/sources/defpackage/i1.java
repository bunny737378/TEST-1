package defpackage;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class i1 extends t1 {
    public static void h(i1 i1Var, boolean z) {
        d1 d1Var = null;
        while (true) {
            for (r1 r1VarA = t1.y.A(i1Var); r1VarA != null; r1VarA = r1VarA.b) {
                Thread thread = r1VarA.a;
                if (thread != null) {
                    r1VarA.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            i1Var.f();
            d1 d1Var2 = d1Var;
            d1 d1VarZ = t1.y.z(i1Var);
            d1 d1Var3 = d1Var2;
            while (d1VarZ != null) {
                d1 d1Var4 = d1VarZ.c;
                d1VarZ.c = d1Var3;
                d1Var3 = d1VarZ;
                d1VarZ = d1Var4;
            }
            while (d1Var3 != null) {
                d1Var = d1Var3.c;
                Runnable runnable = d1Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof y0) {
                    y0 y0Var = (y0) runnable;
                    i1Var = y0Var.q;
                    if (i1Var.q == y0Var) {
                        if (t1.y.j(i1Var, y0Var, k(y0Var.t))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = d1Var3.b;
                    Objects.requireNonNull(executor);
                    i(runnable, executor);
                }
                d1Var3 = d1Var;
            }
            return;
        }
    }

    public static void i(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            t1.w.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object j(Object obj) throws ExecutionException {
        if (obj instanceof x0) {
            RuntimeException runtimeException = ((x0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof b1) {
            throw new ExecutionException(((b1) obj).a);
        }
        if (obj == t1.v) {
            return null;
        }
        return obj;
    }

    public static Object k(h78 h78Var) {
        Object obj;
        Throwable thD;
        if (h78Var instanceof e1) {
            Object x0Var = ((i1) h78Var).q;
            if (x0Var instanceof x0) {
                x0 x0Var2 = (x0) x0Var;
                if (x0Var2.a) {
                    x0Var = x0Var2.b != null ? new x0(false, x0Var2.b) : x0.d;
                }
            }
            Objects.requireNonNull(x0Var);
            return x0Var;
        }
        if ((h78Var instanceof t1) && (thD = ((t1) h78Var).d()) != null) {
            return new b1(thD);
        }
        boolean zIsCancelled = h78Var.isCancelled();
        boolean z = true;
        if ((!t1.x) && zIsCancelled) {
            x0 x0Var3 = x0.d;
            Objects.requireNonNull(x0Var3);
            return x0Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = h78Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (Error e) {
                e = e;
                return new b1(e);
            } catch (CancellationException e2) {
                if (zIsCancelled) {
                    return new x0(false, e2);
                }
                return new b1(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + h78Var, e2));
            } catch (ExecutionException e3) {
                if (!zIsCancelled) {
                    return new b1(e3.getCause());
                }
                return new x0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + h78Var, e3));
            } catch (Exception e4) {
                e = e4;
                return new b1(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? t1.v : obj;
        }
        return new x0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + h78Var));
    }

    @Override // defpackage.h78
    public void a(Runnable runnable, Executor executor) {
        d1 d1Var;
        d1 d1Var2 = d1.d;
        qgl.x("Executor was null.", executor);
        if (!isDone() && (d1Var = this.t) != d1Var2) {
            d1 d1Var3 = new d1(runnable, executor);
            do {
                d1Var3.c = d1Var;
                if (t1.y.i(this, d1Var, d1Var3)) {
                    return;
                } else {
                    d1Var = this.t;
                }
            } while (d1Var != d1Var2);
        }
        i(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        x0 x0Var;
        Object obj = this.q;
        if (!(obj == null) && !(obj instanceof y0)) {
            return false;
        }
        if (t1.x) {
            x0Var = new x0(z, new CancellationException("Future.cancel() was called."));
        } else {
            x0Var = z ? x0.c : x0.d;
            Objects.requireNonNull(x0Var);
        }
        boolean z2 = false;
        while (true) {
            if (t1.y.j(this, obj, x0Var)) {
                h(this, z);
                if (obj instanceof y0) {
                    h78 h78Var = ((y0) obj).t;
                    if (h78Var instanceof e1) {
                        this = (i1) h78Var;
                        obj = this.q;
                        if ((obj == null) | (obj instanceof y0)) {
                            z2 = true;
                        }
                    } else {
                        h78Var.cancel(z);
                    }
                }
                return true;
            }
            obj = this.q;
            if (!(obj instanceof y0)) {
                return z2;
            }
        }
    }

    @Override // defpackage.t1
    public final Throwable d() {
        if (!(this instanceof e1)) {
            return null;
        }
        Object obj = this.q;
        if (obj instanceof b1) {
            return ((b1) obj).a;
        }
        return null;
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        g(sb, obj);
        sb.append("]");
    }

    public final void g(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        r1 r1Var = r1.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.q;
        if ((obj != null) && (!(obj instanceof y0))) {
            return j(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            r1 r1Var2 = this.u;
            if (r1Var2 != r1Var) {
                r1 r1Var3 = new r1();
                z = true;
                while (true) {
                    bki bkiVar = t1.y;
                    bkiVar.S(r1Var3, r1Var2);
                    if (bkiVar.k(this, r1Var2, r1Var3)) {
                        do {
                            ck7.P(this, nanos);
                            if (Thread.interrupted()) {
                                c(r1Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.q;
                            if ((obj2 != null) && (!(obj2 instanceof y0))) {
                                return j(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(r1Var3);
                        break;
                    }
                    r1Var2 = this.u;
                    if (r1Var2 == r1Var) {
                    }
                }
            }
            Object obj3 = this.q;
            Objects.requireNonNull(obj3);
            return j(obj3);
        }
        z = true;
        while (nanos > 0) {
            Object obj4 = this.q;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof y0))) {
                return j(obj4);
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
            boolean z2 = (jConvert == 0 || nanos2 > 1000) ? z : false;
            if (jConvert > 0) {
                String strL = b3.l(jConvert, strConcat, " ", lowerCase);
                if (z2) {
                    strL = strL.concat(",");
                }
                strConcat = strL.concat(" ");
            }
            if (z2) {
                strConcat = bjb.k(nanos2, strConcat, " nanoseconds ");
            }
            string3 = strConcat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(lra.p(string3, " for ", string));
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.q instanceof x0;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.q;
        return (obj != null) & (!(obj instanceof y0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String m() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final boolean n(Object obj) {
        if (obj == null) {
            obj = t1.v;
        }
        if (!t1.y.j(this, null, obj)) {
            return false;
        }
        h(this, false);
        return true;
    }

    public final boolean o(Throwable th) {
        th.getClass();
        if (!t1.y.j(this, null, new b1(th))) {
            return false;
        }
        h(this, false);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    public final boolean p(h78 h78Var) {
        b1 b1Var;
        h78Var.getClass();
        Object obj = this.q;
        if (obj != null) {
            if (obj instanceof x0) {
                h78Var.cancel(((x0) obj).a);
            }
        } else if (h78Var.isDone()) {
            if (t1.y.j(this, null, k(h78Var))) {
                h(this, false);
                return true;
            }
        } else {
            y0 y0Var = new y0(this, h78Var);
            if (t1.y.j(this, null, y0Var)) {
                try {
                    h78Var.a(y0Var, x74.q);
                    return true;
                } catch (Throwable th) {
                    try {
                        b1Var = new b1(th);
                    } catch (Error | Exception unused) {
                        b1Var = b1.b;
                    }
                    t1.y.j(this, y0Var, b1Var);
                    return true;
                }
            }
            obj = this.q;
            if (obj instanceof x0) {
                h78Var.cancel(((x0) obj).a);
            }
        }
        return false;
    }

    public final boolean q() {
        Object obj = this.q;
        return (obj instanceof x0) && ((x0) obj).a;
    }

    public String toString() {
        String strM;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.q;
            if (obj instanceof y0) {
                sb.append(", setFuture=[");
                h78 h78Var = ((y0) obj).t;
                try {
                    if (h78Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(h78Var);
                    }
                } catch (Throwable th) {
                    if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                        throw th;
                    }
                    sb.append("Exception thrown from implementation: ");
                    sb.append(th.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strM = m();
                    if (ick.A0(strM)) {
                        strM = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    strM = "Exception thrown from implementation: " + th2.getClass();
                }
                if (strM != null) {
                    sb.append(", info=[");
                    sb.append(strM);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                e(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void f() {
    }

    public final void l() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        r1 r1Var = r1.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.q;
            if ((obj2 != null) & (!(obj2 instanceof y0))) {
                return j(obj2);
            }
            r1 r1Var2 = this.u;
            if (r1Var2 != r1Var) {
                r1 r1Var3 = new r1();
                do {
                    bki bkiVar = t1.y;
                    bkiVar.S(r1Var3, r1Var2);
                    if (bkiVar.k(this, r1Var2, r1Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.q;
                            } else {
                                c(r1Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof y0))));
                        return j(obj);
                    }
                    r1Var2 = this.u;
                } while (r1Var2 != r1Var);
            }
            Object obj3 = this.q;
            Objects.requireNonNull(obj3);
            return j(obj3);
        }
        throw new InterruptedException();
    }
}
