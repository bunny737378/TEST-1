package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class dq1 {
    public static final dq1 q;
    public static final dq1 t;
    public static final dq1 u;
    public static final dq1 v;
    public static final /* synthetic */ dq1[] w;

    static {
        dq1 dq1Var = new dq1("REMOVED", 0);
        q = dq1Var;
        dq1 dq1Var2 = new dq1("MOVED", 1);
        t = dq1Var2;
        dq1 dq1Var3 = new dq1("ADDED", 2);
        u = dq1Var3;
        dq1 dq1Var4 = new dq1("FAILED", 3);
        v = dq1Var4;
        w = new dq1[]{dq1Var, dq1Var2, dq1Var3, dq1Var4};
    }

    public static dq1 valueOf(String str) {
        return (dq1) Enum.valueOf(dq1.class, str);
    }

    public static dq1[] values() {
        return (dq1[]) w.clone();
    }
}
