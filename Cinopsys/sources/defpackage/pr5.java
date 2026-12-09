package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class pr5 {
    public static final pv e = pv.d();
    public final Activity a;
    public final p26 b;
    public final HashMap c;
    public boolean d;

    public pr5(Activity activity) {
        p26 p26Var = new p26((byte) 15);
        HashMap map = new HashMap();
        this.d = false;
        this.a = activity;
        this.b = p26Var;
        this.c = map;
    }

    public final rra a() {
        boolean z = this.d;
        pv pvVar = e;
        if (!z) {
            pvVar.a("No recording has been started.");
            return new rra();
        }
        SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) ((bc4) this.b.t).c;
        if (sparseIntArrayArr == null) {
            pvVar.a("FrameMetricsAggregator.mMetrics is uninitialized.");
            return new rra();
        }
        if (sparseIntArrayArr[0] != null) {
            return new rra(cs4.y(sparseIntArrayArr));
        }
        pvVar.a("FrameMetricsAggregator.mMetrics[TOTAL_INDEX] is uninitialized.");
        return new rra();
    }

    public final void b() {
        boolean z = this.d;
        Activity activity = this.a;
        if (z) {
            e.b("FrameMetricsAggregator is already recording %s", activity.getClass().getSimpleName());
            return;
        }
        bc4 bc4Var = (bc4) this.b.t;
        if (bc4.e == null) {
            HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
            bc4.e = handlerThread;
            handlerThread.start();
            bc4.f = new Handler(bc4.e.getLooper());
        }
        for (int i = 0; i <= 8; i++) {
            SparseIntArray[] sparseIntArrayArr = (SparseIntArray[]) bc4Var.c;
            if (sparseIntArrayArr[i] == null) {
                if (((bc4Var.a ? 1 : 0) & (1 << i)) != 0) {
                    sparseIntArrayArr[i] = new SparseIntArray();
                }
            }
        }
        activity.getWindow().addOnFrameMetricsAvailableListener((nr5) bc4Var.d, bc4.f);
        ((ArrayList) bc4Var.b).add(new WeakReference(activity));
        this.d = true;
    }
}
