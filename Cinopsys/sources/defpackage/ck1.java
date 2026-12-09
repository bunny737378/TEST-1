package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class ck1 implements ServiceConnection {
    public boolean q = false;
    public final LinkedBlockingQueue t = new LinkedBlockingQueue();

    public final IBinder a() throws TimeoutException {
        ual.o("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.q) {
            ds.r("Cannot call get on this connection more than once");
            return null;
        }
        this.q = true;
        IBinder iBinder = (IBinder) this.t.poll(10000L, TimeUnit.MILLISECONDS);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.t.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
