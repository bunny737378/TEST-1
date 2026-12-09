package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 zb4[], still in use, count: 1, list:
  (r0v1 zb4[]) from 0x00a3: CONSTRUCTOR (r0v1 zb4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:164) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class zb4 {
    t("trending"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("most_recent"),
    u("popular"),
    v("favorited"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("played"),
    w("watched"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("collected"),
    x("anticipated"),
    y("recommended"),
    z("top_rated"),
    A("premieres"),
    B("hidden_gems"),
    C("marathon");

    public static final /* synthetic */ ws4 E;
    public final String q;

    static {
        E = new ws4(zb4VarArr);
    }

    public zb4(String str) {
        super(str, i);
        this.q = str;
    }

    public static zb4 valueOf(String str) {
        return (zb4) Enum.valueOf(zb4.class, str);
    }

    public static zb4[] values() {
        return (zb4[]) D.clone();
    }
}
