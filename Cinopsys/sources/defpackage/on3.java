package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class on3 {
    public static final on3 q;
    public static final on3 t;
    public static final on3 u;
    public static final on3 v;
    public static final on3 w;
    public static final /* synthetic */ on3[] x;

    static {
        on3 on3Var = new on3("Idle", 0);
        q = on3Var;
        on3 on3Var2 = new on3("Loading", 1);
        t = on3Var2;
        on3 on3Var3 = new on3("Success", 2);
        u = on3Var3;
        on3 on3Var4 = new on3("Failed", 3);
        v = on3Var4;
        on3 on3Var5 = new on3("Skipped", 4);
        w = on3Var5;
        x = new on3[]{on3Var, on3Var2, on3Var3, on3Var4, on3Var5};
    }

    public static on3 valueOf(String str) {
        return (on3) Enum.valueOf(on3.class, str);
    }

    public static on3[] values() {
        return (on3[]) x.clone();
    }
}
