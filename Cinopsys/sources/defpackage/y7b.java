package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class y7b {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ y7b[] $VALUES;
    public static final x7b Companion;
    public static final y7b EASE_IN;
    public static final y7b EASE_IN_OUT;
    public static final y7b EASE_OUT;
    public static final y7b LINEAR;

    static {
        y7b y7bVar = new y7b("EASE_IN", 0);
        EASE_IN = y7bVar;
        y7b y7bVar2 = new y7b("EASE_OUT", 1);
        EASE_OUT = y7bVar2;
        y7b y7bVar3 = new y7b("EASE_IN_OUT", 2);
        EASE_IN_OUT = y7bVar3;
        y7b y7bVar4 = new y7b("LINEAR", 3);
        LINEAR = y7bVar4;
        y7b[] y7bVarArr = {y7bVar, y7bVar2, y7bVar3, y7bVar4};
        $VALUES = y7bVarArr;
        $ENTRIES = new ws4(y7bVarArr);
        Companion = new x7b();
    }

    public static y7b valueOf(String str) {
        return (y7b) Enum.valueOf(y7b.class, str);
    }

    public static y7b[] values() {
        return (y7b[]) $VALUES.clone();
    }
}
