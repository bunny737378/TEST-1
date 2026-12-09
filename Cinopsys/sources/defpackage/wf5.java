package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class wf5 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ wf5[] $VALUES;
    public static final wf5 CENTER;
    public static final vf5 Companion;
    public static final wf5 END;
    public static final wf5 SPACE_AROUND;
    public static final wf5 SPACE_BETWEEN;
    public static final wf5 SPACE_EVENLY;
    public static final wf5 START;

    static {
        wf5 wf5Var = new wf5("START", 0);
        START = wf5Var;
        wf5 wf5Var2 = new wf5("END", 1);
        END = wf5Var2;
        wf5 wf5Var3 = new wf5("CENTER", 2);
        CENTER = wf5Var3;
        wf5 wf5Var4 = new wf5("SPACE_BETWEEN", 3);
        SPACE_BETWEEN = wf5Var4;
        wf5 wf5Var5 = new wf5("SPACE_AROUND", 4);
        SPACE_AROUND = wf5Var5;
        wf5 wf5Var6 = new wf5("SPACE_EVENLY", 5);
        SPACE_EVENLY = wf5Var6;
        wf5[] wf5VarArr = {wf5Var, wf5Var2, wf5Var3, wf5Var4, wf5Var5, wf5Var6};
        $VALUES = wf5VarArr;
        $ENTRIES = new ws4(wf5VarArr);
        Companion = new vf5();
    }

    public static wf5 valueOf(String str) {
        return (wf5) Enum.valueOf(wf5.class, str);
    }

    public static wf5[] values() {
        return (wf5[]) $VALUES.clone();
    }
}
