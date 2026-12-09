package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class nab {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ nab[] $VALUES;
    public static final mab Companion;
    public static final nab GREEDY;
    public static final nab LAZY;

    static {
        nab nabVar = new nab("GREEDY", 0);
        GREEDY = nabVar;
        nab nabVar2 = new nab("LAZY", 1);
        LAZY = nabVar2;
        nab[] nabVarArr = {nabVar, nabVar2};
        $VALUES = nabVarArr;
        $ENTRIES = new ws4(nabVarArr);
        Companion = new mab();
    }

    public static nab valueOf(String str) {
        return (nab) Enum.valueOf(nab.class, str);
    }

    public static nab[] values() {
        return (nab[]) $VALUES.clone();
    }
}
