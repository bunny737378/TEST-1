package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wwf[], still in use, count: 1, list:
  (r0v1 wwf[]) from 0x0026: CONSTRUCTOR (r0v1 wwf[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wwf {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("movies"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("shows"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("media");

    public static final okb t = new okb(13);
    public static final /* synthetic */ ws4 v = new ws4(new wwf[]{new wwf("movies"), new wwf("shows"), new wwf("media")});
    public final String q;

    static {
    }

    public wwf(String str) {
        super(str, i);
        this.q = str;
    }

    public static wwf valueOf(String str) {
        return (wwf) Enum.valueOf(wwf.class, str);
    }

    public static wwf[] values() {
        return (wwf[]) u.clone();
    }
}
