package defpackage;

import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class t0l extends uxk {
    public long t;
    public long u;
    public final s0l v;

    public t0l(f4l f4lVar) {
        super(f4lVar);
        this.v = new s0l(this, (f4l) this.q);
        ((f4l) this.q).C.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.t = jElapsedRealtime;
        this.u = jElapsedRealtime;
    }

    public final boolean a0(long j, boolean z, boolean z2) {
        P();
        f4l f4lVar = (f4l) this.q;
        boolean zB = f4lVar.b();
        k2l k2lVar = f4lVar.x;
        if (zB) {
            h3l h3lVar = f4lVar.w;
            f4l.k(h3lVar);
            e3l e3lVar = h3lVar.G;
            f4lVar.C.getClass();
            e3lVar.b(System.currentTimeMillis());
        }
        long j2 = j - this.t;
        if (!z && j2 < 1000) {
            f4l.m(k2lVar);
            k2lVar.F.b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.u;
            this.u = j;
        }
        f4l.m(k2lVar);
        k2lVar.F.b("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        boolean z3 = !f4lVar.v.n0();
        i1l i1lVar = f4lVar.D;
        f4l.l(i1lVar);
        gcl.b1(i1lVar.g0(z3), bundle, true);
        if (!z2) {
            u8l u8lVar = f4lVar.E;
            f4l.l(u8lVar);
            u8lVar.k0("auto", "_e", bundle);
        }
        this.t = j;
        s0l s0lVar = this.v;
        s0lVar.d();
        s0lVar.b(((Long) z0l.v0.a(null)).longValue());
        return true;
    }
}
