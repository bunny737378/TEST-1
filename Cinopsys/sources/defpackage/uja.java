package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class uja {
    public static final uja q;
    public static final uja t;
    public static final uja u;
    public static final uja v;
    public static final /* synthetic */ uja[] w;

    static {
        uja ujaVar = new uja("NONE", 0);
        q = ujaVar;
        uja ujaVar2 = new uja("WARNING", 1);
        t = ujaVar2;
        uja ujaVar3 = new uja("CRITICAL", 2);
        u = ujaVar3;
        uja ujaVar4 = new uja("AT_LIMIT", 3);
        v = ujaVar4;
        w = new uja[]{ujaVar, ujaVar2, ujaVar3, ujaVar4};
    }

    public static uja valueOf(String str) {
        return (uja) Enum.valueOf(uja.class, str);
    }

    public static uja[] values() {
        return (uja[]) w.clone();
    }
}
