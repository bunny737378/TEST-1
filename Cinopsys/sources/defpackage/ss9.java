package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class ss9 extends ns9 implements ScheduledExecutorService {
    public final ScheduledExecutorService t;

    public ss9(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.t = scheduledExecutorService;
    }

    @Override // defpackage.ns9, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean zIsTerminated;
        if (this == ForkJoinPool.commonPool() || (zIsTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        mji mjiVar = new mji(Executors.callable(runnable, null));
        return new os9(mjiVar, this.t.schedule(mjiVar, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        qs9 qs9Var = new qs9(runnable);
        return new os9(qs9Var, this.t.scheduleAtFixedRate(qs9Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        qs9 qs9Var = new qs9(runnable);
        return new os9(qs9Var, this.t.scheduleWithFixedDelay(qs9Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        mji mjiVar = new mji(callable);
        return new os9(mjiVar, this.t.schedule(mjiVar, j, timeUnit));
    }
}
