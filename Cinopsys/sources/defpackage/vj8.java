package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vj8 {
    public static final tj8 q;
    public static final uj8 t;
    public static final /* synthetic */ vj8[] u;

    static {
        tj8 tj8Var = new tj8();
        q = tj8Var;
        uj8 uj8Var = new uj8();
        t = uj8Var;
        u = new vj8[]{tj8Var, uj8Var};
    }

    public static vj8 valueOf(String str) {
        return (vj8) Enum.valueOf(vj8.class, str);
    }

    public static vj8[] values() {
        return (vj8[]) u.clone();
    }

    public cs4 a() {
        return yx4.E;
    }
}
