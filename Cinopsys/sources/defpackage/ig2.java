package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ig2 {
    public static final ig2 q;
    public static final ig2 t;
    public static final ig2 u;
    public static final /* synthetic */ ig2[] v;

    static {
        ig2 ig2Var = new ig2("NONE", 0);
        q = ig2Var;
        ig2 ig2Var2 = new ig2("ALL_JSON_OBJECTS", 1);
        t = ig2Var2;
        ig2 ig2Var3 = new ig2("POLYMORPHIC", 2);
        u = ig2Var3;
        v = new ig2[]{ig2Var, ig2Var2, ig2Var3};
    }

    public static ig2 valueOf(String str) {
        return (ig2) Enum.valueOf(ig2.class, str);
    }

    public static ig2[] values() {
        return (ig2[]) v.clone();
    }
}
