package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class bw6 {
    public static final bw6 q;
    public static final bw6 t;
    public static final /* synthetic */ bw6[] u;

    static {
        bw6 bw6Var = new bw6("PHOTO", 0);
        q = bw6Var;
        bw6 bw6Var2 = new bw6("COVER", 1);
        t = bw6Var2;
        u = new bw6[]{bw6Var, bw6Var2};
    }

    public static bw6 valueOf(String str) {
        return (bw6) Enum.valueOf(bw6.class, str);
    }

    public static bw6[] values() {
        return (bw6[]) u.clone();
    }
}
