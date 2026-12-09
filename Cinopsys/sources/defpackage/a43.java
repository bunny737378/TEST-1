package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a43 extends dtk {
    public static a43 E;

    public static synchronized a43 K() {
        a43 a43Var;
        a43Var = E;
        if (a43Var == null) {
            a43Var = new a43((byte) 10);
            E = a43Var;
        }
        return a43Var;
    }

    @Override // defpackage.dtk
    public final String q() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
    }

    @Override // defpackage.dtk
    public final String r() {
        return "sessions_cpu_capture_frequency_bg_ms";
    }
}
