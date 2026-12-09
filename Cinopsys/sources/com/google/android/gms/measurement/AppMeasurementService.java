package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import defpackage.a9l;
import defpackage.f4l;
import defpackage.k2l;
import defpackage.qal;
import defpackage.sbl;
import defpackage.w5l;
import defpackage.y0j;
import defpackage.z8a;
import defpackage.zwk;

/* JADX INFO: loaded from: classes2.dex */
public final class AppMeasurementService extends Service implements qal {
    public z8a q;

    @Override // defpackage.qal
    public final boolean a(int i) {
        return stopSelfResult(i);
    }

    @Override // defpackage.qal
    public final void b(Intent intent) {
        SparseArray sparseArray = y0j.a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray sparseArray2 = y0j.a;
        synchronized (sparseArray2) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
            if (wakeLock != null) {
                wakeLock.release();
                sparseArray2.remove(intExtra);
            } else {
                Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
            }
        }
    }

    @Override // defpackage.qal
    public final void c(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final z8a d() {
        z8a z8aVar = this.q;
        if (z8aVar != null) {
            return z8aVar;
        }
        z8a z8aVar2 = new z8a(this, (byte) 21);
        this.q = z8aVar2;
        return z8aVar2;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        z8a z8aVarD = d();
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new w5l(sbl.B((Service) z8aVarD.t));
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) d().t).getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", ((Service) d().t).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        z8a z8aVarD = d();
        if (intent == null) {
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Service service = (Service) z8aVarD.t;
        k2l k2lVar = f4l.a(service, null, null, null).x;
        f4l.m(k2lVar);
        String action = intent.getAction();
        k2lVar.F.c(Integer.valueOf(i2), action, "Local AppMeasurementService called. startId, action");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        a9l a9lVar = new a9l(z8aVarD, i2, k2lVar, intent);
        sbl sblVarB = sbl.B(service);
        sblVarB.g().j0(new zwk(z8aVarD, sblVarB, a9lVar));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }
}
