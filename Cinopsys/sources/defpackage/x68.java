package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 x68[], still in use, count: 1, list:
  (r0v1 x68[]) from 0x002c: CONSTRUCTOR (r0v1 x68[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class x68 {
    t("movies"),
    u("tv"),
    v("anime");

    public static final /* synthetic */ ws4 x;
    public final String q;

    static {
        x = new ws4(x68VarArr);
    }

    public x68(String str) {
        super(str, i);
        this.q = str;
    }

    public static x68 valueOf(String str) {
        return (x68) Enum.valueOf(x68.class, str);
    }

    public static x68[] values() {
        return (x68[]) w.clone();
    }
}
