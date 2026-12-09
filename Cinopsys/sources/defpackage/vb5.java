package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class vb5 {
    public static final vb5 q;
    public static final /* synthetic */ vb5[] t;

    /* JADX INFO: Fake field, exist only in values array */
    vb5 EF0;

    static {
        vb5 vb5Var = new vb5("TOP_DOWN", 0);
        vb5 vb5Var2 = new vb5("BOTTOM_UP", 1);
        q = vb5Var2;
        t = new vb5[]{vb5Var, vb5Var2};
    }

    public static vb5 valueOf(String str) {
        return (vb5) Enum.valueOf(vb5.class, str);
    }

    public static vb5[] values() {
        return (vb5[]) t.clone();
    }
}
