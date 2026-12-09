package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d43 extends dtk {
    public static d43 E;

    public static synchronized d43 K() {
        d43 d43Var;
        d43Var = E;
        if (d43Var == null) {
            d43Var = new d43((byte) 10);
            E = d43Var;
        }
        return d43Var;
    }

    @Override // defpackage.dtk
    public final String q() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
    }

    @Override // defpackage.dtk
    public final String r() {
        return "sessions_memory_capture_frequency_bg_ms";
    }
}
