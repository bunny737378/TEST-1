package defpackage;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wo5 implements Runnable {
    public static final String w = df8.g("ForceStopRunnable");
    public static final long x = 315360000000L;
    public final Context q;
    public final gck t;
    public final vs6 u;
    public int v = 0;

    public wo5(Context context, gck gckVar) {
        this.q = context.getApplicationContext();
        this.t = gckVar;
        this.u = gckVar.g;
    }

    public static void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long jCurrentTimeMillis = System.currentTimeMillis() + x;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x01db  */
    public final void a() throws Throwable {
        boolean z;
        vs6 vs6Var = this.u;
        gck gckVar = this.t;
        n33 n33Var = gckVar.b;
        vs6 vs6Var2 = gckVar.g;
        WorkDatabase workDatabase = gckVar.c;
        String str = svg.w;
        Context context = this.q;
        JobScheduler jobSchedulerA = y97.a(context);
        ArrayList arrayListB = svg.b(context, jobSchedulerA);
        List list = (List) bki.P(workDatabase.t().a, true, false, new hnd((byte) 25));
        HashSet hashSet = new HashSet(arrayListB != null ? arrayListB.size() : 0);
        if (arrayListB != null && !arrayListB.isEmpty()) {
            int size = arrayListB.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB.get(i);
                i++;
                JobInfo jobInfo = (JobInfo) obj;
                bck bckVarF = svg.f(jobInfo);
                if (bckVarF != null) {
                    hashSet.add(bckVarF.a);
                } else {
                    svg.a(jobSchedulerA, jobInfo.getId());
                }
            }
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!hashSet.contains((String) it.next())) {
                    df8.e().a(svg.w, "Reconciling jobs");
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            workDatabase.b();
            try {
                gdk gdkVarW = workDatabase.w();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    gdkVarW.g((String) it2.next(), -1L);
                }
                workDatabase.p();
                workDatabase.l();
            } catch (Throwable th) {
                workDatabase.l();
                throw th;
            }
        }
        gdk gdkVarW2 = workDatabase.w();
        tck tckVarV = workDatabase.v();
        workDatabase.b();
        try {
            List<bdk> list2 = (List) bki.P(gdkVarW2.a, true, false, new wwi((byte) 7));
            boolean z2 = (list2 == null || list2.isEmpty()) ? false : true;
            if (z2) {
                for (bdk bdkVar : list2) {
                    dck dckVar = dck.q;
                    String str2 = bdkVar.a;
                    gdkVarW2.j(dckVar, str2);
                    gdkVarW2.k(-512, str2);
                    gdkVarW2.g(str2, -1L);
                }
            }
            bki.P(tckVarV.a, false, true, new wwi((byte) 6));
            workDatabase.p();
            workDatabase.l();
            boolean z3 = z2 || z;
            Long lA = vs6Var2.a.s().a("reschedule_needed");
            String str3 = w;
            if (lA != null && lA.longValue() == 1) {
                df8.e().a(str3, "Rescheduling Workers.");
                gckVar.i();
                vs6Var2.getClass();
                mpb mpbVar = new mpb(0L, "reschedule_needed");
                npb npbVarS = vs6Var2.a.s();
                bki.P(npbVarS.a, false, true, new i2b(npbVarS, mpbVar, (byte) 1));
                return;
            }
            try {
                int i2 = Build.VERSION.SDK_INT;
                int i3 = i2 >= 31 ? 570425344 : 536870912;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                if (i2 < 30) {
                    if (broadcast == null) {
                        b(context);
                        df8.e().a(str3, "Application was force-stopped, rescheduling.");
                        gckVar.i();
                        dvg dvgVar = n33Var.d;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        vs6Var.getClass();
                        mpb mpbVar2 = new mpb(Long.valueOf(jCurrentTimeMillis), "last_force_stop_ms");
                        npb npbVarS2 = vs6Var.a.s();
                        bki.P(npbVarS2.a, false, true, new i2b(npbVarS2, mpbVar2, (byte) 1));
                        return;
                    }
                    if (z3) {
                        df8.e().a(str3, "Found unfinished work, scheduling it.");
                        pod.b(n33Var, workDatabase, gckVar.e);
                    }
                }
                if (broadcast != null) {
                    broadcast.cancel();
                }
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    Long lA2 = vs6Var.a.s().a("last_force_stop_ms");
                    long jLongValue = lA2 != null ? lA2.longValue() : 0L;
                    for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                        ApplicationExitInfo applicationExitInfoA = qp3.a(historicalProcessExitReasons.get(i4));
                        if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jLongValue) {
                            df8.e().a(str3, "Application was force-stopped, rescheduling.");
                            gckVar.i();
                            dvg dvgVar2 = n33Var.d;
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            vs6Var.getClass();
                            mpb mpbVar3 = new mpb(Long.valueOf(jCurrentTimeMillis2), "last_force_stop_ms");
                            npb npbVarS3 = vs6Var.a.s();
                            bki.P(npbVarS3.a, false, true, new i2b(npbVarS3, mpbVar3, (byte) 1));
                            return;
                        }
                    }
                }
                if (z3) {
                    df8.e().a(str3, "Found unfinished work, scheduling it.");
                    pod.b(n33Var, workDatabase, gckVar.e);
                }
            } catch (IllegalArgumentException | SecurityException e) {
                df8.e().i(str3, "Ignoring exception", e);
            }
        } catch (Throwable th2) {
            workDatabase.l();
            throw th2;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.q;
        String str = w;
        gck gckVar = this.t;
        n33 n33Var = gckVar.b;
        try {
            n33Var.getClass();
            df8.e().a(str, "The default process name was not specified.");
            if (!leg.x0(context)) {
                df8.e().c(str, "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialize WorkManager from directBootAware components. See https://developer.android.com/training/articles/direct-boot");
                IllegalStateException illegalStateException = new IllegalStateException("WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialize WorkManager from directBootAware components. See https://developer.android.com/training/articles/direct-boot");
                n33Var.getClass();
                throw illegalStateException;
            }
            while (true) {
                try {
                    dtk.w(context);
                    df8.e().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        gckVar.h();
                        return;
                    } catch (SQLiteException e) {
                        this.v++;
                        if (this.v >= 3) {
                            if (!(e instanceof SQLiteAccessPermException) && !(e instanceof SQLiteCantOpenDatabaseException) && !(e instanceof SQLiteConstraintException) && !(e instanceof SQLiteDatabaseCorruptException) && !(e instanceof SQLiteDatabaseLockedException) && !(e instanceof SQLiteDiskIOException) && !(e instanceof SQLiteFullException) && !(e instanceof SQLiteTableLockedException)) {
                                throw e;
                            }
                            df8.e().d(str, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            IllegalStateException illegalStateException2 = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                            n33Var.getClass();
                            throw illegalStateException2;
                        }
                        long j = ((long) this.v) * 300;
                        df8.e().b(str, "Retrying after " + j, e);
                        try {
                            Thread.sleep(((long) this.v) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    df8.e().c(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException3 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    n33Var.getClass();
                    throw illegalStateException3;
                }
            }
        } catch (Throwable th) {
            gckVar.h();
            throw th;
        }
    }
}
