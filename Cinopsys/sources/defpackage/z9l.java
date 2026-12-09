package defpackage;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z9l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ eal t;

    public /* synthetic */ z9l(eal ealVar, byte b) {
        this.q = b;
        this.t = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        eal ealVar = this.t;
        switch (b) {
            case 0:
                ealVar.f0();
                break;
            case 1:
                f4l f4lVar = (f4l) ealVar.q;
                f1l f1lVar = ealVar.v;
                if (f1lVar == null) {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.x.a("Failed to send Dma consent settings to service");
                } else {
                    try {
                        f1lVar.F(ealVar.q0(false));
                        ealVar.n0();
                    } catch (RemoteException e) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.x.b("Failed to send Dma consent settings to the service", e);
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
                    k2lVar3.x.a("Failed to send storage consent settings to service");
                } else {
                    try {
                        f1lVar2.A(ealVar.q0(false));
                        ealVar.n0();
                    } catch (RemoteException e2) {
                        k2l k2lVar4 = f4lVar2.x;
                        f4l.m(k2lVar4);
                        k2lVar4.x.b("Failed to send storage consent settings to the service", e2);
                    }
                }
                break;
        }
    }
}
