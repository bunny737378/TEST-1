package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes3.dex */
public final class q1g {
    public final CountDownLatch a = new CountDownLatch(1);
    public volatile boolean b;

    public final CountDownLatch a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(boolean z) {
        this.b = z;
    }
}
