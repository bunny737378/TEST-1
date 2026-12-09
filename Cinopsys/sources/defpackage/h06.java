package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h06 {
    public static final h06 q;
    public static final /* synthetic */ h06[] t;

    static {
        h06 h06Var = new h06("System", 0);
        q = h06Var;
        t = new h06[]{h06Var, new h06("Reduced", 1), new h06("Full", 2)};
    }

    public static h06 valueOf(String str) {
        return (h06) Enum.valueOf(h06.class, str);
    }

    public static h06[] values() {
        return (h06[]) t.clone();
    }
}
