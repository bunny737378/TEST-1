package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 h1b[], still in use, count: 1, list:
  (r0v1 h1b[]) from 0x0072: CONSTRUCTOR (r0v1 h1b[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:115) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class h1b {
    UNKNOWN(null),
    CUSTOM(null),
    LIFETIME("$rc_lifetime"),
    ANNUAL("$rc_annual"),
    SIX_MONTH("$rc_six_month"),
    THREE_MONTH("$rc_three_month"),
    TWO_MONTH("$rc_two_month"),
    MONTHLY("$rc_monthly"),
    WEEKLY("$rc_weekly");

    private static final /* synthetic */ vs4 $ENTRIES;
    private final String identifier;

    static {
        $ENTRIES = new ws4(h1bVarArr);
    }

    public h1b(String str) {
        super(str, i);
        this.identifier = str;
    }

    public static h1b valueOf(String str) {
        return (h1b) Enum.valueOf(h1b.class, str);
    }

    public static h1b[] values() {
        return (h1b[]) $VALUES.clone();
    }

    public final String a() {
        return this.identifier;
    }
}
