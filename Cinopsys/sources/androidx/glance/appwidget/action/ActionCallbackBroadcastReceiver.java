package androidx.glance.appwidget.action;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import defpackage.as4;
import defpackage.ez1;
import defpackage.f5;
import defpackage.h8e;
import defpackage.hc0;
import defpackage.ja3;
import defpackage.kd;
import defpackage.v2a;
import defpackage.xc4;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public class ActionCallbackBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context is null");
            }
            if (intent == null) {
                throw new IllegalArgumentException("Intent is null");
            }
            Bundle extras = intent.getExtras();
            if (extras == null) {
                throw new IllegalArgumentException("The intent must have action parameters extras.");
            }
            v2a v2aVarI = h8e.I(extras);
            String string = extras.getString("ActionCallbackBroadcastReceiver:callbackClass");
            if (string == null) {
                throw new IllegalArgumentException("The intent must contain a work class name string using extra: ActionCallbackBroadcastReceiver:callbackClass");
            }
            if (!intent.hasExtra("ActionCallbackBroadcastReceiver:appWidgetId")) {
                throw new IllegalArgumentException("To update the widget, the intent must contain the AppWidgetId integer using extra: ActionCallbackBroadcastReceiver:appWidgetId");
            }
            hc0 hc0Var = new hc0(extras.getInt("ActionCallbackBroadcastReceiver:appWidgetId"));
            if (as4.U(context, new f5((Object) string, (Object) hc0Var, (Object) v2aVarI, (byte) 2))) {
                return;
            }
            ez1.E(this, xc4.a, new kd((Object) context, (Object) string, (Object) hc0Var, (Object) v2aVarI, (ja3) null, (byte) 0));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            Log.e("GlanceAppWidget", "Error in Glance App Widget", th);
        }
    }
}
