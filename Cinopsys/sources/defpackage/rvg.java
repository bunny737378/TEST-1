package defpackage;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class rvg {
    public static final String b = df8.g("SystemJobInfoConverter");
    public final ComponentName a;

    public rvg(Context context, dvg dvgVar) {
        this.a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JobInfo a(bdk bdkVar, int i) {
        int i2;
        String str;
        f63 f63Var = bdkVar.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", bdkVar.a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", bdkVar.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", bdkVar.c());
        JobInfo.Builder builder = new JobInfo.Builder(i, this.a);
        boolean z = f63Var.c;
        Set<e63> set = f63Var.i;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = f63Var.d;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        NetworkRequest networkRequest = f63Var.b.a;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 28 || networkRequest == null) {
            taa taaVar = f63Var.a;
            if (i3 < 30 || taaVar != taa.x) {
                int iOrdinal = taaVar.ordinal();
                if (iOrdinal == 0) {
                    i2 = 0;
                } else if (iOrdinal != 1) {
                    i2 = 2;
                    if (iOrdinal != 2) {
                        i2 = 3;
                        if (iOrdinal != 3) {
                            i2 = 4;
                            if (iOrdinal != 4 || i3 < 26) {
                                df8.e().a(b, "API version too low. Cannot convert network type value " + taaVar);
                                i2 = 1;
                            }
                        }
                    }
                } else {
                    i2 = 1;
                }
                extras.setRequiredNetworkType(i2);
            } else {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            l50.C(extras, networkRequest);
        }
        if (!z2) {
            extras.setBackoffCriteria(bdkVar.m, bdkVar.l == k31.t ? 0 : 1);
        }
        long jMax = Math.max(bdkVar.a() - System.currentTimeMillis(), 0L);
        if (i3 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!bdkVar.q) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (e63 e63Var : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(e63Var.a(), e63Var.b() ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(f63Var.g);
            extras.setTriggerContentMaxDelay(f63Var.h);
        }
        extras.setPersisted(false);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            extras.setRequiresBatteryNotLow(f63Var.e);
            extras.setRequiresStorageNotLow(f63Var.f);
        }
        Object[] objArr = bdkVar.k > 0;
        boolean z3 = jMax > 0;
        if (i4 >= 31 && bdkVar.q && objArr == false && !z3) {
            extras.setExpedited(true);
        }
        if (i4 >= 35 && (str = bdkVar.x) != null) {
            extras.setTraceTag(str);
        }
        return extras.build();
    }
}
