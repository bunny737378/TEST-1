package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 d15[], still in use, count: 1, list:
  (r0v1 d15[]) from 0x000f: CONSTRUCTOR (r0v1 d15[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:16) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class d15 {
    DISMISS;

    private static final /* synthetic */ vs4 $ENTRIES;
    private final String value;
    public static final c15 Companion = new c15();
    private static final zj7 $cachedSerializer$delegate = e77.H(ip7.t, new ee4(11));

    static {
        $ENTRIES = new ws4(new d15[]{r0});
    }

    public d15() {
        super("DISMISS", 0);
        this.value = "dismiss";
    }

    public static d15 valueOf(String str) {
        return (d15) Enum.valueOf(d15.class, str);
    }

    public static d15[] values() {
        return (d15[]) $VALUES.clone();
    }

    public final String b() {
        return this.value;
    }
}
