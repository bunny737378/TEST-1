package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class s43 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ s43[] $VALUES;
    public static final r43 Companion;
    public static final s43 NO_NETWORK;
    public static final s43 OTHER;
    public static final s43 TIMEOUT;

    static {
        s43 s43Var = new s43("TIMEOUT", 0);
        TIMEOUT = s43Var;
        s43 s43Var2 = new s43("NO_NETWORK", 1);
        NO_NETWORK = s43Var2;
        s43 s43Var3 = new s43("OTHER", 2);
        OTHER = s43Var3;
        s43[] s43VarArr = {s43Var, s43Var2, s43Var3};
        $VALUES = s43VarArr;
        $ENTRIES = new ws4(s43VarArr);
        Companion = new r43();
    }

    public static s43 valueOf(String str) {
        return (s43) Enum.valueOf(s43.class, str);
    }

    public static s43[] values() {
        return (s43[]) $VALUES.clone();
    }
}
