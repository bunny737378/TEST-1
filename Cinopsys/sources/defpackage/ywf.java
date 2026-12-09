package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ywf[], still in use, count: 1, list:
  (r0v1 ywf[]) from 0x0028: CONSTRUCTOR (r0v1 ywf[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:41) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ywf {
    u("private"),
    /* JADX INFO: Fake field, exist only in values array */
    EF19("friends"),
    /* JADX INFO: Fake field, exist only in values array */
    EF29("public");

    public static final okb t = new okb((byte) 14);
    public static final /* synthetic */ ws4 w;
    public final String q;

    static {
        w = new ws4(new ywf[]{r0, new ywf("friends"), new ywf("public")});
    }

    public ywf(String str) {
        super(str, i);
        this.q = str;
    }

    public static ywf valueOf(String str) {
        return (ywf) Enum.valueOf(ywf.class, str);
    }

    public static ywf[] values() {
        return (ywf[]) v.clone();
    }

    public final String a() {
        return this.q;
    }
}
