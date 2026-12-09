package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class h37 implements ServiceConnection {
    public final /* synthetic */ byte q = 0;
    public final Object t;
    public final /* synthetic */ Object u;

    public h37(l3l l3lVar, String str) {
        Objects.requireNonNull(l3lVar);
        this.u = l3lVar;
        this.t = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        kr6 ir6Var;
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                as4.S("Install Referrer service connected.");
                i37 i37Var = (i37) obj;
                int i = jr6.f;
                if (iBinder == null) {
                    ir6Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    ir6Var = iInterfaceQueryLocalInterface instanceof kr6 ? (kr6) iInterfaceQueryLocalInterface : new ir6(iBinder);
                }
                i37Var.c = ir6Var;
                i37Var.a = (byte) 2;
                ((oj8) this.t).D0(0);
                break;
            default:
                l3l l3lVar = (l3l) obj;
                if (iBinder == null) {
                    k2l k2lVar = l3lVar.q.x;
                    f4l.m(k2lVar);
                    k2lVar.A.a("Install Referrer connection returned with null binder");
                } else {
                    try {
                        int i2 = xtk.f;
                        IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                        ytk utkVar = iInterfaceQueryLocalInterface2 instanceof ytk ? (ytk) iInterfaceQueryLocalInterface2 : new utk(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", (byte) 1);
                        f4l f4lVar = l3lVar.q;
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.F.a("Install Referrer Service connected");
                        n0l n0lVar = f4lVar.y;
                        f4l.m(n0lVar);
                        n0lVar.j0(new zwk(this, utkVar, this));
                    } catch (RuntimeException e) {
                        k2l k2lVar3 = l3lVar.q.x;
                        f4l.m(k2lVar3);
                        k2lVar3.A.b("Exception occurred while calling Install Referrer API", e);
                        return;
                    }
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                as4.T("Install Referrer service disconnected.");
                i37 i37Var = (i37) obj;
                i37Var.c = null;
                i37Var.a = (byte) 0;
                break;
            default:
                k2l k2lVar = ((l3l) obj).q.x;
                f4l.m(k2lVar);
                k2lVar.F.a("Install Referrer Service disconnected");
                break;
        }
    }

    public h37(i37 i37Var, oj8 oj8Var) {
        this.u = i37Var;
        this.t = oj8Var;
    }
}
