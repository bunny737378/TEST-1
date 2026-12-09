package defpackage;

import com.google.firebase.perf.metrics.Trace;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ppd {
    public static final pv a = pv.d();

    public static void a(Trace trace, or5 or5Var) {
        int i = or5Var.a;
        int i2 = or5Var.c;
        int i3 = or5Var.b;
        if (i > 0) {
            trace.putMetric("_fr_tot", i);
        }
        if (i3 > 0) {
            trace.putMetric("_fr_slo", i3);
        }
        if (i2 > 0) {
            trace.putMetric("_fr_fzn", i2);
        }
        StringBuilder sb = new StringBuilder("Screen trace: ");
        sb.append(trace.v);
        sb.append(" _fr_tot:");
        lra.B(sb, or5Var.a, " _fr_slo:", i3, " _fr_fzn:");
        sb.append(i2);
        a.a(sb.toString());
    }
}
