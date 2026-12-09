package defpackage;

import com.google.firebase.perf.metrics.Trace;

/* JADX INFO: loaded from: classes2.dex */
public final class gpd {
    public final mn6 a;
    public volatile boolean b;
    public String c;
    public Trace d;
    public int e;
    public int f;
    public int g;
    public int h;

    public gpd(mn6 mn6Var) {
        this.a = mn6Var;
        new ef8("ScreenJank");
    }

    public final void a(boolean z) {
        Trace trace = this.d;
        if (z && trace != null) {
            trace.putMetric("frames", this.e);
            trace.putMetric("janky_frames", this.f);
            trace.putMetric("janky_permille", (((long) this.f) * 1000) / ((long) this.e));
            trace.putMetric("scroll_frames", this.g);
            trace.putMetric("scroll_janky_frames", this.h);
            int i = this.g;
            if (i >= 60) {
                trace.putMetric("scroll_janky_permille", (((long) this.h) * 1000) / ((long) i));
            }
            trace.stop();
        }
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
    }
}
