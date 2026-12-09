package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 tl9[], still in use, count: 1, list:
  (r0v1 tl9[]) from 0x0020: CONSTRUCTOR (r0v1 tl9[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class tl9 {
    u("tmdb"),
    v("trakt");

    public static final hi2 t = new hi2((byte) 18);
    public static final /* synthetic */ ws4 x;
    public final String q;

    static {
        x = new ws4(new tl9[]{r0, r1});
    }

    public tl9(String str) {
        super(str, i);
        this.q = str;
    }

    public static tl9 valueOf(String str) {
        return (tl9) Enum.valueOf(tl9.class, str);
    }

    public static tl9[] values() {
        return (tl9[]) w.clone();
    }
}
