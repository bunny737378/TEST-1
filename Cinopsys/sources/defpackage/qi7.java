package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class qi7 {
    public static final qi7 q;
    public static final /* synthetic */ qi7[] t;

    static {
        qi7 qi7Var = new qi7("Horizontal", 0);
        q = qi7Var;
        t = new qi7[]{qi7Var, new qi7("Vertical", 1)};
    }

    public static qi7 valueOf(String str) {
        return (qi7) Enum.valueOf(qi7.class, str);
    }

    public static qi7[] values() {
        return (qi7[]) t.clone();
    }
}
