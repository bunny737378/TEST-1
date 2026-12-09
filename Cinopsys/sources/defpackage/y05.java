package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class y05 {
    public static final y05 q;
    public static final y05 t;
    public static final y05 u;
    public static final y05 v;
    public static final /* synthetic */ y05[] w;

    static {
        y05 y05Var = new y05("REPLACE", 0);
        q = y05Var;
        y05 y05Var2 = new y05("KEEP", 1);
        t = y05Var2;
        y05 y05Var3 = new y05("APPEND", 2);
        u = y05Var3;
        y05 y05Var4 = new y05("APPEND_OR_REPLACE", 3);
        v = y05Var4;
        w = new y05[]{y05Var, y05Var2, y05Var3, y05Var4};
    }

    public static y05 valueOf(String str) {
        return (y05) Enum.valueOf(y05.class, str);
    }

    public static y05[] values() {
        return (y05[]) w.clone();
    }
}
