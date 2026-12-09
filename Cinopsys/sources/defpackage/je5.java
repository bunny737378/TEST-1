package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class je5 {
    public static final pv b = pv.d();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public je5(nd5 nd5Var, hgc hgcVar, wd5 wd5Var, hgc hgcVar2, RemoteConfigManager remoteConfigManager, f33 f33Var, SessionManager sessionManager) {
        Bundle bundle;
        if (nd5Var == null) {
            new ax6(new Bundle());
            return;
        }
        de5 de5Var = nd5Var.c;
        qhi qhiVar = qhi.K;
        qhiVar.v = nd5Var;
        nd5Var.a();
        qhiVar.H = de5Var.h;
        qhiVar.x = wd5Var;
        qhiVar.y = hgcVar2;
        qhiVar.A.execute(new n0(qhiVar, (byte) 14));
        nd5Var.a();
        Context context = nd5Var.a;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            Log.d("isEnabled", "No perf enable meta data found " + e.getMessage());
            bundle = null;
        }
        ax6 ax6Var = bundle != null ? new ax6(bundle) : new ax6();
        remoteConfigManager.setFirebaseRemoteConfigProvider(hgcVar);
        f33Var.b = ax6Var;
        f33.d.b = e9e.u(context);
        f33Var.c.c(context);
        sessionManager.setApplicationContext(context);
        Boolean boolF = f33Var.f();
        pv pvVar = b;
        if (pvVar.b) {
            if (boolF != null ? boolF.booleanValue() : nd5.c().h()) {
                nd5Var.a();
                String strConcat = "Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: ".concat(nal.t(de5Var.h, context.getPackageName()).concat("/trends?utm_source=perf-android-sdk&utm_medium=android-ide"));
                if (pvVar.b) {
                    pvVar.a.getClass();
                    Log.i("FirebasePerformance", strConcat);
                }
            }
        }
    }
}
