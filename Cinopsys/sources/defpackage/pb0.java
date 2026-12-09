package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class pb0 {
    public static final pb0 q;
    public static final pb0 t;
    public static final pb0 u;
    public static final pb0 v;
    public static final /* synthetic */ pb0[] w;

    static {
        pb0 pb0Var = new pb0("SHOW", 0);
        q = pb0Var;
        pb0 pb0Var2 = new pb0("UP_NEXT", 1);
        t = pb0Var2;
        pb0 pb0Var3 = new pb0("SEARCH", 2);
        u = pb0Var3;
        pb0 pb0Var4 = new pb0("PROFILE", 3);
        v = pb0Var4;
        w = new pb0[]{pb0Var, pb0Var2, pb0Var3, pb0Var4};
    }

    public static pb0 valueOf(String str) {
        return (pb0) Enum.valueOf(pb0.class, str);
    }

    public static pb0[] values() {
        return (pb0[]) w.clone();
    }
}
