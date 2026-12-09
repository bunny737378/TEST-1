package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class efk {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ efk[] $VALUES;
    public static final dfk Companion;
    public static final efk ON_PRESS;
    public static final efk UNKNOWN;

    static {
        efk efkVar = new efk("ON_PRESS", 0);
        ON_PRESS = efkVar;
        efk efkVar2 = new efk("UNKNOWN", 1);
        UNKNOWN = efkVar2;
        efk[] efkVarArr = {efkVar, efkVar2};
        $VALUES = efkVarArr;
        $ENTRIES = new ws4(efkVarArr);
        Companion = new dfk();
    }

    public static efk valueOf(String str) {
        return (efk) Enum.valueOf(efk.class, str);
    }

    public static efk[] values() {
        return (efk[]) $VALUES.clone();
    }
}
