package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class pe6 {
    public static final pe6 q;
    public static final pe6 t;
    public static final pe6 u;
    public static final pe6 v;
    public static final pe6 w;
    public static final pe6 x;
    public static final /* synthetic */ pe6[] y;
    public static final /* synthetic */ ws4 z;

    static {
        pe6 pe6Var = new pe6("ALL", 0);
        q = pe6Var;
        pe6 pe6Var2 = new pe6("MOVIES", 1);
        t = pe6Var2;
        pe6 pe6Var3 = new pe6("SHOWS", 2);
        u = pe6Var3;
        pe6 pe6Var4 = new pe6("UNKNOWN_ALL", 3);
        v = pe6Var4;
        pe6 pe6Var5 = new pe6("UNKNOWN_MOVIES", 4);
        w = pe6Var5;
        pe6 pe6Var6 = new pe6("UNKNOWN_SHOWS", 5);
        x = pe6Var6;
        pe6[] pe6VarArr = {pe6Var, pe6Var2, pe6Var3, pe6Var4, pe6Var5, pe6Var6};
        y = pe6VarArr;
        z = new ws4(pe6VarArr);
    }

    public static pe6 valueOf(String str) {
        return (pe6) Enum.valueOf(pe6.class, str);
    }

    public static pe6[] values() {
        return (pe6[]) y.clone();
    }

    public final pe6 a() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            if (iOrdinal != 5) {
                                qp3.c();
                                return null;
                            }
                        }
                    }
                }
                return u;
            }
            return t;
        }
        return q;
    }

    public final pe6 b(boolean z2) {
        int iOrdinal = a().ordinal();
        if (iOrdinal == 0) {
            return z2 ? v : q;
        }
        if (iOrdinal != 1) {
            return z2 ? x : u;
        }
        return z2 ? w : t;
    }

    public final boolean c() {
        return this == v || this == w || this == x;
    }
}
