package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class cu7 {
    public static final cu7 q;
    public static final cu7 t;
    public static final cu7 u;
    public static final cu7 v;
    public static final cu7 w;
    public static final cu7 x;
    public static final /* synthetic */ cu7[] y;

    static {
        cu7 cu7Var = new cu7("LISTS", 0);
        q = cu7Var;
        cu7 cu7Var2 = new cu7("WATCHLIST", 1);
        t = cu7Var2;
        cu7 cu7Var3 = new cu7("FAVORITES", 2);
        u = cu7Var3;
        cu7 cu7Var4 = new cu7("COLLECTION", 3);
        v = cu7Var4;
        cu7 cu7Var5 = new cu7("ITEMS_PER_LIST", 4);
        w = cu7Var5;
        cu7 cu7Var6 = new cu7("NOTES", 5);
        x = cu7Var6;
        y = new cu7[]{cu7Var, cu7Var2, cu7Var3, cu7Var4, cu7Var5, cu7Var6};
    }

    public static cu7 valueOf(String str) {
        return (cu7) Enum.valueOf(cu7.class, str);
    }

    public static cu7[] values() {
        return (cu7[]) y.clone();
    }
}
