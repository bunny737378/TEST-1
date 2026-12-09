package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class icb {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ icb[] $VALUES;
    public static final icb INTRO;
    public static final icb NORMAL;
    public static final icb PREPAID;
    public static final icb TRIAL;

    static {
        icb icbVar = new icb("NORMAL", 0);
        NORMAL = icbVar;
        icb icbVar2 = new icb("INTRO", 1);
        INTRO = icbVar2;
        icb icbVar3 = new icb("TRIAL", 2);
        TRIAL = icbVar3;
        icb icbVar4 = new icb("PREPAID", 3);
        PREPAID = icbVar4;
        icb[] icbVarArr = {icbVar, icbVar2, icbVar3, icbVar4};
        $VALUES = icbVarArr;
        $ENTRIES = new ws4(icbVarArr);
    }

    public static icb valueOf(String str) {
        return (icb) Enum.valueOf(icb.class, str);
    }

    public static icb[] values() {
        return (icb[]) $VALUES.clone();
    }
}
