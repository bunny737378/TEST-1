package com.google.android.gms.measurement.api;

import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import defpackage.fvk;
import defpackage.hxk;
import defpackage.hyk;
import defpackage.kxk;
import defpackage.lyk;
import defpackage.mxk;
import defpackage.nb0;
import defpackage.uyk;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementSdk {
    public final uyk a;

    public AppMeasurementSdk(uyk uykVar) {
        this.a = uykVar;
    }

    public static AppMeasurementSdk getInstance(Context context) {
        return uyk.e(context, null).b;
    }

    public final void a(nb0 nb0Var) {
        uyk uykVar = this.a;
        ArrayList arrayList = uykVar.c;
        synchronized (arrayList) {
            for (int i = 0; i < arrayList.size(); i++) {
                if (nb0Var.equals(((Pair) arrayList.get(i)).first)) {
                    Log.w("FA", "OnEventListener already registered.");
                    return;
                }
            }
            lyk lykVar = new lyk(nb0Var);
            arrayList.add(new Pair(nb0Var, lykVar));
            if (uykVar.f != null) {
                try {
                    uykVar.f.registerOnMeasurementEventListener(lykVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            uykVar.c(new hxk(uykVar, lykVar));
        }
    }

    public void beginAdUnitExposure(String str) {
        uyk uykVar = this.a;
        uykVar.c(new kxk(uykVar, str, (byte) 0));
    }

    public void endAdUnitExposure(String str) {
        uyk uykVar = this.a;
        uykVar.c(new kxk(uykVar, str, (byte) 1));
    }

    public long generateEventId() {
        return this.a.g();
    }

    public String getAppInstanceId() {
        fvk fvkVar = new fvk();
        uyk uykVar = this.a;
        uykVar.c(new mxk(uykVar, fvkVar, (byte) 1));
        return fvkVar.f(50L);
    }

    public String getGmpAppId() {
        fvk fvkVar = new fvk();
        uyk uykVar = this.a;
        uykVar.c(new mxk(uykVar, fvkVar, (byte) 0));
        return fvkVar.f(500L);
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        uyk uykVar = this.a;
        uykVar.c(new hyk(uykVar, str, str2, bundle, true));
    }
}
