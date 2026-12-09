package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class d04 extends j3 implements ScheduledFuture {
    public final ScheduledFuture z;

    public d04(c04 c04Var) {
        this.z = c04Var.a(new ehd(this));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.z.compareTo(delayed);
    }

    @Override // defpackage.j3
    public final void d() {
        ScheduledFuture scheduledFuture = this.z;
        Object obj = this.q;
        scheduledFuture.cancel((obj instanceof c3) && ((c3) obj).a);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.z.getDelay(timeUnit);
    }
}
