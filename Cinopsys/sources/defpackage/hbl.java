package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class hbl implements ServiceConnection {
    public final HashMap q = new HashMap();
    public byte t = 2;
    public boolean u;
    public IBinder v;
    public final fal w;
    public ComponentName x;
    public final /* synthetic */ bdl y;

    public hbl(bdl bdlVar, fal falVar) {
        this.y = bdlVar;
        this.w = falVar;
    }

    public final x43 a(String str, Executor executor) {
        try {
            Intent intentA = epk.a(this.y.b, this.w);
            this.t = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(iuk.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                bdl bdlVar = this.y;
                d53 d53Var = bdlVar.d;
                Context context = bdlVar.b;
                fal falVar = this.w;
                boolean zC = d53Var.c(context, str, intentA, this, 4225, executor);
                this.u = zC;
                if (zC) {
                    bdlVar.c.sendMessageDelayed(bdlVar.c.obtainMessage(1, falVar), bdlVar.f);
                    return x43.x;
                }
                this.t = (byte) 2;
                try {
                    bdlVar.d.b(bdlVar.b, this);
                } catch (IllegalArgumentException unused) {
                }
                return new x43(16, null, null);
            } finally {
                StrictMode.setVmPolicy(vmPolicy);
            }
        } catch (snk e) {
            return e.q;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        bdl bdlVar = this.y;
        synchronized (bdlVar.a) {
            bdlVar.c.removeMessages(1, this.w);
            this.v = iBinder;
            this.x = componentName;
            Iterator it = this.q.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
            }
            this.t = (byte) 1;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        bdl bdlVar = this.y;
        synchronized (bdlVar.a) {
            bdlVar.c.removeMessages(1, this.w);
            this.v = null;
            this.x = componentName;
            Iterator it = this.q.values().iterator();
            while (it.hasNext()) {
                ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
            }
            this.t = (byte) 2;
        }
    }
}
