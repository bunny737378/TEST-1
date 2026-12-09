package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wt {
    public static final wt q;
    public static final wt t;
    public static final /* synthetic */ wt[] u;

    static {
        wt wtVar = new wt("SHOW_ORIGINAL", 0);
        q = wtVar;
        wt wtVar2 = new wt("SHOW_TRANSLATED", 1);
        t = wtVar2;
        u = new wt[]{wtVar, wtVar2};
    }

    public static wt valueOf(String str) {
        return (wt) Enum.valueOf(wt.class, str);
    }

    public static wt[] values() {
        return (wt[]) u.clone();
    }
}
