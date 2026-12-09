package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.ai2;
import defpackage.grb;
import defpackage.hsi;
import defpackage.pr0;
import defpackage.rhi;
import defpackage.tq0;
import defpackage.xh1;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int q = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        rhi.b(getApplicationContext());
        ai2 ai2VarA = pr0.a();
        ai2VarA.f0(string);
        ai2VarA.v = grb.b(i);
        if (string2 != null) {
            ai2VarA.u = Base64.decode(string2, 0);
        }
        tq0 tq0Var = rhi.a().d;
        ((Executor) tq0Var.e).execute(new hsi(tq0Var, ai2VarA.p(), i2, new xh1(this, jobParameters, (byte) 13)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
