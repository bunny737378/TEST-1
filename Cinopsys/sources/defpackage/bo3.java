package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class bo3 {
    public static final bo3 q;
    public static final bo3 t;
    public static final bo3 u;
    public static final bo3 v;
    public static final /* synthetic */ bo3[] w;

    static {
        bo3 bo3Var = new bo3("MEMORY_CACHE", 0);
        q = bo3Var;
        bo3 bo3Var2 = new bo3("MEMORY", 1);
        t = bo3Var2;
        bo3 bo3Var3 = new bo3("DISK", 2);
        u = bo3Var3;
        bo3 bo3Var4 = new bo3("NETWORK", 3);
        v = bo3Var4;
        w = new bo3[]{bo3Var, bo3Var2, bo3Var3, bo3Var4};
    }

    public static bo3 valueOf(String str) {
        return (bo3) Enum.valueOf(bo3.class, str);
    }

    public static bo3[] values() {
        return (bo3[]) w.clone();
    }
}
