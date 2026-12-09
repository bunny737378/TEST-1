package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class x05 {
    public static final x05 q;
    public static final x05 t;
    public static final /* synthetic */ x05[] u;

    /* JADX INFO: Fake field, exist only in values array */
    x05 EF0;

    static {
        x05 x05Var = new x05("REPLACE", 0);
        x05 x05Var2 = new x05("KEEP", 1);
        q = x05Var2;
        x05 x05Var3 = new x05("UPDATE", 2);
        t = x05Var3;
        u = new x05[]{x05Var, x05Var2, x05Var3, new x05("CANCEL_AND_REENQUEUE", 3)};
    }

    public static x05 valueOf(String str) {
        return (x05) Enum.valueOf(x05.class, str);
    }

    public static x05[] values() {
        return (x05[]) u.clone();
    }
}
