package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class pu3 {
    public static final /* synthetic */ pu3[] q;
    public static final /* synthetic */ ws4 t;

    /* JADX INFO: Fake field, exist only in values array */
    pu3 EF5;

    static {
        pu3[] pu3VarArr = {new pu3("MONDAY", 0), new pu3("TUESDAY", 1), new pu3("WEDNESDAY", 2), new pu3("THURSDAY", 3), new pu3("FRIDAY", 4), new pu3("SATURDAY", 5), new pu3("SUNDAY", 6)};
        q = pu3VarArr;
        t = new ws4(pu3VarArr);
    }

    public static pu3 valueOf(String str) {
        return (pu3) Enum.valueOf(pu3.class, str);
    }

    public static pu3[] values() {
        return (pu3[]) q.clone();
    }
}
