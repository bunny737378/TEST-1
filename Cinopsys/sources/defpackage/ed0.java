package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ed0 {
    public static final ed0 q;
    public static final ed0 t;
    public static final ed0 u;
    public static final ed0 v;
    public static final /* synthetic */ ed0[] w;

    static {
        ed0 ed0Var = new ed0("PHOTO", 0);
        q = ed0Var;
        ed0 ed0Var2 = new ed0("COVER", 1);
        t = ed0Var2;
        ed0 ed0Var3 = new ed0("REMOVE_PHOTO", 2);
        u = ed0Var3;
        ed0 ed0Var4 = new ed0("REMOVE_COVER", 3);
        v = ed0Var4;
        w = new ed0[]{ed0Var, ed0Var2, ed0Var3, ed0Var4};
    }

    public static ed0 valueOf(String str) {
        return (ed0) Enum.valueOf(ed0.class, str);
    }

    public static ed0[] values() {
        return (ed0[]) w.clone();
    }
}
