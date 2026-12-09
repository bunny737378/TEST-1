package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class qjc {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ qjc[] $VALUES;
    public static final qjc MY_APP;
    public static final qjc REVENUECAT;

    static {
        qjc qjcVar = new qjc("REVENUECAT", 0);
        REVENUECAT = qjcVar;
        qjc qjcVar2 = new qjc("MY_APP", 1);
        MY_APP = qjcVar2;
        qjc[] qjcVarArr = {qjcVar, qjcVar2};
        $VALUES = qjcVarArr;
        $ENTRIES = new ws4(qjcVarArr);
    }

    public static qjc valueOf(String str) {
        return (qjc) Enum.valueOf(qjc.class, str);
    }

    public static qjc[] values() {
        return (qjc[]) $VALUES.clone();
    }
}
