package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class lc3 {
    public static final lc3 q;
    public static final lc3 t;
    public static final lc3 u;
    public static final lc3 v;
    public static final /* synthetic */ lc3[] w;

    static {
        lc3 lc3Var = new lc3("DEFAULT", 0);
        q = lc3Var;
        lc3 lc3Var2 = new lc3("LAZY", 1);
        t = lc3Var2;
        lc3 lc3Var3 = new lc3("ATOMIC", 2);
        u = lc3Var3;
        lc3 lc3Var4 = new lc3("UNDISPATCHED", 3);
        v = lc3Var4;
        w = new lc3[]{lc3Var, lc3Var2, lc3Var3, lc3Var4};
    }

    public static lc3 valueOf(String str) {
        return (lc3) Enum.valueOf(lc3.class, str);
    }

    public static lc3[] values() {
        return (lc3[]) w.clone();
    }
}
