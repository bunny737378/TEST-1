package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class g66 {
    public static final g66 q;
    public static final g66 t;
    public static final g66 u;
    public static final g66 v;
    public static final g66 w;
    public static final g66 x;
    public static final /* synthetic */ g66[] y;
    public static final /* synthetic */ ws4 z;

    static {
        g66 g66Var = new g66("TRACKING", 0);
        q = g66Var;
        g66 g66Var2 = new g66("DISCOVER", 1);
        t = g66Var2;
        g66 g66Var3 = new g66("SYNC_BACKUP", 2);
        u = g66Var3;
        g66 g66Var4 = new g66("PERSONALIZE", 3);
        v = g66Var4;
        g66 g66Var5 = new g66("PROFILE", 4);
        w = g66Var5;
        g66 g66Var6 = new g66("COMMUNITY", 5);
        x = g66Var6;
        g66[] g66VarArr = {g66Var, g66Var2, g66Var3, g66Var4, g66Var5, g66Var6};
        y = g66VarArr;
        z = new ws4(g66VarArr);
    }

    public static g66 valueOf(String str) {
        return (g66) Enum.valueOf(g66.class, str);
    }

    public static g66[] values() {
        return (g66[]) y.clone();
    }
}
