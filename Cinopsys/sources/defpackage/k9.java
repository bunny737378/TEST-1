package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class k9 {
    public static final k9 q;
    public static final k9 t;
    public static final k9 u;
    public static final /* synthetic */ k9[] v;

    static {
        k9 k9Var = new k9("LIVE", 0);
        q = k9Var;
        k9 k9Var2 = new k9("BULK", 1);
        t = k9Var2;
        k9 k9Var3 = new k9("SYNC", 2);
        u = k9Var3;
        v = new k9[]{k9Var, k9Var2, k9Var3};
    }

    public static k9 valueOf(String str) {
        return (k9) Enum.valueOf(k9.class, str);
    }

    public static k9[] values() {
        return (k9[]) v.clone();
    }
}
