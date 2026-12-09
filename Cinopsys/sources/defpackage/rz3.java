package defpackage;

import android.os.Handler;
import android.view.FrameMetrics;
import android.view.Window;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class rz3 implements Window.OnFrameMetricsAvailableListener {
    public static Handler b;
    public final ArrayList a;

    public rz3(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
        synchronized (this) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Window.OnFrameMetricsAvailableListener) obj).onFrameMetricsAvailable(window, frameMetrics, i);
            }
        }
    }
}
