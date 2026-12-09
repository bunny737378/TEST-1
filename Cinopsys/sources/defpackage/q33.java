package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q33 extends dtk {
    public static q33 E;

    public static synchronized q33 K() {
        q33 q33Var;
        q33Var = E;
        if (q33Var == null) {
            q33Var = new q33((byte) 10);
            E = q33Var;
        }
        return q33Var;
    }

    @Override // defpackage.dtk
    public final String q() {
        return "com.google.firebase.perf.ExperimentTTID";
    }

    @Override // defpackage.dtk
    public final String r() {
        return "experiment_app_start_ttid";
    }
}
