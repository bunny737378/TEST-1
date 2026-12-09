package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ch3 {
    public static final ch3 q;
    public static final ch3 t;
    public static final ch3 u;
    public static final /* synthetic */ ch3[] v;

    static {
        ch3 ch3Var = new ch3("CAST", 0);
        q = ch3Var;
        ch3 ch3Var2 = new ch3("GUEST_STARS", 1);
        t = ch3Var2;
        ch3 ch3Var3 = new ch3("CREW", 2);
        u = ch3Var3;
        v = new ch3[]{ch3Var, ch3Var2, ch3Var3};
    }

    public static ch3 valueOf(String str) {
        return (ch3) Enum.valueOf(ch3.class, str);
    }

    public static ch3[] values() {
        return (ch3[]) v.clone();
    }
}
