package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v18 i9g[], still in use, count: 1, list:
  (r0v18 i9g[]) from 0x0100: CONSTRUCTOR (r0v18 i9g[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:257) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i9g {
    t("hero"),
    u("watch_split"),
    v("lately"),
    w("trend"),
    x("your_days"),
    y("patterns"),
    z("hall_of_fame"),
    A("library"),
    B("marathons"),
    C("top_played"),
    D("lock"),
    E("highest_rated"),
    F("ratings"),
    G("taste"),
    H("people"),
    I("diary"),
    J("studios"),
    K("at_a_glance");

    public static final /* synthetic */ ws4 M;
    public final String q;

    static {
        M = new ws4(i9gVarArr);
    }

    public i9g(String str) {
        super(str, i);
        this.q = str;
    }

    public static i9g valueOf(String str) {
        return (i9g) Enum.valueOf(i9g.class, str);
    }

    public static i9g[] values() {
        return (i9g[]) L.clone();
    }
}
