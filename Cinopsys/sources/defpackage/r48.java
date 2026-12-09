package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class r48 {
    public static final r48 q;
    public static final r48 t;
    public static final r48 u;
    public static final r48 v;
    public static final r48 w;
    public static final /* synthetic */ r48[] x;

    static {
        r48 r48Var = new r48("MOVIE", 0);
        q = r48Var;
        r48 r48Var2 = new r48("SHOW", 1);
        t = r48Var2;
        r48 r48Var3 = new r48("SEASON", 2);
        u = r48Var3;
        r48 r48Var4 = new r48("EPISODE", 3);
        v = r48Var4;
        r48 r48Var5 = new r48("PERSON", 4);
        w = r48Var5;
        x = new r48[]{r48Var, r48Var2, r48Var3, r48Var4, r48Var5};
    }

    public static r48 valueOf(String str) {
        return (r48) Enum.valueOf(r48.class, str);
    }

    public static r48[] values() {
        return (r48[]) x.clone();
    }
}
