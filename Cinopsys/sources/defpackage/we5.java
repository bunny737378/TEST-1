package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class we5 {
    public final nd5 a;
    public final xbe b;

    public we5(nd5 nd5Var, xbe xbeVar, yb3 yb3Var, vbe vbeVar) {
        nd5Var.getClass();
        xbeVar.getClass();
        yb3Var.getClass();
        vbeVar.getClass();
        this.a = nd5Var;
        this.b = xbeVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 4.0.2.");
        nd5Var.a();
        Context applicationContext = nd5Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(vbeVar);
            i53.A(bv3.a(yb3Var), null, null, new sb2((byte) 2, (ja3) null, (Object) this, (Object) vbeVar), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
