package defpackage;

import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class nr5 implements Window.OnFrameMetricsAvailableListener {
    public final /* synthetic */ bc4 a;

    public nr5(bc4 bc4Var) {
        this.a = bc4Var;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        bc4 bc4Var = this.a;
        if (bc4Var.a) {
            SparseIntArray sparseIntArray = ((SparseIntArray[]) bc4Var.c)[0];
            long metric = frameMetrics.getMetric(8);
            if (sparseIntArray != null) {
                int i2 = (int) ((500000 + metric) / 1000000);
                if (metric >= 0) {
                    sparseIntArray.put(i2, sparseIntArray.get(i2) + 1);
                }
            }
        }
    }
}
