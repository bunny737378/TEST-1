package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class en3 {
    public static final en3 q;
    public static final en3 t;
    public static final /* synthetic */ en3[] u;

    static {
        en3 en3Var = new en3("MDBLIST", 0);
        q = en3Var;
        en3 en3Var2 = new en3("SIMKL", 1);
        t = en3Var2;
        u = new en3[]{en3Var, en3Var2};
    }

    public static en3 valueOf(String str) {
        return (en3) Enum.valueOf(en3.class, str);
    }

    public static en3[] values() {
        return (en3[]) u.clone();
    }
}
