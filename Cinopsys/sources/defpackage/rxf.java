package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 rxf[], still in use, count: 1, list:
  (r0v1 rxf[]) from 0x004e: CONSTRUCTOR (r0v1 rxf[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:79) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class rxf {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("trending"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("popular"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("anticipated"),
    /* JADX INFO: Fake field, exist only in values array */
    EF37("recommendations"),
    /* JADX INFO: Fake field, exist only in values array */
    EF47("discover"),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("watchlist"),
    /* JADX INFO: Fake field, exist only in values array */
    EF67("library");

    public static final okb t = new okb((byte) 15);
    public static final /* synthetic */ ws4 v = new ws4(new rxf[]{new rxf("trending"), new rxf("popular"), new rxf("anticipated"), new rxf("recommendations"), new rxf("discover"), new rxf("watchlist"), new rxf("library")});
    public final String q;

    static {
    }

    public rxf(String str) {
        super(str, i);
        this.q = str;
    }

    public static rxf valueOf(String str) {
        return (rxf) Enum.valueOf(rxf.class, str);
    }

    public static rxf[] values() {
        return (rxf[]) u.clone();
    }
}
