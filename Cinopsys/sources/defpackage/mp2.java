package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class mp2 {
    public static final mp2 q;
    public static final mp2 t;
    public static final /* synthetic */ mp2[] u;

    static {
        mp2 mp2Var = new mp2("MARKDOWN", 0);
        q = mp2Var;
        mp2 mp2Var2 = new mp2("HTML", 1);
        t = mp2Var2;
        u = new mp2[]{mp2Var, mp2Var2};
    }

    public static mp2 valueOf(String str) {
        return (mp2) Enum.valueOf(mp2.class, str);
    }

    public static mp2[] values() {
        return (mp2[]) u.clone();
    }
}
