package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class j4d {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ j4d[] $VALUES;
    public static final j4d API;
    public static final j4d BLOB;

    static {
        j4d j4dVar = new j4d("API", 0);
        API = j4dVar;
        j4d j4dVar2 = new j4d("BLOB", 1);
        BLOB = j4dVar2;
        j4d[] j4dVarArr = {j4dVar, j4dVar2};
        $VALUES = j4dVarArr;
        $ENTRIES = new ws4(j4dVarArr);
    }

    public static j4d valueOf(String str) {
        return (j4d) Enum.valueOf(j4d.class, str);
    }

    public static j4d[] values() {
        return (j4d[]) $VALUES.clone();
    }
}
