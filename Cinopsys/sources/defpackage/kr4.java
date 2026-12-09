package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class kr4 {
    public static final kr4 q;
    public static final kr4 t;
    public static final kr4 u;
    public static final /* synthetic */ kr4[] v;

    static {
        kr4 kr4Var = new kr4("PreEnter", 0);
        q = kr4Var;
        kr4 kr4Var2 = new kr4("Visible", 1);
        t = kr4Var2;
        kr4 kr4Var3 = new kr4("PostExit", 2);
        u = kr4Var3;
        v = new kr4[]{kr4Var, kr4Var2, kr4Var3};
    }

    public static kr4 valueOf(String str) {
        return (kr4) Enum.valueOf(kr4.class, str);
    }

    public static kr4[] values() {
        return (kr4[]) v.clone();
    }
}
