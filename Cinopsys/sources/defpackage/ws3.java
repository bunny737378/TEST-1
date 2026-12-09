package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ws3[], still in use, count: 1, list:
  (r0v1 ws3[]) from 0x002a: CONSTRUCTOR (r0v1 ws3[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:43) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ws3 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("always_now"),
    u("release_date"),
    v("always_ask");

    public static final jy1 t = new jy1((byte) 5);
    public static final /* synthetic */ ws4 x;
    public final String q;

    static {
        x = new ws4(new ws3[]{r0, r1, r2});
    }

    public ws3(String str) {
        super(str, i);
        this.q = str;
    }

    public static ws3 valueOf(String str) {
        return (ws3) Enum.valueOf(ws3.class, str);
    }

    public static ws3[] values() {
        return (ws3[]) w.clone();
    }
}
