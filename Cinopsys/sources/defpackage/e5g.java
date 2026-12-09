package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class e5g {
    public static final e5g q;
    public static final e5g t;
    public static final e5g u;
    public static final /* synthetic */ e5g[] v;

    static {
        e5g e5gVar = new e5g("NoRequest", 0);
        q = e5gVar;
        e5g e5gVar2 = new e5g("MatchFound", 1);
        t = e5gVar2;
        e5g e5gVar3 = new e5g("VisibleContentAbsentDuringTransition", 2);
        u = e5gVar3;
        v = new e5g[]{e5gVar, e5gVar2, e5gVar3, new e5g("NoMatchFound", 3)};
    }

    public static e5g valueOf(String str) {
        return (e5g) Enum.valueOf(e5g.class, str);
    }

    public static e5g[] values() {
        return (e5g[]) v.clone();
    }
}
