package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 yx6[], still in use, count: 1, list:
  (r0v1 yx6[]) from 0x000f: CONSTRUCTOR (r0v1 yx6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:16) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class yx6 {
    BILLING_ISSUES;

    private static final /* synthetic */ vs4 $ENTRIES;
    private final int inAppMessageCategoryId;

    static {
        $ENTRIES = new ws4(yx6VarArr);
    }

    public yx6() {
        super("BILLING_ISSUES", 0);
        this.inAppMessageCategoryId = 2;
    }

    public static yx6 valueOf(String str) {
        return (yx6) Enum.valueOf(yx6.class, str);
    }

    public static yx6[] values() {
        return (yx6[]) $VALUES.clone();
    }

    public final int a() {
        return this.inAppMessageCategoryId;
    }
}
