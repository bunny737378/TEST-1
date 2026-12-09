package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.df8;
import defpackage.gck;
import defpackage.lpa;
import defpackage.mpa;

/* JADX INFO: loaded from: classes2.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = df8.g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        df8 df8VarE = df8.e();
        String str = a;
        df8VarE.a(str, "Requesting diagnostics");
        try {
            context.getClass();
            gck gckVarE = gck.e(context);
            gckVarE.getClass();
            gckVarE.b((mpa) new lpa(DiagnosticsWorker.class).b());
        } catch (IllegalStateException e) {
            df8.e().d(str, "WorkManager is not initialized", e);
        }
    }
}
