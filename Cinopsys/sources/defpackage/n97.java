package defpackage;

import android.view.FrameMetrics;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n97 extends m97 {
    public final lr5 l;

    public n97(i97 i97Var, View view, Window window) {
        super(i97Var, view, window);
        ArrayList arrayList = this.d;
        arrayList.getClass();
        lr5 lr5Var = new lr5(arrayList);
        lr5Var.e = 0L;
        lr5Var.f = 0L;
        lr5Var.g = 0L;
        this.l = lr5Var;
    }

    @Override // defpackage.l97
    public final long a(FrameMetrics frameMetrics) {
        return frameMetrics.getMetric(13);
    }

    @Override // defpackage.l97
    public final kr5 b(long j, long j2, FrameMetrics frameMetrics) {
        long j3;
        long metric = frameMetrics.getMetric(5) + frameMetrics.getMetric(4) + frameMetrics.getMetric(3) + frameMetrics.getMetric(2) + frameMetrics.getMetric(1) + frameMetrics.getMetric(0);
        long j4 = j + metric;
        this.h = j4;
        ih0 ih0Var = this.c.a;
        if (ih0Var != null) {
            j3 = j;
            ih0Var.e(j3, j4, this.d);
        } else {
            j3 = j;
        }
        boolean z = metric > j2;
        long metric2 = frameMetrics.getMetric(8);
        long metric3 = frameMetrics.getMetric(7) + (metric2 - frameMetrics.getMetric(12));
        long metric4 = metric2 - frameMetrics.getMetric(13);
        lr5 lr5Var = this.l;
        lr5Var.b = j3;
        lr5Var.c = metric;
        lr5Var.d = z;
        lr5Var.e = metric3;
        lr5Var.f = metric2;
        lr5Var.g = metric4;
        return lr5Var;
    }
}
