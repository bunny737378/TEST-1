package defpackage;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class n9l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vel t;
    public final /* synthetic */ eal u;

    public /* synthetic */ n9l(eal ealVar, vel velVar, byte b) {
        this.q = b;
        this.t = velVar;
        this.u = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        byte b = this.q;
        vel velVar = this.t;
        eal ealVar = this.u;
        switch (b) {
            case 0:
                f1l f1lVar = ealVar.v;
                f4l f4lVar = (f4l) ealVar.q;
                if (f1lVar == null) {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.x.a("Discarding data. Failed to send app launch");
                } else {
                    try {
                        zrk zrkVar = f4lVar.v;
                        x0l x0lVar = z0l.N0;
                        if (zrkVar.j0(null, x0lVar)) {
                            ealVar.t0(f1lVar, null, velVar);
                        }
                        f1lVar.m(velVar);
                        f4lVar.n().e0();
                        f4lVar.v.j0(null, x0lVar);
                        ealVar.t0(f1lVar, null, velVar);
                        ealVar.n0();
                    } catch (RemoteException e) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.x.b("Failed to send app launch to the service", e);
                        return;
                    }
                }
                break;
            default:
                f4l f4lVar2 = (f4l) ealVar.q;
                f1l f1lVar2 = ealVar.v;
                if (f1lVar2 == null) {
                    k2l k2lVar3 = f4lVar2.x;
                    f4l.m(k2lVar3);
                    k2lVar3.x.a("Failed to send measurementEnabled to service");
                } else {
                    try {
                        f1lVar2.E(velVar);
                        ealVar.n0();
                    } catch (RemoteException e2) {
                        k2l k2lVar4 = f4lVar2.x;
                        f4l.m(k2lVar4);
                        k2lVar4.x.b("Failed to send measurementEnabled to the service", e2);
                    }
                }
                break;
        }
    }
}
