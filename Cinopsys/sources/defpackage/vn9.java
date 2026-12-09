package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class vn9 {
    public static final vn9 q;
    public static final vn9 t;
    public static final vn9 u;
    public static final /* synthetic */ vn9[] v;

    static {
        vn9 vn9Var = new vn9("RECORDED", 0);
        q = vn9Var;
        vn9 vn9Var2 = new vn9("ALREADY", 1);
        t = vn9Var2;
        vn9 vn9Var3 = new vn9("SKIPPED", 2);
        u = vn9Var3;
        v = new vn9[]{vn9Var, vn9Var2, vn9Var3};
    }

    public static vn9 valueOf(String str) {
        return (vn9) Enum.valueOf(vn9.class, str);
    }

    public static vn9[] values() {
        return (vn9[]) v.clone();
    }
}
