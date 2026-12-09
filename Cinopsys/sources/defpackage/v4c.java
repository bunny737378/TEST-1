package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class v4c {
    public static final hi2 q;
    public static final v4c t;
    public static final v4c u;
    public static final /* synthetic */ v4c[] v;
    public static final /* synthetic */ ws4 w;

    static {
        v4c v4cVar = new v4c("LAST_WATCHED", 0);
        u = v4cVar;
        v4c[] v4cVarArr = {v4cVar, new v4c("OLDEST_UNWATCHED", 1)};
        v = v4cVarArr;
        w = new ws4(v4cVarArr);
        q = new hi2((byte) 23);
        t = v4cVar;
    }

    public static v4c valueOf(String str) {
        return (v4c) Enum.valueOf(v4c.class, str);
    }

    public static v4c[] values() {
        return (v4c[]) v.clone();
    }
}
