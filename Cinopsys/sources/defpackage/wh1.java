package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wh1 implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ wh1(ki1 ki1Var, xg1 xg1Var, long j) {
        this.u = ki1Var;
        this.v = xg1Var;
        this.t = j;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        byte b;
        switch (this.q) {
            case 0:
                ki1 ki1Var = (ki1) this.u;
                xg1 xg1Var = (xg1) this.v;
                long j = this.t;
                synchronized (ki1Var) {
                    z = false;
                    if (ki1Var.K.get() == j) {
                        if (ki1Var.F != xg1Var || ki1Var.M == xg1Var || xg1Var.K()) {
                            z2 = false;
                        } else {
                            synchronized (xg1Var.a) {
                                try {
                                    b = xg1Var.b;
                                } catch (Throwable th) {
                                    throw th;
                                }
                                break;
                            }
                            if (b == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                        if (z2) {
                            ki1Var.F = null;
                            z = true;
                        }
                    }
                }
                if (z) {
                    try {
                        xg1Var.c();
                        return;
                    } catch (Exception e) {
                        Log.e("[Purchases] - ERROR", "Error closing timed-out billing client", e);
                        synchronized (ki1Var) {
                            ki1Var.M = xg1Var;
                            if (ki1Var.F == null) {
                                ki1Var.F = xg1Var;
                                return;
                            }
                            return;
                        }
                    }
                }
                return;
            default:
                qe3 qe3Var = (qe3) this.u;
                long j2 = this.t;
                String str = (String) this.v;
                ne3 ne3Var = qe3Var.g;
                dg3 dg3Var = ne3Var.n;
                if (dg3Var == null || !dg3Var.e.get()) {
                    ((cb5) ne3Var.i.t).f(str, j2);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ wh1(qe3 qe3Var, long j, String str) {
        this.u = qe3Var;
        this.t = j;
        this.v = str;
    }
}
