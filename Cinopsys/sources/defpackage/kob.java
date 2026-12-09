package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class kob {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ kob[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final iob Companion;
    public static final kob PURCHASE;
    public static final kob RESTORE;
    public static final kob UNSYNCED_ACTIVE_PURCHASES;

    static {
        kob kobVar = new kob("RESTORE", 0);
        RESTORE = kobVar;
        kob kobVar2 = new kob("PURCHASE", 1);
        PURCHASE = kobVar2;
        kob kobVar3 = new kob("UNSYNCED_ACTIVE_PURCHASES", 2);
        UNSYNCED_ACTIVE_PURCHASES = kobVar3;
        kob[] kobVarArr = {kobVar, kobVar2, kobVar3};
        $VALUES = kobVarArr;
        $ENTRIES = new ws4(kobVarArr);
        Companion = new iob();
        $cachedSerializer$delegate = e77.H(ip7.t, new ngb((byte) 20));
    }

    public static kob valueOf(String str) {
        return (kob) Enum.valueOf(kob.class, str);
    }

    public static kob[] values() {
        return (kob[]) $VALUES.clone();
    }
}
