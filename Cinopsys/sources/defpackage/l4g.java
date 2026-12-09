package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class l4g {
    public static final l4g q;
    public static final l4g t;
    public static final l4g u;
    public static final /* synthetic */ l4g[] v;

    static {
        l4g l4gVar = new l4g("CARD", 0);
        q = l4gVar;
        l4g l4gVar2 = new l4g("STAGE", 1);
        t = l4gVar2;
        l4g l4gVar3 = new l4g("NONE", 2);
        u = l4gVar3;
        v = new l4g[]{l4gVar, l4gVar2, l4gVar3};
    }

    public static l4g valueOf(String str) {
        return (l4g) Enum.valueOf(l4g.class, str);
    }

    public static l4g[] values() {
        return (l4g[]) v.clone();
    }
}
