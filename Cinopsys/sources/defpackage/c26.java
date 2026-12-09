package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class c26 {
    public static final c26 q;
    public static final c26 t;
    public static final /* synthetic */ c26[] u;

    static {
        c26 c26Var = new c26("Light", 0);
        q = c26Var;
        c26 c26Var2 = new c26("Dark", 1);
        t = c26Var2;
        u = new c26[]{c26Var, c26Var2};
    }

    public static c26 valueOf(String str) {
        return (c26) Enum.valueOf(c26.class, str);
    }

    public static c26[] values() {
        return (c26[]) u.clone();
    }
}
