package defpackage;

import android.R;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public final class d36 extends e36 {
    public static final Object c = new Object();
    public static final d36 d = new d36();

    @Override // defpackage.e36
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        kik kikVarA = kik.a(super.a(i, googleApiActivity, "d"), googleApiActivity);
        AlertDialog alertDialogCreate = null;
        if (i != 0) {
            TypedValue typedValue = new TypedValue();
            googleApiActivity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
            AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(googleApiActivity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(googleApiActivity, 5) : null;
            if (builder == null) {
                builder = new AlertDialog.Builder(googleApiActivity);
            }
            builder.setMessage(bik.c(googleApiActivity, i));
            builder.setOnCancelListener(googleApiActivity2);
            String strB = bik.b(googleApiActivity, i);
            if (strB != null) {
                builder.setPositiveButton(strB, kikVarA);
            }
            String strF = bik.f(googleApiActivity, i);
            if (strF != null) {
                builder.setTitle(strF);
            }
            Log.w("GoogleApiAvailability", bjb.C(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
            alertDialogCreate = builder.create();
        }
        if (alertDialogCreate == null) {
            return;
        }
        ay4.a(alertDialogCreate, googleApiActivity2).show(googleApiActivity.getFragmentManager(), "GooglePlayServicesErrorDialog");
    }

    public final void d(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", tb2.k(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new mik(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = bik.e(context, i);
        String strD = bik.d(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        ual.p(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        aha ahaVar = new aha(context, null);
        ahaVar.p = true;
        ahaVar.c(16);
        ahaVar.e = aha.b(strE);
        zga zgaVar = new zga((byte) 0);
        zgaVar.d(strD);
        ahaVar.e(zgaVar);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = d26.h;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            d26.h = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            ahaVar.u.icon = context.getApplicationInfo().icon;
            ahaVar.i = 2;
            if (d26.E(context)) {
                ahaVar.b.add(new wga(resources.getString(com.cinopsys.movieshows.R.string.common_open_on_phone), pendingIntent));
            } else {
                ahaVar.g = pendingIntent;
            }
        } else {
            ahaVar.u.icon = R.drawable.stat_sys_warning;
            String string = resources.getString(com.cinopsys.movieshows.R.string.common_google_play_services_notification_ticker);
            ahaVar.u.tickerText = aha.b(string);
            ahaVar.u.when = System.currentTimeMillis();
            ahaVar.g = pendingIntent;
            ahaVar.f = aha.b(strD);
        }
        if (e9e.t()) {
            if (!e9e.t()) {
                w46.q();
                return;
            }
            synchronized (c) {
            }
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string2 = context.getResources().getString(com.cinopsys.movieshows.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(c36.a(string2));
            } else if (!string2.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string2);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            ahaVar.s = "com.google.android.gms.availability";
        }
        Notification notificationA = ahaVar.a();
        if (i == 1 || i == 2 || i == 3) {
            m46.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationA);
    }
}
