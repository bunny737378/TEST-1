package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class s71 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ s71[] $VALUES;
    public static final r71 Companion;
    public static final s71 EdgeToEdge;
    public static final s71 Nested;
    public static final s71 Overlay;

    static {
        s71 s71Var = new s71("Overlay", 0);
        Overlay = s71Var;
        s71 s71Var2 = new s71("EdgeToEdge", 1);
        EdgeToEdge = s71Var2;
        s71 s71Var3 = new s71("Nested", 2);
        Nested = s71Var3;
        s71[] s71VarArr = {s71Var, s71Var2, s71Var3};
        $VALUES = s71VarArr;
        $ENTRIES = new ws4(s71VarArr);
        Companion = new r71();
    }

    public static s71 valueOf(String str) {
        return (s71) Enum.valueOf(s71.class, str);
    }

    public static s71[] values() {
        return (s71[]) $VALUES.clone();
    }
}
