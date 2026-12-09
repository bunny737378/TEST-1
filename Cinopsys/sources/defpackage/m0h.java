package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class m0h {
    public static final m0h q;
    public static final m0h t;
    public static final m0h u;
    public static final m0h v;
    public static final /* synthetic */ m0h[] w;

    static {
        m0h m0hVar = new m0h("Start", 0);
        q = m0hVar;
        m0h m0hVar2 = new m0h("End", 1);
        t = m0hVar2;
        m0h m0hVar3 = new m0h("Inner", 2);
        u = m0hVar3;
        m0h m0hVar4 = new m0h("NotByUser", 3);
        v = m0hVar4;
        w = new m0h[]{m0hVar, m0hVar2, m0hVar3, m0hVar4};
    }

    public static m0h valueOf(String str) {
        return (m0h) Enum.valueOf(m0h.class, str);
    }

    public static m0h[] values() {
        return (m0h[]) w.clone();
    }
}
