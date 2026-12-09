package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class sh9 {
    public static final sh9 q;
    public static final sh9 t;
    public static final sh9 u;
    public static final /* synthetic */ sh9[] v;

    static {
        sh9 sh9Var = new sh9("MOVIES", 0);
        q = sh9Var;
        sh9 sh9Var2 = new sh9("SHOWS", 1);
        t = sh9Var2;
        sh9 sh9Var3 = new sh9("ANIME", 2);
        u = sh9Var3;
        v = new sh9[]{sh9Var, sh9Var2, sh9Var3};
    }

    public static sh9 valueOf(String str) {
        return (sh9) Enum.valueOf(sh9.class, str);
    }

    public static sh9[] values() {
        return (sh9[]) v.clone();
    }
}
