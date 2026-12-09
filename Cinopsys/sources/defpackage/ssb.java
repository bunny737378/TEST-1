package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class ssb {
    public static final String l = df8.g("Processor");
    public final Context b;
    public final n33 c;
    public final pck d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    public ssb(Context context, n33 n33Var, pck pckVar, WorkDatabase workDatabase) {
        this.b = context;
        this.c = n33Var;
        this.d = pckVar;
        this.e = workDatabase;
    }

    public static boolean d(String str, vdk vdkVar, int i) {
        String str2 = l;
        if (vdkVar == null) {
            df8.e().a(str2, "WorkerWrapper could not be found for " + str);
            return false;
        }
        vdkVar.l.H(new ldk(i));
        df8 df8VarE = df8.e();
        StringBuilder sbU = lra.u("WorkerWrapper interrupted for ", str, " (");
        sbU.append(vdkVar.a.c);
        sbU.append("), reason: ");
        sbU.append(i);
        df8VarE.a(str2, sbU.toString());
        return true;
    }

    public final void a(h05 h05Var) {
        synchronized (this.k) {
            this.j.add(h05Var);
        }
    }

    public final vdk b(String str) {
        vdk vdkVar = (vdk) this.f.remove(str);
        boolean z = vdkVar != null;
        if (!z) {
            vdkVar = (vdk) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                if (this.f.isEmpty()) {
                    Context context = this.b;
                    String str2 = lvg.B;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.b.startService(intent);
                    } catch (Throwable th) {
                        df8.e().d(l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.a = null;
                    }
                }
            }
        }
        return vdkVar;
    }

    public final vdk c(String str) {
        vdk vdkVar = (vdk) this.f.get(str);
        return vdkVar == null ? (vdk) this.g.get(str) : vdkVar;
    }
}
