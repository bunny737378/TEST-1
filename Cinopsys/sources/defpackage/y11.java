package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class y11 implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public static final y11 w = new y11();
    public final AtomicBoolean q = new AtomicBoolean();
    public final AtomicBoolean t = new AtomicBoolean();
    public final ArrayList u = new ArrayList();
    public boolean v = false;

    public static void b(Application application) {
        y11 y11Var = w;
        synchronized (y11Var) {
            if (!y11Var.v) {
                application.registerActivityLifecycleCallbacks(y11Var);
                application.registerComponentCallbacks(y11Var);
                y11Var.v = true;
            }
        }
    }

    public final void a(x11 x11Var) {
        synchronized (w) {
            this.u.add(x11Var);
        }
    }

    public final void c(boolean z) {
        synchronized (w) {
            ArrayList arrayList = this.u;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((x11) obj).a(z);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.q.compareAndSet(true, false);
        this.t.set(true);
        if (zCompareAndSet) {
            c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.q.compareAndSet(true, false);
        this.t.set(true);
        if (zCompareAndSet) {
            c(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.q.compareAndSet(false, true)) {
            this.t.set(true);
            c(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
