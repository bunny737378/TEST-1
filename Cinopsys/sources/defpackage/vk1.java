package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class vk1 {
    public static final vk1 q;
    public static final vk1 t;
    public static final vk1 u;
    public static final /* synthetic */ vk1[] v;

    static {
        vk1 vk1Var = new vk1("Strict", 0);
        q = vk1Var;
        vk1 vk1Var2 = new vk1("NullTolerant", 1);
        t = vk1Var2;
        vk1 vk1Var3 = new vk1("SkipDeletedMediaStubs", 2);
        u = vk1Var3;
        v = new vk1[]{vk1Var, vk1Var2, vk1Var3};
    }

    public static vk1 valueOf(String str) {
        return (vk1) Enum.valueOf(vk1.class, str);
    }

    public static vk1[] values() {
        return (vk1[]) v.clone();
    }
}
