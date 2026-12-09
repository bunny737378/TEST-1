package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 s58[], still in use, count: 1, list:
  (r0v1 s58[]) from 0x0065: CONSTRUCTOR (r0v1 s58[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:102) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class s58 {
    t("rank"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("added"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("title"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("released"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("runtime"),
    /* JADX INFO: Fake field, exist only in values array */
    EF59("popularity"),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("random"),
    /* JADX INFO: Fake field, exist only in values array */
    EF79("percentage"),
    /* JADX INFO: Fake field, exist only in values array */
    EF90("my_rating");

    public static final /* synthetic */ ws4 v;
    public final String q;

    static {
        v = new ws4(s58VarArr);
    }

    public s58(String str) {
        super(str, i);
        this.q = str;
    }

    public static s58 valueOf(String str) {
        return (s58) Enum.valueOf(s58.class, str);
    }

    public static s58[] values() {
        return (s58[]) u.clone();
    }
}
