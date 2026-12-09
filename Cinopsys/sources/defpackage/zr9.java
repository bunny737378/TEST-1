package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class zr9 {
    public static final /* synthetic */ zr9[] q;
    public static final /* synthetic */ ws4 t;

    /* JADX INFO: Fake field, exist only in values array */
    zr9 EF5;

    static {
        zr9[] zr9VarArr = {new zr9("JANUARY", 0), new zr9("FEBRUARY", 1), new zr9("MARCH", 2), new zr9("APRIL", 3), new zr9("MAY", 4), new zr9("JUNE", 5), new zr9("JULY", 6), new zr9("AUGUST", 7), new zr9("SEPTEMBER", 8), new zr9("OCTOBER", 9), new zr9("NOVEMBER", 10), new zr9("DECEMBER", 11)};
        q = zr9VarArr;
        t = new ws4(zr9VarArr);
    }

    public static zr9 valueOf(String str) {
        return (zr9) Enum.valueOf(zr9.class, str);
    }

    public static zr9[] values() {
        return (zr9[]) q.clone();
    }
}
