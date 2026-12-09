package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class lu3 {
    public static final lu3 q;
    public static final lu3 t;
    public static final lu3 u;
    public static final lu3 v;
    public static final /* synthetic */ lu3[] w;

    static {
        lu3 lu3Var = new lu3("NONE", 0);
        q = lu3Var;
        lu3 lu3Var2 = new lu3("MOVIE", 1);
        t = lu3Var2;
        lu3 lu3Var3 = new lu3("SHOW", 2);
        u = lu3Var3;
        lu3 lu3Var4 = new lu3("BOTH", 3);
        v = lu3Var4;
        w = new lu3[]{lu3Var, lu3Var2, lu3Var3, lu3Var4};
    }

    public static lu3 valueOf(String str) {
        return (lu3) Enum.valueOf(lu3.class, str);
    }

    public static lu3[] values() {
        return (lu3[]) w.clone();
    }
}
