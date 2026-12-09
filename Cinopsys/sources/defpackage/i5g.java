package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class i5g {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ i5g[] $VALUES;
    public static final i5g BOOLEAN;
    public static final h5g Companion;
    public static final i5g DOUBLE;
    public static final i5g INTEGER;
    public static final i5g STRING;
    public static final i5g UNKNOWN;

    static {
        i5g i5gVar = new i5g("BOOLEAN", 0);
        BOOLEAN = i5gVar;
        i5g i5gVar2 = new i5g("INTEGER", 1);
        INTEGER = i5gVar2;
        i5g i5gVar3 = new i5g("DOUBLE", 2);
        DOUBLE = i5gVar3;
        i5g i5gVar4 = new i5g("STRING", 3);
        STRING = i5gVar4;
        i5g i5gVar5 = new i5g("UNKNOWN", 4);
        UNKNOWN = i5gVar5;
        i5g[] i5gVarArr = {i5gVar, i5gVar2, i5gVar3, i5gVar4, i5gVar5};
        $VALUES = i5gVarArr;
        $ENTRIES = new ws4(i5gVarArr);
        Companion = new h5g();
    }

    public static i5g valueOf(String str) {
        return (i5g) Enum.valueOf(i5g.class, str);
    }

    public static i5g[] values() {
        return (i5g[]) $VALUES.clone();
    }
}
