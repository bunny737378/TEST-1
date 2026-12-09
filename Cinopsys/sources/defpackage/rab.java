package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 rab[], still in use, count: 1, list:
  (r0v1 rab[]) from 0x0036: CONSTRUCTOR (r0v1 rab[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:55) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class rab {
    /* JADX INFO: Fake field, exist only in values array */
    EF8(11, "MORNING"),
    /* JADX INFO: Fake field, exist only in values array */
    EF20(16, "AFTERNOON"),
    /* JADX INFO: Fake field, exist only in values array */
    EF32(21, "EVENING"),
    /* JADX INFO: Fake field, exist only in values array */
    EF43(4, "NIGHT");

    public static final /* synthetic */ ws4 v;
    public final byte q;
    public final byte t;

    static {
        v = new ws4(rabVarArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rab(int i, String str) {
        super(str, i);
        this.q = i;
        this.t = i;
    }

    public static rab valueOf(String str) {
        return (rab) Enum.valueOf(rab.class, str);
    }

    public static rab[] values() {
        return (rab[]) u.clone();
    }
}
