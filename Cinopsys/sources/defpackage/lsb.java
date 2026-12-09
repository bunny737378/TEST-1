package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class lsb extends dp4 {
    final /* synthetic */ msb this$0;

    public static final class a extends dp4 {
        final /* synthetic */ msb this$0;

        public a(msb msbVar) {
            this.this$0 = msbVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            msb msbVar = this.this$0;
            int i = msbVar.q + 1;
            msbVar.q = i;
            if (i == 1 && msbVar.v) {
                msbVar.x.d(cs7.ON_START);
                msbVar.v = false;
            }
        }
    }

    public lsb(msb msbVar) {
        this.this$0 = msbVar;
    }

    @Override // defpackage.dp4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            int i = v9d.t;
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((v9d) fragmentFindFragmentByTag).q = this.this$0.z;
        }
    }

    @Override // defpackage.dp4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        msb msbVar = this.this$0;
        int i = msbVar.t - 1;
        msbVar.t = i;
        if (i == 0) {
            Handler handler = msbVar.w;
            handler.getClass();
            handler.postDelayed(msbVar.y, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        es.h(activity, new a(this.this$0));
    }

    @Override // defpackage.dp4, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        msb msbVar = this.this$0;
        int i = msbVar.q - 1;
        msbVar.q = i;
        if (i == 0 && msbVar.u) {
            msbVar.x.d(cs7.ON_STOP);
            msbVar.v = true;
        }
    }
}
