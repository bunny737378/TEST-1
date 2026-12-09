package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c12 {
    public static final c12 q;
    public static final c12 t;
    public static final c12 u;
    public static final c12 v;
    public static final /* synthetic */ c12[] w;

    static {
        c12 c12Var = new c12("CREATOR", 0);
        q = c12Var;
        c12 c12Var2 = new c12("DIRECTOR", 1);
        t = c12Var2;
        c12 c12Var3 = new c12("CAST", 2);
        u = c12Var3;
        c12 c12Var4 = new c12("WRITER", 3);
        v = c12Var4;
        w = new c12[]{c12Var, c12Var2, c12Var3, c12Var4};
    }

    public static c12 valueOf(String str) {
        return (c12) Enum.valueOf(c12.class, str);
    }

    public static c12[] values() {
        return (c12[]) w.clone();
    }
}
