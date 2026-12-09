package defpackage;

import android.app.Service;
import android.os.IInterface;
import android.os.RemoteCallbackList;
import androidx.room3.MultiInstanceInvalidationService;

/* JADX INFO: loaded from: classes2.dex */
public final class o1a extends RemoteCallbackList {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Service b;

    public /* synthetic */ o1a(Service service, byte b) {
        this.a = b;
        this.b = service;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        byte b = this.a;
        Service service = this.b;
        switch (b) {
            case 0:
                ((or6) iInterface).getClass();
                obj.getClass();
                ((MultiInstanceInvalidationService) service).t.remove((Integer) obj);
                break;
            default:
                ((pr6) iInterface).getClass();
                obj.getClass();
                ((androidx.room.MultiInstanceInvalidationService) service).t.remove((Integer) obj);
                break;
        }
    }
}
