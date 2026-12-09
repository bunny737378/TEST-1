package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 r0e[], still in use, count: 1, list:
  (r0v1 r0e[]) from 0x002c: CONSTRUCTOR (r0v1 r0e[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class r0e {
    u("list"),
    v("detailed"),
    w("detailed_plain");

    public static final xw2 t = new xw2((byte) 26);
    public static final /* synthetic */ ws4 y;
    public final String q;

    static {
        y = new ws4(new r0e[]{r0, r1, r2});
    }

    public r0e(String str) {
        super(str, i);
        this.q = str;
    }

    public static r0e valueOf(String str) {
        return (r0e) Enum.valueOf(r0e.class, str);
    }

    public static r0e[] values() {
        return (r0e[]) x.clone();
    }
}
