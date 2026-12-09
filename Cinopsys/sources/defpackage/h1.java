package defpackage;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h1 extends s1 {
    public static void i(h1 h1Var) {
        for (q1 q1VarB = s1.x.B(h1Var); q1VarB != null; q1VarB = q1VarB.b) {
            Thread thread = q1VarB.a;
            if (thread != null) {
                q1VarB.a = null;
                LockSupport.unpark(thread);
            }
        }
        h1Var.g();
        c1 c1VarA = s1.x.A(h1Var);
        c1 c1Var = null;
        while (c1VarA != null) {
            c1 c1Var2 = c1VarA.a;
            c1VarA.a = c1Var;
            c1Var = c1VarA;
            c1VarA = c1Var2;
        }
        if (c1Var != null) {
            throw null;
        }
    }

    public static Object j(Object obj) throws ExecutionException {
        if (obj instanceof w0) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((w0) obj).b);
            throw cancellationException;
        }
        if (obj instanceof a1) {
            throw new ExecutionException(((a1) obj).a);
        }
        if (obj == s1.v) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        w0 w0Var;
        Object obj = this.q;
        if (obj != null) {
            return false;
        }
        if (s1.w) {
            w0Var = new w0(z, new CancellationException("Future.cancel() was called."));
        } else {
            w0Var = z ? w0.c : w0.d;
            Objects.requireNonNull(w0Var);
        }
        if (!s1.x.r(this, obj, w0Var)) {
            return false;
        }
        i(this);
        return true;
    }

    public final void f(StringBuilder sb) {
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
        h(sb, obj);
        sb.append("]");
    }

    public final void h(StringBuilder sb, Object obj) {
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
    public final boolean isDone() {
        return this.q != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String k() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final String toString() {
        String strK;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.uploader.shaded.guava.util.concurrent.")) {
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
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strK = k();
                if (strK == null || strK.isEmpty()) {
                    strK = null;
                }
            } catch (Throwable th) {
                if ((th instanceof Error) && !(th instanceof StackOverflowError)) {
                    throw th;
                }
                strK = "Exception thrown from implementation: " + th.getClass();
            }
            if (strK != null) {
                sb.append(", info=[");
                sb.append(strK);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                f(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void g() {
    }
}
