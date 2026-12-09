package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class hh7 {
    public static final hh7 q;
    public static final hh7 t;
    public static final /* synthetic */ hh7[] u;

    static {
        hh7 hh7Var = new hh7("Selector", 0);
        q = hh7Var;
        hh7 hh7Var2 = new hh7("InnerCircle", 1);
        t = hh7Var2;
        u = new hh7[]{hh7Var, hh7Var2};
    }

    public static hh7 valueOf(String str) {
        return (hh7) Enum.valueOf(hh7.class, str);
    }

    public static hh7[] values() {
        return (hh7[]) u.clone();
    }
}
