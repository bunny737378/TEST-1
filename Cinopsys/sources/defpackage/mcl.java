package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class mcl implements Handler.Callback {
    public final /* synthetic */ bdl q;

    public /* synthetic */ mcl(bdl bdlVar) {
        this.q = bdlVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            bdl bdlVar = this.q;
            synchronized (bdlVar.a) {
                fal falVar = (fal) message.obj;
                hbl hblVar = (hbl) bdlVar.a.get(falVar);
                if (hblVar != null && hblVar.q.isEmpty()) {
                    if (hblVar.u) {
                        fal falVar2 = hblVar.w;
                        bdl bdlVar2 = hblVar.y;
                        bdlVar2.c.removeMessages(1, falVar2);
                        bdlVar2.d.b(bdlVar2.b, hblVar);
                        hblVar.u = false;
                        hblVar.t = (byte) 2;
                    }
                    bdlVar.a.remove(falVar);
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        bdl bdlVar3 = this.q;
        synchronized (bdlVar3.a) {
            fal falVar3 = (fal) message.obj;
            hbl hblVar2 = (hbl) bdlVar3.a.get(falVar3);
            if (hblVar2 != null && hblVar2.t == 3) {
                String strValueOf = String.valueOf(falVar3);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 47);
                sb.append("Timeout waiting for ServiceConnection callback ");
                sb.append(strValueOf);
                Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                ComponentName componentName = hblVar2.x;
                if (componentName == null) {
                    falVar3.getClass();
                    componentName = null;
                }
                if (componentName == null) {
                    falVar3.getClass();
                    componentName = new ComponentName("com.google.android.gms", "unknown");
                }
                hblVar2.onServiceDisconnected(componentName);
            }
        }
        return true;
    }
}
