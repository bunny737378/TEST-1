package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class eed {
    public static final eed q;
    public static final /* synthetic */ eed[] t;
    public static final /* synthetic */ ws4 u;

    static {
        eed eedVar = new eed("ALL", 0);
        q = eedVar;
        eed[] eedVarArr = {eedVar, new eed("MOVIES", 1), new eed("SHOWS", 2)};
        t = eedVarArr;
        u = new ws4(eedVarArr);
    }

    public static eed valueOf(String str) {
        return (eed) Enum.valueOf(eed.class, str);
    }

    public static eed[] values() {
        return (eed[]) t.clone();
    }
}
