package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class wh2 {
    public static final wh2 q;
    public static final /* synthetic */ wh2[] t;

    /* JADX INFO: Fake field, exist only in values array */
    wh2 EF0;

    static {
        wh2 wh2Var = new wh2("UNKNOWN", 0);
        wh2 wh2Var2 = new wh2("ANDROID_FIREBASE", 1);
        q = wh2Var2;
        t = new wh2[]{wh2Var, wh2Var2};
    }

    public static wh2 valueOf(String str) {
        return (wh2) Enum.valueOf(wh2.class, str);
    }

    public static wh2[] values() {
        return (wh2[]) t.clone();
    }
}
