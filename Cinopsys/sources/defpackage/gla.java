package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class gla {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ gla[] $VALUES;
    public static final gla DISCOUNTED_RECURRING_PAYMENT;
    public static final gla FREE_TRIAL;
    public static final gla SINGLE_PAYMENT;

    static {
        gla glaVar = new gla("FREE_TRIAL", 0);
        FREE_TRIAL = glaVar;
        gla glaVar2 = new gla("SINGLE_PAYMENT", 1);
        SINGLE_PAYMENT = glaVar2;
        gla glaVar3 = new gla("DISCOUNTED_RECURRING_PAYMENT", 2);
        DISCOUNTED_RECURRING_PAYMENT = glaVar3;
        gla[] glaVarArr = {glaVar, glaVar2, glaVar3};
        $VALUES = glaVarArr;
        $ENTRIES = new ws4(glaVarArr);
    }

    public static gla valueOf(String str) {
        return (gla) Enum.valueOf(gla.class, str);
    }

    public static gla[] values() {
        return (gla[]) $VALUES.clone();
    }
}
