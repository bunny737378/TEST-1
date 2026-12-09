package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 m58[], still in use, count: 1, list:
  (r0v1 m58[]) from 0x0038: CONSTRUCTOR (r0v1 m58[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class m58 {
    t("private"),
    u("link"),
    v("friends"),
    w("public");

    public static final /* synthetic */ ws4 y;
    public final String q;

    static {
        y = new ws4(m58VarArr);
    }

    public m58(String str) {
        super(str, i);
        this.q = str;
    }

    public static m58 valueOf(String str) {
        return (m58) Enum.valueOf(m58.class, str);
    }

    public static m58[] values() {
        return (m58[]) x.clone();
    }
}
