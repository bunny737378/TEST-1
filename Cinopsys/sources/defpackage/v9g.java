package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class v9g {
    public static final v9g q;
    public static final v9g t;
    public static final v9g u;
    public static final v9g v;
    public static final v9g w;
    public static final /* synthetic */ v9g[] x;
    public static final /* synthetic */ ws4 y;

    static {
        v9g v9gVar = new v9g("WATCHED", 0);
        q = v9gVar;
        v9g v9gVar2 = new v9g("WATCHING", 1);
        t = v9gVar2;
        v9g v9gVar3 = new v9g("WATCHLIST", 2);
        u = v9gVar3;
        v9g v9gVar4 = new v9g("COLLECTED", 3);
        v = v9gVar4;
        v9g v9gVar5 = new v9g("FAVOURITE", 4);
        w = v9gVar5;
        v9g[] v9gVarArr = {v9gVar, v9gVar2, v9gVar3, v9gVar4, v9gVar5};
        x = v9gVarArr;
        y = new ws4(v9gVarArr);
    }

    public static v9g valueOf(String str) {
        return (v9g) Enum.valueOf(v9g.class, str);
    }

    public static v9g[] values() {
        return (v9g[]) x.clone();
    }
}
