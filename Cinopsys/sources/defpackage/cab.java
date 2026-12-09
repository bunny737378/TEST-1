package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cab[], still in use, count: 1, list:
  (r0v1 cab[]) from 0x005c: CONSTRUCTOR (r0v1 cab[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class cab {
    IMPRESSION("paywall_impression"),
    CANCEL("paywall_cancel"),
    CLOSE("paywall_close"),
    PURCHASE_INITIATED("paywall_purchase_initiated"),
    PURCHASE_ERROR("paywall_purchase_error"),
    EXIT_OFFER("paywall_exit_offer"),
    COMPONENT_INTERACTION("paywall_component_interacted");

    private static final /* synthetic */ vs4 $ENTRIES;
    private final String value;
    public static final bab Companion = new bab();
    private static final zj7 $cachedSerializer$delegate = e77.H(ip7.t, new gq9(28));

    static {
        $ENTRIES = new ws4(new cab[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public cab(String str) {
        super(str, i);
        this.value = str;
    }

    public static cab valueOf(String str) {
        return (cab) Enum.valueOf(cab.class, str);
    }

    public static cab[] values() {
        return (cab[]) $VALUES.clone();
    }

    public final String b() {
        return this.value;
    }
}
