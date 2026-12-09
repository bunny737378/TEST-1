package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t33 extends dtk {
    public static t33 E;
    public static final Map F;

    static {
        s33 s33Var = new s33();
        s33Var.put(461L, "FIREPERF_AUTOPUSH");
        s33Var.put(462L, "FIREPERF");
        s33Var.put(675L, "FIREPERF_INTERNAL_LOW");
        s33Var.put(676L, "FIREPERF_INTERNAL_HIGH");
        F = Collections.unmodifiableMap(s33Var);
    }

    @Override // defpackage.dtk
    public final String q() {
        return "com.google.firebase.perf.LogSourceName";
    }
}
