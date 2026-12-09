package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class d3j {
    public static final d3j q;
    public static final d3j t;
    public static final d3j u;
    public static final /* synthetic */ d3j[] v;

    static {
        d3j d3jVar = new d3j("DEFAULT", 0);
        q = d3jVar;
        d3j d3jVar2 = new d3j("WATCHLIST", 1);
        t = d3jVar2;
        d3j d3jVar3 = new d3j("WATCHED", 2);
        u = d3jVar3;
        v = new d3j[]{d3jVar, d3jVar2, d3jVar3};
    }

    public static d3j valueOf(String str) {
        return (d3j) Enum.valueOf(d3j.class, str);
    }

    public static d3j[] values() {
        return (d3j[]) v.clone();
    }
}
