package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class a35 {
    public static final a35 q;
    public static final a35 t;
    public static final a35 u;
    public static final a35 v;
    public static final /* synthetic */ a35[] w;

    static {
        a35 a35Var = new a35("LEVEL", 0);
        q = a35Var;
        a35 a35Var2 = new a35("NOT_EARNED", 1);
        t = a35Var2;
        a35 a35Var3 = new a35("SECRET", 2);
        u = a35Var3;
        a35 a35Var4 = new a35("HIDDEN", 3);
        v = a35Var4;
        w = new a35[]{a35Var, a35Var2, a35Var3, a35Var4};
    }

    public static a35 valueOf(String str) {
        return (a35) Enum.valueOf(a35.class, str);
    }

    public static a35[] values() {
        return (a35[]) w.clone();
    }
}
