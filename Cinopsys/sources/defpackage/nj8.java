package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class nj8 {
    public static final nj8 q;
    public static final /* synthetic */ nj8[] t;

    static {
        nj8 nj8Var = new nj8("VALUE", 0);
        q = nj8Var;
        t = new nj8[]{nj8Var};
    }

    public static nj8 valueOf(String str) {
        return (nj8) Enum.valueOf(nj8.class, str);
    }

    public static nj8[] values() {
        return (nj8[]) t.clone();
    }
}
