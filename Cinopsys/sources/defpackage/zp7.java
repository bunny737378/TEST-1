package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class zp7 {
    public static final zp7 q;
    public static final zp7 t;
    public static final /* synthetic */ zp7[] u;

    static {
        zp7 zp7Var = new zp7("SUCCESS", 0);
        q = zp7Var;
        zp7 zp7Var2 = new zp7("FAILURE", 1);
        t = zp7Var2;
        u = new zp7[]{zp7Var, zp7Var2};
    }

    public static zp7 valueOf(String str) {
        return (zp7) Enum.valueOf(zp7.class, str);
    }

    public static zp7[] values() {
        return (zp7[]) u.clone();
    }
}
