package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ntb {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ ntb[] $VALUES;
    public static final ntb INAPP;
    public static final ntb SUBS;
    public static final ntb UNKNOWN;

    static {
        ntb ntbVar = new ntb("SUBS", 0);
        SUBS = ntbVar;
        ntb ntbVar2 = new ntb("INAPP", 1);
        INAPP = ntbVar2;
        ntb ntbVar3 = new ntb("UNKNOWN", 2);
        UNKNOWN = ntbVar3;
        ntb[] ntbVarArr = {ntbVar, ntbVar2, ntbVar3};
        $VALUES = ntbVarArr;
        $ENTRIES = new ws4(ntbVarArr);
    }

    public static ntb valueOf(String str) {
        return (ntb) Enum.valueOf(ntb.class, str);
    }

    public static ntb[] values() {
        return (ntb[]) $VALUES.clone();
    }
}
