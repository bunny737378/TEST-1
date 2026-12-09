package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes3.dex */
public final class yx1 implements ay1 {
    public final ScheduledFuture q;

    public yx1(ScheduledFuture scheduledFuture) {
        this.q = scheduledFuture;
    }

    @Override // defpackage.ay1
    public final void a(Throwable th) {
        this.q.cancel(false);
    }

    public final String toString() {
        return "CancelFutureOnCancel[" + this.q + ']';
    }
}
