package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class d75 {
    public static final d75 q;
    public static final d75 t;
    public static final /* synthetic */ d75[] u;

    static {
        d75 d75Var = new d75("ASC", 0);
        q = d75Var;
        d75 d75Var2 = new d75("DESC", 1);
        t = d75Var2;
        u = new d75[]{d75Var, d75Var2};
    }

    public static d75 valueOf(String str) {
        return (d75) Enum.valueOf(d75.class, str);
    }

    public static d75[] values() {
        return (d75[]) u.clone();
    }
}
