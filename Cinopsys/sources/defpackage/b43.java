package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b43 extends dtk {
    public static b43 E;

    public static synchronized b43 K() {
        b43 b43Var;
        b43Var = E;
        if (b43Var == null) {
            b43Var = new b43((byte) 10);
            E = b43Var;
        }
        return b43Var;
    }

    @Override // defpackage.dtk
    public final String q() {
        return "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs";
    }

    @Override // defpackage.dtk
    public final String r() {
        return "sessions_cpu_capture_frequency_fg_ms";
    }
}
