package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class puk implements Runnable {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ long t;
    public final /* synthetic */ uxk u;

    public puk(qwk qwkVar, long j) {
        this.t = j;
        Objects.requireNonNull(qwkVar);
        this.u = qwkVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a9  */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        long j = this.t;
        uxk uxkVar = this.u;
        switch (b) {
            case 0:
                ((qwk) uxkVar).f0(j);
                break;
            default:
                o1l o1lVar = (o1l) uxkVar;
                o1lVar.P();
                o1lVar.d0();
                f4l f4lVar = (f4l) o1lVar.q;
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.F.b("Activity resumed, time", Long.valueOf(j));
                if (f4lVar.v.n0() || o1lVar.v) {
                    t0l t0lVar = o1lVar.x;
                    t0lVar.P();
                    t0lVar.v.d();
                    t0lVar.t = j;
                    t0lVar.u = j;
                }
                r0l r0lVar = o1lVar.y;
                f4l f4lVar2 = (f4l) r0lVar.q;
                r0lVar.P();
                if (r0lVar.t != null) {
                    o1l o1lVar2 = f4lVar2.z;
                    f4l.l(o1lVar2);
                    o1lVar2.P();
                    o1lVar2.d0();
                    o1lVar2.u.removeCallbacks(r0lVar.t);
                }
                o1l o1lVar3 = f4lVar2.z;
                f4l.l(o1lVar3);
                o1lVar3.P();
                o1lVar3.v = false;
                if (((Boolean) z0l.f1.a(null)).booleanValue()) {
                    u8l u8lVar = f4lVar2.E;
                    f4l.l(u8lVar);
                    u8lVar.P();
                    u8lVar.a0();
                    f4l f4lVar3 = (f4l) u8lVar.q;
                    eal ealVarO = f4lVar3.o();
                    ealVarO.P();
                    ealVarO.a0();
                    if (ealVarO.g0()) {
                        gcl gclVar = ((f4l) ealVarO.q).A;
                        f4l.k(gclVar);
                        if (gclVar.N0() >= 262300) {
                            eal ealVarO2 = f4lVar3.o();
                            ealVarO2.P();
                            ealVarO2.a0();
                            ealVarO2.o0(new k9l(ealVarO2, ealVarO2.q0(true), (byte) 2));
                        }
                    } else {
                        eal ealVarO3 = f4lVar3.o();
                        ealVarO3.P();
                        ealVarO3.a0();
                        ealVarO3.o0(new k9l(ealVarO3, ealVarO3.q0(true), (byte) 2));
                    }
                }
                q1l q1lVar = o1lVar.w;
                q1lVar.P();
                f4l f4lVar4 = (f4l) q1lVar.q;
                boolean zB = f4lVar4.b();
                xe8 xe8Var = f4lVar4.C;
                if (zB) {
                    xe8Var.getClass();
                    q1lVar.b0(System.currentTimeMillis(), SystemClock.elapsedRealtime());
                }
                break;
        }
    }

    public puk(o1l o1lVar, long j) {
        this.t = j;
        Objects.requireNonNull(o1lVar);
        this.u = o1lVar;
    }
}
