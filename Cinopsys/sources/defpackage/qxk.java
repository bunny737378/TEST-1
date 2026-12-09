package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class qxk implements ServiceConnection {
    public final int q;
    public final /* synthetic */ nd1 t;

    public qxk(nd1 nd1Var, int i) {
        this.t = nd1Var;
        this.q = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        byte b;
        int i;
        nd1 nd1Var = this.t;
        if (iBinder == null) {
            synchronized (nd1Var.y) {
                b = nd1Var.F;
            }
            if (b == 3) {
                nd1Var.M = true;
                i = 5;
            } else {
                i = 4;
            }
            btk btkVar = nd1Var.x;
            btkVar.sendMessage(btkVar.obtainMessage(i, nd1Var.O.get(), 16));
            return;
        }
        synchronized (nd1Var.z) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            nd1Var.A = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof lkk)) ? new lkk(iBinder) : (lkk) iInterfaceQueryLocalInterface;
        }
        nd1 nd1Var2 = this.t;
        int i2 = this.q;
        c0l c0lVar = new c0l(nd1Var2, 0, null);
        btk btkVar2 = nd1Var2.x;
        btkVar2.sendMessage(btkVar2.obtainMessage(7, i2, -1, c0lVar));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        nd1 nd1Var = this.t;
        synchronized (nd1Var.z) {
            nd1Var.A = null;
        }
        nd1 nd1Var2 = this.t;
        int i = this.q;
        btk btkVar = nd1Var2.x;
        btkVar.sendMessage(btkVar.obtainMessage(6, i, 1));
    }
}
