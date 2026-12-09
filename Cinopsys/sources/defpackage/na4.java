package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 na4[], still in use, count: 1, list:
  (r0v3 na4[]) from 0x00b4: CONSTRUCTOR (r0v3 na4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:181) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class na4 {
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
    y("boxoffice"),
    z("recommended"),
    A("top_rated"),
    B("premieres"),
    C("hidden_gems"),
    D("quick_watches");

    public static final /* synthetic */ ws4 F;
    public final String q;

    static {
        F = new ws4(na4VarArr);
    }

    public na4(String str) {
        super(str, i);
        this.q = str;
    }

    public static na4 valueOf(String str) {
        return (na4) Enum.valueOf(na4.class, str);
    }

    public static na4[] values() {
        return (na4[]) E.clone();
    }
}
