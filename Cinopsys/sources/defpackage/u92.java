package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 u92[], still in use, count: 1, list:
  (r0v1 u92[]) from 0x0036: CONSTRUCTOR (r0v1 u92[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:55) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class u92 {
    SHA256("SHA-256"),
    SHA384("SHA-384"),
    SHA512("SHA-512"),
    MD5("MD5");

    private static final /* synthetic */ vs4 $ENTRIES;
    private final String algorithmName;
    public static final t92 Companion = new t92();
    private static final zj7 $cachedSerializer$delegate = e77.H(ip7.t, new wg(20));

    static {
        $ENTRIES = new ws4(new u92[]{r0, r1, r2, r3});
    }

    public u92(String str) {
        super(str, i);
        this.algorithmName = str;
    }

    public static u92 valueOf(String str) {
        return (u92) Enum.valueOf(u92.class, str);
    }

    public static u92[] values() {
        return (u92[]) $VALUES.clone();
    }

    public final String b() {
        return this.algorithmName;
    }
}
