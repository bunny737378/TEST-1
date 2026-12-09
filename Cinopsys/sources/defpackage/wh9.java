package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wh9 {
    public static final /* synthetic */ wh9[] A;
    public static final vh9 Companion;
    public static final zj7 q;
    public static final wh9 t;
    public static final wh9 u;
    public static final wh9 v;
    public static final wh9 w;
    public static final wh9 x;
    public static final wh9 y;
    public static final wh9 z;

    static {
        wh9 wh9Var = new wh9("MOVIE", 0);
        t = wh9Var;
        wh9 wh9Var2 = new wh9("SHOW", 1);
        u = wh9Var2;
        wh9 wh9Var3 = new wh9("SEASON", 2);
        v = wh9Var3;
        wh9 wh9Var4 = new wh9("EPISODE", 3);
        w = wh9Var4;
        wh9 wh9Var5 = new wh9("COMMENT", 4);
        x = wh9Var5;
        wh9 wh9Var6 = new wh9("LIST", 5);
        y = wh9Var6;
        wh9 wh9Var7 = new wh9("PERSON", 6);
        z = wh9Var7;
        A = new wh9[]{wh9Var, wh9Var2, wh9Var3, wh9Var4, wh9Var5, wh9Var6, wh9Var7};
        Companion = new vh9();
        q = e77.H(ip7.t, new za7((byte) 21));
    }

    public static wh9 valueOf(String str) {
        return (wh9) Enum.valueOf(wh9.class, str);
    }

    public static wh9[] values() {
        return (wh9[]) A.clone();
    }
}
