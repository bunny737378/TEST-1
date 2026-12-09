package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 q6h[], still in use, count: 1, list:
  (r0v1 q6h[]) from 0x0038: CONSTRUCTOR (r0v1 q6h[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class q6h {
    u("light"),
    v("dark"),
    w("amoled"),
    x("system");

    public static final fvg t = new fvg(1);
    public static final /* synthetic */ ws4 z;
    public final String q;

    static {
        z = new ws4(new q6h[]{r0, r1, r2, r3});
    }

    public q6h(String str) {
        super(str, i);
        this.q = str;
    }

    public static q6h valueOf(String str) {
        return (q6h) Enum.valueOf(q6h.class, str);
    }

    public static q6h[] values() {
        return (q6h[]) y.clone();
    }
}
