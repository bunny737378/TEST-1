package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bn9 {
    public static final bn9 A;
    public static final bn9 B;
    public static final /* synthetic */ bn9[] C;
    public static final an9 Companion;
    public static final zj7 q;
    public static final bn9 t;
    public static final bn9 u;
    public static final bn9 v;
    public static final bn9 w;
    public static final bn9 x;
    public static final bn9 y;
    public static final bn9 z;

    static {
        bn9 bn9Var = new bn9("WATCH", 0);
        t = bn9Var;
        bn9 bn9Var2 = new bn9("UNWATCH", 1);
        u = bn9Var2;
        bn9 bn9Var3 = new bn9("RATING", 2);
        v = bn9Var3;
        bn9 bn9Var4 = new bn9("WATCHLIST", 3);
        w = bn9Var4;
        bn9 bn9Var5 = new bn9("DROP", 4);
        x = bn9Var5;
        bn9 bn9Var6 = new bn9("COLLECTION", 5);
        y = bn9Var6;
        bn9 bn9Var7 = new bn9("FAVOURITE", 6);
        z = bn9Var7;
        bn9 bn9Var8 = new bn9("NOTE", 7);
        A = bn9Var8;
        bn9 bn9Var9 = new bn9("HOLD", 8);
        B = bn9Var9;
        C = new bn9[]{bn9Var, bn9Var2, bn9Var3, bn9Var4, bn9Var5, bn9Var6, bn9Var7, bn9Var8, bn9Var9};
        Companion = new an9();
        q = e77.H(ip7.t, new d79((byte) 28));
    }

    public static bn9 valueOf(String str) {
        return (bn9) Enum.valueOf(bn9.class, str);
    }

    public static bn9[] values() {
        return (bn9[]) C.clone();
    }
}
