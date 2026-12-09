package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z6l implements IBinder.DeathRecipient {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z6l(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                yel yelVar = (yel) obj;
                yelVar.b.a("reportBinderDeath", new Object[0]);
                lra.z(yelVar.i.get());
                yelVar.b.a("%s : Binder has died.", yelVar.c);
                ArrayList arrayList = yelVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((d5l) obj2).c(new RemoteException(String.valueOf(yelVar.c).concat(" : Binder has died.")));
                }
                yelVar.d.clear();
                synchronized (yelVar.f) {
                    yelVar.c();
                    break;
                }
                return;
            default:
                sfl sflVar = (sfl) obj;
                sflVar.b.f("reportBinderDeath", new Object[0]);
                lra.z(sflVar.i.get());
                sflVar.b.f("%s : Binder has died.", sflVar.c);
                ArrayList arrayList2 = sflVar.d;
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    RemoteException remoteException = new RemoteException(String.valueOf(sflVar.c).concat(" : Binder has died."));
                    jyg jygVar = ((jal) obj3).q;
                    if (jygVar != null) {
                        jygVar.a(remoteException);
                    }
                }
                sflVar.d.clear();
                synchronized (sflVar.f) {
                    sflVar.d();
                    break;
                }
                return;
        }
    }
}
