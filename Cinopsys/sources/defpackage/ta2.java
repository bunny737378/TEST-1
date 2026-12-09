package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ta2 {
    public static final ta2 q;
    public static final ta2 t;
    public static final ta2 u;
    public static final /* synthetic */ ta2[] v;

    static {
        ta2 ta2Var = new ta2("OFF", 0);
        q = ta2Var;
        ta2 ta2Var2 = new ta2("INCLUDED", 1);
        t = ta2Var2;
        ta2 ta2Var3 = new ta2("EXCLUDED", 2);
        u = ta2Var3;
        v = new ta2[]{ta2Var, ta2Var2, ta2Var3};
    }

    public static ta2 valueOf(String str) {
        return (ta2) Enum.valueOf(ta2.class, str);
    }

    public static ta2[] values() {
        return (ta2[]) v.clone();
    }
}
