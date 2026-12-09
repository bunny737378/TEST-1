package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class h40 {
    public static final h40 q;
    public static final h40 t;
    public static final h40 u;
    public static final h40 v;
    public static final h40 w;
    public static final h40 x;
    public static final h40 y;
    public static final /* synthetic */ h40[] z;

    static {
        h40 h40Var = new h40("Paragraph", 0);
        q = h40Var;
        h40 h40Var2 = new h40("Span", 1);
        t = h40Var2;
        h40 h40Var3 = new h40("VerbatimTts", 2);
        u = h40Var3;
        h40 h40Var4 = new h40("Url", 3);
        v = h40Var4;
        h40 h40Var5 = new h40("Link", 4);
        w = h40Var5;
        h40 h40Var6 = new h40("Clickable", 5);
        x = h40Var6;
        h40 h40Var7 = new h40("String", 6);
        y = h40Var7;
        z = new h40[]{h40Var, h40Var2, h40Var3, h40Var4, h40Var5, h40Var6, h40Var7};
    }

    public static h40 valueOf(String str) {
        return (h40) Enum.valueOf(h40.class, str);
    }

    public static h40[] values() {
        return (h40[]) z.clone();
    }
}
