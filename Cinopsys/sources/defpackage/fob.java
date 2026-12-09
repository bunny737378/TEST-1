package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class fob {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ fob[] $VALUES;
    public static final fob SHOULD_BE_MARKED_SYNCED;
    public static final fob SHOULD_NOT_CONSUME;
    public static final fob SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME;

    static {
        fob fobVar = new fob("SHOULD_BE_MARKED_SYNCED", 0);
        SHOULD_BE_MARKED_SYNCED = fobVar;
        fob fobVar2 = new fob("SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME", 1);
        SHOULD_USE_OFFLINE_ENTITLEMENTS_AND_NOT_CONSUME = fobVar2;
        fob fobVar3 = new fob("SHOULD_NOT_CONSUME", 2);
        SHOULD_NOT_CONSUME = fobVar3;
        fob[] fobVarArr = {fobVar, fobVar2, fobVar3};
        $VALUES = fobVarArr;
        $ENTRIES = new ws4(fobVarArr);
    }

    public static fob valueOf(String str) {
        return (fob) Enum.valueOf(fob.class, str);
    }

    public static fob[] values() {
        return (fob[]) $VALUES.clone();
    }
}
