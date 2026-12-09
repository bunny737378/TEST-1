package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class cs7 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ cs7[] $VALUES;
    public static final as7 Companion;
    public static final cs7 ON_ANY;
    public static final cs7 ON_CREATE;
    public static final cs7 ON_DESTROY;
    public static final cs7 ON_PAUSE;
    public static final cs7 ON_RESUME;
    public static final cs7 ON_START;
    public static final cs7 ON_STOP;

    static {
        cs7 cs7Var = new cs7("ON_CREATE", 0);
        ON_CREATE = cs7Var;
        cs7 cs7Var2 = new cs7("ON_START", 1);
        ON_START = cs7Var2;
        cs7 cs7Var3 = new cs7("ON_RESUME", 2);
        ON_RESUME = cs7Var3;
        cs7 cs7Var4 = new cs7("ON_PAUSE", 3);
        ON_PAUSE = cs7Var4;
        cs7 cs7Var5 = new cs7("ON_STOP", 4);
        ON_STOP = cs7Var5;
        cs7 cs7Var6 = new cs7("ON_DESTROY", 5);
        ON_DESTROY = cs7Var6;
        cs7 cs7Var7 = new cs7("ON_ANY", 6);
        ON_ANY = cs7Var7;
        cs7[] cs7VarArr = {cs7Var, cs7Var2, cs7Var3, cs7Var4, cs7Var5, cs7Var6, cs7Var7};
        $VALUES = cs7VarArr;
        $ENTRIES = new ws4(cs7VarArr);
        Companion = new as7();
    }

    public static cs7 valueOf(String str) {
        return (cs7) Enum.valueOf(cs7.class, str);
    }

    public static cs7[] values() {
        return (cs7[]) $VALUES.clone();
    }

    public final ds7 a() {
        switch (bs7.a[ordinal()]) {
            case 1:
            case 2:
                return ds7.u;
            case 3:
            case 4:
                return ds7.v;
            case 5:
                return ds7.w;
            case 6:
                return ds7.q;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                qp3.c();
                return null;
        }
    }
}
