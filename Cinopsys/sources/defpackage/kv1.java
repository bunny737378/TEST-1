package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class kv1 {
    public static final kv1 q;
    public static final kv1 t;
    public static final /* synthetic */ kv1[] u;
    public static final /* synthetic */ ws4 v;

    static {
        kv1 kv1Var = new kv1("ALL", 0);
        q = kv1Var;
        kv1 kv1Var2 = new kv1("PREMIERES", 1);
        t = kv1Var2;
        kv1[] kv1VarArr = {kv1Var, kv1Var2, new kv1("FINALES", 2)};
        u = kv1VarArr;
        v = new ws4(kv1VarArr);
    }

    public static kv1 valueOf(String str) {
        return (kv1) Enum.valueOf(kv1.class, str);
    }

    public static kv1[] values() {
        return (kv1[]) u.clone();
    }
}
