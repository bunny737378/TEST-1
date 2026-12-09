package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class fc3 {
    public static final fc3 q;
    public static final fc3 t;
    public static final fc3 u;
    public static final fc3 v;
    public static final fc3 w;
    public static final /* synthetic */ fc3[] x;

    static {
        fc3 fc3Var = new fc3("CPU_ACQUIRED", 0);
        q = fc3Var;
        fc3 fc3Var2 = new fc3("BLOCKING", 1);
        t = fc3Var2;
        fc3 fc3Var3 = new fc3("PARKING", 2);
        u = fc3Var3;
        fc3 fc3Var4 = new fc3("DORMANT", 3);
        v = fc3Var4;
        fc3 fc3Var5 = new fc3("TERMINATED", 4);
        w = fc3Var5;
        x = new fc3[]{fc3Var, fc3Var2, fc3Var3, fc3Var4, fc3Var5};
    }

    public static fc3 valueOf(String str) {
        return (fc3) Enum.valueOf(fc3.class, str);
    }

    public static fc3[] values() {
        return (fc3[]) x.clone();
    }
}
