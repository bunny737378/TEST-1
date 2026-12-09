package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class jag {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ jag[] $VALUES;
    public static final jag AMAZON;
    public static final jag APP_STORE;
    public static final jag EXTERNAL;
    public static final jag GALAXY;
    public static final jag MAC_APP_STORE;
    public static final jag PADDLE;
    public static final jag PLAY_STORE;
    public static final jag PROMOTIONAL;
    public static final jag RC_BILLING;
    public static final jag STRIPE;
    public static final jag TEST_STORE;
    public static final jag UNKNOWN_STORE;

    static {
        jag jagVar = new jag("APP_STORE", 0);
        APP_STORE = jagVar;
        jag jagVar2 = new jag("MAC_APP_STORE", 1);
        MAC_APP_STORE = jagVar2;
        jag jagVar3 = new jag("PLAY_STORE", 2);
        PLAY_STORE = jagVar3;
        jag jagVar4 = new jag("STRIPE", 3);
        STRIPE = jagVar4;
        jag jagVar5 = new jag("PROMOTIONAL", 4);
        PROMOTIONAL = jagVar5;
        jag jagVar6 = new jag("UNKNOWN_STORE", 5);
        UNKNOWN_STORE = jagVar6;
        jag jagVar7 = new jag("AMAZON", 6);
        AMAZON = jagVar7;
        jag jagVar8 = new jag("RC_BILLING", 7);
        RC_BILLING = jagVar8;
        jag jagVar9 = new jag("EXTERNAL", 8);
        EXTERNAL = jagVar9;
        jag jagVar10 = new jag("PADDLE", 9);
        PADDLE = jagVar10;
        jag jagVar11 = new jag("TEST_STORE", 10);
        TEST_STORE = jagVar11;
        jag jagVar12 = new jag("GALAXY", 11);
        GALAXY = jagVar12;
        jag[] jagVarArr = {jagVar, jagVar2, jagVar3, jagVar4, jagVar5, jagVar6, jagVar7, jagVar8, jagVar9, jagVar10, jagVar11, jagVar12};
        $VALUES = jagVarArr;
        $ENTRIES = new ws4(jagVarArr);
    }

    public static jag valueOf(String str) {
        return (jag) Enum.valueOf(jag.class, str);
    }

    public static jag[] values() {
        return (jag[]) $VALUES.clone();
    }
}
