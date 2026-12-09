package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class xka {
    public static final xka q;
    public static final xka t;
    public static final xka u;
    public static final /* synthetic */ xka[] v;

    static {
        xka xkaVar = new xka("NO_OP", 0);
        q = xkaVar;
        xka xkaVar2 = new xka("ADD", 1);
        t = xkaVar2;
        xka xkaVar3 = new xka("REMOVE", 2);
        u = xkaVar3;
        v = new xka[]{xkaVar, xkaVar2, xkaVar3};
    }

    public static xka valueOf(String str) {
        return (xka) Enum.valueOf(xka.class, str);
    }

    public static xka[] values() {
        return (xka[]) v.clone();
    }
}
