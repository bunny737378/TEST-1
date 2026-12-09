package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class mtb {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ mtb[] $VALUES;
    public static final mtb INAPP;
    public static final mtb SUBS;
    public static final mtb UNKNOWN;

    static {
        mtb mtbVar = new mtb("SUBS", 0);
        SUBS = mtbVar;
        mtb mtbVar2 = new mtb("INAPP", 1);
        INAPP = mtbVar2;
        mtb mtbVar3 = new mtb("UNKNOWN", 2);
        UNKNOWN = mtbVar3;
        mtb[] mtbVarArr = {mtbVar, mtbVar2, mtbVar3};
        $VALUES = mtbVarArr;
        $ENTRIES = new ws4(mtbVarArr);
    }

    public static mtb valueOf(String str) {
        return (mtb) Enum.valueOf(mtb.class, str);
    }

    public static mtb[] values() {
        return (mtb[]) $VALUES.clone();
    }
}
