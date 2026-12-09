package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class y66 {
    public static final y66 q;
    public static final y66 t;
    public static final y66 u;
    public static final /* synthetic */ y66[] v;

    static {
        y66 y66Var = new y66("Cursor", 0);
        q = y66Var;
        y66 y66Var2 = new y66("SelectionStart", 1);
        t = y66Var2;
        y66 y66Var3 = new y66("SelectionEnd", 2);
        u = y66Var3;
        v = new y66[]{y66Var, y66Var2, y66Var3};
    }

    public static y66 valueOf(String str) {
        return (y66) Enum.valueOf(y66.class, str);
    }

    public static y66[] values() {
        return (y66[]) v.clone();
    }
}
