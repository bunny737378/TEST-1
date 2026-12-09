package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class emk extends znk {
    public static final boolean u;
    public static final boolean v;
    public static final boolean w;
    public static final AtomicReference x;
    public static final AtomicLong y;
    public static final ConcurrentLinkedQueue z;
    public volatile znk t;

    static {
        String str = Build.FINGERPRINT;
        u = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        v = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        w = "eng".equals(str3) || "userdebug".equals(str3);
        x = new AtomicReference();
        y = new AtomicLong();
        z = new ConcurrentLinkedQueue();
    }

    public static void a0() {
        while (true) {
            dmk dmkVar = (dmk) z.poll();
            if (dmkVar == null) {
                return;
            }
            y.getAndDecrement();
            znk znkVarA = dmkVar.a();
            tgl tglVarB = dmkVar.b();
            ygl yglVar = tglVarB.c;
            if ((yglVar != null && Boolean.TRUE.equals(yglVar.p0(xgl.g))) || znkVarA.E(tglVarB.a)) {
                znkVarA.G(tglVarB);
            }
        }
    }

    @Override // defpackage.znk
    public final boolean E(Level level) {
        return this.t == null || this.t.E(level);
    }

    @Override // defpackage.znk
    public final void G(tgl tglVar) {
        if (this.t != null) {
            this.t.G(tglVar);
            return;
        }
        if (y.incrementAndGet() > 20) {
            z.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        z.offer(new dmk(this, tglVar));
        if (this.t != null) {
            a0();
        }
    }

    @Override // defpackage.znk
    public final void I(RuntimeException runtimeException, tgl tglVar) {
        if (this.t != null) {
            this.t.I(runtimeException, tglVar);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
