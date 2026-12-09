package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class b77 {
    public static final b77 q;
    public static final b77 t;
    public static final /* synthetic */ b77[] u;

    static {
        b77 b77Var = new b77("Width", 0);
        q = b77Var;
        b77 b77Var2 = new b77("Height", 1);
        t = b77Var2;
        u = new b77[]{b77Var, b77Var2};
    }

    public static b77 valueOf(String str) {
        return (b77) Enum.valueOf(b77.class, str);
    }

    public static b77[] values() {
        return (b77[]) u.clone();
    }
}
