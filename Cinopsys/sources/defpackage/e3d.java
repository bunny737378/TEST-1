package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class e3d {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ e3d[] $VALUES;
    public static final e3d BLOB_UNAVAILABLE;
    public static final e3d SOURCE_UNHEALTHY;
    public static final e3d SUCCESS;

    static {
        e3d e3dVar = new e3d("SUCCESS", 0);
        SUCCESS = e3dVar;
        e3d e3dVar2 = new e3d("SOURCE_UNHEALTHY", 1);
        SOURCE_UNHEALTHY = e3dVar2;
        e3d e3dVar3 = new e3d("BLOB_UNAVAILABLE", 2);
        BLOB_UNAVAILABLE = e3dVar3;
        e3d[] e3dVarArr = {e3dVar, e3dVar2, e3dVar3};
        $VALUES = e3dVarArr;
        $ENTRIES = new ws4(e3dVarArr);
    }

    public static e3d valueOf(String str) {
        return (e3d) Enum.valueOf(e3d.class, str);
    }

    public static e3d[] values() {
        return (e3d[]) $VALUES.clone();
    }
}
