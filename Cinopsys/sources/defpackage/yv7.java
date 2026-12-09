package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class yv7 {
    public static final yv7 q;
    public static final yv7 t;
    public static final yv7 u;
    public static final /* synthetic */ yv7[] v;

    static {
        yv7 yv7Var = new yv7("URL", 0);
        q = yv7Var;
        yv7 yv7Var2 = new yv7("EMAIL", 1);
        t = yv7Var2;
        yv7 yv7Var3 = new yv7("WWW", 2);
        u = yv7Var3;
        v = new yv7[]{yv7Var, yv7Var2, yv7Var3};
    }

    public static yv7 valueOf(String str) {
        return (yv7) Enum.valueOf(yv7.class, str);
    }

    public static yv7[] values() {
        return (yv7[]) v.clone();
    }
}
