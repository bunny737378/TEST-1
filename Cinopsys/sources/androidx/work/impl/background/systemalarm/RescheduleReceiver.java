package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.df8;
import defpackage.gck;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String a = df8.g("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        df8.e().a(a, "Received intent " + intent);
        try {
            gck gckVarE = gck.e(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            gckVarE.getClass();
            synchronized (gck.m) {
                BroadcastReceiver.PendingResult pendingResult = gckVarE.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                gckVarE.i = pendingResultGoAsync;
                if (gckVarE.h) {
                    pendingResultGoAsync.finish();
                    gckVarE.i = null;
                }
            }
        } catch (IllegalStateException e) {
            df8.e().d(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
