package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class u6l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ u8l u;

    public u6l(u8l u8lVar, long j, byte b) {
        this.q = b;
        switch (b) {
            case 1:
                this.t = j;
                this.u = u8lVar;
                break;
            default:
                this.t = j;
                Objects.requireNonNull(u8lVar);
                this.u = u8lVar;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        long j = this.t;
        u8l u8lVar = this.u;
        switch (b) {
            case 0:
                f4l f4lVar = (f4l) u8lVar.q;
                h3l h3lVar = f4lVar.w;
                f4l.k(h3lVar);
                h3lVar.C.b(j);
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.E.b("Session timeout duration set", Long.valueOf(j));
                break;
            default:
                u8lVar.P();
                u8lVar.a0();
                f4l f4lVar2 = (f4l) u8lVar.q;
                k2l k2lVar2 = f4lVar2.x;
                f4l.m(k2lVar2);
                k2lVar2.E.a("Resetting analytics data (FE)");
                o1l o1lVar = f4lVar2.z;
                f4l.l(o1lVar);
                o1lVar.P();
                t0l t0lVar = o1lVar.x;
                t0lVar.v.d();
                ((f4l) t0lVar.q).C.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                t0lVar.t = jElapsedRealtime;
                t0lVar.u = jElapsedRealtime;
                f4lVar2.q().e0();
                boolean z = !f4lVar2.b();
                h3l h3lVar2 = f4lVar2.w;
                f4l.k(h3lVar2);
                h3lVar2.x.b(j);
                f4l f4lVar3 = (f4l) h3lVar2.q;
                h3l h3lVar3 = f4lVar3.w;
                f4l.k(h3lVar3);
                if (!TextUtils.isEmpty(h3lVar3.L.h())) {
                    h3lVar2.L.i(null);
                }
                h3lVar2.G.b(0L);
                h3lVar2.H.b(0L);
                if (!f4lVar3.v.m0()) {
                    h3lVar2.h0(z);
                }
                h3lVar2.M.i(null);
                h3lVar2.N.b(0L);
                h3lVar2.O.z(null);
                eal ealVarO = f4lVar2.o();
                ealVarO.P();
                ealVarO.a0();
                vel velVarQ0 = ealVarO.q0(false);
                ealVarO.m0();
                ((f4l) ealVarO.q).n().d0();
                ealVarO.o0(new k9l(ealVarO, velVarQ0, (byte) 0));
                f4l.l(o1lVar);
                o1lVar.w.a0();
                u8lVar.F = z;
                f4lVar2.o().d0(new AtomicReference());
                break;
        }
    }
}
