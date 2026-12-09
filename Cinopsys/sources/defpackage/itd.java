package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 itd[], still in use, count: 1, list:
  (r0v1 itd[]) from 0x0068: CONSTRUCTOR (r0v1 itd[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:105) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class itd {
    t("library"),
    u("movie,show,person,list"),
    v("movie"),
    w("show"),
    x("anime"),
    y("person"),
    z("list"),
    A("user");

    public static final /* synthetic */ ws4 C;
    public final String q;

    static {
        C = new ws4(itdVarArr);
    }

    public itd(String str) {
        super(str, i);
        this.q = str;
    }

    public static itd valueOf(String str) {
        return (itd) Enum.valueOf(itd.class, str);
    }

    public static itd[] values() {
        return (itd[]) B.clone();
    }

    public final String a() {
        return this.q;
    }
}
