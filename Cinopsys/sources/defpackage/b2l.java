package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;

/* JADX INFO: loaded from: classes.dex */
public final class b2l extends bzk {
    public JobScheduler u;
    public a0l v;

    @Override // defpackage.bzk
    public final boolean c0() {
        return true;
    }

    public final ksk d0() {
        a0l a0lVar = this.v;
        if (a0lVar != null) {
            return a0lVar;
        }
        a0l a0lVar2 = new a0l(this, (f4l) this.q, (byte) 1);
        this.v = a0lVar2;
        return a0lVar2;
    }

    public final void e0(long j) {
        a0();
        P();
        f4l f4lVar = (f4l) this.q;
        zrk zrkVar = f4lVar.v;
        Context context = f4lVar.q;
        k2l k2lVar = f4lVar.x;
        if (!zrkVar.j0(null, z0l.L)) {
            JobScheduler jobScheduler = this.u;
            if (jobScheduler != null && jobScheduler.getPendingJob(f0()) != null) {
                f4l.m(k2lVar);
                k2lVar.F.a("[sgtm] There's an existing pending job, skip this schedule.");
                return;
            }
            int iG0 = g0();
            if (iG0 != 2) {
                f4l.m(k2lVar);
                k2lVar.F.b("[sgtm] Not eligible for Scion upload", q8k.k(iG0));
                return;
            }
            if (f4lVar.v.j0(null, z0l.K) && j < zrk.c0() && !d0().c()) {
                d0().b(j);
            }
            f4l.m(k2lVar);
            h2l h2lVar = k2lVar.F;
            h2lVar.c(Long.valueOf(j), Integer.valueOf(f0()), "[sgtm] Scheduling Scion upload: delay millis, jobId");
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
            JobInfo jobInfoBuild = new JobInfo.Builder(f0(), new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j << 1).setExtras(persistableBundle).build();
            JobScheduler jobScheduler2 = this.u;
            ual.p(jobScheduler2);
            int iSchedule = jobScheduler2.schedule(jobInfoBuild);
            f4l.m(k2lVar);
            h2lVar.b("[sgtm] Scion upload job scheduled with result", iSchedule == 1 ? "SUCCESS" : "FAILURE");
            return;
        }
        a0();
        P();
        int iG1 = g0();
        if (iG1 != 2) {
            f4l.m(k2lVar);
            k2lVar.F.b("[sgtm] Not eligible for Scion upload", q8k.k(iG1));
            return;
        }
        if (j < zrk.c0() && !d0().c()) {
            d9l d9lVar = f4lVar.G;
            f4l.m(d9lVar);
            if (d9lVar.d0()) {
                d0().b(j);
            }
        }
        JobScheduler jobScheduler3 = this.u;
        if (jobScheduler3 != null && jobScheduler3.getPendingJob(f0()) != null) {
            f4l.m(k2lVar);
            k2lVar.F.a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        f4l.m(k2lVar);
        h2l h2lVar2 = k2lVar.F;
        h2lVar2.c(Long.valueOf(j), Integer.valueOf(f0()), "[sgtm] Scheduling Scion upload: delay millis, jobId");
        PersistableBundle persistableBundle2 = new PersistableBundle();
        persistableBundle2.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo jobInfoBuild2 = new JobInfo.Builder(f0(), new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j << 1).setExtras(persistableBundle2).build();
        JobScheduler jobScheduler4 = this.u;
        ual.p(jobScheduler4);
        int iSchedule2 = jobScheduler4.schedule(jobInfoBuild2);
        f4l.m(k2lVar);
        h2lVar2.b("[sgtm] Scion upload job scheduled with result", iSchedule2 == 1 ? "SUCCESS" : "FAILURE");
    }

    public final int f0() {
        return "measurement-client".concat(String.valueOf(((f4l) this.q).q.getPackageName())).hashCode();
    }

    public final int g0() {
        f4l f4lVar = (f4l) this.q;
        a0();
        P();
        if (this.u == null) {
            return 7;
        }
        Boolean boolL0 = f4lVar.v.l0("google_analytics_sgtm_upload_enabled");
        if (!(boolL0 == null ? false : boolL0.booleanValue())) {
            return 8;
        }
        if (f4lVar.q().B < 119000) {
            return 6;
        }
        if (gcl.w0(f4lVar.q)) {
            return !f4lVar.o().g0() ? 5 : 2;
        }
        return 3;
    }
}
