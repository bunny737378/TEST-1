package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class wz6 {
    public static final wz6 q;
    public static final wz6 t;
    public static final wz6 u;
    public static final /* synthetic */ wz6[] v;

    static {
        wz6 wz6Var = new wz6("Yes", 0);
        q = wz6Var;
        wz6 wz6Var2 = new wz6("No", 1);
        t = wz6Var2;
        wz6 wz6Var3 = new wz6("NotInitialized", 2);
        u = wz6Var3;
        v = new wz6[]{wz6Var, wz6Var2, wz6Var3};
    }

    public static wz6 valueOf(String str) {
        return (wz6) Enum.valueOf(wz6.class, str);
    }

    public static wz6[] values() {
        return (wz6[]) v.clone();
    }
}
