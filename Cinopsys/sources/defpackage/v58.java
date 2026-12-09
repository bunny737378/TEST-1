package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class v58 {
    public static final v58 A;
    public static final /* synthetic */ v58[] B;
    public static final /* synthetic */ ws4 C;
    public static final v58 q;
    public static final v58 t;
    public static final v58 u;
    public static final v58 v;
    public static final v58 w;
    public static final v58 x;
    public static final v58 y;
    public static final v58 z;

    static {
        v58 v58Var = new v58("PERSONAL", 0);
        q = v58Var;
        v58 v58Var2 = new v58("DYNAMIC", 1);
        t = v58Var2;
        v58 v58Var3 = new v58("EXTERNAL", 2);
        u = v58Var3;
        v58 v58Var4 = new v58("SMART", 3);
        v = v58Var4;
        v58 v58Var5 = new v58("AI", 4);
        w = v58Var5;
        v58 v58Var6 = new v58("SAVED_FILTERS", 5);
        x = v58Var6;
        v58 v58Var7 = new v58("FOLLOWING", 6);
        y = v58Var7;
        v58 v58Var8 = new v58("LIKED", 7);
        z = v58Var8;
        v58 v58Var9 = new v58("SHARED", 8);
        A = v58Var9;
        v58[] v58VarArr = {v58Var, v58Var2, v58Var3, v58Var4, v58Var5, v58Var6, v58Var7, v58Var8, v58Var9};
        B = v58VarArr;
        C = new ws4(v58VarArr);
    }

    public static v58 valueOf(String str) {
        return (v58) Enum.valueOf(v58.class, str);
    }

    public static v58[] values() {
        return (v58[]) B.clone();
    }
}
