package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ja4 {
    public static final ia4 q;
    public static final ja4 t;
    public static final ja4 u;
    public static final ja4 v;
    public static final /* synthetic */ ja4[] w;

    static {
        ja4 ja4Var = new ja4("POSTER", 0);
        t = ja4Var;
        ja4 ja4Var2 = new ja4("FANART", 1);
        u = ja4Var2;
        ja4 ja4Var3 = new ja4("FEATURED", 2);
        v = ja4Var3;
        w = new ja4[]{ja4Var, ja4Var2, ja4Var3};
        q = new ia4();
    }

    public static ja4 valueOf(String str) {
        return (ja4) Enum.valueOf(ja4.class, str);
    }

    public static ja4[] values() {
        return (ja4[]) w.clone();
    }
}
