package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ced {
    public static final ced q;
    public static final ced t;
    public static final ced u;
    public static final ced v;
    public static final /* synthetic */ ced[] w;

    static {
        ced cedVar = new ced("MARK_WATCHED", 0);
        q = cedVar;
        ced cedVar2 = new ced("MARK_WATCHLIST", 1);
        t = cedVar2;
        ced cedVar3 = new ced("MARK_RATED", 2);
        u = cedVar3;
        ced cedVar4 = new ced("SYNC_COMPLETE", 3);
        ced cedVar5 = new ced("LIST_CREATED", 4);
        v = cedVar5;
        w = new ced[]{cedVar, cedVar2, cedVar3, cedVar4, cedVar5};
    }

    public static ced valueOf(String str) {
        return (ced) Enum.valueOf(ced.class, str);
    }

    public static ced[] values() {
        return (ced[]) w.clone();
    }
}
