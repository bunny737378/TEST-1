package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class il3 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ il3[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final il3 CANCEL;
    public static final il3 CHANGE_PLANS;
    public static final il3 CUSTOM_ACTION;
    public static final il3 CUSTOM_URL;
    public static final hl3 Companion;
    public static final il3 MISSING_PURCHASE;
    public static final il3 REFUND_REQUEST;
    public static final il3 UNKNOWN;

    static {
        il3 il3Var = new il3("MISSING_PURCHASE", 0);
        MISSING_PURCHASE = il3Var;
        il3 il3Var2 = new il3("REFUND_REQUEST", 1);
        REFUND_REQUEST = il3Var2;
        il3 il3Var3 = new il3("CHANGE_PLANS", 2);
        CHANGE_PLANS = il3Var3;
        il3 il3Var4 = new il3("CANCEL", 3);
        CANCEL = il3Var4;
        il3 il3Var5 = new il3("CUSTOM_URL", 4);
        CUSTOM_URL = il3Var5;
        il3 il3Var6 = new il3("CUSTOM_ACTION", 5);
        CUSTOM_ACTION = il3Var6;
        il3 il3Var7 = new il3("UNKNOWN", 6);
        UNKNOWN = il3Var7;
        il3[] il3VarArr = {il3Var, il3Var2, il3Var3, il3Var4, il3Var5, il3Var6, il3Var7};
        $VALUES = il3VarArr;
        $ENTRIES = new ws4(il3VarArr);
        Companion = new hl3();
        $cachedSerializer$delegate = e77.H(ip7.t, new k23((byte) 14));
    }

    public static il3 valueOf(String str) {
        return (il3) Enum.valueOf(il3.class, str);
    }

    public static il3[] values() {
        return (il3[]) $VALUES.clone();
    }
}
