package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import com.cinopsys.movieshows.R;
import com.google.firebase.perf.metrics.Trace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class l97 {
    public static long k = -1;
    public final WeakReference a;
    public final Choreographer b;
    public final tbb c;
    public final ArrayList d;
    public final Window e;
    public long f;
    public long g;
    public long h;
    public final kr5 i;
    public final k97 j;

    /* JADX WARN: Type inference failed for: r4v3, types: [k97] */
    public l97(final i97 i97Var, View view, Window window) {
        this.a = new WeakReference(view);
        Choreographer choreographer = Choreographer.getInstance();
        choreographer.getClass();
        this.b = choreographer;
        View rootView = view.getRootView();
        Object tag = rootView.getTag(R.id.metricsStateHolder);
        if (tag == null) {
            tag = new tbb();
            rootView.setTag(R.id.metricsStateHolder, tag);
        }
        this.c = (tbb) tag;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = window;
        kr5 kr5Var = new kr5(arrayList);
        kr5Var.e = 0L;
        this.i = kr5Var;
        this.j = new Window.OnFrameMetricsAvailableListener() { // from class: k97
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                l97 l97Var = this.a;
                i97 i97Var2 = i97Var;
                frameMetrics.getClass();
                long jMax = Math.max(l97Var.c(frameMetrics), l97Var.h);
                if (jMax < l97Var.g || jMax == l97Var.f) {
                    return;
                }
                kr5 kr5VarB = l97Var.b(jMax, (long) (l97Var.a(frameMetrics) * i97Var2.d), frameMetrics);
                kr5VarB.getClass();
                gpd gpdVar = i97Var2.a;
                synchronized (gpdVar) {
                    if (gpdVar.b) {
                        ArrayList arrayList2 = kr5VarB.a;
                        int size = arrayList2.size();
                        boolean z = false;
                        String str = null;
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            q5g q5gVar = (q5g) obj;
                            String str2 = q5gVar.a;
                            if (str2.equals("screen")) {
                                if (str == null) {
                                    str = q5gVar.b;
                                }
                            } else if (str2.equals("scrolling")) {
                                z = true;
                            }
                        }
                        if (!e77.i(str, gpdVar.c)) {
                            gpdVar.a(true);
                            gpdVar.c = str;
                        }
                        if (str != null) {
                            boolean z2 = kr5VarB.d;
                            int i3 = gpdVar.e + 1;
                            gpdVar.e = i3;
                            if (z2) {
                                gpdVar.f++;
                            }
                            if (z) {
                                gpdVar.g++;
                                if (z2) {
                                    gpdVar.h++;
                                }
                            }
                            if (i3 == 30) {
                                Object objJ = gpdVar.a.j("screen_" + str);
                                ((Trace) objJ).start();
                                gpdVar.d = (Trace) objJ;
                            }
                        }
                    }
                }
                l97Var.f = jMax;
            }
        };
    }

    public long a(FrameMetrics frameMetrics) {
        View view = (View) this.a.get();
        Field field = tz3.q;
        long j = k;
        if (j >= 0) {
            return j;
        }
        Window window = null;
        if ((view != null ? view.getContext() : null) instanceof Activity) {
            Context context = view.getContext();
            context.getClass();
            window = ((Activity) context).getWindow();
        }
        float f = 60.0f;
        float refreshRate = window != null ? window.getWindowManager().getDefaultDisplay().getRefreshRate() : 60.0f;
        if (refreshRate >= 30.0f && refreshRate <= 200.0f) {
            f = refreshRate;
        }
        long j2 = (long) ((1000.0f / f) * 1000000.0f);
        k = j2;
        return j2;
    }

    public kr5 b(long j, long j2, FrameMetrics frameMetrics) {
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        long j3 = j + metric;
        this.h = j3;
        ih0 ih0Var = this.c.a;
        if (ih0Var != null) {
            ih0Var.e(j, j3, this.d);
        }
        boolean z = metric > j2;
        long metric2 = frameMetrics.getMetric(8);
        kr5 kr5Var = this.i;
        kr5Var.b = j;
        kr5Var.c = metric;
        kr5Var.d = z;
        kr5Var.e = metric2;
        return kr5Var;
    }

    public long c(FrameMetrics frameMetrics) throws IllegalAccessException {
        Object obj = tz3.q.get(this.b);
        obj.getClass();
        return ((Long) obj).longValue();
    }
}
