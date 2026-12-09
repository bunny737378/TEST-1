package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class qq9 {
    public static final qq9 q;
    public static final qq9 t;
    public static final /* synthetic */ qq9[] u;

    static {
        qq9 qq9Var = new qq9("REPORTED", 0);
        q = qq9Var;
        qq9 qq9Var2 = new qq9("BLOCKED", 1);
        t = qq9Var2;
        u = new qq9[]{qq9Var, qq9Var2};
    }

    public static qq9 valueOf(String str) {
        return (qq9) Enum.valueOf(qq9.class, str);
    }

    public static qq9[] values() {
        return (qq9[]) u.clone();
    }
}
