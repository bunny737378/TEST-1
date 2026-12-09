package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class z0e {
    public static final z0e q;
    public static final /* synthetic */ z0e[] t;

    static {
        z0e z0eVar = new z0e("Inherit", 0);
        q = z0eVar;
        t = new z0e[]{z0eVar, new z0e("SecureOn", 1), new z0e("SecureOff", 2)};
    }

    public static z0e valueOf(String str) {
        return (z0e) Enum.valueOf(z0e.class, str);
    }

    public static z0e[] values() {
        return (z0e[]) t.clone();
    }
}
