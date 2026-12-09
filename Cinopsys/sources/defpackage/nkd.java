package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 nkd[], still in use, count: 1, list:
  (r0v1 nkd[]) from 0x005b: CONSTRUCTOR (r0v1 nkd[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:92) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class nkd {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("trending", false, false),
    v("popular", false, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("anticipated", false, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("watched", true, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF57("favorited", true, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF69("collected", true, false),
    /* JADX INFO: Fake field, exist only in values array */
    EF80("boxoffice", false, true);

    public static final /* synthetic */ ws4 x;
    public final String q;
    public final boolean t;
    public final boolean u;

    static {
        x = new ws4(nkdVarArr);
    }

    public nkd(String str, boolean z, boolean z2) {
        super(str, i);
        this.q = str;
        this.t = z;
        this.u = z2;
    }

    public static nkd valueOf(String str) {
        return (nkd) Enum.valueOf(nkd.class, str);
    }

    public static nkd[] values() {
        return (nkd[]) w.clone();
    }
}
