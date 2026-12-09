package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class p92 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ p92[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final p92 CUSTOM;
    public static final o92 Companion;
    public static final p92 STANDARD;

    static {
        p92 p92Var = new p92("STANDARD", 0);
        STANDARD = p92Var;
        p92 p92Var2 = new p92("CUSTOM", 1);
        CUSTOM = p92Var2;
        p92[] p92VarArr = {p92Var, p92Var2};
        $VALUES = p92VarArr;
        $ENTRIES = new ws4(p92VarArr);
        Companion = new o92();
        $cachedSerializer$delegate = e77.H(ip7.t, new rq1((byte) 12));
    }

    public static p92 valueOf(String str) {
        return (p92) Enum.valueOf(p92.class, str);
    }

    public static p92[] values() {
        return (p92[]) $VALUES.clone();
    }
}
