package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final class fhb {
    public static final ef8 c = new ef8("PersonReleaseCheckStep");
    public final ehb a;
    public final Context b;

    public fhb(ehb ehbVar, Context context) {
        ehbVar.getClass();
        context.getClass();
        this.a = ehbVar;
        this.b = context;
    }

    public final void a(int i, String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        Context context = this.b;
        intent.setClass(context, MainActivity.class);
        intent.setFlags(335544320);
        PendingIntent activity = PendingIntent.getActivity(context, i, intent, 201326592);
        aha ahaVar = new aha(context, "upcoming_releases_channel");
        ahaVar.u.icon = R.drawable.ic_notification;
        ahaVar.e = aha.b(str2);
        ahaVar.f = aha.b(str3);
        ahaVar.i = 0;
        ahaVar.g = activity;
        zga zgaVar = new zga((byte) 0);
        zgaVar.d(str3);
        ahaVar.e(zgaVar);
        ahaVar.c(16);
        try {
            oha.b(context).c(i, ahaVar.a());
        } catch (SecurityException e) {
            ef8 ef8Var = c;
            ef8Var.getClass();
            leg.g0(ef8Var.a, "No permission to show person release notification", e);
        }
    }
}
