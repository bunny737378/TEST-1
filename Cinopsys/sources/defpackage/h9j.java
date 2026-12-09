package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h9j {
    public static final fvg q;
    public static final /* synthetic */ h9j[] t;
    public static final /* synthetic */ ws4 u;

    /* JADX INFO: Fake field, exist only in values array */
    h9j EF5;

    static {
        h9j[] h9jVarArr = {new h9j("MONDAY", 0), new h9j("TUESDAY", 1), new h9j("WEDNESDAY", 2), new h9j("THURSDAY", 3), new h9j("FRIDAY", 4), new h9j("SATURDAY", 5), new h9j("SUNDAY", 6)};
        t = h9jVarArr;
        u = new ws4(h9jVarArr);
        q = new fvg((byte) 5);
    }

    public static h9j valueOf(String str) {
        return (h9j) Enum.valueOf(h9j.class, str);
    }

    public static h9j[] values() {
        return (h9j[]) t.clone();
    }
}
