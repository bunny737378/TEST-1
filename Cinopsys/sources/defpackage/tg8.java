package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class tg8 {
    public static final tg8 q;
    public static final tg8 t;
    public static final tg8 u;
    public static final /* synthetic */ tg8[] v;

    static {
        tg8 tg8Var = new tg8("IsPlacedInLookahead", 0);
        q = tg8Var;
        tg8 tg8Var2 = new tg8("IsPlacedInApproach", 1);
        t = tg8Var2;
        tg8 tg8Var3 = new tg8("IsNotPlaced", 2);
        u = tg8Var3;
        v = new tg8[]{tg8Var, tg8Var2, tg8Var3};
    }

    public static tg8 valueOf(String str) {
        return (tg8) Enum.valueOf(tg8.class, str);
    }

    public static tg8[] values() {
        return (tg8[]) v.clone();
    }
}
