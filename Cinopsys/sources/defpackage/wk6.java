package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class wk6 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ wk6[] $VALUES;
    public static final wk6 CENTER;
    public static final vk6 Companion;
    public static final wk6 LEADING;
    public static final wk6 TRAILING;

    static {
        wk6 wk6Var = new wk6("LEADING", 0);
        LEADING = wk6Var;
        wk6 wk6Var2 = new wk6("CENTER", 1);
        CENTER = wk6Var2;
        wk6 wk6Var3 = new wk6("TRAILING", 2);
        TRAILING = wk6Var3;
        wk6[] wk6VarArr = {wk6Var, wk6Var2, wk6Var3};
        $VALUES = wk6VarArr;
        $ENTRIES = new ws4(wk6VarArr);
        Companion = new vk6();
    }

    public static wk6 valueOf(String str) {
        return (wk6) Enum.valueOf(wk6.class, str);
    }

    public static wk6[] values() {
        return (wk6[]) $VALUES.clone();
    }
}
