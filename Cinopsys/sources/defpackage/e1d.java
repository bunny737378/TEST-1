package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class e1d {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ e1d[] $VALUES;
    public static final e1d FINITE_RECURRING;
    public static final e1d INFINITE_RECURRING;
    public static final e1d NON_RECURRING;
    public static final e1d UNKNOWN;

    static {
        e1d e1dVar = new e1d("INFINITE_RECURRING", 0);
        INFINITE_RECURRING = e1dVar;
        e1d e1dVar2 = new e1d("FINITE_RECURRING", 1);
        FINITE_RECURRING = e1dVar2;
        e1d e1dVar3 = new e1d("NON_RECURRING", 2);
        NON_RECURRING = e1dVar3;
        e1d e1dVar4 = new e1d("UNKNOWN", 3);
        UNKNOWN = e1dVar4;
        e1d[] e1dVarArr = {e1dVar, e1dVar2, e1dVar3, e1dVar4};
        $VALUES = e1dVarArr;
        $ENTRIES = new ws4(e1dVarArr);
    }

    public static e1d valueOf(String str) {
        return (e1d) Enum.valueOf(e1d.class, str);
    }

    public static e1d[] values() {
        return (e1d[]) $VALUES.clone();
    }
}
