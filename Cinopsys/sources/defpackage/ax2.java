package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class ax2 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ ax2[] $VALUES;
    private static final zj7 $cachedSerializer$delegate;
    public static final zw2 Companion;
    public static final ax2 IN;
    public static final ax2 NOT_IN;

    static {
        ax2 ax2Var = new ax2("IN", 0);
        IN = ax2Var;
        ax2 ax2Var2 = new ax2("NOT_IN", 1);
        NOT_IN = ax2Var2;
        ax2[] ax2VarArr = {ax2Var, ax2Var2};
        $VALUES = ax2VarArr;
        $ENTRIES = new ws4(ax2VarArr);
        Companion = new zw2();
        $cachedSerializer$delegate = e77.H(ip7.t, new fd2((byte) 14));
    }

    public static ax2 valueOf(String str) {
        return (ax2) Enum.valueOf(ax2.class, str);
    }

    public static ax2[] values() {
        return (ax2[]) $VALUES.clone();
    }
}
