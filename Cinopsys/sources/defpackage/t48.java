package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class t48 {
    public static final t48 q;
    public static final t48 t;
    public static final t48 u;
    public static final /* synthetic */ t48[] v;

    static {
        t48 t48Var = new t48("ALL", 0);
        q = t48Var;
        t48 t48Var2 = new t48("ADDED", 1);
        t = t48Var2;
        t48 t48Var3 = new t48("NOT_ADDED", 2);
        u = t48Var3;
        v = new t48[]{t48Var, t48Var2, t48Var3};
    }

    public static t48 valueOf(String str) {
        return (t48) Enum.valueOf(t48.class, str);
    }

    public static t48[] values() {
        return (t48[]) v.clone();
    }
}
