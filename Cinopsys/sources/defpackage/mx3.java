package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 mx3[], still in use, count: 1, list:
  (r0v1 mx3[]) from 0x002a: CONSTRUCTOR (r0v1 mx3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class mx3 {
    t("movies"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("shows"),
    u("anime");

    public static final /* synthetic */ ws4 w;
    public final String q;

    static {
        w = new ws4(mx3VarArr);
    }

    public mx3(String str) {
        super(str, i);
        this.q = str;
    }

    public static mx3 valueOf(String str) {
        return (mx3) Enum.valueOf(mx3.class, str);
    }

    public static mx3[] values() {
        return (mx3[]) v.clone();
    }
}
