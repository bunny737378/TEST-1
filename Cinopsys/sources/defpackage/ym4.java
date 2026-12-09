package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ym4 {
    public static final ym4 q;
    public static final ym4 t;
    public static final /* synthetic */ ym4[] u;

    static {
        ym4 ym4Var = new ym4("SIMPLE", 0);
        q = ym4Var;
        ym4 ym4Var2 = new ym4("ADVANCED", 1);
        t = ym4Var2;
        u = new ym4[]{ym4Var, ym4Var2};
    }

    public static ym4 valueOf(String str) {
        return (ym4) Enum.valueOf(ym4.class, str);
    }

    public static ym4[] values() {
        return (ym4[]) u.clone();
    }
}
