package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class r58 {
    public static final r58 q;
    public static final r58 t;
    public static final r58 u;
    public static final /* synthetic */ r58[] v;

    static {
        r58 r58Var = new r58("NAME", 0);
        q = r58Var;
        r58 r58Var2 = new r58("RECENTLY_UPDATED", 1);
        t = r58Var2;
        r58 r58Var3 = new r58("ITEM_COUNT", 2);
        u = r58Var3;
        v = new r58[]{r58Var, r58Var2, r58Var3};
    }

    public static r58 valueOf(String str) {
        return (r58) Enum.valueOf(r58.class, str);
    }

    public static r58[] values() {
        return (r58[]) v.clone();
    }
}
