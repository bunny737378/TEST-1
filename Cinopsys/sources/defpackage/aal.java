package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class aal implements ServiceConnection, kd1, ld1 {
    public volatile boolean q;
    public volatile t1l t;
    public final /* synthetic */ eal u;

    public aal(eal ealVar) {
        this.u = ealVar;
    }

    @Override // defpackage.ld1
    public final void a(x43 x43Var) {
        eal ealVar = this.u;
        n0l n0lVar = ((f4l) ealVar.q).y;
        f4l.m(n0lVar);
        n0lVar.f0();
        k2l k2lVar = ((f4l) ealVar.q).x;
        if (k2lVar == null || !k2lVar.t) {
            k2lVar = null;
        }
        if (k2lVar != null) {
            k2lVar.F.b("Service connection failed", x43Var);
        }
        synchronized (this) {
            this.q = false;
            this.t = null;
        }
        n0l n0lVar2 = ((f4l) this.u.q).y;
        f4l.m(n0lVar2);
        n0lVar2.j0(new zwk(this, x43Var, false, (byte) 26));
    }

    @Override // defpackage.kd1
    public final void f(int i) {
        f4l f4lVar = (f4l) this.u.q;
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.f0();
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.E.a("Service connection suspended");
        n0l n0lVar2 = f4lVar.y;
        f4l.m(n0lVar2);
        n0lVar2.j0(new m70(this, (byte) 21));
    }

    @Override // defpackage.kd1
    public final void g() {
        n0l n0lVar = ((f4l) this.u.q).y;
        f4l.m(n0lVar);
        n0lVar.f0();
        synchronized (this) {
            try {
                ual.p(this.t);
                f1l f1lVar = (f1l) this.t.u();
                n0l n0lVar2 = ((f4l) this.u.q).y;
                f4l.m(n0lVar2);
                n0lVar2.j0(new nz3(this, f1lVar, (byte) 15));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.t = null;
                this.q = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        n0l n0lVar = ((f4l) this.u.q).y;
        f4l.m(n0lVar);
        n0lVar.f0();
        synchronized (this) {
            if (iBinder == null) {
                this.q = false;
                k2l k2lVar = ((f4l) this.u.q).x;
                f4l.m(k2lVar);
                k2lVar.x.a("Service connected with null binder");
                return;
            }
            Object b1lVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    b1lVar = iInterfaceQueryLocalInterface instanceof f1l ? (f1l) iInterfaceQueryLocalInterface : new b1l(iBinder);
                    k2l k2lVar2 = ((f4l) this.u.q).x;
                    f4l.m(k2lVar2);
                    k2lVar2.F.a("Bound to IMeasurementService interface");
                } else {
                    k2l k2lVar3 = ((f4l) this.u.q).x;
                    f4l.m(k2lVar3);
                    k2lVar3.x.b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                k2l k2lVar4 = ((f4l) this.u.q).x;
                f4l.m(k2lVar4);
                k2lVar4.x.a("Service connect failed to get IMeasurementService");
            }
            if (b1lVar == null) {
                this.q = false;
                try {
                    d53 d53VarA = d53.a();
                    eal ealVar = this.u;
                    d53VarA.b(((f4l) ealVar.q).q, ealVar.u);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                n0l n0lVar2 = ((f4l) this.u.q).y;
                f4l.m(n0lVar2);
                n0lVar2.j0(new zwk(this, b1lVar, false, (byte) 24));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        f4l f4lVar = (f4l) this.u.q;
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.f0();
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.E.a("Service disconnected");
        n0l n0lVar2 = f4lVar.y;
        f4l.m(n0lVar2);
        n0lVar2.j0(new zwk(this, componentName, false, (byte) 25));
    }
}
