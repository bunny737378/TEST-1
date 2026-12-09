package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class rbh implements hc3 {
    public final /* synthetic */ hc3 q;
    public final AtomicReference t = new AtomicReference(null);
    public final /* synthetic */ vbd u;
    public final /* synthetic */ hc3 v;
    public final /* synthetic */ rzd w;
    public final /* synthetic */ AtomicReference x;

    public rbh(hc3 hc3Var, vbd vbdVar, hc3 hc3Var2, rzd rzdVar, AtomicReference atomicReference) {
        this.u = vbdVar;
        this.v = hc3Var2;
        this.w = rzdVar;
        this.x = atomicReference;
        this.q = hc3Var;
    }

    public final long a() {
        Long l = (Long) this.t.get();
        if (l == null) {
            return uk4.u;
        }
        long jLongValue = l.longValue();
        this.u.getClass();
        long jCurrentTimeMillis = jLongValue - System.currentTimeMillis();
        xw2 xw2Var = uk4.t;
        return bki.e0(jCurrentTimeMillis, yk4.MILLISECONDS);
    }

    public final void b(long j) {
        if (uk4.d(j) <= 0) {
            bv3.j(this.v, new mbh("Timed out immediately", this.w.hashCode()));
            return;
        }
        if (uk4.c(a(), j) >= 0) {
            this.u.getClass();
            this.t.set(Long.valueOf(uk4.d(j) + System.currentTimeMillis()));
            vbd vbdVar = this.u;
            hc3 hc3Var = this.v;
            u97 u97Var = (u97) this.x.getAndSet(i53.A(hc3Var, null, null, new y7a((Object) this, (Object) vbdVar, (Object) hc3Var, (Object) this.w, (ja3) null, (byte) 22), 3));
            if (u97Var != null) {
                u97Var.l(null);
            }
        }
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.q.i();
    }
}
