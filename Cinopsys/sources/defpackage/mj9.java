package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class mj9 {
    public static final pv f = pv.d();
    public final ScheduledExecutorService a;
    public final ConcurrentLinkedQueue b;
    public final Runtime c;
    public ScheduledFuture d;
    public long e;

    public mj9() {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Runtime runtime = Runtime.getRuntime();
        this.d = null;
        this.e = -1L;
        this.a = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.b = new ConcurrentLinkedQueue();
        this.c = runtime;
    }

    public static boolean b(long j) {
        return j <= 0;
    }

    public final void a(qbh qbhVar) {
        synchronized (this) {
            try {
                this.a.schedule(new lj9(this, qbhVar, (byte) 1), 0L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                f.f("Unable to collect Memory Metric: " + e.getMessage());
            }
        }
    }

    public final synchronized void c(long j, qbh qbhVar) {
        this.e = j;
        try {
            this.d = this.a.scheduleAtFixedRate(new lj9(this, qbhVar, (byte) 0), 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            f.f("Unable to start collecting Memory Metrics: " + e.getMessage());
        }
    }

    public final void d(long j, qbh qbhVar) {
        if (b(j)) {
            return;
        }
        if (this.d == null) {
            c(j, qbhVar);
        } else if (this.e != j) {
            e();
            c(j, qbhVar);
        }
    }

    public final void e() {
        ScheduledFuture scheduledFuture = this.d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.d = null;
        this.e = -1L;
    }

    public final rv f(qbh qbhVar) {
        if (qbhVar == null) {
            return null;
        }
        long jB = qbhVar.b() + qbhVar.q;
        qv qvVarR = rv.r();
        qvVarR.j();
        ((rv) qvVarR.t).s(jB);
        Runtime runtime = this.c;
        int iE = e9e.E(bvc.a(5, runtime.totalMemory() - runtime.freeMemory()));
        qvVarR.j();
        ((rv) qvVarR.t).t(iE);
        return (rv) qvVarR.h();
    }
}
