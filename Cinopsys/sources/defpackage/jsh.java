package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class jsh {
    public static final jsh q;
    public static final jsh t;
    public static final jsh u;
    public static final jsh v;
    public static final /* synthetic */ jsh[] w;

    static {
        jsh jshVar = new jsh("NONE", 0);
        q = jshVar;
        jsh jshVar2 = new jsh("WATCHLIST", 1);
        t = jshVar2;
        jsh jshVar3 = new jsh("WATCHING", 2);
        u = jshVar3;
        jsh jshVar4 = new jsh("WATCHED", 3);
        v = jshVar4;
        w = new jsh[]{jshVar, jshVar2, jshVar3, jshVar4};
    }

    public static jsh valueOf(String str) {
        return (jsh) Enum.valueOf(jsh.class, str);
    }

    public static jsh[] values() {
        return (jsh[]) w.clone();
    }
}
