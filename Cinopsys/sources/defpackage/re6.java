package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class re6 {
    public static final re6 q;
    public static final re6 t;
    public static final /* synthetic */ re6[] u;

    static {
        re6 re6Var = new re6("PLAY", 0);
        q = re6Var;
        re6 re6Var2 = new re6("REWATCH", 1);
        t = re6Var2;
        u = new re6[]{re6Var, re6Var2};
    }

    public static re6 valueOf(String str) {
        return (re6) Enum.valueOf(re6.class, str);
    }

    public static re6[] values() {
        return (re6[]) u.clone();
    }
}
