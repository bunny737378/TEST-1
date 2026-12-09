package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 um5[], still in use, count: 1, list:
  (r0v1 um5[]) from 0x0024: CONSTRUCTOR (r0v1 um5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:37) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class um5 {
    u(true),
    /* JADX INFO: Fake field, exist only in values array */
    EF2(false),
    v(false);

    public static final er4 t = new er4(8);
    public static final /* synthetic */ ws4 x;
    public final boolean q;

    static {
        x = new ws4(new um5[]{r0, r2, r3});
    }

    public um5(boolean z) {
        super(str, i);
        this.q = z;
    }

    public static um5 valueOf(String str) {
        return (um5) Enum.valueOf(um5.class, str);
    }

    public static um5[] values() {
        return (um5[]) w.clone();
    }
}
