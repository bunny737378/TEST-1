package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ww1 {
    public static final ww1 A;
    public static final ww1 B;
    public static final ww1 C;
    public static final ww1 D;
    public static final ww1 E;
    public static final /* synthetic */ ww1[] F;
    public static final /* synthetic */ ws4 G;
    public static final ww1 q;
    public static final ww1 t;
    public static final ww1 u;
    public static final ww1 v;
    public static final ww1 w;
    public static final ww1 x;
    public static final ww1 y;
    public static final ww1 z;

    static {
        ww1 ww1Var = new ww1("YESTERDAY", 0);
        q = ww1Var;
        ww1 ww1Var2 = new ww1("LAST_7_DAYS", 1);
        t = ww1Var2;
        ww1 ww1Var3 = new ww1("LAST_30_DAYS", 2);
        u = ww1Var3;
        ww1 ww1Var4 = new ww1("LAST_90_DAYS", 3);
        v = ww1Var4;
        ww1 ww1Var5 = new ww1("OLDER", 4);
        w = ww1Var5;
        ww1 ww1Var6 = new ww1("TODAY", 5);
        x = ww1Var6;
        ww1 ww1Var7 = new ww1("TOMORROW", 6);
        y = ww1Var7;
        ww1 ww1Var8 = new ww1("THIS_WEEK", 7);
        z = ww1Var8;
        ww1 ww1Var9 = new ww1("NEXT_WEEK", 8);
        A = ww1Var9;
        ww1 ww1Var10 = new ww1("THIS_MONTH", 9);
        B = ww1Var10;
        ww1 ww1Var11 = new ww1("NEXT_MONTH", 10);
        C = ww1Var11;
        ww1 ww1Var12 = new ww1("NEXT_90_DAYS", 11);
        D = ww1Var12;
        ww1 ww1Var13 = new ww1("LATER", 12);
        E = ww1Var13;
        ww1[] ww1VarArr = {ww1Var, ww1Var2, ww1Var3, ww1Var4, ww1Var5, ww1Var6, ww1Var7, ww1Var8, ww1Var9, ww1Var10, ww1Var11, ww1Var12, ww1Var13};
        F = ww1VarArr;
        G = new ws4(ww1VarArr);
    }

    public static ws4 a() {
        return G;
    }

    public static ww1 valueOf(String str) {
        return (ww1) Enum.valueOf(ww1.class, str);
    }

    public static ww1[] values() {
        return (ww1[]) F.clone();
    }
}
