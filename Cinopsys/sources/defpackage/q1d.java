package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class q1d {
    public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(q1d.class, "a");
    public volatile int a;

    public final void a() {
        b.incrementAndGet(this);
    }

    public final boolean b() {
        return this.a > 0;
    }

    public final boolean c() {
        if (this.a == 0) {
            return false;
        }
        int iDecrementAndGet = b.decrementAndGet(this);
        if (iDecrementAndGet >= 0) {
            return true;
        }
        if (iDecrementAndGet == -1) {
            this.a = 0;
            return false;
        }
        w46.f(iDecrementAndGet + 1, "Shared copies count is negative: ");
        return false;
    }
}
