package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class cbh {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ cbh[] $VALUES;
    public static final bbh Companion;
    public static final cbh Title;
    public static final cbh TitleAndDescription;

    static {
        cbh cbhVar = new cbh("Title", 0);
        Title = cbhVar;
        cbh cbhVar2 = new cbh("TitleAndDescription", 1);
        TitleAndDescription = cbhVar2;
        cbh[] cbhVarArr = {cbhVar, cbhVar2};
        $VALUES = cbhVarArr;
        $ENTRIES = new ws4(cbhVarArr);
        Companion = new bbh();
    }

    public static cbh valueOf(String str) {
        return (cbh) Enum.valueOf(cbh.class, str);
    }

    public static cbh[] values() {
        return (cbh[]) $VALUES.clone();
    }
}
