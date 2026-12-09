package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class klg implements nlg {
    public static final klg q;
    public static final klg t;
    public static final klg u;
    public static final klg v;
    public static final klg w;
    public static final klg x;
    public static final /* synthetic */ klg[] y;

    static {
        klg klgVar = new klg("SHOWS", 0);
        q = klgVar;
        klg klgVar2 = new klg("MOVIES", 1);
        t = klgVar2;
        klg klgVar3 = new klg("LISTS", 2);
        u = klgVar3;
        klg klgVar4 = new klg("WATCHLIST", 3);
        v = klgVar4;
        klg klgVar5 = new klg("RATINGS", 4);
        w = klgVar5;
        klg klgVar6 = new klg("NOTES", 5);
        x = klgVar6;
        y = new klg[]{klgVar, klgVar2, klgVar3, klgVar4, klgVar5, klgVar6};
    }

    public static klg valueOf(String str) {
        return (klg) Enum.valueOf(klg.class, str);
    }

    public static klg[] values() {
        return (klg[]) y.clone();
    }
}
