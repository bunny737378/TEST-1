package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class svg implements mod {
    public static final String w = df8.g("SystemJobScheduler");
    public final Context q;
    public final JobScheduler t;
    public final rvg u;
    public final WorkDatabase v;

    public svg(Context context, WorkDatabase workDatabase, n33 n33Var) {
        JobScheduler jobSchedulerA = y97.a(context);
        rvg rvgVar = new rvg(context, n33Var.d);
        this.q = context;
        this.t = jobSchedulerA;
        this.u = rvgVar;
        this.v = workDatabase;
    }

    public static void a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            df8.e().d(w, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList b(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        String str = y97.a;
        jobScheduler.getClass();
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
            allPendingJobs.getClass();
        } catch (Throwable th) {
            df8.e().d(y97.a, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static bck f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new bck(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.mod
    public final boolean c() {
        return true;
    }

    @Override // defpackage.mod
    public final void d(String str) {
        ArrayList arrayList;
        Context context = this.q;
        JobScheduler jobScheduler = this.t;
        ArrayList arrayListB = b(context, jobScheduler);
        if (arrayListB == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = arrayListB.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListB.get(i);
                i++;
                JobInfo jobInfo = (JobInfo) obj;
                bck bckVarF = f(jobInfo);
                if (bckVarF != null && str.equals(bckVarF.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            int iIntValue = ((Integer) obj2).intValue();
            df8.e().a(w, "Cancelling work ID " + str + ", Job ID " + iIntValue);
            a(jobScheduler, iIntValue);
        }
        ovg ovgVarT = this.v.t();
        ovgVarT.getClass();
        str.getClass();
        bki.P(ovgVarT.a, false, true, new e60(str, (byte) 8));
    }

    @Override // defpackage.mod
    public final void e(bdk... bdkVarArr) {
        int iIntValue;
        WorkDatabase workDatabase = this.v;
        vs6 vs6Var = new vs6(workDatabase);
        byte b = 0;
        for (bdk bdkVar : bdkVarArr) {
            workDatabase.b();
            try {
                gdk gdkVarW = workDatabase.w();
                String str = bdkVar.a;
                bdk bdkVarE = gdkVarW.e(str);
                String str2 = w;
                if (bdkVarE == null) {
                    df8.e().h(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.p();
                } else if (bdkVarE.b != dck.q) {
                    df8.e().h(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.p();
                } else {
                    bck bckVarF = ual.F(bdkVar);
                    int i = bckVarF.b;
                    String str3 = bckVarF.a;
                    ovg ovgVarT = workDatabase.t();
                    ovgVarT.getClass();
                    str3.getClass();
                    mvg mvgVar = (mvg) bki.P(ovgVarT.a, true, false, new nvg(str3, i, b));
                    if (mvgVar != null) {
                        iIntValue = mvgVar.c;
                    } else {
                        Object objN = vs6Var.a.n(new q23(vs6Var, (byte) 3));
                        objN.getClass();
                        iIntValue = ((Number) objN).intValue();
                    }
                    if (mvgVar == null) {
                        mvg mvgVar2 = new mvg(i, iIntValue, str3);
                        ovg ovgVarT2 = workDatabase.t();
                        ovgVarT2.getClass();
                        bki.P(ovgVarT2.a, false, true, new i2b(ovgVarT2, mvgVar2, (byte) 12));
                    }
                    g(bdkVar, iIntValue);
                    workDatabase.p();
                }
                workDatabase.l();
            } catch (Throwable th) {
                workDatabase.l();
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(bdk bdkVar, int i) {
        List<JobInfo> allPendingJobs;
        JobInfo jobInfoA = this.u.a(bdkVar, i);
        df8 df8VarE = df8.e();
        StringBuilder sb = new StringBuilder("Scheduling work ID ");
        String str = bdkVar.a;
        sb.append(str);
        sb.append(" (");
        sb.append(bdkVar.c);
        sb.append("), Job ID ");
        sb.append(i);
        String string = sb.toString();
        String str2 = w;
        df8VarE.a(str2, string);
        Object[] objArr = 0;
        try {
            if (this.t.schedule(jobInfoA) == 0) {
                df8.e().h(str2, "Unable to schedule work ID " + str);
                if (bdkVar.q && bdkVar.r == hua.q) {
                    bdkVar.q = false;
                    df8.e().a(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                    g(bdkVar, i);
                }
            }
        } catch (IllegalStateException e) {
            String str3 = y97.a;
            int i2 = Build.VERSION.SDK_INT;
            int i3 = i2 >= 31 ? 150 : 100;
            int size = ((List) bki.P(this.v.w().a, true, false, new bwj((byte) 17, objArr == true ? 1 : 0))).size();
            Context context = this.q;
            String strJ = "<faulty JobScheduler failed to getPendingJobs>";
            if (i2 >= 34) {
                JobScheduler jobSchedulerA = y97.a(context);
                try {
                    allPendingJobs = jobSchedulerA.getAllPendingJobs();
                    allPendingJobs.getClass();
                } catch (Throwable th) {
                    df8.e().d(y97.a, "getAllPendingJobs() is not reliable on this device.", th);
                    allPendingJobs = null;
                }
                if (allPendingJobs != null) {
                    ArrayList arrayListB = b(context, jobSchedulerA);
                    int size2 = arrayListB != null ? allPendingJobs.size() - arrayListB.size() : 0;
                    String strJ2 = size2 == 0 ? null : bjb.j(size2, " of which are not owned by WorkManager");
                    Object systemService = context.getSystemService("jobscheduler");
                    systemService.getClass();
                    ArrayList arrayListB2 = b(context, (JobScheduler) systemService);
                    int size3 = arrayListB2 != null ? arrayListB2.size() : 0;
                    strJ = ql2.R0(ze0.M0(new String[]{bjb.j(allPendingJobs.size(), " jobs in \"androidx.work.systemjobscheduler\" namespace"), strJ2, size3 != 0 ? bjb.j(size3, " from WorkManager in the default namespace") : null}), ",\n", null, null, null, 62);
                }
            } else {
                ArrayList arrayListB3 = b(context, y97.a(context));
                if (arrayListB3 != null) {
                    strJ = bjb.j(arrayListB3.size(), " jobs from WorkManager");
                }
            }
            String strR = bjb.r(tb2.s("JobScheduler ", i3, " job limit exceeded.\nIn JobScheduler there are ", strJ, ".\nThere are "), size, " jobs tracked by WorkManager's database;\nthe Configuration limit is 20.");
            df8.e().c(str2, strR);
            throw new IllegalStateException(strR, e);
        } catch (Throwable th2) {
            df8.e().d(str2, "Unable to schedule " + bdkVar, th2);
        }
    }
}
