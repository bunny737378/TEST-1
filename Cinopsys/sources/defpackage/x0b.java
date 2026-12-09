package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class x0b {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ x0b[] $VALUES;
    public static final x0b ASSIGNED;
    public static final x0b FAMILY_SHARED;
    public static final x0b PURCHASED;
    public static final x0b UNKNOWN;

    static {
        x0b x0bVar = new x0b("PURCHASED", 0);
        PURCHASED = x0bVar;
        x0b x0bVar2 = new x0b("FAMILY_SHARED", 1);
        FAMILY_SHARED = x0bVar2;
        x0b x0bVar3 = new x0b("UNKNOWN", 2);
        UNKNOWN = x0bVar3;
        x0b x0bVar4 = new x0b("ASSIGNED", 3);
        ASSIGNED = x0bVar4;
        x0b[] x0bVarArr = {x0bVar, x0bVar2, x0bVar3, x0bVar4};
        $VALUES = x0bVarArr;
        $ENTRIES = new ws4(x0bVarArr);
    }

    public static x0b valueOf(String str) {
        return (x0b) Enum.valueOf(x0b.class, str);
    }

    public static x0b[] values() {
        return (x0b[]) $VALUES.clone();
    }
}
