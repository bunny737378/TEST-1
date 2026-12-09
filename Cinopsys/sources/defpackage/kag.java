package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class kag {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ kag[] $VALUES;
    public static final kag AMAZON;
    public static final kag APP_STORE;
    public static final hag Companion;
    public static final kag EXTERNAL;
    public static final kag GALAXY;
    public static final kag MAC_APP_STORE;
    public static final kag PADDLE;
    public static final kag PLAY_STORE;
    public static final kag PROMOTIONAL;
    public static final kag RC_BILLING;
    public static final kag STRIPE;
    public static final kag TEST_STORE;
    public static final kag UNKNOWN_STORE;

    static {
        kag kagVar = new kag("APP_STORE", 0);
        APP_STORE = kagVar;
        kag kagVar2 = new kag("MAC_APP_STORE", 1);
        MAC_APP_STORE = kagVar2;
        kag kagVar3 = new kag("PLAY_STORE", 2);
        PLAY_STORE = kagVar3;
        kag kagVar4 = new kag("STRIPE", 3);
        STRIPE = kagVar4;
        kag kagVar5 = new kag("PROMOTIONAL", 4);
        PROMOTIONAL = kagVar5;
        kag kagVar6 = new kag("UNKNOWN_STORE", 5);
        UNKNOWN_STORE = kagVar6;
        kag kagVar7 = new kag("AMAZON", 6);
        AMAZON = kagVar7;
        kag kagVar8 = new kag("RC_BILLING", 7);
        RC_BILLING = kagVar8;
        kag kagVar9 = new kag("EXTERNAL", 8);
        EXTERNAL = kagVar9;
        kag kagVar10 = new kag("PADDLE", 9);
        PADDLE = kagVar10;
        kag kagVar11 = new kag("TEST_STORE", 10);
        TEST_STORE = kagVar11;
        kag kagVar12 = new kag("GALAXY", 11);
        GALAXY = kagVar12;
        kag[] kagVarArr = {kagVar, kagVar2, kagVar3, kagVar4, kagVar5, kagVar6, kagVar7, kagVar8, kagVar9, kagVar10, kagVar11, kagVar12};
        $VALUES = kagVarArr;
        $ENTRIES = new ws4(kagVarArr);
        Companion = new hag();
    }

    public static kag valueOf(String str) {
        return (kag) Enum.valueOf(kag.class, str);
    }

    public static kag[] values() {
        return (kag[]) $VALUES.clone();
    }
}
