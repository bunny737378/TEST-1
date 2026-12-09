package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class d62 {
    public static final d62 q;
    public static final d62 t;
    public static final d62 u;
    public static final /* synthetic */ d62[] v;

    static {
        d62 d62Var = new d62("CheckIn", 0);
        q = d62Var;
        d62 d62Var2 = new d62("Conflict", 1);
        t = d62Var2;
        d62 d62Var3 = new d62("Cancel", 2);
        u = d62Var3;
        v = new d62[]{d62Var, d62Var2, d62Var3};
    }

    public static d62 valueOf(String str) {
        return (d62) Enum.valueOf(d62.class, str);
    }

    public static d62[] values() {
        return (d62[]) v.clone();
    }
}
