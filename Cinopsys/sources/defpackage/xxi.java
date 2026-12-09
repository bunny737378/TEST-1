package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class xxi {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ xxi[] $VALUES;
    public static final xxi FAILED;
    public static final xxi NOT_REQUESTED;
    public static final xxi VERIFIED;
    public static final xxi VERIFIED_ON_DEVICE;

    static {
        xxi xxiVar = new xxi("NOT_REQUESTED", 0);
        NOT_REQUESTED = xxiVar;
        xxi xxiVar2 = new xxi("VERIFIED", 1);
        VERIFIED = xxiVar2;
        xxi xxiVar3 = new xxi("FAILED", 2);
        FAILED = xxiVar3;
        xxi xxiVar4 = new xxi("VERIFIED_ON_DEVICE", 3);
        VERIFIED_ON_DEVICE = xxiVar4;
        xxi[] xxiVarArr = {xxiVar, xxiVar2, xxiVar3, xxiVar4};
        $VALUES = xxiVarArr;
        $ENTRIES = new ws4(xxiVarArr);
    }

    public static xxi valueOf(String str) {
        return (xxi) Enum.valueOf(xxi.class, str);
    }

    public static xxi[] values() {
        return (xxi[]) $VALUES.clone();
    }
}
