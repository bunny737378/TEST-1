package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vx4 {
    public static final vx4 q;
    public static final vx4 t;
    public static final vx4 u;
    public static final /* synthetic */ vx4[] v;

    /* JADX INFO: Fake field, exist only in values array */
    vx4 EF0;

    static {
        vx4 vx4Var = new vx4("LOADING", 0);
        vx4 vx4Var2 = new vx4("UNWATCHED", 1);
        q = vx4Var2;
        vx4 vx4Var3 = new vx4("WATCHED", 2);
        t = vx4Var3;
        vx4 vx4Var4 = new vx4("COUNT", 3);
        u = vx4Var4;
        v = new vx4[]{vx4Var, vx4Var2, vx4Var3, vx4Var4};
    }

    public static vx4 valueOf(String str) {
        return (vx4) Enum.valueOf(vx4.class, str);
    }

    public static vx4[] values() {
        return (vx4[]) v.clone();
    }
}
