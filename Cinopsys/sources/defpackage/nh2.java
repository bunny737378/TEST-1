package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class nh2 {
    public static final nh2 q;
    public static final nh2 t;
    public static final nh2 u;
    public static final /* synthetic */ nh2[] v;

    static {
        nh2 nh2Var = new nh2("Idle", 0);
        q = nh2Var;
        nh2 nh2Var2 = new nh2("Loading", 1);
        t = nh2Var2;
        nh2 nh2Var3 = new nh2("Success", 2);
        u = nh2Var3;
        v = new nh2[]{nh2Var, nh2Var2, nh2Var3};
    }

    public static nh2 valueOf(String str) {
        return (nh2) Enum.valueOf(nh2.class, str);
    }

    public static nh2[] values() {
        return (nh2[]) v.clone();
    }
}
