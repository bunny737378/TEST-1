package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class v06 {
    public static final v06 A;
    public static final v06 B;
    public static final v06 C;
    public static final v06 D;
    public static final v06 E;
    public static final v06 F;
    public static final v06 G;
    public static final /* synthetic */ v06[] H;
    public static final /* synthetic */ ws4 I;
    public static final v06 q;
    public static final v06 t;
    public static final v06 u;
    public static final v06 v;
    public static final v06 w;
    public static final v06 x;
    public static final v06 y;
    public static final v06 z;

    static {
        v06 v06Var = new v06("Source", 0);
        q = v06Var;
        v06 v06Var2 = new v06("BlurHorizontal", 1);
        t = v06Var2;
        v06 v06Var3 = new v06("Blurred", 2);
        u = v06Var3;
        v06 v06Var4 = new v06("DepthMixed", 3);
        v = v06Var4;
        v06 v06Var5 = new v06("Optical", 4);
        w = v06Var5;
        v06 v06Var6 = new v06("RefractionDetail", 5);
        x = v06Var6;
        v06 v06Var7 = new v06("RefractionDetailCoverage", 6);
        y = v06Var7;
        v06 v06Var8 = new v06("RefractionComposite", 7);
        z = v06Var8;
        v06 v06Var9 = new v06("Rim", 8);
        A = v06Var9;
        v06 v06Var10 = new v06("InteractionOptical", 9);
        B = v06Var10;
        v06 v06Var11 = new v06("InteractionDetail", 10);
        C = v06Var11;
        v06 v06Var12 = new v06("InteractionDetailCoverage", 11);
        D = v06Var12;
        v06 v06Var13 = new v06("InteractionComposite", 12);
        E = v06Var13;
        v06 v06Var14 = new v06("InteractionLighting", 13);
        F = v06Var14;
        v06 v06Var15 = new v06("GroupComposite", 14);
        G = v06Var15;
        v06[] v06VarArr = {v06Var, v06Var2, v06Var3, v06Var4, v06Var5, v06Var6, v06Var7, v06Var8, v06Var9, v06Var10, v06Var11, v06Var12, v06Var13, v06Var14, v06Var15};
        H = v06VarArr;
        I = new ws4(v06VarArr);
    }

    public static v06 valueOf(String str) {
        return (v06) Enum.valueOf(v06.class, str);
    }

    public static v06[] values() {
        return (v06[]) H.clone();
    }
}
