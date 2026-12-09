package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NONE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class lz3 {
    private static final /* synthetic */ vs4 $ENTRIES;
    private static final /* synthetic */ lz3[] $VALUES;
    public static final jz3 Companion;
    public static final lz3 DEFAULT;
    public static final lz3 LONG;
    public static final lz3 NONE;
    private final long maxDelay;
    private final long minDelay;

    static {
        xw2 xw2Var = uk4.t;
        yk4 yk4Var = yk4.MILLISECONDS;
        lz3 lz3Var = new lz3(0, bki.d0(0, yk4Var), bki.d0(0, yk4Var), "NONE");
        NONE = lz3Var;
        long jD0 = bki.d0(0, yk4Var);
        long j = tc4.a;
        lz3 lz3Var2 = new lz3(1, jD0, j, "DEFAULT");
        DEFAULT = lz3Var2;
        lz3 lz3Var3 = new lz3(2, j, tc4.b, "LONG");
        LONG = lz3Var3;
        lz3[] lz3VarArr = {lz3Var, lz3Var2, lz3Var3};
        $VALUES = lz3VarArr;
        $ENTRIES = new ws4(lz3VarArr);
        Companion = new jz3();
    }

    public lz3(int i, long j, long j2, String str) {
        super(str, i);
        this.minDelay = j;
        this.maxDelay = j2;
    }

    public static lz3 valueOf(String str) {
        return (lz3) Enum.valueOf(lz3.class, str);
    }

    public static lz3[] values() {
        return (lz3[]) $VALUES.clone();
    }

    public final long a() {
        return this.maxDelay;
    }

    public final long b() {
        return this.minDelay;
    }
}
