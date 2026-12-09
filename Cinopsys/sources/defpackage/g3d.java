package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class g3d {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ g3d[] $VALUES;
    public static final g3d HIGH;
    public static final g3d LOW;

    static {
        g3d g3dVar = new g3d("LOW", 0);
        LOW = g3dVar;
        g3d g3dVar2 = new g3d("HIGH", 1);
        HIGH = g3dVar2;
        g3d[] g3dVarArr = {g3dVar, g3dVar2};
        $VALUES = g3dVarArr;
        $ENTRIES = new ws4(g3dVarArr);
    }

    public static g3d valueOf(String str) {
        return (g3d) Enum.valueOf(g3d.class, str);
    }

    public static g3d[] values() {
        return (g3d[]) $VALUES.clone();
    }
}
