package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r33 extends dtk {
    public static r33 E;

    public static synchronized r33 K() {
        r33 r33Var;
        r33Var = E;
        if (r33Var == null) {
            r33Var = new r33((byte) 10);
            E = r33Var;
        }
        return r33Var;
    }

    @Override // defpackage.dtk
    public final String q() {
        return "com.google.firebase.perf.FragmentSamplingRate";
    }

    @Override // defpackage.dtk
    public final String r() {
        return "fragment_sampling_percentage";
    }
}
