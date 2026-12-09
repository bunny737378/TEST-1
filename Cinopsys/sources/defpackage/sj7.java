package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class sj7 {
    public static final sj7 q;
    public static final sj7 t;
    public static final sj7 u;
    public static final sj7 v;
    public static final /* synthetic */ sj7[] w;

    static {
        sj7 sj7Var = new sj7("Wrap", 0);
        q = sj7Var;
        sj7 sj7Var2 = new sj7("Fixed", 1);
        t = sj7Var2;
        sj7 sj7Var3 = new sj7("Expand", 2);
        u = sj7Var3;
        sj7 sj7Var4 = new sj7("MatchParent", 3);
        v = sj7Var4;
        w = new sj7[]{sj7Var, sj7Var2, sj7Var3, sj7Var4};
    }

    public static sj7 valueOf(String str) {
        return (sj7) Enum.valueOf(sj7.class, str);
    }

    public static sj7[] values() {
        return (sj7[]) w.clone();
    }
}
