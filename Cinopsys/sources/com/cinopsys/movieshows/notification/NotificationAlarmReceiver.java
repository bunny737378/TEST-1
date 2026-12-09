package com.cinopsys.movieshows.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;
import defpackage.bki;
import defpackage.e77;
import defpackage.ef8;
import defpackage.gck;
import defpackage.lpa;
import defpackage.mpa;
import defpackage.y05;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationAlarmReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        try {
            if (!e77.i(intent.getAction(), "com.cinopsys.movieshows.action.NOTIFICATION_ALARM")) {
                ef8 ef8Var = NotificationCheckWorker.p;
                bki.Y(context);
                return;
            }
            ef8 ef8Var2 = NotificationCheckWorker.p;
            lpa lpaVar = new lpa(NotificationCheckWorker.class);
            if (Build.VERSION.SDK_INT >= 31) {
                lpaVar.f();
            }
            mpa mpaVar = (mpa) lpaVar.b();
            gck gckVarE = gck.e(context);
            gckVarE.getClass();
            gckVarE.d("notification_check_alarm", y05.v, mpaVar);
            NotificationCheckWorker.p.getClass();
        } catch (LinkageError e) {
            Log.w("NotificationAlarm", "WorkManager unavailable; skipping the notification check", e);
        }
    }
}
