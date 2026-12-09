package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class eyi {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ eyi[] $VALUES;
    public static final eyi BOTTOM;
    public static final eyi CENTER;
    public static final dyi Companion;
    public static final eyi TOP;

    static {
        eyi eyiVar = new eyi("TOP", 0);
        TOP = eyiVar;
        eyi eyiVar2 = new eyi("CENTER", 1);
        CENTER = eyiVar2;
        eyi eyiVar3 = new eyi("BOTTOM", 2);
        BOTTOM = eyiVar3;
        eyi[] eyiVarArr = {eyiVar, eyiVar2, eyiVar3};
        $VALUES = eyiVarArr;
        $ENTRIES = new ws4(eyiVarArr);
        Companion = new dyi();
    }

    public static eyi valueOf(String str) {
        return (eyi) Enum.valueOf(eyi.class, str);
    }

    public static eyi[] values() {
        return (eyi[]) $VALUES.clone();
    }
}
