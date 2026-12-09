package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class u8 {
    public static final u8 q;
    public static final u8 t;
    public static final u8 u;
    public static final u8 v;
    public static final /* synthetic */ u8[] w;
    public static final /* synthetic */ ws4 x;

    static {
        u8 u8Var = new u8("HISTORY", 0);
        q = u8Var;
        u8 u8Var2 = new u8("DAYS", 1);
        t = u8Var2;
        u8 u8Var3 = new u8("RATINGS", 2);
        u = u8Var3;
        u8 u8Var4 = new u8("EXTRAS", 3);
        v = u8Var4;
        u8[] u8VarArr = {u8Var, u8Var2, u8Var3, u8Var4};
        w = u8VarArr;
        x = new ws4(u8VarArr);
    }

    public static u8 valueOf(String str) {
        return (u8) Enum.valueOf(u8.class, str);
    }

    public static u8[] values() {
        return (u8[]) w.clone();
    }
}
