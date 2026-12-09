package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e43 extends dtk {
    public static e43 E;

    public static synchronized e43 K() {
        e43 e43Var;
        e43Var = E;
        if (e43Var == null) {
            e43Var = new e43((byte) 10);
            E = e43Var;
        }
        return e43Var;
    }

    @Override // defpackage.dtk
    public final String q() {
        return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs";
    }

    @Override // defpackage.dtk
    public final String r() {
        return "sessions_memory_capture_frequency_fg_ms";
    }
}
