package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class r96 {
    public static final r96 q;
    public static final r96 t;
    public static final r96 u;
    public static final /* synthetic */ r96[] v;

    static {
        r96 r96Var = new r96("Local", 0);
        q = r96Var;
        r96 r96Var2 = new r96("Screen", 1);
        t = r96Var2;
        r96 r96Var3 = new r96("Auto", 2);
        u = r96Var3;
        v = new r96[]{r96Var, r96Var2, r96Var3};
    }

    public static r96 valueOf(String str) {
        return (r96) Enum.valueOf(r96.class, str);
    }

    public static r96[] values() {
        return (r96[]) v.clone();
    }
}
