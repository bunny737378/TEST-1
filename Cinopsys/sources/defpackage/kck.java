package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes.dex */
public final class kck implements cja {
    public final Context a;

    public kck(Context context) {
        context.getClass();
        this.a = context;
    }

    public final void a() {
        ef8 ef8Var = NotificationCheckWorker.p;
        Context context = this.a;
        context.getClass();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.a("notification_check_periodic");
        gck gckVarE2 = gck.e(context);
        gckVarE2.getClass();
        gckVarE2.a("notification_check_once");
        gck gckVarE3 = gck.e(context);
        gckVarE3.getClass();
        gckVarE3.a("notification_check_alarm");
        gck gckVarE4 = gck.e(context);
        gckVarE4.getClass();
        gckVarE4.a("notification_rearm");
        ad4.h(context, null);
        NotificationCheckWorker.p.getClass();
    }

    public final boolean b() {
        ActivityManager activityManager;
        return Build.VERSION.SDK_INT >= 28 && (activityManager = (ActivityManager) this.a.getSystemService(ActivityManager.class)) != null && activityManager.isBackgroundRestricted();
    }

    public final void c() {
        ef8 ef8Var = NotificationCheckWorker.p;
        Context context = this.a;
        context.getClass();
        lpa lpaVar = new lpa(NotificationCheckWorker.class);
        k3b[] k3bVarArr = {new k3b("rearm_only", Boolean.TRUE)};
        kn3 kn3Var = new kn3((byte) 0);
        k3b k3bVar = k3bVarArr[0];
        kn3Var.c((String) k3bVar.q, k3bVar.t);
        mpa mpaVar = (mpa) ((lpa) lpaVar.h(kn3Var.b())).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.d("notification_rearm", y05.q, mpaVar);
        NotificationCheckWorker.p.getClass();
    }

    public final boolean d() {
        Context context = this.a;
        context.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            if (!(Build.VERSION.SDK_INT < 33 || es.b(context, "android.permission.POST_NOTIFICATIONS") == 0)) {
                return true;
            }
        }
        return false;
    }
}
