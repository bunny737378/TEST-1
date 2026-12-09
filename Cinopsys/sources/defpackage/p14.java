package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class p14 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ p14[] $VALUES;
    public static final o14 Companion;
    public static final p14 customer_center;
    public static final p14 privacy_policy;
    public static final p14 sheet;
    public static final p14 terms;
    public static final p14 unknown;
    public static final p14 url;

    static {
        p14 p14Var = new p14("customer_center", 0);
        customer_center = p14Var;
        p14 p14Var2 = new p14("privacy_policy", 1);
        privacy_policy = p14Var2;
        p14 p14Var3 = new p14("terms", 2);
        terms = p14Var3;
        p14 p14Var4 = new p14("url", 3);
        url = p14Var4;
        p14 p14Var5 = new p14("sheet", 4);
        sheet = p14Var5;
        p14 p14Var6 = new p14("unknown", 5);
        unknown = p14Var6;
        p14[] p14VarArr = {p14Var, p14Var2, p14Var3, p14Var4, p14Var5, p14Var6};
        $VALUES = p14VarArr;
        $ENTRIES = new ws4(p14VarArr);
        Companion = new o14();
    }

    public static p14 valueOf(String str) {
        return (p14) Enum.valueOf(p14.class, str);
    }

    public static p14[] values() {
        return (p14[]) $VALUES.clone();
    }
}
