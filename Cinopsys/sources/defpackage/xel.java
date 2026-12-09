package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xel extends jal {
    public final /* synthetic */ IBinder t;
    public final /* synthetic */ ofl u;

    public xel(ofl oflVar, IBinder iBinder) {
        this.u = oflVar;
        this.t = iBinder;
    }

    @Override // defpackage.jal
    public final void a() {
        czk hwkVar;
        sfl sflVar = this.u.q;
        int i = oxk.g;
        IBinder iBinder = this.t;
        if (iBinder == null) {
            hwkVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
            hwkVar = iInterfaceQueryLocalInterface instanceof czk ? (czk) iInterfaceQueryLocalInterface : new hwk(iBinder);
        }
        sflVar.m = hwkVar;
        mu5 mu5Var = sflVar.b;
        int i2 = 0;
        mu5Var.f("linkToDeath", new Object[0]);
        try {
            sflVar.m.asBinder().linkToDeath(sflVar.j, 0);
        } catch (RemoteException e) {
            mu5Var.e(e, "linkToDeath failed", new Object[0]);
        }
        sflVar.g = false;
        ArrayList arrayList = sflVar.d;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        sflVar.d.clear();
    }
}
