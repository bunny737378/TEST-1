package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class x67 {
    public static final x67 q;
    public static final x67 t;
    public static final /* synthetic */ x67[] u;

    static {
        x67 x67Var = new x67("Min", 0);
        q = x67Var;
        x67 x67Var2 = new x67("Max", 1);
        t = x67Var2;
        u = new x67[]{x67Var, x67Var2};
    }

    public static x67 valueOf(String str) {
        return (x67) Enum.valueOf(x67.class, str);
    }

    public static x67[] values() {
        return (x67[]) u.clone();
    }
}
