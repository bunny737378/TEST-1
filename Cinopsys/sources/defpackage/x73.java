package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class x73 {
    public static final x73 q;
    public static final x73 t;
    public static final x73 u;
    public static final /* synthetic */ x73[] v;
    public static final /* synthetic */ ws4 w;

    static {
        x73 x73Var = new x73("MOVIE", 0);
        q = x73Var;
        x73 x73Var2 = new x73("SHOW", 1);
        t = x73Var2;
        x73 x73Var3 = new x73("ANIME", 2);
        u = x73Var3;
        x73[] x73VarArr = {x73Var, x73Var2, x73Var3};
        v = x73VarArr;
        w = new ws4(x73VarArr);
    }

    public static x73 valueOf(String str) {
        return (x73) Enum.valueOf(x73.class, str);
    }

    public static x73[] values() {
        return (x73[]) v.clone();
    }
}
