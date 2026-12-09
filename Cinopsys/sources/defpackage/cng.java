package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 cng[], still in use, count: 1, list:
  (r0v1 cng[]) from 0x005a: CONSTRUCTOR (r1v2 ws4) = (r0v1 cng[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:91) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes.dex */
public final class cng {
    v("PUSH_QUEUE"),
    w("FETCH_ACTIVITIES"),
    x("PULL_DATA"),
    y("PULL_HISTORY"),
    z("RECONCILE_HISTORY"),
    A("REFRESH_SHOWS"),
    B("REFRESH_MOVIES"),
    C("REFRESH_LIST_ITEMS");

    public static final xw2 t;
    public static final int u;
    public final byte q;

    static {
        ws4 ws4Var = new ws4(cngVarArr);
        t = new xw2((byte) 29);
        u = ws4Var.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cng(String str) {
        super(str, i);
        this.q = i;
    }

    public static cng valueOf(String str) {
        return (cng) Enum.valueOf(cng.class, str);
    }

    public static cng[] values() {
        return (cng[]) D.clone();
    }
}
