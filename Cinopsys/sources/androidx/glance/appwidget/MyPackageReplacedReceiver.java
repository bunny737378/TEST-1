package androidx.glance.appwidget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.as4;
import defpackage.ds;
import defpackage.ez1;
import defpackage.g5a;
import defpackage.md9;
import defpackage.xc4;

/* JADX INFO: loaded from: classes2.dex */
public class MyPackageReplacedReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null) {
            ds.r("onReceive context is null");
            return;
        }
        if (intent == null) {
            ds.r("onReceive intent is null");
        } else {
            if (as4.U(context, new md9((byte) 27))) {
                return;
            }
            ez1.E(this, xc4.a, new g5a(context, null));
        }
    }
}
