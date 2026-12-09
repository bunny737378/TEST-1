package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class u87 {
    public static final u87 q;
    public static final u87 t;
    public static final u87 u;
    public static final u87 v;
    public static final /* synthetic */ u87[] w;

    static {
        u87 u87Var = new u87("IGNORED", 0);
        q = u87Var;
        u87 u87Var2 = new u87("SCHEDULED", 1);
        t = u87Var2;
        u87 u87Var3 = new u87("DEFERRED", 2);
        u = u87Var3;
        u87 u87Var4 = new u87("IMMINENT", 3);
        v = u87Var4;
        w = new u87[]{u87Var, u87Var2, u87Var3, u87Var4};
    }

    public static u87 valueOf(String str) {
        return (u87) Enum.valueOf(u87.class, str);
    }

    public static u87[] values() {
        return (u87[]) w.clone();
    }
}
