package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class wbb {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ wbb[] $VALUES;
    public static final wbb DAY;
    public static final wbb MONTH;
    public static final wbb UNKNOWN;
    public static final wbb WEEK;
    public static final wbb YEAR;

    static {
        wbb wbbVar = new wbb("DAY", 0);
        DAY = wbbVar;
        wbb wbbVar2 = new wbb("WEEK", 1);
        WEEK = wbbVar2;
        wbb wbbVar3 = new wbb("MONTH", 2);
        MONTH = wbbVar3;
        wbb wbbVar4 = new wbb("YEAR", 3);
        YEAR = wbbVar4;
        wbb wbbVar5 = new wbb("UNKNOWN", 4);
        UNKNOWN = wbbVar5;
        wbb[] wbbVarArr = {wbbVar, wbbVar2, wbbVar3, wbbVar4, wbbVar5};
        $VALUES = wbbVarArr;
        $ENTRIES = new ws4(wbbVarArr);
    }

    public static wbb valueOf(String str) {
        return (wbb) Enum.valueOf(wbb.class, str);
    }

    public static wbb[] values() {
        return (wbb[]) $VALUES.clone();
    }
}
