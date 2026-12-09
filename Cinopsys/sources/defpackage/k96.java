package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class k96 {
    public static final k96 q;
    public static final /* synthetic */ k96[] t;

    /* JADX INFO: Fake field, exist only in values array */
    k96 EF0;

    static {
        k96 k96Var = new k96("Auto", 0);
        k96 k96Var2 = new k96("Always", 1);
        k96 k96Var3 = new k96("Never", 2);
        q = k96Var3;
        t = new k96[]{k96Var, k96Var2, k96Var3};
    }

    public static k96 valueOf(String str) {
        return (k96) Enum.valueOf(k96.class, str);
    }

    public static k96[] values() {
        return (k96[]) t.clone();
    }
}
