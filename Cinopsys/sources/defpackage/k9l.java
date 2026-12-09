package defpackage;

import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class k9l implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vel t;
    public final /* synthetic */ eal u;

    public k9l(eal ealVar, vel velVar) {
        this.q = (byte) 3;
        this.t = velVar;
        Objects.requireNonNull(ealVar);
        this.u = ealVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        vel velVar = this.t;
        eal ealVar = this.u;
        switch (b) {
            case 0:
                f4l f4lVar = (f4l) ealVar.q;
                f1l f1lVar = ealVar.v;
                if (f1lVar != null) {
                    try {
                        f1lVar.u(velVar);
                    } catch (RemoteException e) {
                        k2l k2lVar = f4lVar.x;
                        f4l.m(k2lVar);
                        k2lVar.x.b("Failed to reset data on the service: remote exception", e);
                    }
                    ealVar.n0();
                } else {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.x.a("Failed to reset data on the service: not connected to service");
                }
                break;
            case 1:
                f4l f4lVar2 = (f4l) ealVar.q;
                f1l f1lVar2 = ealVar.v;
                if (f1lVar2 == null) {
                    k2l k2lVar3 = f4lVar2.x;
                    f4l.m(k2lVar3);
                    k2lVar3.A.a("Failed to send app backgrounded");
                } else {
                    try {
                        f1lVar2.s(velVar);
                        ealVar.n0();
                    } catch (RemoteException e2) {
                        k2l k2lVar4 = f4lVar2.x;
                        f4l.m(k2lVar4);
                        k2lVar4.x.b("Failed to send app backgrounded to the service", e2);
                        return;
                    }
                }
                break;
            case 2:
                f4l f4lVar3 = (f4l) ealVar.q;
                f1l f1lVar3 = ealVar.v;
                if (f1lVar3 == null) {
                    k2l k2lVar5 = f4lVar3.x;
                    f4l.m(k2lVar5);
                    k2lVar5.A.a("Failed to send app foregrounded");
                } else {
                    try {
                        f1lVar3.D(velVar);
                        ealVar.n0();
                    } catch (RemoteException e3) {
                        k2l k2lVar6 = f4lVar3.x;
                        f4l.m(k2lVar6);
                        k2lVar6.x.b("Failed to send app foregrounded to the service", e3);
                        return;
                    }
                }
                break;
            default:
                f1l f1lVar4 = ealVar.v;
                f4l f4lVar4 = (f4l) ealVar.q;
                if (f1lVar4 == null) {
                    k2l k2lVar7 = f4lVar4.x;
                    f4l.m(k2lVar7);
                    k2lVar7.x.a("Failed to send consent settings to service");
                } else {
                    try {
                        f1lVar4.v(velVar);
                        ealVar.n0();
                    } catch (RemoteException e4) {
                        k2l k2lVar8 = f4lVar4.x;
                        f4l.m(k2lVar8);
                        k2lVar8.x.b("Failed to send consent settings to the service", e4);
                    }
                }
                break;
        }
    }

    public /* synthetic */ k9l(eal ealVar, vel velVar, byte b) {
        this.q = b;
        this.t = velVar;
        this.u = ealVar;
    }
}
