package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class t76 {
    public static final t76 q;
    public static final t76 t;
    public static final /* synthetic */ t76[] u;

    static {
        t76 t76Var = new t76("Undecided", 0);
        q = t76Var;
        t76 t76Var2 = new t76("Native", 1);
        t76 t76Var3 = new t76("FallbackUnavailable", 2);
        t = t76Var3;
        u = new t76[]{t76Var, t76Var2, t76Var3, new t76("FallbackFailed", 3)};
    }

    public static t76 valueOf(String str) {
        return (t76) Enum.valueOf(t76.class, str);
    }

    public static t76[] values() {
        return (t76[]) u.clone();
    }
}
