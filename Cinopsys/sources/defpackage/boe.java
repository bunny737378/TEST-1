package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class boe {
    public static final boe q;
    public static final /* synthetic */ boe[] t;
    public static final /* synthetic */ ws4 u;

    /* JADX INFO: Fake field, exist only in values array */
    boe EF0;

    static {
        boe boeVar = new boe("STYLE", 0);
        boe boeVar2 = new boe("CONTENT", 1);
        q = boeVar2;
        boe[] boeVarArr = {boeVar, boeVar2, new boe("ARTWORK", 2)};
        t = boeVarArr;
        u = new ws4(boeVarArr);
    }

    public static boe valueOf(String str) {
        return (boe) Enum.valueOf(boe.class, str);
    }

    public static boe[] values() {
        return (boe[]) t.clone();
    }
}
