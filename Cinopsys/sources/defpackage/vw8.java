package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vw8 {
    public static final vw8 q;
    public static final vw8 t;
    public static final vw8 u;
    public static final /* synthetic */ vw8[] v;

    static {
        vw8 vw8Var = new vw8("Refreshed", 0);
        q = vw8Var;
        vw8 vw8Var2 = new vw8("Skipped", 1);
        t = vw8Var2;
        vw8 vw8Var3 = new vw8("Failed", 2);
        u = vw8Var3;
        v = new vw8[]{vw8Var, vw8Var2, vw8Var3};
    }

    public static vw8 valueOf(String str) {
        return (vw8) Enum.valueOf(vw8.class, str);
    }

    public static vw8[] values() {
        return (vw8[]) v.clone();
    }
}
