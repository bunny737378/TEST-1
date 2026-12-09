package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class yp5 extends cj5 {
    public final h78 A;

    public yp5(h78 h78Var) {
        this.A = h78Var;
    }

    @Override // defpackage.i1, defpackage.h78
    public final void a(Runnable runnable, Executor executor) {
        this.A.a(runnable, executor);
    }

    @Override // defpackage.i1, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.A.cancel(z);
    }

    @Override // defpackage.i1, java.util.concurrent.Future
    public final Object get() {
        return this.A.get();
    }

    @Override // defpackage.i1, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.A.isCancelled();
    }

    @Override // defpackage.i1, java.util.concurrent.Future
    public final boolean isDone() {
        return this.A.isDone();
    }

    @Override // defpackage.i1
    public final String toString() {
        return this.A.toString();
    }

    @Override // defpackage.i1, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.A.get(j, timeUnit);
    }
}
