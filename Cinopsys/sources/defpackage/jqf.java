package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 jqf[], still in use, count: 1, list:
  (r0v1 jqf[]) from 0x0028: CONSTRUCTOR (r0v1 jqf[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:41) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class jqf {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("today"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("week"),
    u("month");

    public static final hi2 t = new hi2((byte) 27);
    public static final /* synthetic */ ws4 w;
    public final String q;

    static {
        w = new ws4(new jqf[]{r0, r1, r2});
    }

    public jqf(String str) {
        super(str, i);
        this.q = str;
    }

    public static jqf valueOf(String str) {
        return (jqf) Enum.valueOf(jqf.class, str);
    }

    public static jqf[] values() {
        return (jqf[]) v.clone();
    }
}
