package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class hjc {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ hjc[] $VALUES;
    public static final hjc PENDING;
    public static final hjc PURCHASED;
    public static final hjc UNSPECIFIED_STATE;

    static {
        hjc hjcVar = new hjc("UNSPECIFIED_STATE", 0);
        UNSPECIFIED_STATE = hjcVar;
        hjc hjcVar2 = new hjc("PURCHASED", 1);
        PURCHASED = hjcVar2;
        hjc hjcVar3 = new hjc("PENDING", 2);
        PENDING = hjcVar3;
        hjc[] hjcVarArr = {hjcVar, hjcVar2, hjcVar3};
        $VALUES = hjcVarArr;
        $ENTRIES = new ws4(hjcVarArr);
    }

    public static hjc valueOf(String str) {
        return (hjc) Enum.valueOf(hjc.class, str);
    }

    public static hjc[] values() {
        return (hjc[]) $VALUES.clone();
    }
}
