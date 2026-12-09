package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import defpackage.bf3;
import defpackage.cs7;
import defpackage.df8;
import defpackage.e5;
import defpackage.fsc;
import defpackage.gck;
import defpackage.l9e;
import defpackage.lvg;
import defpackage.ns7;
import defpackage.nz3;
import defpackage.ss7;
import defpackage.xw2;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class SystemForegroundService extends Service implements ns7 {
    public static final String w = df8.g("SystemFgService");
    public final fsc q = new fsc(this);
    public boolean t;
    public lvg u;
    public NotificationManager v;

    public final void a() {
        this.v = (NotificationManager) getApplicationContext().getSystemService("notification");
        lvg lvgVar = new lvg(getApplicationContext());
        this.u = lvgVar;
        if (lvgVar.A != null) {
            df8.e().c(lvg.B, "A callback already exists.");
        } else {
            lvgVar.A = this;
        }
    }

    public final void c() {
        fsc fscVar = this.q;
        fscVar.getClass();
        fscVar.o(cs7.ON_CREATE);
        super.onCreate();
    }

    public final void d() {
        fsc fscVar = this.q;
        fscVar.getClass();
        fscVar.o(cs7.ON_STOP);
        fscVar.o(cs7.ON_DESTROY);
        super.onDestroy();
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return (ss7) this.q.t;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        intent.getClass();
        fsc fscVar = this.q;
        fscVar.getClass();
        fscVar.o(cs7.ON_START);
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        c();
        a();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        d();
        this.u.e();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        fsc fscVar = this.q;
        fscVar.getClass();
        fscVar.o(cs7.ON_START);
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.t;
        String str = w;
        if (z) {
            df8.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.u.e();
            a();
            this.t = false;
        }
        if (intent == null) {
            return 3;
        }
        lvg lvgVar = this.u;
        lvgVar.getClass();
        String str2 = lvg.B;
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            df8.e().f(str2, "Started foreground service " + intent);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            lvgVar.t.a.execute(new nz3(lvgVar, stringExtra, (byte) 4));
            lvgVar.d(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            lvgVar.d(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            df8.e().f(str2, "Stopping foreground service");
            SystemForegroundService systemForegroundService = lvgVar.A;
            if (systemForegroundService == null) {
                return 3;
            }
            systemForegroundService.t = true;
            df8.e().a(str, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf(i2);
            return 3;
        }
        df8.e().f(str2, "Stopping foreground work for " + intent);
        String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
            return 3;
        }
        gck gckVar = lvgVar.q;
        UUID uuidFromString = UUID.fromString(stringExtra2);
        gckVar.getClass();
        uuidFromString.getClass();
        xw2 xw2Var = gckVar.b.g;
        l9e l9eVar = gckVar.d.a;
        l9eVar.getClass();
        bf3.O(xw2Var, "CancelWorkById", l9eVar, new e5(gckVar, uuidFromString, (byte) 28));
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.u.f(i, 2048);
    }

    public final void onTimeout(int i, int i2) {
        this.u.f(i, i2);
    }
}
