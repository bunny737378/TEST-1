package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class ji3 {
    public static final ji3 q;
    public static final ji3 t;
    public static final /* synthetic */ ji3[] u;

    static {
        ji3 ji3Var = new ji3("GALLERY_FAILED", 0);
        q = ji3Var;
        ji3 ji3Var2 = new ji3("SAVE_FAILED", 1);
        t = ji3Var2;
        u = new ji3[]{ji3Var, ji3Var2};
    }

    public static ji3 valueOf(String str) {
        return (ji3) Enum.valueOf(ji3.class, str);
    }

    public static ji3[] values() {
        return (ji3[]) u.clone();
    }
}
