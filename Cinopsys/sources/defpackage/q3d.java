package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 q3d[], still in use, count: 1, list:
  (r0v1 q3d[]) from 0x0038: CONSTRUCTOR (r0v1 q3d[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class q3d {
    AppStart("app_start"),
    Foreground("foreground"),
    IdentityChange("identity_change"),
    Read("read");

    private static final /* synthetic */ vs4 $ENTRIES;
    private final String wireName;

    static {
        $ENTRIES = new ws4(q3dVarArr);
    }

    public q3d(String str) {
        super(str, i);
        this.wireName = str;
    }

    public static q3d valueOf(String str) {
        return (q3d) Enum.valueOf(q3d.class, str);
    }

    public static q3d[] values() {
        return (q3d[]) $VALUES.clone();
    }

    public final String a() {
        return this.wireName;
    }
}
