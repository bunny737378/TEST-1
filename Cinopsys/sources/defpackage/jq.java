package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class jq {
    public static final jq q;
    public static final jq t;
    public static final jq u;
    public static final jq v;
    public static final /* synthetic */ jq[] w;

    static {
        jq jqVar = new jq("Top", 0);
        q = jqVar;
        jq jqVar2 = new jq("Center", 1);
        t = jqVar2;
        jq jqVar3 = new jq("Bottom", 2);
        u = jqVar3;
        jq jqVar4 = new jq("Auto", 3);
        v = jqVar4;
        w = new jq[]{jqVar, jqVar2, jqVar3, jqVar4};
    }

    public static jq valueOf(String str) {
        return (jq) Enum.valueOf(jq.class, str);
    }

    public static jq[] values() {
        return (jq[]) w.clone();
    }
}
