package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c76 {
    public static final c76 q;
    public static final c76 t;
    public static final c76 u;
    public static final /* synthetic */ c76[] v;

    static {
        c76 c76Var = new c76("None", 0);
        q = c76Var;
        c76 c76Var2 = new c76("Selection", 1);
        t = c76Var2;
        c76 c76Var3 = new c76("Cursor", 2);
        u = c76Var3;
        v = new c76[]{c76Var, c76Var2, c76Var3};
    }

    public static c76 valueOf(String str) {
        return (c76) Enum.valueOf(c76.class, str);
    }

    public static c76[] values() {
        return (c76[]) v.clone();
    }
}
