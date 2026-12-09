package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class tx implements Application.ActivityLifecycleCallbacks {
    public final double q;
    public final /* synthetic */ vx t;

    public tx(vx vxVar, bzc bzcVar) {
        this.t = vxVar;
        yyc yycVar = bzcVar.a;
        w25 w25Var = cv6.a;
        Object obj = yycVar.b.e.a.get(cv6.d);
        this.q = ((Number) (obj == null ? Double.valueOf(1.0d) : obj)).doubleValue();
    }

    public final void a(Context context) {
        long j;
        double d = this.q;
        if (d != 1.0d) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            vx vxVar = this.t;
            bzc bzcVar = (bzc) ((WeakReference) vxVar.b).get();
            if (bzcVar == null) {
                vxVar.f();
                return;
            }
            fzc fzcVarC = bzcVar.c();
            if (fzcVarC != null) {
                synchronized (fzcVarC.c) {
                    j = fzcVarC.a.a;
                }
                fzcVarC.c((long) (d * j));
            }
        }
    }

    public final void b(Context context) {
        long j;
        if (this.q != 1.0d) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
            vx vxVar = this.t;
            bzc bzcVar = (bzc) ((WeakReference) vxVar.b).get();
            if (bzcVar == null) {
                vxVar.f();
                return;
            }
            fzc fzcVarC = bzcVar.c();
            if (fzcVarC != null) {
                synchronized (fzcVarC.c) {
                    j = fzcVarC.a.a;
                }
                fzcVarC.c(j);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
