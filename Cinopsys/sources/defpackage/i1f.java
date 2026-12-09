package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class i1f {
    public static final i1f q;
    public static final i1f t;
    public static final i1f u;
    public static final i1f v;
    public static final i1f w;
    public static final /* synthetic */ i1f[] x;
    public static final /* synthetic */ ws4 y;

    static {
        i1f i1fVar = new i1f("WATCHING", 0);
        q = i1fVar;
        i1f i1fVar2 = new i1f("WATCHLIST", 1);
        t = i1fVar2;
        i1f i1fVar3 = new i1f("WATCHED", 2);
        u = i1fVar3;
        i1f i1fVar4 = new i1f("CALENDAR", 3);
        v = i1fVar4;
        i1f i1fVar5 = new i1f("DROPPED", 4);
        w = i1fVar5;
        i1f[] i1fVarArr = {i1fVar, i1fVar2, i1fVar3, i1fVar4, i1fVar5};
        x = i1fVarArr;
        y = new ws4(i1fVarArr);
    }

    public static ws4 a() {
        return y;
    }

    public static i1f valueOf(String str) {
        return (i1f) Enum.valueOf(i1f.class, str);
    }

    public static i1f[] values() {
        return (i1f[]) x.clone();
    }
}
