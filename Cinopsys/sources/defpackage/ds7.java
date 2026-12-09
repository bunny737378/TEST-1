package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ds7 {
    public static final ds7 q;
    public static final ds7 t;
    public static final ds7 u;
    public static final ds7 v;
    public static final ds7 w;
    public static final /* synthetic */ ds7[] x;

    static {
        ds7 ds7Var = new ds7("DESTROYED", 0);
        q = ds7Var;
        ds7 ds7Var2 = new ds7("INITIALIZED", 1);
        t = ds7Var2;
        ds7 ds7Var3 = new ds7("CREATED", 2);
        u = ds7Var3;
        ds7 ds7Var4 = new ds7("STARTED", 3);
        v = ds7Var4;
        ds7 ds7Var5 = new ds7("RESUMED", 4);
        w = ds7Var5;
        x = new ds7[]{ds7Var, ds7Var2, ds7Var3, ds7Var4, ds7Var5};
    }

    public static ds7 valueOf(String str) {
        return (ds7) Enum.valueOf(ds7.class, str);
    }

    public static ds7[] values() {
        return (ds7[]) x.clone();
    }

    public final boolean a(ds7 ds7Var) {
        return compareTo(ds7Var) >= 0;
    }
}
