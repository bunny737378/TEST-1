package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bz1[], still in use, count: 1, list:
  (r0v1 bz1[]) from 0x002c: CONSTRUCTOR (r0v1 bz1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class bz1 {
    t("STORY"),
    u("POST"),
    v("SQUARE");

    public static final /* synthetic */ ws4 x;
    public final short q;

    static {
        x = new ws4(bz1VarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bz1(String str) {
        super(str, i);
        this.q = i;
    }

    public static bz1 valueOf(String str) {
        return (bz1) Enum.valueOf(bz1.class, str);
    }

    public static bz1[] values() {
        return (bz1[]) w.clone();
    }
}
