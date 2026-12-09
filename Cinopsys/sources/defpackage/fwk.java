package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class fwk implements ServiceConnection {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ fwk(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        htk vskVar;
        switch (this.q) {
            case 0:
                nuk.g("BillingClientTesting", "Billing Override Service connected.");
                uwk uwkVar = (uwk) this.t;
                int i = xsk.g;
                if (iBinder == null) {
                    vskVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
                    vskVar = iInterfaceQueryLocalInterface instanceof htk ? (htk) iInterfaceQueryLocalInterface : new vsk(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", (byte) 2);
                }
                uwkVar.H = vskVar;
                uwkVar.G = (byte) 2;
                uwkVar.S(26);
                break;
            default:
                yel yelVar = (yel) this.t;
                yelVar.b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
                yelVar.a().post(new vyk(this, iBinder));
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.q) {
            case 0:
                nuk.h("BillingClientTesting", "Billing Override Service disconnected.");
                uwk uwkVar = (uwk) this.t;
                uwkVar.H = null;
                uwkVar.G = (byte) 0;
                break;
            default:
                yel yelVar = (yel) this.t;
                yelVar.b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
                yelVar.a().post(new kal(this, (byte) 1));
                break;
        }
    }
}
