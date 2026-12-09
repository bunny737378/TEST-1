package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class x20 {
    public static final x20 q;
    public static final x20 t;
    public static final /* synthetic */ x20[] u;

    static {
        x20 x20Var = new x20("BoundReached", 0);
        q = x20Var;
        x20 x20Var2 = new x20("Finished", 1);
        t = x20Var2;
        u = new x20[]{x20Var, x20Var2};
    }

    public static x20 valueOf(String str) {
        return (x20) Enum.valueOf(x20.class, str);
    }

    public static x20[] values() {
        return (x20[]) u.clone();
    }
}
