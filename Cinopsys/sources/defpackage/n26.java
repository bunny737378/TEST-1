package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class n26 {
    public static final n26 q;
    public static final /* synthetic */ n26[] t;

    static {
        n26 n26Var = new n26("Pointer", 0);
        q = n26Var;
        t = new n26[]{n26Var, new n26("Center", 1)};
    }

    public static n26 valueOf(String str) {
        return (n26) Enum.valueOf(n26.class, str);
    }

    public static n26[] values() {
        return (n26[]) t.clone();
    }
}
