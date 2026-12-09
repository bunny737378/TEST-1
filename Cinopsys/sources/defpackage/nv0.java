package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class nv0 {
    public static final nv0 q;
    public static final nv0 t;
    public static final nv0 u;
    public static final nv0 v;
    public static final nv0 w;
    public static final /* synthetic */ nv0[] x;

    static {
        nv0 nv0Var = new nv0("FAVOURITE", 0);
        q = nv0Var;
        nv0 nv0Var2 = new nv0("RATING", 1);
        t = nv0Var2;
        nv0 nv0Var3 = new nv0("WATCHED", 2);
        u = nv0Var3;
        nv0 nv0Var4 = new nv0("HISTORY", 3);
        v = nv0Var4;
        nv0 nv0Var5 = new nv0("WATCHLIST", 4);
        w = nv0Var5;
        x = new nv0[]{nv0Var, nv0Var2, nv0Var3, nv0Var4, nv0Var5};
    }

    public static nv0 valueOf(String str) {
        return (nv0) Enum.valueOf(nv0.class, str);
    }

    public static nv0[] values() {
        return (nv0[]) x.clone();
    }
}
