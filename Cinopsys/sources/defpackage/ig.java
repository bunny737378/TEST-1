package defpackage;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class ig implements Application.ActivityLifecycleCallbacks {
    public Object q;
    public Activity t;
    public final int u;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;

    public ig(Activity activity) {
        this.t = activity;
        this.u = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.t == activity) {
            this.t = null;
            this.w = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.w || this.x || this.v) {
            return;
        }
        Object obj = this.q;
        try {
            Object obj2 = jg.c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.u) {
                jg.g.postAtFrontOfQueue(new zwk(jg.b.get(activity), obj2, (byte) 4));
                this.x = true;
                this.q = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.t == activity) {
            this.v = true;
        }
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
