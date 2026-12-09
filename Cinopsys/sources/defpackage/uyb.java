package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class uyb {
    public static final uyb q;
    public static final uyb t;
    public static final /* synthetic */ uyb[] u;

    static {
        uyb uybVar = new uyb("WATCHED", 0);
        q = uybVar;
        uyb uybVar2 = new uyb("WATCHLIST", 1);
        t = uybVar2;
        u = new uyb[]{uybVar, uybVar2};
    }

    public static uyb valueOf(String str) {
        return (uyb) Enum.valueOf(uyb.class, str);
    }

    public static uyb[] values() {
        return (uyb[]) u.clone();
    }
}
