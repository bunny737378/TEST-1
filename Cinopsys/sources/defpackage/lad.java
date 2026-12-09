package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class lad extends bm9 {
    public final /* synthetic */ byte c = 1;
    public final Context d;

    public lad(Context context) {
        super(9, 10);
        this.d = context;
    }

    @Override // defpackage.bm9
    public final void a(rr5 rr5Var) {
        byte b = this.c;
        Context context = this.d;
        rr5Var.getClass();
        switch (b) {
            case 0:
                if (this.b >= 10) {
                    rr5Var.r(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                rr5Var.p("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    rr5Var.c();
                    try {
                        rr5Var.r(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                        rr5Var.r(new Object[]{"reschedule_needed", Long.valueOf(j2)});
                        sharedPreferences.edit().clear().apply();
                        rr5Var.w();
                        rr5Var.m();
                    } catch (Throwable th) {
                        rr5Var.m();
                        throw th;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i2 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    rr5Var.c();
                    try {
                        rr5Var.r(new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                        rr5Var.r(new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                        sharedPreferences2.edit().clear().apply();
                        rr5Var.w();
                        return;
                    } finally {
                        rr5Var.m();
                    }
                }
                return;
        }
    }

    public lad(Context context, int i, int i2) {
        super(i, i2);
        this.d = context;
    }
}
