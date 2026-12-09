package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class fji {
    public static final evg q;
    public static final fji t;
    public static final /* synthetic */ fji[] u;
    public static final /* synthetic */ ws4 v;

    /* JADX INFO: Fake field, exist only in values array */
    fji EF0;

    static {
        fji fjiVar = new fji("MARK_WATCHED", 0);
        fji fjiVar2 = new fji("MARK_WATCHLIST", 1);
        fji fjiVar3 = new fji("MARK_RATED", 2);
        fji fjiVar4 = new fji("SYNC_COMPLETE", 3);
        t = fjiVar4;
        fji[] fjiVarArr = {fjiVar, fjiVar2, fjiVar3, fjiVar4, new fji("LIST_CREATED", 4)};
        u = fjiVarArr;
        v = new ws4(fjiVarArr);
        q = new evg((byte) 3);
    }

    public static fji valueOf(String str) {
        return (fji) Enum.valueOf(fji.class, str);
    }

    public static fji[] values() {
        return (fji[]) u.clone();
    }
}
