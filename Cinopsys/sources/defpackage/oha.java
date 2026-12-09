package defpackage;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class oha {
    public static String d;
    public static nha g;
    public final Context a;
    public final NotificationManager b;
    public static final Object c = new Object();
    public static HashSet e = new HashSet();
    public static final Object f = new Object();

    public oha(Context context) {
        this.a = context;
        this.b = (NotificationManager) context.getSystemService("notification");
    }

    public static oha b(Context context) {
        return new oha(context);
    }

    public final boolean a() {
        return this.b.areNotificationsEnabled();
    }

    public final void c(int i, Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
            this.b.notify(null, i, notification);
            return;
        }
        kha khaVar = new kha(this.a.getPackageName(), i, notification);
        synchronized (f) {
            nha nhaVar = g;
            if (nhaVar == null) {
                nhaVar = new nha(this.a.getApplicationContext());
                g = nhaVar;
            }
            nhaVar.t.obtainMessage(0, khaVar).sendToTarget();
        }
        this.b.cancel(null, i);
    }
}
