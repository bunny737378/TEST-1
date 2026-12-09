package defpackage;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xz3 implements c04 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b04 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TimeUnit f;

    public /* synthetic */ xz3(b04 b04Var, Runnable runnable, long j, long j2, TimeUnit timeUnit, byte b) {
        this.a = b;
        this.b = b04Var;
        this.c = runnable;
        this.d = j;
        this.e = j2;
        this.f = timeUnit;
    }

    @Override // defpackage.c04
    public final ScheduledFuture a(ehd ehdVar) {
        byte b = this.a;
        Runnable runnable = this.c;
        b04 b04Var = this.b;
        switch (b) {
            case 0:
                return b04Var.t.scheduleAtFixedRate(new zz3(b04Var, runnable, ehdVar, (byte) 0), this.d, this.e, this.f);
            default:
                return b04Var.t.scheduleWithFixedDelay(new zz3(b04Var, runnable, ehdVar, (byte) 2), this.d, this.e, this.f);
        }
    }
}
