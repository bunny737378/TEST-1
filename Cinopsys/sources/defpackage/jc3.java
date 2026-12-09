package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class jc3 {
    public static final jc3 q;
    public static final jc3 t;
    public static final jc3 u;
    public static final /* synthetic */ jc3[] v;

    static {
        jc3 jc3Var = new jc3("COROUTINE_SUSPENDED", 0);
        q = jc3Var;
        jc3 jc3Var2 = new jc3("UNDECIDED", 1);
        t = jc3Var2;
        jc3 jc3Var3 = new jc3("RESUMED", 2);
        u = jc3Var3;
        v = new jc3[]{jc3Var, jc3Var2, jc3Var3};
    }

    public static jc3 valueOf(String str) {
        return (jc3) Enum.valueOf(jc3.class, str);
    }

    public static jc3[] values() {
        return (jc3[]) v.clone();
    }
}
