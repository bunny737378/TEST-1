package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final class j2l extends bbl {
    public final AlarmManager v;
    public a0l w;
    public Integer x;

    public j2l(sbl sblVar) {
        super(sblVar);
        this.v = (AlarmManager) ((f4l) this.q).q.getSystemService("alarm");
    }

    @Override // defpackage.bbl
    public final void d0() {
        f4l f4lVar = (f4l) this.q;
        AlarmManager alarmManager = this.v;
        if (alarmManager != null) {
            Context context = f4lVar.q;
            Intent action = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD");
            int i = vuk.a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, action, 67108864));
        }
        JobScheduler jobScheduler = (JobScheduler) f4lVar.q.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(f0());
        }
    }

    public final void e0() {
        b0();
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.F.a("Unscheduling upload");
        AlarmManager alarmManager = this.v;
        if (alarmManager != null) {
            Context context = f4lVar.q;
            Intent action = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD");
            int i = vuk.a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, action, 67108864));
        }
        a0l a0lVar = this.w;
        if (a0lVar == null) {
            a0lVar = new a0l(this, this.t.E, (byte) 2);
            this.w = a0lVar;
        }
        a0lVar.d();
        JobScheduler jobScheduler = (JobScheduler) f4lVar.q.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(f0());
        }
    }

    public final int f0() {
        Integer numValueOf = this.x;
        if (numValueOf == null) {
            numValueOf = Integer.valueOf("measurement".concat(String.valueOf(((f4l) this.q).q.getPackageName())).hashCode());
            this.x = numValueOf;
        }
        return numValueOf.intValue();
    }
}
