package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class od5 {
    public final qe3 a;

    public od5(qe3 qe3Var) {
        this.a = qe3Var;
    }

    public static od5 a() {
        od5 od5Var = (od5) nd5.c().b(od5.class);
        if (od5Var != null) {
            return od5Var;
        }
        vbd.s("FirebaseCrashlytics component is not present.");
        return null;
    }
}
