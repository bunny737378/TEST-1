package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i41[], still in use, count: 1, list:
  (r0v1 i41[]) from 0x002e: CONSTRUCTOR (r0v1 i41[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:47) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i41 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("daily", "Daily"),
    v("weekly", "Weekly"),
    /* JADX INFO: Fake field, exist only in values array */
    EF35("monthly", "Monthly");

    public static final akd u = new akd(26);
    public static final /* synthetic */ ws4 x;
    public final String q;
    public final String t;

    static {
        x = new ws4(new i41[]{r0, r1, new i41("monthly", "Monthly")});
    }

    public i41(String str, String str2) {
        super(str, i);
        this.q = str;
        this.t = str2;
    }

    public static i41 valueOf(String str) {
        return (i41) Enum.valueOf(i41.class, str);
    }

    public static i41[] values() {
        return (i41[]) w.clone();
    }
}
