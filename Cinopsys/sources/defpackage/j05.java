package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class j05 extends i05 implements kz3 {
    public final Executor u;

    public j05(Executor executor) {
        Method method;
        this.u = executor;
        Method method2 = f23.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor == null || (method = f23.a) == null) {
                return;
            }
            method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
        } catch (Throwable unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.u;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j05) && ((j05) obj).u == this.u;
    }

    @Override // defpackage.kz3
    public final md4 g(long j, Runnable runnable, yb3 yb3Var) {
        Executor executor = this.u;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                ick.x(yb3Var, v76.b("The task was rejected", e));
            }
        }
        return scheduledFutureSchedule != null ? new ld4(scheduledFutureSchedule) : sw3.C.g(j, runnable, yb3Var);
    }

    public final int hashCode() {
        return System.identityHashCode(this.u);
    }

    @Override // defpackage.kz3
    public final void i(long j, fy1 fy1Var) {
        Executor executor = this.u;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            zwk zwkVar = new zwk(this, fy1Var, (byte) 8);
            yb3 yb3Var = fy1Var.w;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(zwkVar, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                ick.x(yb3Var, v76.b("The task was rejected", e));
            }
        }
        if (scheduledFutureSchedule != null) {
            fy1Var.z(new yx1(scheduledFutureSchedule));
        } else {
            sw3.C.i(j, fy1Var);
        }
    }

    @Override // defpackage.i05
    public final Executor j0() {
        return this.u;
    }

    @Override // defpackage.ac3
    public final String toString() {
        return this.u.toString();
    }

    @Override // defpackage.ac3
    public final void y(yb3 yb3Var, Runnable runnable) {
        try {
            this.u.execute(runnable);
        } catch (RejectedExecutionException e) {
            ick.x(yb3Var, v76.b("The task was rejected", e));
            ay3 ay3Var = xc4.a;
            gx3.u.y(yb3Var, runnable);
        }
    }
}
