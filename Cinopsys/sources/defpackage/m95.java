package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class m95 {
    public static final m95 q;
    public static final m95 t;
    public static final m95 u;
    public static final /* synthetic */ m95[] v;
    public static final /* synthetic */ ws4 w;

    static {
        m95 m95Var = new m95("FALL", 0);
        q = m95Var;
        m95 m95Var2 = new m95("RISE", 1);
        t = m95Var2;
        m95 m95Var3 = new m95("FIREWORK", 2);
        u = m95Var3;
        m95[] m95VarArr = {m95Var, m95Var2, m95Var3};
        v = m95VarArr;
        w = new ws4(m95VarArr);
    }

    public static m95 valueOf(String str) {
        return (m95) Enum.valueOf(m95.class, str);
    }

    public static m95[] values() {
        return (m95[]) v.clone();
    }
}
