package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class cq1 {
    public static final cq1 q;
    public static final cq1 t;
    public static final /* synthetic */ cq1[] u;

    static {
        cq1 cq1Var = new cq1("MATCH", 0);
        q = cq1Var;
        cq1 cq1Var2 = new cq1("RETRY", 1);
        t = cq1Var2;
        u = new cq1[]{cq1Var, cq1Var2, new cq1("REMOVE", 2)};
    }

    public static cq1 valueOf(String str) {
        return (cq1) Enum.valueOf(cq1.class, str);
    }

    public static cq1[] values() {
        return (cq1[]) u.clone();
    }
}
