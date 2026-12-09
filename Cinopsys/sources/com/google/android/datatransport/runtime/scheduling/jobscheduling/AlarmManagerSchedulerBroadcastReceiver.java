package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.ai2;
import defpackage.grb;
import defpackage.hsi;
import defpackage.pr0;
import defpackage.rhi;
import defpackage.tq0;
import defpackage.xl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        rhi.b(context);
        ai2 ai2VarA = pr0.a();
        ai2VarA.f0(queryParameter);
        ai2VarA.v = grb.b(iIntValue);
        if (queryParameter2 != null) {
            ai2VarA.u = Base64.decode(queryParameter2, 0);
        }
        tq0 tq0Var = rhi.a().d;
        ((Executor) tq0Var.e).execute(new hsi(tq0Var, ai2VarA.p(), i, new xl()));
    }
}
