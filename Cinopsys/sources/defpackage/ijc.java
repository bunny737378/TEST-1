package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class ijc {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ ijc[] $VALUES;
    public static final ijc AMAZON_PURCHASE;
    public static final ijc GALAXY_PURCHASE;
    public static final ijc GOOGLE_PURCHASE;
    public static final ijc GOOGLE_RESTORED_PURCHASE;

    static {
        ijc ijcVar = new ijc("GOOGLE_PURCHASE", 0);
        GOOGLE_PURCHASE = ijcVar;
        ijc ijcVar2 = new ijc("GOOGLE_RESTORED_PURCHASE", 1);
        GOOGLE_RESTORED_PURCHASE = ijcVar2;
        ijc ijcVar3 = new ijc("AMAZON_PURCHASE", 2);
        AMAZON_PURCHASE = ijcVar3;
        ijc ijcVar4 = new ijc("GALAXY_PURCHASE", 3);
        GALAXY_PURCHASE = ijcVar4;
        ijc[] ijcVarArr = {ijcVar, ijcVar2, ijcVar3, ijcVar4};
        $VALUES = ijcVarArr;
        $ENTRIES = new ws4(ijcVarArr);
    }

    public static ijc valueOf(String str) {
        return (ijc) Enum.valueOf(ijc.class, str);
    }

    public static ijc[] values() {
        return (ijc[]) $VALUES.clone();
    }
}
