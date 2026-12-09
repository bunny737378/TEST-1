package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final class z2l extends BroadcastReceiver {
    public final sbl a;
    public boolean b;
    public boolean c;

    public z2l(sbl sblVar) {
        this.a = sblVar;
    }

    public final void a() {
        sbl sblVar = this.a;
        sblVar.n0();
        sblVar.g().P();
        sblVar.g().P();
        if (this.b) {
            sblVar.d().F.a("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                sblVar.E.q.unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                sblVar.d().x.b("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        sbl sblVar = this.a;
        sblVar.n0();
        String action = intent.getAction();
        sblVar.d().F.b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            sblVar.d().A.b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        u2l u2lVar = sblVar.t;
        sbl.W(u2lVar);
        boolean zE0 = u2lVar.e0();
        if (this.c != zE0) {
            this.c = zE0;
            sblVar.g().j0(new m70(this, zE0));
        }
    }
}
