package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 rx4[], still in use, count: 1, list:
  (r0v1 rx4[]) from 0x0044: CONSTRUCTOR (r0v1 rx4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:69) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class rx4 {
    u("series_premiere"),
    v("season_premiere"),
    w("mid_season_finale"),
    x("season_finale"),
    y("series_finale");

    public static final /* synthetic */ ws4 A;
    public static final er4 t = new er4((byte) 4);
    public final String q;

    static {
        A = new ws4(new rx4[]{r0, r1, r2, r3, r4});
    }

    public rx4(String str) {
        super(str, i);
        this.q = str;
    }

    public static rx4 valueOf(String str) {
        return (rx4) Enum.valueOf(rx4.class, str);
    }

    public static rx4[] values() {
        return (rx4[]) z.clone();
    }

    public final String a() {
        return this.q;
    }
}
