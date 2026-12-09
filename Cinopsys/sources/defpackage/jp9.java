package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class jp9 {
    public static final jp9 q;
    public static final jp9 t;
    public static final /* synthetic */ jp9[] u;

    static {
        jp9 jp9Var = new jp9("DONE", 0);
        q = jp9Var;
        jp9 jp9Var2 = new jp9("RETRY", 1);
        t = jp9Var2;
        u = new jp9[]{jp9Var, jp9Var2};
    }

    public static jp9 valueOf(String str) {
        return (jp9) Enum.valueOf(jp9.class, str);
    }

    public static jp9[] values() {
        return (jp9[]) u.clone();
    }
}
