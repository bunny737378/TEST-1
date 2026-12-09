package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.Window;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j97 implements Runnable {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ l97 t;

    public /* synthetic */ j97(boolean z, l97 l97Var) {
        this.q = z;
        this.t = l97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.q;
        l97 l97Var = this.t;
        if (!z) {
            Window window = l97Var.e;
            k97 k97Var = l97Var.j;
            window.getClass();
            k97Var.getClass();
            rz3 rz3Var = (rz3) window.getDecorView().getTag(R.id.metricsDelegator);
            if (rz3Var != null) {
                synchronized (rz3Var) {
                    rz3Var.a.remove(k97Var);
                }
                if (rz3Var.a.isEmpty()) {
                    try {
                        window.removeOnFrameMetricsAvailableListener(rz3Var);
                    } catch (IllegalArgumentException unused) {
                    }
                    window.getDecorView().setTag(R.id.metricsDelegator, null);
                }
            }
            l97Var.g = 0L;
            return;
        }
        if (l97Var.g == 0) {
            Window window2 = l97Var.e;
            k97 k97Var2 = l97Var.j;
            window2.getClass();
            k97Var2.getClass();
            if (window2.getDecorView().isHardwareAccelerated()) {
                rz3 rz3Var2 = (rz3) window2.getDecorView().getTag(R.id.metricsDelegator);
                if (rz3Var2 == null) {
                    rz3 rz3Var3 = new rz3(bn1.R(k97Var2));
                    if (rz3.b == null) {
                        HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                        handlerThread.start();
                        rz3.b = new Handler(handlerThread.getLooper());
                    }
                    window2.getDecorView().setTag(R.id.metricsDelegator, rz3Var3);
                    window2.addOnFrameMetricsAvailableListener(rz3Var3, rz3.b);
                } else {
                    synchronized (rz3Var2) {
                        rz3Var2.a.add(k97Var2);
                    }
                }
                l97Var.g = System.nanoTime();
            }
        }
    }
}
