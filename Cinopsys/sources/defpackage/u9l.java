package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class u9l implements Runnable {
    public final /* synthetic */ vel q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ wsk u;
    public final /* synthetic */ Bundle v;
    public final /* synthetic */ eal w;

    public u9l(eal ealVar, vel velVar, boolean z, wsk wskVar, Bundle bundle) {
        this.q = velVar;
        this.t = z;
        this.u = wskVar;
        this.v = bundle;
        Objects.requireNonNull(ealVar);
        this.w = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        eal ealVar = this.w;
        f1l f1lVar = ealVar.v;
        f4l f4lVar = (f4l) ealVar.q;
        if (f1lVar == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.a("Failed to send default event parameters to service");
            return;
        }
        boolean zJ0 = f4lVar.v.j0(null, z0l.N0);
        vel velVar = this.q;
        if (zJ0) {
            ealVar.t0(f1lVar, this.t ? null : this.u, velVar);
            return;
        }
        try {
            f1lVar.h(this.v, velVar);
            ealVar.n0();
        } catch (RemoteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Failed to send default event parameters to service", e);
        }
    }
}
