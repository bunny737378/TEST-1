package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class do3 {
    public static final do3 q;
    public static final do3 t;
    public static final /* synthetic */ do3[] u;

    static {
        do3 do3Var = new do3("LOCAL", 0);
        q = do3Var;
        do3 do3Var2 = new do3("REMOTE", 1);
        t = do3Var2;
        u = new do3[]{do3Var, do3Var2};
    }

    public static do3 valueOf(String str) {
        return (do3) Enum.valueOf(do3.class, str);
    }

    public static do3[] values() {
        return (do3[]) u.clone();
    }
}
