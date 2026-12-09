package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 i4[], still in use, count: 1, list:
  (r0v1 i4[]) from 0x0082: CONSTRUCTOR (r0v1 i4[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:131) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class i4 {
    u("default"),
    v("wallpaper"),
    w("red_carpet"),
    x("golden_hour"),
    y("green_room"),
    z("tidal_wave"),
    A("blue_velvet"),
    B("midnight_dusk"),
    C("neon_noir"),
    D("monochrome");

    public static final /* synthetic */ ws4 F;
    public static final ya6 t = new ya6(22);
    public final String q;

    static {
        F = new ws4(new i4[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9});
    }

    public i4(String str) {
        super(str, i);
        this.q = str;
    }

    public static i4 valueOf(String str) {
        return (i4) Enum.valueOf(i4.class, str);
    }

    public static i4[] values() {
        return (i4[]) E.clone();
    }
}
