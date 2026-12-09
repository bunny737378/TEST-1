package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class lz6 {
    public static final lz6 q;
    public static final lz6 t;
    public static final lz6 u;
    public static final lz6 v;
    public static final /* synthetic */ lz6[] w;

    static {
        lz6 lz6Var = new lz6("Untransformed", 0);
        q = lz6Var;
        lz6 lz6Var2 = new lz6("Insertion", 1);
        t = lz6Var2;
        lz6 lz6Var3 = new lz6("Replacement", 2);
        u = lz6Var3;
        lz6 lz6Var4 = new lz6("Deletion", 3);
        v = lz6Var4;
        w = new lz6[]{lz6Var, lz6Var2, lz6Var3, lz6Var4};
    }

    public static lz6 valueOf(String str) {
        return (lz6) Enum.valueOf(lz6.class, str);
    }

    public static lz6[] values() {
        return (lz6[]) w.clone();
    }
}
