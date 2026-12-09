package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import defpackage.bck;
import defpackage.df8;
import defpackage.ds;
import defpackage.dvg;
import defpackage.gck;
import defpackage.h05;
import defpackage.lra;
import defpackage.n50;
import defpackage.ssb;
import defpackage.v4g;
import defpackage.vgl;
import defpackage.y9e;
import defpackage.zt;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements h05 {
    public static final String w = df8.g("SystemJobService");
    public gck q;
    public final HashMap t = new HashMap();
    public final vgl u = new vgl((byte) 28);
    public y9e v;

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        ds.r(lra.p("Cannot invoke ", str, " on a background thread"));
    }

    public static bck c(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new bck(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.h05
    public final void b(bck bckVar, boolean z) {
        a("onExecuted");
        JobParameters jobParameters = (JobParameters) this.t.remove(bckVar);
        this.u.q(bckVar);
        if (jobParameters != null) {
            df8.e().a(w, bckVar.a + " executed on JobScheduler");
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            gck gckVarE = gck.e(getApplicationContext());
            this.q = gckVarE;
            ssb ssbVar = gckVarE.f;
            this.v = new y9e(ssbVar, gckVarE.d);
            ssbVar.a(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            df8.e().h(w, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        gck gckVar = this.q;
        if (gckVar != null) {
            ssb ssbVar = gckVar.f;
            synchronized (ssbVar.k) {
                ssbVar.j.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        a("onStartJob");
        gck gckVar = this.q;
        String str = w;
        if (gckVar == null) {
            df8.e().a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        bck bckVarC = c(jobParameters);
        if (bckVarC == null) {
            df8.e().c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap map = this.t;
        if (map.containsKey(bckVarC)) {
            df8.e().a(str, "Job is already being executed by SystemJobService: " + bckVarC);
            return false;
        }
        df8.e().a(str, "onStartJob for " + bckVarC);
        map.put(bckVarC, jobParameters);
        dvg dvgVar = new dvg((byte) 6);
        if (jobParameters.getTriggeredContentUris() != null) {
            Arrays.asList(jobParameters.getTriggeredContentUris());
        }
        if (jobParameters.getTriggeredContentAuthorities() != null) {
            Arrays.asList(jobParameters.getTriggeredContentAuthorities());
        }
        if (Build.VERSION.SDK_INT >= 28) {
            n50.g(jobParameters);
        }
        this.v.x(this.u.v(bckVarC), dvgVar);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean zContains;
        a("onStopJob");
        if (this.q == null) {
            df8.e().a(w, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        bck bckVarC = c(jobParameters);
        if (bckVarC == null) {
            df8.e().c(w, "WorkSpec id not found!");
            return false;
        }
        df8.e().a(w, "onStopJob for " + bckVarC);
        this.t.remove(bckVarC);
        v4g v4gVarQ = this.u.q(bckVarC);
        if (v4gVarQ != null) {
            int iQ = Build.VERSION.SDK_INT >= 31 ? zt.q(jobParameters) : -512;
            y9e y9eVar = this.v;
            y9eVar.getClass();
            y9eVar.y(v4gVarQ, iQ);
        }
        ssb ssbVar = this.q.f;
        String str = bckVarC.a;
        synchronized (ssbVar.k) {
            zContains = ssbVar.i.contains(str);
        }
        return !zContains;
    }
}
