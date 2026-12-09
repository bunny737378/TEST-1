package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 iyc[], still in use, count: 1, list:
  (r0v1 iyc[]) from 0x005c: CONSTRUCTOR (r0v1 iyc[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:93) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class iyc {
    u("like"),
    v("dislike"),
    w("love"),
    x("laugh"),
    y("shocked"),
    z("bravo"),
    A("spoiler");

    public static final /* synthetic */ ws4 C;
    public static final okb t = new okb(6);
    public final String q;

    static {
        C = new ws4(new iyc[]{r0, r1, r2, r3, r4, r5, r6});
    }

    public iyc(String str) {
        super(str, i);
        this.q = str;
    }

    public static ws4 b() {
        return C;
    }

    public static iyc valueOf(String str) {
        return (iyc) Enum.valueOf(iyc.class, str);
    }

    public static iyc[] values() {
        return (iyc[]) B.clone();
    }

    public final String a() {
        return this.q;
    }
}
