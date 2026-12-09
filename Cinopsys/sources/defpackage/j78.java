package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class j78 extends FutureTask implements g78 {
    public final lbb q;

    public j78(Callable callable) {
        super(callable);
        this.q = new lbb((byte) 2);
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        lbb lbbVar = this.q;
        synchronized (lbbVar.u) {
            if (lbbVar.t) {
                return;
            }
            lbbVar.t = true;
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        return nanos <= 2147483647999999999L ? super.get(j, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
