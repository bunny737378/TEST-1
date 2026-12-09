package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class mo6 {
    public static final mo6 q;
    public static final mo6 t;
    public static final mo6 u;
    public static final /* synthetic */ mo6[] v;

    static {
        mo6 mo6Var = new mo6("NONE", 0);
        q = mo6Var;
        mo6 mo6Var2 = new mo6("BASIC", 1);
        mo6 mo6Var3 = new mo6("HEADERS", 2);
        t = mo6Var3;
        mo6 mo6Var4 = new mo6("BODY", 3);
        u = mo6Var4;
        v = new mo6[]{mo6Var, mo6Var2, mo6Var3, mo6Var4};
    }

    public static mo6 valueOf(String str) {
        return (mo6) Enum.valueOf(mo6.class, str);
    }

    public static mo6[] values() {
        return (mo6[]) v.clone();
    }
}
