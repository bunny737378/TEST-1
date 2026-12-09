package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class bdl {
    public static final Object g = new Object();
    public static bdl h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile cjk c;
    public final d53 d;
    public final short e;
    public final int f;

    public bdl(Context context, Looper looper) {
        mcl mclVar = new mcl(this);
        this.b = context.getApplicationContext();
        cjk cjkVar = new cjk(looper, mclVar);
        Looper.getMainLooper();
        this.c = cjkVar;
        this.d = d53.a();
        this.e = (short) 5000;
        this.f = 300000;
    }

    public static bdl a(Context context) {
        bdl bdlVar;
        synchronized (g) {
            bdlVar = h;
            if (bdlVar == null) {
                bdlVar = new bdl(context.getApplicationContext(), context.getMainLooper());
                h = bdlVar;
            }
        }
        return bdlVar;
    }

    public final x43 b(fal falVar, qxk qxkVar, String str, Executor executor) {
        x43 x43VarA;
        HashMap map = this.a;
        synchronized (map) {
            hbl hblVar = (hbl) map.get(falVar);
            if (executor == null) {
                executor = null;
            }
            if (hblVar == null) {
                hblVar = new hbl(this, falVar);
                hblVar.q.put(qxkVar, qxkVar);
                x43VarA = hblVar.a(str, executor);
                map.put(falVar, hblVar);
            } else {
                this.c.removeMessages(0, falVar);
                if (hblVar.q.containsKey(qxkVar)) {
                    String string = falVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                hblVar.q.put(qxkVar, qxkVar);
                byte b = hblVar.t;
                if (b == 1) {
                    qxkVar.onServiceConnected(hblVar.x, hblVar.v);
                } else if (b == 2) {
                    x43VarA = hblVar.a(str, executor);
                }
                x43VarA = null;
            }
            if (hblVar.u) {
                return x43.x;
            }
            if (x43VarA == null) {
                x43VarA = new x43(-1, null, null);
            }
            return x43VarA;
        }
    }

    public final void c(String str, ServiceConnection serviceConnection, boolean z) {
        fal falVar = new fal(str, z);
        ual.q("ServiceConnection must not be null", serviceConnection);
        HashMap map = this.a;
        synchronized (map) {
            hbl hblVar = (hbl) map.get(falVar);
            if (hblVar == null) {
                String string = falVar.toString();
                StringBuilder sb = new StringBuilder(string.length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            if (!hblVar.q.containsKey(serviceConnection)) {
                String string2 = falVar.toString();
                StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(string2);
                throw new IllegalStateException(sb2.toString());
            }
            hblVar.q.remove(serviceConnection);
            if (hblVar.q.isEmpty()) {
                this.c.sendMessageDelayed(this.c.obtainMessage(0, falVar), this.e);
            }
        }
    }
}
