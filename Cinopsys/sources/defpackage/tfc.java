package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class tfc {
    public static final tfc q;
    public static final /* synthetic */ tfc[] t;

    static {
        tfc tfcVar = new tfc("DEFAULT", 0);
        q = tfcVar;
        t = new tfc[]{tfcVar, new tfc("SIGNED", 1), new tfc("FIXED", 2)};
    }

    public static tfc valueOf(String str) {
        return (tfc) Enum.valueOf(tfc.class, str);
    }

    public static tfc[] values() {
        return (tfc[]) t.clone();
    }
}
