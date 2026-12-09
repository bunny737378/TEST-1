package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class bq1 implements o16 {
    public static final bq1 q;
    public static final bq1 t;
    public static final /* synthetic */ bq1[] u;

    static {
        bq1 bq1Var = new bq1("Regular", 0);
        q = bq1Var;
        bq1 bq1Var2 = new bq1("Clear", 1);
        t = bq1Var2;
        u = new bq1[]{bq1Var, bq1Var2};
    }

    public static bq1 valueOf(String str) {
        return (bq1) Enum.valueOf(bq1.class, str);
    }

    public static bq1[] values() {
        return (bq1[]) u.clone();
    }
}
