package defpackage;

import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class vm6 extends qj0 {
    public final /* synthetic */ wm6 n;

    public vm6(wm6 wm6Var) {
        this.n = wm6Var;
    }

    @Override // defpackage.qj0
    public final void j() {
        this.n.f(zx4.z);
        pm6 pm6Var = this.n.t;
        synchronized (pm6Var) {
            long j = pm6Var.F;
            long j2 = pm6Var.E;
            if (j < j2) {
                return;
            }
            pm6Var.E = j2 + 1;
            pm6Var.G = System.nanoTime() + 1000000000;
            nyg.c(pm6Var.z, tb2.q(new StringBuilder(), pm6Var.u, " ping"), 0L, new ok5((Object) pm6Var, (byte) 6), 6);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
