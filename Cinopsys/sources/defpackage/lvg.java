package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class lvg implements loa, h05 {
    public static final String B = df8.g("SystemFgDispatcher");
    public SystemForegroundService A;
    public final gck q;
    public final pck t;
    public final Object u = new Object();
    public bck v;
    public final LinkedHashMap w;
    public final HashMap x;
    public final HashMap y;
    public final na6 z;

    public lvg(Context context) {
        gck gckVarE = gck.e(context);
        this.q = gckVarE;
        this.t = gckVarE.d;
        this.v = null;
        this.w = new LinkedHashMap();
        this.y = new HashMap();
        this.x = new HashMap();
        this.z = new na6(gckVarE.j);
        gckVarE.f.a(this);
    }

    public static Intent c(Context context, bck bckVar, kp5 kp5Var) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", bckVar.a);
        intent.putExtra("KEY_GENERATION", bckVar.b);
        intent.putExtra("KEY_NOTIFICATION_ID", kp5Var.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kp5Var.b);
        intent.putExtra("KEY_NOTIFICATION", kp5Var.c);
        return intent;
    }

    @Override // defpackage.loa
    public final void a(bdk bdkVar, m63 m63Var) {
        if (m63Var instanceof l63) {
            String str = bdkVar.a;
            df8.e().a(B, "Constraints unmet for WorkSpec " + str);
            bck bckVarF = ual.F(bdkVar);
            int i = ((l63) m63Var).a;
            gck gckVar = this.q;
            gckVar.d.a.execute(new dag(gckVar.f, new v4g(bckVarF), true, i));
        }
    }

    @Override // defpackage.h05
    public final void b(bck bckVar, boolean z) {
        Map.Entry entry;
        synchronized (this.u) {
            u97 u97Var = ((bdk) this.x.remove(bckVar)) != null ? (u97) this.y.remove(bckVar) : null;
            if (u97Var != null) {
                u97Var.l(null);
            }
        }
        kp5 kp5Var = (kp5) this.w.remove(bckVar);
        if (bckVar.equals(this.v)) {
            if (this.w.size() > 0) {
                Iterator it = this.w.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.v = (bck) entry.getKey();
                if (this.A != null) {
                    kp5 kp5Var2 = (kp5) entry.getValue();
                    SystemForegroundService systemForegroundService = this.A;
                    int i = kp5Var2.a;
                    int i2 = kp5Var2.b;
                    Notification notification = kp5Var2.c;
                    systemForegroundService.getClass();
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 31) {
                        es.m(systemForegroundService, i, notification, i2);
                    } else if (i3 >= 29) {
                        ry.u(systemForegroundService, i, notification, i2);
                    } else {
                        systemForegroundService.startForeground(i, notification);
                    }
                    this.A.v.cancel(kp5Var2.a);
                }
            } else {
                this.v = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.A;
        if (kp5Var == null || systemForegroundService2 == null) {
            return;
        }
        df8.e().a(B, "Removing Notification (id: " + kp5Var.a + ", workSpecId: " + bckVar + ", notificationType: " + kp5Var.b);
        systemForegroundService2.v.cancel(kp5Var.a);
    }

    public final void d(Intent intent) {
        if (this.A == null) {
            ds.r("handleNotify was called on the destroyed dispatcher");
            return;
        }
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        bck bckVar = new bck(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        df8 df8VarE = df8.e();
        StringBuilder sbS = tb2.s("Notifying with (id:", intExtra, ", workSpecId: ", stringExtra, ", notificationType :");
        sbS.append(intExtra2);
        sbS.append(")");
        df8VarE.a(B, sbS.toString());
        if (notification == null) {
            ds.i("Notification passed in the intent was null.");
            return;
        }
        kp5 kp5Var = new kp5(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.w;
        linkedHashMap.put(bckVar, kp5Var);
        kp5 kp5Var2 = (kp5) linkedHashMap.get(this.v);
        if (kp5Var2 == null) {
            this.v = bckVar;
        } else {
            this.A.v.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i |= ((kp5) ((Map.Entry) it.next()).getValue()).b;
                }
                kp5Var = new kp5(kp5Var2.a, kp5Var2.c, i);
            } else {
                kp5Var = kp5Var2;
            }
        }
        SystemForegroundService systemForegroundService = this.A;
        int i2 = kp5Var.a;
        int i3 = kp5Var.b;
        Notification notification2 = kp5Var.c;
        systemForegroundService.getClass();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 31) {
            es.m(systemForegroundService, i2, notification2, i3);
        } else if (i4 >= 29) {
            ry.u(systemForegroundService, i2, notification2, i3);
        } else {
            systemForegroundService.startForeground(i2, notification2);
        }
    }

    public final void e() {
        this.A = null;
        synchronized (this.u) {
            Iterator it = this.y.values().iterator();
            while (it.hasNext()) {
                ((u97) it.next()).l(null);
            }
        }
        ssb ssbVar = this.q.f;
        synchronized (ssbVar.k) {
            ssbVar.j.remove(this);
        }
    }

    public final void f(int i, int i2) {
        df8.e().f(B, "Foreground service timed out, FGS type: " + i2);
        for (Map.Entry entry : this.w.entrySet()) {
            if (((kp5) entry.getValue()).b == i2) {
                bck bckVar = (bck) entry.getKey();
                gck gckVar = this.q;
                gckVar.d.a.execute(new dag(gckVar.f, new v4g(bckVar), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.A;
        if (systemForegroundService != null) {
            systemForegroundService.t = true;
            df8.e().a(SystemForegroundService.w, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf(i);
        }
    }
}
