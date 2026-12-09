package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class tyb {
    public static final tyb q;
    public static final tyb t;
    public static final tyb u;
    public static final /* synthetic */ tyb[] v;

    static {
        tyb tybVar = new tyb("WATCHED", 0);
        q = tybVar;
        tyb tybVar2 = new tyb("WATCHLIST", 1);
        t = tybVar2;
        tyb tybVar3 = new tyb("COLLECTION", 2);
        u = tybVar3;
        v = new tyb[]{tybVar, tybVar2, tybVar3};
    }

    public static tyb valueOf(String str) {
        return (tyb) Enum.valueOf(tyb.class, str);
    }

    public static tyb[] values() {
        return (tyb[]) v.clone();
    }
}
