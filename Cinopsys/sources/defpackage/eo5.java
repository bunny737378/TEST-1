package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class eo5 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ eo5[] $VALUES;
    public static final do5 Companion;
    public static final eo5 ITALIC;
    public static final eo5 NORMAL;

    static {
        eo5 eo5Var = new eo5("NORMAL", 0);
        NORMAL = eo5Var;
        eo5 eo5Var2 = new eo5("ITALIC", 1);
        ITALIC = eo5Var2;
        eo5[] eo5VarArr = {eo5Var, eo5Var2};
        $VALUES = eo5VarArr;
        $ENTRIES = new ws4(eo5VarArr);
        Companion = new do5();
    }

    public static eo5 valueOf(String str) {
        return (eo5) Enum.valueOf(eo5.class, str);
    }

    public static eo5[] values() {
        return (eo5[]) $VALUES.clone();
    }
}
