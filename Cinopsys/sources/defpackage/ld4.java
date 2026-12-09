package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes3.dex */
public final class ld4 implements md4 {
    public final ScheduledFuture q;

    public ld4(ScheduledFuture scheduledFuture) {
        this.q = scheduledFuture;
    }

    @Override // defpackage.md4
    public final void a() {
        this.q.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.q + ']';
    }
}
