package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.cinopsys.movieshows.feature.widget.WidgetUpdateAlarmReceiver;
import com.cinopsys.movieshows.feature.widget.anime.AnimeProgressProvider;
import com.cinopsys.movieshows.feature.widget.calendar.ShowsCalendarProvider;
import com.cinopsys.movieshows.feature.widget.calendar_anime.AnimeCalendarProvider;
import com.cinopsys.movieshows.feature.widget.calendar_movies.MoviesCalendarProvider;
import com.cinopsys.movieshows.feature.widget.movies.MovieWatchlistProvider;
import com.cinopsys.movieshows.feature.widget.progress.ShowsProgressProvider;
import com.cinopsys.movieshows.feature.widget.search.SearchWidgetProvider;
import com.cinopsys.movieshows.feature.widget.streak.StreakProvider;
import com.cinopsys.movieshows.feature.widget.upnext.UpNextProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public abstract class t8k {
    public static final ef8 a = new ef8("CinopsysWidget");
    public static final int b = 300000;
    public static final List c;
    public static final ArrayList d;
    public static final List e;
    public static final ExecutorService f;
    public static final AtomicBoolean g;
    public static final AtomicBoolean h;
    public static final AtomicBoolean i;

    static {
        List listO = bn1.O(ShowsProgressProvider.class, MovieWatchlistProvider.class, ShowsCalendarProvider.class, MoviesCalendarProvider.class, AnimeProgressProvider.class, AnimeCalendarProvider.class, UpNextProvider.class, StreakProvider.class);
        c = listO;
        d = ql2.g1(listO, SearchWidgetProvider.class);
        e = bn1.O(ShowsProgressProvider.class, AnimeProgressProvider.class, UpNextProvider.class);
        f = Executors.newSingleThreadExecutor(new s8k());
        g = new AtomicBoolean(false);
        h = new AtomicBoolean(false);
        i = new AtomicBoolean(false);
    }

    public static boolean a(Context context) {
        context.getClass();
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        ef8 ef8Var = a;
        if (appWidgetManager == null) {
            leg.g0(ef8Var.a, "Assuming widgets active to keep refresh loop alive", new IllegalStateException("AppWidgetManager unavailable"));
            return true;
        }
        try {
            List list = c;
            if (list != null && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) it.next()));
                appWidgetIds.getClass();
                if (appWidgetIds.length != 0) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            leg.g0(ef8Var.a, "hasActiveWidgets probe failed; assuming active", e2);
            return true;
        }
    }

    public static void b(Context context) {
        context.getClass();
        f(g, new cb2(context.getApplicationContext(), (byte) 6));
    }

    public static void c(Context context) {
        context.getClass();
        f(h, new zf2(context.getApplicationContext(), (byte) 16));
    }

    public static void d(Context context, Class cls) {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        if (appWidgetManager == null) {
            leg.g0(a.a, "Cannot request widget update", new IllegalStateException("AppWidgetManager unavailable"));
            return;
        }
        int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) cls));
        appWidgetIds.getClass();
        if (appWidgetIds.length == 0) {
            return;
        }
        context.sendBroadcast(new Intent(context, (Class<?>) cls).setAction("android.appwidget.action.APPWIDGET_UPDATE").putExtra("appWidgetIds", appWidgetIds));
    }

    public static void e(et5 et5Var) {
        f.execute(new yx(et5Var, (byte) 2));
    }

    public static void f(AtomicBoolean atomicBoolean, et5 et5Var) {
        if (atomicBoolean.compareAndSet(false, true)) {
            e(new uch((Object) atomicBoolean, (Object) et5Var, (byte) 9));
        }
    }

    public static void g(Context context) {
        context.getClass();
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            leg.g0(a.a, "Widget refresh disabled", new IllegalStateException("AlarmManager unavailable"));
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() + ((long) b);
        Intent intent = new Intent(context, (Class<?>) WidgetUpdateAlarmReceiver.class);
        intent.setAction("com.cinopsys.movieshows.widget.ALARM_UPDATE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 4001, intent, 201326592);
        broadcast.getClass();
        alarmManager.set(3, jElapsedRealtime, broadcast);
    }

    public static void h(Context context, List list) {
        context.getClass();
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            try {
                d(context, cls);
            } catch (Exception e2) {
                leg.g0(a.a, lra.p("requestUpdate failed for ", cls.getSimpleName(), "; continuing"), e2);
            }
        }
    }
}
