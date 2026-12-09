package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class r7g {
    public static final r7g q;
    public static final r7g t;
    public static final r7g u;
    public static final /* synthetic */ r7g[] v;

    /* JADX INFO: Fake field, exist only in values array */
    r7g EF0;

    static {
        r7g r7gVar = new r7g("YEARS", 0);
        r7g r7gVar2 = new r7g("MONTHS", 1);
        r7g r7gVar3 = new r7g("DAYS", 2);
        q = r7gVar3;
        r7g r7gVar4 = new r7g("HOURS", 3);
        t = r7gVar4;
        r7g r7gVar5 = new r7g("MINUTES", 4);
        u = r7gVar5;
        v = new r7g[]{r7gVar, r7gVar2, r7gVar3, r7gVar4, r7gVar5};
    }

    public static r7g valueOf(String str) {
        return (r7g) Enum.valueOf(r7g.class, str);
    }

    public static r7g[] values() {
        return (r7g[]) v.clone();
    }
}
