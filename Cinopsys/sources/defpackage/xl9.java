package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class xl9 {
    public static final xl9 q;
    public static final /* synthetic */ xl9[] t;

    static {
        xl9 xl9Var = new xl9("Bar", 0);
        q = xl9Var;
        t = new xl9[]{xl9Var, new xl9("Lollipop", 1)};
    }

    public static xl9 valueOf(String str) {
        return (xl9) Enum.valueOf(xl9.class, str);
    }

    public static xl9[] values() {
        return (xl9[]) t.clone();
    }
}
