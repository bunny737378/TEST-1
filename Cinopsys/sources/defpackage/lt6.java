package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 lt6[], still in use, count: 1, list:
  (r0v1 lt6[]) from 0x0050: CONSTRUCTOR (r0v1 lt6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:81) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class lt6 {
    ANONYMOUS("anonymous"),
    OIDC("oidc"),
    GOOGLE("google"),
    SIGN_IN_WITH_APPLE("apple"),
    FACEBOOK("facebook"),
    FIREBASE("firebase");

    private static final /* synthetic */ vs4 $ENTRIES;
    public static final kt6 Companion = new kt6();
    private final String rawValue;

    static {
        $ENTRIES = new ws4(new lt6[]{r0, r1, r2, r3, r4, r5});
    }

    public lt6(String str) {
        super(str, i);
        this.rawValue = str;
    }

    public static lt6 valueOf(String str) {
        return (lt6) Enum.valueOf(lt6.class, str);
    }

    public static lt6[] values() {
        return (lt6[]) $VALUES.clone();
    }

    public final String a() {
        return this.rawValue;
    }
}
