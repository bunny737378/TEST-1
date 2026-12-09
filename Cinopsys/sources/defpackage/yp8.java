package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class yp8 {
    public static final yp8 q;
    public static final yp8 t;
    public static final /* synthetic */ yp8[] u;

    static {
        yp8 yp8Var = new yp8("TOP", 0);
        q = yp8Var;
        yp8 yp8Var2 = new yp8("CURATED", 1);
        t = yp8Var2;
        u = new yp8[]{yp8Var, yp8Var2};
    }

    public static yp8 valueOf(String str) {
        return (yp8) Enum.valueOf(yp8.class, str);
    }

    public static yp8[] values() {
        return (yp8[]) u.clone();
    }
}
