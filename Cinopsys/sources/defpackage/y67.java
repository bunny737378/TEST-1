package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class y67 {
    public static final y67 q;
    public static final y67 t;
    public static final /* synthetic */ y67[] u;

    static {
        y67 y67Var = new y67("Min", 0);
        q = y67Var;
        y67 y67Var2 = new y67("Max", 1);
        t = y67Var2;
        u = new y67[]{y67Var, y67Var2};
    }

    public static y67 valueOf(String str) {
        return (y67) Enum.valueOf(y67.class, str);
    }

    public static y67[] values() {
        return (y67[]) u.clone();
    }
}
