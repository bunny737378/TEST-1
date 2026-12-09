package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class dag implements Runnable {
    public final ssb q;
    public final v4g t;
    public final boolean u;
    public final int v;

    public dag(ssb ssbVar, v4g v4gVar, boolean z, int i) {
        ssbVar.getClass();
        v4gVar.getClass();
        this.q = ssbVar;
        this.t = v4gVar;
        this.u = z;
        this.v = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD;
        vdk vdkVarB;
        boolean z = this.u;
        ssb ssbVar = this.q;
        v4g v4gVar = this.t;
        if (z) {
            int i = this.v;
            ssbVar.getClass();
            String str = v4gVar.a.a;
            synchronized (ssbVar.k) {
                vdkVarB = ssbVar.b(str);
            }
            zD = ssb.d(str, vdkVarB, i);
        } else {
            int i2 = this.v;
            ssbVar.getClass();
            String str2 = v4gVar.a.a;
            synchronized (ssbVar.k) {
                if (ssbVar.f.get(str2) != null) {
                    df8.e().a(ssb.l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                } else {
                    Set set = (Set) ssbVar.h.get(str2);
                    if (set != null && set.contains(v4gVar)) {
                        zD = ssb.d(str2, ssbVar.b(str2), i2);
                    }
                }
                zD = false;
            }
        }
        df8.e().a(df8.g("StopWorkRunnable"), "StopWorkRunnable for " + this.t.a.a + "; Processor.stopWork = " + zD + ", reason: " + this.v);
    }
}
