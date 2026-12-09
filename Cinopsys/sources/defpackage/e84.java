package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e84[], still in use, count: 1, list:
  (r0v1 e84[]) from 0x005a: CONSTRUCTOR (r0v1 e84[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:91) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class e84 {
    t("trending"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("popular"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("anticipated"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("top_rated"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("premieres"),
    /* JADX INFO: Fake field, exist only in values array */
    EF59("hidden_gems"),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("anime_movies"),
    /* JADX INFO: Fake field, exist only in values array */
    EF79("ovas");

    public static final /* synthetic */ ws4 v;
    public final String q;

    static {
        v = new ws4(e84VarArr);
    }

    public e84(String str) {
        super(str, i);
        this.q = str;
    }

    public static e84 valueOf(String str) {
        return (e84) Enum.valueOf(e84.class, str);
    }

    public static e84[] values() {
        return (e84[]) u.clone();
    }
}
