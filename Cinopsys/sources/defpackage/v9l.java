package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class v9l implements Runnable {
    public final /* synthetic */ vel q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ dpk u;
    public final /* synthetic */ eal v;

    public v9l(eal ealVar, vel velVar, boolean z, dpk dpkVar) {
        this.q = velVar;
        this.t = z;
        this.u = dpkVar;
        Objects.requireNonNull(ealVar);
        this.v = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        eal ealVar = this.v;
        f1l f1lVar = ealVar.v;
        if (f1lVar != null) {
            ealVar.t0(f1lVar, this.t ? null : this.u, this.q);
            ealVar.n0();
        } else {
            k2l k2lVar = ((f4l) ealVar.q).x;
            f4l.m(k2lVar);
            k2lVar.x.a("Discarding data. Failed to send conditional user property to service");
        }
    }
}
