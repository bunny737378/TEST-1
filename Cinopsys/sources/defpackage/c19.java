package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c19 {
    public static final c19 q;
    public static final c19 t;
    public static final c19 u;
    public static final /* synthetic */ c19[] v;

    static {
        c19 c19Var = new c19("DONE", 0);
        q = c19Var;
        c19 c19Var2 = new c19("FAILED", 1);
        t = c19Var2;
        c19 c19Var3 = new c19("RATE_LIMITED", 2);
        u = c19Var3;
        v = new c19[]{c19Var, c19Var2, c19Var3};
    }

    public static c19 valueOf(String str) {
        return (c19) Enum.valueOf(c19.class, str);
    }

    public static c19[] values() {
        return (c19[]) v.clone();
    }
}
