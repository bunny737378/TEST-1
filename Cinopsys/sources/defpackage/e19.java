package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class e19 {
    public static final e19 q;
    public static final e19 t;
    public static final e19 u;
    public static final e19 v;
    public static final /* synthetic */ e19[] w;

    static {
        e19 e19Var = new e19("DONE", 0);
        q = e19Var;
        e19 e19Var2 = new e19("NOT_VISIBLE_YET", 1);
        t = e19Var2;
        e19 e19Var3 = new e19("FAILED", 2);
        u = e19Var3;
        e19 e19Var4 = new e19("RATE_LIMITED", 3);
        v = e19Var4;
        w = new e19[]{e19Var, e19Var2, e19Var3, e19Var4};
    }

    public static e19 valueOf(String str) {
        return (e19) Enum.valueOf(e19.class, str);
    }

    public static e19[] values() {
        return (e19[]) w.clone();
    }
}
