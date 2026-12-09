package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class lbe {
    public static final lbe q;
    public static final lbe t;
    public static final /* synthetic */ lbe[] u;

    static {
        lbe lbeVar = new lbe("CRASHLYTICS", 0);
        q = lbeVar;
        lbe lbeVar2 = new lbe("PERFORMANCE", 1);
        t = lbeVar2;
        u = new lbe[]{lbeVar, lbeVar2, new lbe("MATT_SAYS_HI", 2)};
    }

    public static lbe valueOf(String str) {
        return (lbe) Enum.valueOf(lbe.class, str);
    }

    public static lbe[] values() {
        return (lbe[]) u.clone();
    }
}
