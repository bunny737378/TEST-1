package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k31 {
    public static final k31 q;
    public static final k31 t;
    public static final /* synthetic */ k31[] u;

    static {
        k31 k31Var = new k31("EXPONENTIAL", 0);
        q = k31Var;
        k31 k31Var2 = new k31("LINEAR", 1);
        t = k31Var2;
        u = new k31[]{k31Var, k31Var2};
    }

    public static k31 valueOf(String str) {
        return (k31) Enum.valueOf(k31.class, str);
    }

    public static k31[] values() {
        return (k31[]) u.clone();
    }
}
