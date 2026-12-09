package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class ii3 {
    public static final ii3 q;
    public static final ii3 t;
    public static final ii3 u;
    public static final /* synthetic */ ii3[] v;

    static {
        ii3 ii3Var = new ii3("None", 0);
        q = ii3Var;
        ii3 ii3Var2 = new ii3("Cancelled", 1);
        t = ii3Var2;
        ii3 ii3Var3 = new ii3("Redirected", 2);
        u = ii3Var3;
        v = new ii3[]{ii3Var, ii3Var2, ii3Var3, new ii3("RedirectCancelled", 3)};
    }

    public static ii3 valueOf(String str) {
        return (ii3) Enum.valueOf(ii3.class, str);
    }

    public static ii3[] values() {
        return (ii3[]) v.clone();
    }
}
