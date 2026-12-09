package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nmd[], still in use, count: 1, list:
  (r0v1 nmd[]) from 0x0034: CONSTRUCTOR (r0v1 nmd[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:53) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class nmd {
    u("movies"),
    v("shows"),
    /* JADX INFO: Fake field, exist only in values array */
    EF31("calendars"),
    /* JADX INFO: Fake field, exist only in values array */
    EF41("search");

    public static final okb t = new okb((byte) 9);
    public static final /* synthetic */ ws4 x;
    public final String q;

    static {
        x = new ws4(new nmd[]{r0, r1, new nmd("calendars"), new nmd("search")});
    }

    public nmd(String str) {
        super(str, i);
        this.q = str;
    }

    public static nmd valueOf(String str) {
        return (nmd) Enum.valueOf(nmd.class, str);
    }

    public static nmd[] values() {
        return (nmd[]) w.clone();
    }

    public final String a() {
        return this.q;
    }
}
