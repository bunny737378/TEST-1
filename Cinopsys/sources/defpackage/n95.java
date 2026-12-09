package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class n95 {
    public static final n95 q;
    public static final n95 t;
    public static final n95 u;
    public static final /* synthetic */ n95[] v;

    static {
        n95 n95Var = new n95("UNDECIDED", 0);
        q = n95Var;
        n95 n95Var2 = new n95("PLAYING", 1);
        t = n95Var2;
        n95 n95Var3 = new n95("REST", 2);
        u = n95Var3;
        v = new n95[]{n95Var, n95Var2, n95Var3};
    }

    public static n95 valueOf(String str) {
        return (n95) Enum.valueOf(n95.class, str);
    }

    public static n95[] values() {
        return (n95[]) v.clone();
    }
}
