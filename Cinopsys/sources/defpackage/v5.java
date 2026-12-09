package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 v5[], still in use, count: 1, list:
  (r0v1 v5[]) from 0x0026: CONSTRUCTOR (r0v1 v5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class v5 implements x5 {
    /* JADX INFO: Fake field, exist only in values array */
    EF7("free"),
    /* JADX INFO: Fake field, exist only in values array */
    EF17("vip"),
    /* JADX INFO: Fake field, exist only in values array */
    EF27("pro");

    public static final /* synthetic */ ws4 u;
    public final String q;

    static {
        u = new ws4(v5VarArr);
    }

    public v5(String str) {
        super(str, i);
        this.q = str;
    }

    public static v5 valueOf(String str) {
        return (v5) Enum.valueOf(v5.class, str);
    }

    public static v5[] values() {
        return (v5[]) t.clone();
    }
}
