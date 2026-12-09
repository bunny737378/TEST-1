package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes2.dex */
public final class zp5 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ aq5 t;

    public /* synthetic */ zp5(aq5 aq5Var, byte b) {
        this.q = b;
        this.t = aq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        aq5 aq5Var = this.t;
        switch (b) {
            case 0:
                ViewParent parent = aq5Var.v.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                aq5Var.a();
                View view = aq5Var.v;
                if (view.isEnabled() && !view.isLongClickable() && aq5Var.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    aq5Var.y = true;
                    break;
                }
                break;
        }
    }
}
