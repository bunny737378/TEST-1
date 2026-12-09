package com.cinopsys.movieshows.feature.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.e77;
import defpackage.ef8;
import defpackage.t8k;
import defpackage.uch;

/* JADX INFO: loaded from: classes2.dex */
public final class WidgetUpdateAlarmReceiver extends BroadcastReceiver {
    public static final ef8 a = new ef8("CinopsysWidget");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (e77.i(intent.getAction(), "com.cinopsys.movieshows.widget.ALARM_UPDATE")) {
            t8k.e(new uch(this, context.getApplicationContext(), goAsync()));
        }
    }
}
