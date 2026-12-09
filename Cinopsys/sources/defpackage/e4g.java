package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class e4g {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ e4g[] $VALUES;
    public static final d4g Companion;
    public static final e4g NONE;
    public static final e4g SCROLL;

    static {
        e4g e4gVar = new e4g("NONE", 0);
        NONE = e4gVar;
        e4g e4gVar2 = new e4g("SCROLL", 1);
        SCROLL = e4gVar2;
        e4g[] e4gVarArr = {e4gVar, e4gVar2};
        $VALUES = e4gVarArr;
        $ENTRIES = new ws4(e4gVarArr);
        Companion = new d4g();
    }

    public static e4g valueOf(String str) {
        return (e4g) Enum.valueOf(e4g.class, str);
    }

    public static e4g[] values() {
        return (e4g[]) $VALUES.clone();
    }
}
