package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class m71 {
    public static final m71 q;
    public static final m71 t;
    public static final /* synthetic */ m71[] u;
    public static final /* synthetic */ ws4 v;

    static {
        m71 m71Var = new m71("Device", 0);
        q = m71Var;
        m71 m71Var2 = new m71("Drive", 1);
        t = m71Var2;
        m71[] m71VarArr = {m71Var, m71Var2};
        u = m71VarArr;
        v = new ws4(m71VarArr);
    }

    public static m71 valueOf(String str) {
        return (m71) Enum.valueOf(m71.class, str);
    }

    public static m71[] values() {
        return (m71[]) u.clone();
    }
}
