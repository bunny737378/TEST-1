package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class hua {
    public static final hua q;
    public static final hua t;
    public static final /* synthetic */ hua[] u;

    static {
        hua huaVar = new hua("RUN_AS_NON_EXPEDITED_WORK_REQUEST", 0);
        q = huaVar;
        hua huaVar2 = new hua("DROP_WORK_REQUEST", 1);
        t = huaVar2;
        u = new hua[]{huaVar, huaVar2};
    }

    public static hua valueOf(String str) {
        return (hua) Enum.valueOf(hua.class, str);
    }

    public static hua[] values() {
        return (hua[]) u.clone();
    }
}
