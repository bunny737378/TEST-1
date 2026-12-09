package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class ofl implements ServiceConnection {
    public final /* synthetic */ sfl q;

    public /* synthetic */ ofl(sfl sflVar) {
        this.q = sflVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        sfl sflVar = this.q;
        sflVar.b.f("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        sflVar.a().post(new xel(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        sfl sflVar = this.q;
        sflVar.b.f("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        sflVar.a().post(new tdl(this, (byte) 1));
    }
}
