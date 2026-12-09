package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uv1[], still in use, count: 1, list:
  (r0v1 uv1[]) from 0x0020: CONSTRUCTOR (r0v1 uv1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes2.dex */
public final class uv1 {
    u("upcoming"),
    v("recent");

    public static final ae0 t = new ae0((byte) 10);
    public static final /* synthetic */ ws4 x;
    public final String q;

    static {
        x = new ws4(new uv1[]{r0, r1});
    }

    public uv1(String str) {
        super(str, i);
        this.q = str;
    }

    public static uv1 valueOf(String str) {
        return (uv1) Enum.valueOf(uv1.class, str);
    }

    public static uv1[] values() {
        return (uv1[]) w.clone();
    }
}
