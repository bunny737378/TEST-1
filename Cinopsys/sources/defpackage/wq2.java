package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wq2[], still in use, count: 1, list:
  (r0v1 wq2[]) from 0x0050: CONSTRUCTOR (r0v1 wq2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:81) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wq2 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("newest"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("oldest"),
    t("likes"),
    /* JADX INFO: Fake field, exist only in values array */
    EF39("replies"),
    /* JADX INFO: Fake field, exist only in values array */
    EF49("highest"),
    /* JADX INFO: Fake field, exist only in values array */
    EF59("lowest"),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("plays");

    public static final /* synthetic */ ws4 v;
    public final String q;

    static {
        v = new ws4(wq2VarArr);
    }

    public wq2(String str) {
        super(str, i);
        this.q = str;
    }

    public static wq2 valueOf(String str) {
        return (wq2) Enum.valueOf(wq2.class, str);
    }

    public static wq2[] values() {
        return (wq2[]) u.clone();
    }
}
