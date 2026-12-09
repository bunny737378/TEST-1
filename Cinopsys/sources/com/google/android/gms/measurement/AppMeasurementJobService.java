package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import defpackage.bxk;
import defpackage.dvg;
import defpackage.k2l;
import defpackage.qal;
import defpackage.sbl;
import defpackage.ual;
import defpackage.uyk;
import defpackage.y9d;
import defpackage.z8a;
import defpackage.zwk;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class AppMeasurementJobService extends JobService implements qal {
    public z8a q;

    @Override // defpackage.qal
    public final boolean a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.qal
    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final z8a d() {
        z8a z8aVar = this.q;
        if (z8aVar != null) {
            return z8aVar;
        }
        z8a z8aVar2 = new z8a(this, (byte) 21);
        this.q = z8aVar2;
        return z8aVar2;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) d().t).getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", ((Service) d().t).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        JobParameters jobParameters2;
        z8a z8aVarD = d();
        Service service = (Service) z8aVarD.t;
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", String.format("onStartJob (jobId: %d) received action: %s", Integer.valueOf(jobParameters.getJobId()), string));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            ual.p(string);
            sbl sblVarB = sbl.B(service);
            k2l k2lVarD = sblVarB.d();
            dvg dvgVar = sblVarB.E.u;
            k2lVarD.F.b("Local AppMeasurementJobService called. action", string);
            jobParameters2 = jobParameters;
            sblVarB.g().j0(new zwk(z8aVarD, sblVarB, new y9d(z8aVarD, k2lVarD, jobParameters2, false, (byte) 16)));
        } else {
            jobParameters2 = jobParameters;
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        ual.p(string);
        uyk uykVarE = uyk.e(service, null);
        zwk zwkVar = new zwk(z8aVarD, jobParameters2, (byte) 28);
        uykVarE.getClass();
        uykVarE.c(new bxk(uykVarE, zwkVar));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }

    @Override // defpackage.qal
    public final void b(Intent intent) {
    }
}
