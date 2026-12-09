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

/* JADX INFO: loaded from: classes2.dex */
public final class jxk extends awk implements gxk {
    public ScheduledFuture A;
    public gxk z;

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof svk) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((svk) obj).b);
            throw cancellationException;
        }
        if (obj instanceof uvk) {
            throw new ExecutionException(((uvk) obj).a);
        }
        if (obj == awk.v) {
            return null;
        }
        return obj;
    }

    public static boolean g(Object obj) {
        return !(obj instanceof tvk);
    }

    public static Object h(gxk gxkVar) {
        Object obj;
        Throwable thD;
        if (gxkVar instanceof jxk) {
            Object svkVar = ((jxk) gxkVar).q;
            if (svkVar instanceof svk) {
                svk svkVar2 = (svk) svkVar;
                if (svkVar2.a) {
                    RuntimeException runtimeException = svkVar2.b;
                    svkVar = runtimeException != null ? new svk(false, runtimeException) : svk.d;
                }
            }
            Objects.requireNonNull(svkVar);
            return svkVar;
        }
        if ((gxkVar instanceof awk) && (thD = ((awk) gxkVar).d()) != null) {
            return new uvk(thD);
        }
        boolean zIsCancelled = gxkVar.isCancelled();
        boolean z = true;
        if ((!awk.x) && zIsCancelled) {
            svk svkVar3 = svk.d;
            Objects.requireNonNull(svkVar3);
            return svkVar3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = gxkVar.get();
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
                return new uvk(e);
            } catch (CancellationException e2) {
                return !zIsCancelled ? new uvk(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(gxkVar)), e2)) : new svk(false, e2);
            } catch (ExecutionException e3) {
                return zIsCancelled ? new svk(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(gxkVar)), e3)) : new uvk(e3.getCause());
            } catch (Exception e4) {
                e = e4;
                return new uvk(e);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (zIsCancelled) {
            return new svk(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(gxkVar))));
        }
        return obj == null ? awk.v : obj;
    }

    public static void j(jxk jxkVar) {
        vvk vvkVar = null;
        while (true) {
            jxkVar.getClass();
            for (zvk zvkVarQ = awk.y.Q(jxkVar); zvkVarQ != null; zvkVarQ = zvkVarQ.b) {
                Thread thread = zvkVarQ.a;
                if (thread != null) {
                    zvkVarQ.a = null;
                    LockSupport.unpark(thread);
                }
            }
            gxk gxkVar = jxkVar.z;
            if ((gxkVar != null) & (jxkVar.q instanceof svk)) {
                Object obj = jxkVar.q;
                gxkVar.cancel((obj instanceof svk) && ((svk) obj).a);
            }
            ScheduledFuture scheduledFuture = jxkVar.A;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            jxkVar.z = null;
            jxkVar.A = null;
            vvk vvkVar2 = vvkVar;
            vvk vvkVarO = awk.y.O(jxkVar);
            vvk vvkVar3 = vvkVar2;
            while (vvkVarO != null) {
                vvk vvkVar4 = vvkVarO.c;
                vvkVarO.c = vvkVar3;
                vvkVar3 = vvkVarO;
                vvkVarO = vvkVar4;
            }
            while (vvkVar3 != null) {
                Runnable runnable = vvkVar3.a;
                vvk vvkVar5 = vvkVar3.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof tvk) {
                    tvk tvkVar = (tvk) runnable;
                    jxkVar = tvkVar.q;
                    if (jxkVar.q != tvkVar) {
                        continue;
                    } else if (awk.y.V(jxkVar, tvkVar, h(tvkVar.t))) {
                        vvkVar = vvkVar5;
                    }
                } else {
                    Executor executor = vvkVar3.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                vvkVar3 = vvkVar5;
            }
            return;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            awk.w.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", cg5.n("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override // defpackage.gxk
    public final void b(Runnable runnable, Executor executor) {
        vvk vvkVar;
        vvk vvkVar2 = vvk.d;
        if (executor == null) {
            vbd.s("Executor was null.");
            return;
        }
        if (!isDone() && (vvkVar = this.t) != vvkVar2) {
            vvk vvkVar3 = new vvk(runnable, executor);
            do {
                vvkVar3.c = vvkVar;
                if (awk.y.U(this, vvkVar, vvkVar3)) {
                    return;
                } else {
                    vvkVar = this.t;
                }
            } while (vvkVar != vvkVar2);
        }
        k(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        svk svkVar;
        Object obj = this.q;
        if (!(obj == null) && !(obj instanceof tvk)) {
            return false;
        }
        if (awk.x) {
            svkVar = new svk(z, new CancellationException("Future.cancel() was called."));
        } else {
            svkVar = z ? svk.c : svk.d;
            Objects.requireNonNull(svkVar);
        }
        boolean z2 = false;
        while (true) {
            if (awk.y.V(this, obj, svkVar)) {
                j(this);
                if (obj instanceof tvk) {
                    gxk gxkVar = ((tvk) obj).t;
                    if (gxkVar instanceof jxk) {
                        this = (jxk) gxkVar;
                        obj = this.q;
                        if ((obj == null) | (obj instanceof tvk)) {
                            z2 = true;
                        }
                    } else {
                        gxkVar.cancel(z);
                    }
                }
                return true;
            }
            obj = this.q;
            if (g(obj)) {
                return z2;
            }
        }
    }

    @Override // defpackage.awk
    public final Throwable d() {
        if (!(this instanceof jxk)) {
            return null;
        }
        Object obj = this.q;
        if (obj instanceof uvk) {
            return ((uvk) obj).a;
        }
        return null;
    }

    public final String f() {
        gxk gxkVar = this.z;
        ScheduledFuture scheduledFuture = this.A;
        if (gxkVar == null) {
            return null;
        }
        String strP = lra.p("inputFuture=[", gxkVar.toString(), "]");
        if (scheduledFuture != null) {
            long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
            if (delay > 0) {
                return strP + ", remaining delay=[" + delay + " ms]";
            }
        }
        return strP;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        zvk zvkVar = zvk.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.q;
        if ((obj != null) && g(obj)) {
            return e(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zvk zvkVar2 = this.u;
            if (zvkVar2 != zvkVar) {
                zvk zvkVar3 = new zvk();
                while (true) {
                    xuh xuhVar = awk.y;
                    xuhVar.S(zvkVar3, zvkVar2);
                    j2 = j3;
                    if (xuhVar.W(this, zvkVar2, zvkVar3)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                c(zvkVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.q;
                            if ((obj2 != null) && g(obj2)) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        c(zvkVar3);
                        break;
                    }
                    zvkVar2 = this.u;
                    if (zvkVar2 != zvkVar) {
                        j3 = j2;
                    }
                }
            }
            Object obj3 = this.q;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.q;
            if ((obj4 != null) && g(obj4)) {
                return e(obj4);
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
        if (nanos + 1000 < j2) {
            String strConcat = strL.concat(" (plus ");
            long j4 = -nanos;
            long jConvert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
            long nanos2 = j4 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == j2 || nanos2 > 1000;
            if (jConvert > j2) {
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

    public final void i(StringBuilder sb) {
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
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.q instanceof svk;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.q;
        return (obj != null) & g(obj);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.q instanceof svk) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            i(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.q;
            if (obj instanceof tvk) {
                sb.append(", setFuture=[");
                gxk gxkVar = ((tvk) obj).t;
                try {
                    if (gxkVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(gxkVar);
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
                    strConcat = f();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb.append(", info=[");
                    sb.append(strConcat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                i(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        zvk zvkVar = zvk.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.q;
            if ((obj2 != null) & g(obj2)) {
                return e(obj2);
            }
            zvk zvkVar2 = this.u;
            if (zvkVar2 != zvkVar) {
                zvk zvkVar3 = new zvk();
                do {
                    xuh xuhVar = awk.y;
                    xuhVar.S(zvkVar3, zvkVar2);
                    if (xuhVar.W(this, zvkVar2, zvkVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.q;
                            } else {
                                c(zvkVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    zvkVar2 = this.u;
                } while (zvkVar2 != zvkVar);
            }
            Object obj3 = this.q;
            Objects.requireNonNull(obj3);
            return e(obj3);
        }
        throw new InterruptedException();
    }
}
