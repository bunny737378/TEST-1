package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class l9 {
    public static final l9 q;
    public static final l9 t;
    public static final /* synthetic */ l9[] u;

    static {
        l9 l9Var = new l9("ADD", 0);
        q = l9Var;
        l9 l9Var2 = new l9("REMOVE", 1);
        t = l9Var2;
        u = new l9[]{l9Var, l9Var2};
    }

    public static l9 valueOf(String str) {
        return (l9) Enum.valueOf(l9.class, str);
    }

    public static l9[] values() {
        return (l9[]) u.clone();
    }
}
