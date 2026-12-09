package com.cinopsys.movieshows.feature.widget;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.cinopsys.movieshows.R;
import defpackage.aha;
import defpackage.ef8;
import defpackage.gn2;
import defpackage.ja3;
import defpackage.kp5;

/* JADX INFO: loaded from: classes2.dex */
public final class WidgetMarkWatchedWorker extends CoroutineWorker {
    public final ef8 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetMarkWatchedWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.g = new ef8("CinopsysWidget");
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[Catch: Exception -> 0x01af, SYNTHETIC, TRY_LEAVE, TryCatch #1 {Exception -> 0x01af, blocks: (B:13:0x003a, B:92:0x01ae, B:16:0x0043, B:76:0x016c, B:24:0x0064, B:72:0x0154, B:89:0x0196, B:27:0x006e, B:55:0x00f7, B:64:0x0127, B:83:0x017b), top: B:98:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0154 A[Catch: Exception -> 0x01af, TRY_ENTER, TryCatch #1 {Exception -> 0x01af, blocks: (B:13:0x003a, B:92:0x01ae, B:16:0x0043, B:76:0x016c, B:24:0x0064, B:72:0x0154, B:89:0x0196, B:27:0x006e, B:55:0x00f7, B:64:0x0127, B:83:0x017b), top: B:98:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0196 A[Catch: Exception -> 0x01af, TryCatch #1 {Exception -> 0x01af, blocks: (B:13:0x003a, B:92:0x01ae, B:16:0x0043, B:76:0x016c, B:24:0x0064, B:72:0x0154, B:89:0x0196, B:27:0x006e, B:55:0x00f7, B:64:0x0127, B:83:0x017b), top: B:98:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01ae A[Catch: Exception -> 0x01af, TRY_LEAVE, TryCatch #1 {Exception -> 0x01af, blocks: (B:13:0x003a, B:92:0x01ae, B:16:0x0043, B:76:0x016c, B:24:0x0064, B:72:0x0154, B:89:0x0196, B:27:0x006e, B:55:0x00f7, B:64:0x0127, B:83:0x017b), top: B:98:0x002d }] */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014b, code lost:
    
        if (r9.b(r11, r2) != r7) goto L69;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.ja3 r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cinopsys.movieshows.feature.widget.WidgetMarkWatchedWorker.c(ja3):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public final Object e(ja3 ja3Var) {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        if (i >= 26) {
            gn2.b();
            NotificationChannel notificationChannel = new NotificationChannel("widget_actions", "Widget Actions", 2);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        aha ahaVar = new aha(context, "widget_actions");
        ahaVar.u.icon = R.drawable.ic_check_circle_outline;
        ahaVar.e = aha.b("Marking watched…");
        ahaVar.v = true;
        Notification notificationA = ahaVar.a();
        notificationA.getClass();
        if (i >= 34) {
            return new kp5(2001, notificationA, 2048);
        }
        return i >= 29 ? new kp5(2001, notificationA, 1) : new kp5(2001, notificationA, 0);
    }
}
