package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class bic {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ bic[] $VALUES;
    public static final aic Companion;
    public static final bic IN_APP_CHECKOUT;
    public static final bic WEB_CHECKOUT;
    public static final bic WEB_PRODUCT_SELECTION;

    static {
        bic bicVar = new bic("IN_APP_CHECKOUT", 0);
        IN_APP_CHECKOUT = bicVar;
        bic bicVar2 = new bic("WEB_CHECKOUT", 1);
        WEB_CHECKOUT = bicVar2;
        bic bicVar3 = new bic("WEB_PRODUCT_SELECTION", 2);
        WEB_PRODUCT_SELECTION = bicVar3;
        bic[] bicVarArr = {bicVar, bicVar2, bicVar3};
        $VALUES = bicVarArr;
        $ENTRIES = new ws4(bicVarArr);
        Companion = new aic();
    }

    public static bic valueOf(String str) {
        return (bic) Enum.valueOf(bic.class, str);
    }

    public static bic[] values() {
        return (bic[]) $VALUES.clone();
    }
}
