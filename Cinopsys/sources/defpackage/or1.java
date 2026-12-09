package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class or1 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ or1[] $VALUES;
    public static final nr1 Companion;
    public static final or1 DEEP_LINK;
    public static final or1 EXTERNAL_BROWSER;
    public static final or1 IN_APP_BROWSER;
    public static final or1 UNKNOWN;

    static {
        or1 or1Var = new or1("IN_APP_BROWSER", 0);
        IN_APP_BROWSER = or1Var;
        or1 or1Var2 = new or1("EXTERNAL_BROWSER", 1);
        EXTERNAL_BROWSER = or1Var2;
        or1 or1Var3 = new or1("DEEP_LINK", 2);
        DEEP_LINK = or1Var3;
        or1 or1Var4 = new or1("UNKNOWN", 3);
        UNKNOWN = or1Var4;
        or1[] or1VarArr = {or1Var, or1Var2, or1Var3, or1Var4};
        $VALUES = or1VarArr;
        $ENTRIES = new ws4(or1VarArr);
        Companion = new nr1();
    }

    public static or1 valueOf(String str) {
        return (or1) Enum.valueOf(or1.class, str);
    }

    public static or1[] values() {
        return (or1[]) $VALUES.clone();
    }
}
