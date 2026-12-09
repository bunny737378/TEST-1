package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class dq5 extends kbh {
    public kbh e;

    public dq5(kbh kbhVar) {
        kbhVar.getClass();
        this.e = kbhVar;
    }

    @Override // defpackage.kbh
    public final kbh a() {
        return this.e.a();
    }

    @Override // defpackage.kbh
    public final kbh b() {
        return this.e.b();
    }

    @Override // defpackage.kbh
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.kbh
    public final kbh d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.kbh
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.kbh
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.kbh
    public final kbh g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.e.g(j, timeUnit);
    }
}
