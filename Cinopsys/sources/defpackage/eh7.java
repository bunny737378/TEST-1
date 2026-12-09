package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class eh7 {
    public static final eh7 q;
    public static final eh7 t;
    public static final /* synthetic */ eh7[] u;

    static {
        eh7 eh7Var = new eh7("Ltr", 0);
        q = eh7Var;
        eh7 eh7Var2 = new eh7("Rtl", 1);
        t = eh7Var2;
        u = new eh7[]{eh7Var, eh7Var2};
    }

    public static eh7 valueOf(String str) {
        return (eh7) Enum.valueOf(eh7.class, str);
    }

    public static eh7[] values() {
        return (eh7[]) u.clone();
    }
}
