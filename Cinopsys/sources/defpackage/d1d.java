package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 d1d[], still in use, count: 1, list:
  (r0v1 d1d[]) from 0x003d: CONSTRUCTOR (r0v1 d1d[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:62) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class d1d {
    INFINITE_RECURRING(1),
    FINITE_RECURRING(2),
    NON_RECURRING(3),
    UNKNOWN(null);

    private static final /* synthetic */ vs4 $ENTRIES;
    private final Integer identifier;

    static {
        $ENTRIES = new ws4(d1dVarArr);
    }

    public d1d(Integer num) {
        super(str, i);
        this.identifier = num;
    }

    public static d1d valueOf(String str) {
        return (d1d) Enum.valueOf(d1d.class, str);
    }

    public static d1d[] values() {
        return (d1d[]) $VALUES.clone();
    }

    public final Integer a() {
        return this.identifier;
    }
}
