package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import defpackage.f4l;
import defpackage.j7k;
import defpackage.k2l;
import defpackage.y0j;

/* JADX INFO: loaded from: classes2.dex */
public final class AppMeasurementReceiver extends y0j {
    public j7k c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.c == null) {
            this.c = new j7k();
        }
        k2l k2lVar = f4l.a(context, null, null, null).x;
        f4l.m(k2lVar);
        if (intent == null) {
            k2lVar.A.a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        k2lVar.F.b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                k2lVar.A.a("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        k2lVar.F.a("Starting wakeful intent.");
        SparseArray sparseArray = y0j.a;
        synchronized (sparseArray) {
            int i = y0j.b;
            int i2 = i + 1;
            y0j.b = i2;
            if (i2 <= 0) {
                y0j.b = 1;
            }
            className.putExtra("androidx.contentpager.content.wakelockid", i);
            ComponentName componentNameStartService = context.startService(className);
            if (componentNameStartService == null) {
                return;
            }
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
            wakeLockNewWakeLock.setReferenceCounted(false);
            wakeLockNewWakeLock.acquire(60000L);
            sparseArray.put(i, wakeLockNewWakeLock);
        }
    }
}
