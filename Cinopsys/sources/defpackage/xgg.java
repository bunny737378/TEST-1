package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class xgg {
    public static final xgg q;
    public static final xgg t;
    public static final xgg u;
    public static final xgg v;
    public static final xgg w;
    public static final /* synthetic */ xgg[] x;

    static {
        xgg xggVar = new xgg("END", 0);
        q = xggVar;
        xgg xggVar2 = new xgg("ROLLBACK", 1);
        t = xggVar2;
        xgg xggVar3 = new xgg("BEGIN_EXCLUSIVE", 2);
        u = xggVar3;
        xgg xggVar4 = new xgg("BEGIN_IMMEDIATE", 3);
        v = xggVar4;
        xgg xggVar5 = new xgg("BEGIN_DEFERRED", 4);
        w = xggVar5;
        x = new xgg[]{xggVar, xggVar2, xggVar3, xggVar4, xggVar5};
    }

    public static xgg valueOf(String str) {
        return (xgg) Enum.valueOf(xgg.class, str);
    }

    public static xgg[] values() {
        return (xgg[]) x.clone();
    }
}
