package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class zu5 {
    public static final zu5 q;
    public static final zu5 t;
    public static final zu5 u;
    public static final /* synthetic */ zu5[] v;

    static {
        zu5 zu5Var = new zu5("WATCH_TIME", 0);
        q = zu5Var;
        zu5 zu5Var2 = new zu5("MOST_PLAYED_MOVIE", 1);
        t = zu5Var2;
        zu5 zu5Var3 = new zu5("MOST_PLAYED_SHOW", 2);
        u = zu5Var3;
        v = new zu5[]{zu5Var, zu5Var2, zu5Var3};
    }

    public static zu5 valueOf(String str) {
        return (zu5) Enum.valueOf(zu5.class, str);
    }

    public static zu5[] values() {
        return (zu5[]) v.clone();
    }
}
