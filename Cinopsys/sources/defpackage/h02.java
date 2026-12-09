package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class h02 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ h02[] $VALUES;
    public static final h02 BOTTOM;
    public static final g02 Companion;
    public static final h02 TOP;

    static {
        h02 h02Var = new h02("TOP", 0);
        TOP = h02Var;
        h02 h02Var2 = new h02("BOTTOM", 1);
        BOTTOM = h02Var2;
        h02[] h02VarArr = {h02Var, h02Var2};
        $VALUES = h02VarArr;
        $ENTRIES = new ws4(h02VarArr);
        Companion = new g02();
    }

    public static h02 valueOf(String str) {
        return (h02) Enum.valueOf(h02.class, str);
    }

    public static h02[] values() {
        return (h02[]) $VALUES.clone();
    }
}
