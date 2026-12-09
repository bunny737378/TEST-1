package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f1 extends h1 {
    @Override // defpackage.s1, java.util.concurrent.Future
    public final Object get() {
        return c();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.q instanceof w0;
    }

    @Override // defpackage.s1, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return d(j, timeUnit);
    }
}
