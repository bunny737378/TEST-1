package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class zd9 {
    public static final zd9 q;
    public static final zd9 t;
    public static final zd9 u;
    public static final /* synthetic */ zd9[] v;
    public static final /* synthetic */ ws4 w;

    static {
        zd9 zd9Var = new zd9("ALL", 0);
        q = zd9Var;
        zd9 zd9Var2 = new zd9("MOVIES", 1);
        t = zd9Var2;
        zd9 zd9Var3 = new zd9("SHOWS", 2);
        u = zd9Var3;
        zd9[] zd9VarArr = {zd9Var, zd9Var2, zd9Var3};
        v = zd9VarArr;
        w = new ws4(zd9VarArr);
    }

    public static zd9 valueOf(String str) {
        return (zd9) Enum.valueOf(zd9.class, str);
    }

    public static zd9[] values() {
        return (zd9[]) v.clone();
    }
}
