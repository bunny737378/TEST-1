package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ld7 {
    public static final ld7 q;
    public static final /* synthetic */ ld7[] t;

    static {
        ld7 ld7Var = new ld7("INVARIANT", 0);
        q = ld7Var;
        t = new ld7[]{ld7Var, new ld7("IN", 1), new ld7("OUT", 2)};
    }

    public static ld7 valueOf(String str) {
        return (ld7) Enum.valueOf(ld7.class, str);
    }

    public static ld7[] values() {
        return (ld7[]) t.clone();
    }
}
