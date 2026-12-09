package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.cinopsys.movieshows.feature.widget.WidgetUpdateAlarmReceiver;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zf2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;

    public /* synthetic */ zf2(Context context, byte b) {
        this.q = b;
        this.t = context;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        Context context = this.t;
        switch (b) {
            case 0:
                try {
                    ef8 ef8Var = t8k.a;
                    context.getClass();
                    if (!t8k.a(context)) {
                        Object systemService = context.getSystemService("alarm");
                        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
                        if (alarmManager != null) {
                            Intent intent = new Intent(context, (Class<?>) WidgetUpdateAlarmReceiver.class);
                            intent.setAction("com.cinopsys.movieshows.widget.ALARM_UPDATE");
                            PendingIntent broadcast = PendingIntent.getBroadcast(context, 4001, intent, 201326592);
                            broadcast.getClass();
                            alarmManager.cancel(broadcast);
                        } else {
                            leg.g0(t8k.a.a, "Cannot cancel widget refresh alarm", new IllegalStateException("AlarmManager unavailable"));
                        }
                    }
                } catch (Exception e) {
                    leg.g0(xf2.a.a, "onDisabled cleanup failed; alarm may persist until next reboot", e);
                }
                break;
            case 1:
                ez1.P(context, "https://www.cinopsysapp.com/terms");
                break;
            case 2:
                Uri uri = Uri.parse("package:" + context.getPackageName());
                uri.getClass();
                context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri));
                break;
            case 3:
                if (Build.VERSION.SDK_INT >= 31) {
                    Uri uri2 = Uri.parse("package:" + context.getPackageName());
                    uri2.getClass();
                    context.startActivity(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", uri2));
                }
                break;
            case 4:
                ez1.P(context, "https://trakt.tv");
                break;
            case 5:
                ez1.P(context, "https://simkl.com");
                break;
            case 6:
                ez1.P(context, "https://mdblist.com");
                break;
            case 7:
                ez1.P(context, "https://wetrakr.com");
                break;
            case 8:
                ez1.P(context, "https://www.themoviedb.org/");
                break;
            case 9:
                ez1.P(context, "https://www.justwatch.com/");
                break;
            case 10:
                ez1.P(context, "https://www.cinopsysapp.com/privacy");
                break;
            case 11:
                ez1.P(context, "https://www.cinopsysapp.com/terms");
                break;
            case 12:
                ez1.P(context, "https://app.trakt.tv/lists/smart/create");
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ez1.P(context, "https://www.cinopsysapp.com/privacy");
                break;
            case 14:
                ez1.P(context, "https://www.cinopsysapp.com/terms");
                break;
            case 15:
                ef8 ef8Var2 = t8k.a;
                context.getClass();
                t8k.g(context);
                break;
            default:
                ef8 ef8Var3 = t8k.a;
                context.getClass();
                t8k.h(context, t8k.e);
                break;
        }
        return woiVar;
        return woiVar;
    }
}
