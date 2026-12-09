package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 v85[], still in use, count: 1, list:
  (r0v1 v85[]) from 0x0032: CONSTRUCTOR (r0v1 v85[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:51) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class v85 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("flake"),
    t("spark"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("lamp"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("sleigh");

    public static final /* synthetic */ ws4 v;
    public final String q;

    static {
        v = new ws4(v85VarArr);
    }

    public v85(String str) {
        super(str, i);
        this.q = str;
    }

    public static v85 valueOf(String str) {
        return (v85) Enum.valueOf(v85.class, str);
    }

    public static v85[] values() {
        return (v85[]) u.clone();
    }
}
