package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 wyb[], still in use, count: 1, list:
  (r0v1 wyb[]) from 0x0038: CONSTRUCTOR (r0v1 wyb[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class wyb {
    /* JADX INFO: Fake field, exist only in values array */
    EF9("Facebook", "facebook"),
    /* JADX INFO: Fake field, exist only in values array */
    EF21("Instagram", "instagram"),
    /* JADX INFO: Fake field, exist only in values array */
    EF33("TikTok", "tiktok"),
    /* JADX INFO: Fake field, exist only in values array */
    EF45("YouTube", "youtube");

    public static final /* synthetic */ ws4 v;
    public final String q;
    public final String t;

    static {
        v = new ws4(wybVarArr);
    }

    public wyb(String str, String str2) {
        super(str, i);
        this.q = str;
        this.t = str2;
    }

    public static wyb valueOf(String str) {
        return (wyb) Enum.valueOf(wyb.class, str);
    }

    public static wyb[] values() {
        return (wyb[]) u.clone();
    }
}
