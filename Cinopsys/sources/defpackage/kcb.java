package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class kcb {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ kcb[] $VALUES;
    public static final kcb DAY;
    public static final kcb MONTH;
    public static final kcb UNKNOWN;
    public static final kcb WEEK;
    public static final kcb YEAR;

    static {
        kcb kcbVar = new kcb("DAY", 0);
        DAY = kcbVar;
        kcb kcbVar2 = new kcb("WEEK", 1);
        WEEK = kcbVar2;
        kcb kcbVar3 = new kcb("MONTH", 2);
        MONTH = kcbVar3;
        kcb kcbVar4 = new kcb("YEAR", 3);
        YEAR = kcbVar4;
        kcb kcbVar5 = new kcb("UNKNOWN", 4);
        UNKNOWN = kcbVar5;
        kcb[] kcbVarArr = {kcbVar, kcbVar2, kcbVar3, kcbVar4, kcbVar5};
        $VALUES = kcbVarArr;
        $ENTRIES = new ws4(kcbVarArr);
    }

    public static kcb valueOf(String str) {
        return (kcb) Enum.valueOf(kcb.class, str);
    }

    public static kcb[] values() {
        return (kcb[]) $VALUES.clone();
    }
}
