package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class r54 {
    public static final r54 q;
    public static final r54 t;
    public static final /* synthetic */ r54[] u;

    /* JADX INFO: Fake field, exist only in values array */
    r54 EF0;

    static {
        r54 r54Var = new r54("HAS_TRACKING_DATA", 0);
        r54 r54Var2 = new r54("HAS_PENDING_OPERATIONS", 1);
        q = r54Var2;
        r54 r54Var3 = new r54("RELATED_ITEMS_HAVE_PENDING_OPERATIONS", 2);
        t = r54Var3;
        u = new r54[]{r54Var, r54Var2, r54Var3};
    }

    public static r54 valueOf(String str) {
        return (r54) Enum.valueOf(r54.class, str);
    }

    public static r54[] values() {
        return (r54[]) u.clone();
    }
}
