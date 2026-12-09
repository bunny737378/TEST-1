package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class y0b {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ y0b[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final y0b ASSIGNED;
    public static final w0b Companion;
    public static final y0b FAMILY_SHARED;
    public static final y0b PURCHASED;
    public static final y0b UNKNOWN;

    static {
        y0b y0bVar = new y0b("PURCHASED", 0);
        PURCHASED = y0bVar;
        y0b y0bVar2 = new y0b("FAMILY_SHARED", 1);
        FAMILY_SHARED = y0bVar2;
        y0b y0bVar3 = new y0b("ASSIGNED", 2);
        ASSIGNED = y0bVar3;
        y0b y0bVar4 = new y0b("UNKNOWN", 3);
        UNKNOWN = y0bVar4;
        y0b[] y0bVarArr = {y0bVar, y0bVar2, y0bVar3, y0bVar4};
        $VALUES = y0bVarArr;
        $ENTRIES = new ws4(y0bVarArr);
        Companion = new w0b();
        $cachedSerializer$delegate = e77.H(ip7.t, new gq9((byte) 13));
    }

    public static y0b valueOf(String str) {
        return (y0b) Enum.valueOf(y0b.class, str);
    }

    public static y0b[] values() {
        return (y0b[]) $VALUES.clone();
    }
}
