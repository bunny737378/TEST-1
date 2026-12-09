package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class xv5 {
    public static final xv5 q;
    public static final /* synthetic */ xv5[] t;

    static {
        xv5 xv5Var = new xv5("IGNORE_CASE", 0);
        q = xv5Var;
        t = new xv5[]{xv5Var};
    }

    public static xv5 valueOf(String str) {
        return (xv5) Enum.valueOf(xv5.class, str);
    }

    public static xv5[] values() {
        return (xv5[]) t.clone();
    }
}
