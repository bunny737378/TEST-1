package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class yxi {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ yxi[] $VALUES;
    public static final yxi FAILED;
    public static final yxi NOT_REQUESTED;
    public static final yxi VERIFIED;
    public static final yxi VERIFIED_ON_DEVICE;

    static {
        yxi yxiVar = new yxi("NOT_REQUESTED", 0);
        NOT_REQUESTED = yxiVar;
        yxi yxiVar2 = new yxi("VERIFIED", 1);
        VERIFIED = yxiVar2;
        yxi yxiVar3 = new yxi("FAILED", 2);
        FAILED = yxiVar3;
        yxi yxiVar4 = new yxi("VERIFIED_ON_DEVICE", 3);
        VERIFIED_ON_DEVICE = yxiVar4;
        yxi[] yxiVarArr = {yxiVar, yxiVar2, yxiVar3, yxiVar4};
        $VALUES = yxiVarArr;
        $ENTRIES = new ws4(yxiVarArr);
    }

    public static yxi valueOf(String str) {
        return (yxi) Enum.valueOf(yxi.class, str);
    }

    public static yxi[] values() {
        return (yxi[]) $VALUES.clone();
    }
}
