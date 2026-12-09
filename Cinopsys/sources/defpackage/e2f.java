package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 e2f[], still in use, count: 1, list:
  (r0v1 e2f[]) from 0x0040: CONSTRUCTOR (r0v1 e2f[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:65) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
/* JADX INFO: loaded from: classes3.dex */
public final class e2f {
    INTERMEDIATE_KEY("INTERMEDIATE_KEY"),
    INTERMEDIATE_KEY_EXPIRATION("INTERMEDIATE_KEY_EXPIRATION"),
    INTERMEDIATE_KEY_SIGNATURE("INTERMEDIATE_KEY_SIGNATURE"),
    SALT("SALT"),
    PAYLOAD("PAYLOAD");

    private static final /* synthetic */ vs4 $ENTRIES;
    public static final d2f Companion = new d2f();
    private final int size;

    static {
        $ENTRIES = new ws4(new e2f[]{r0, r1, r2, r4, r6});
    }

    public e2f(String str) {
        super(str, i);
        this.size = i;
    }

    public static e2f valueOf(String str) {
        return (e2f) Enum.valueOf(e2f.class, str);
    }

    public static e2f[] values() {
        return (e2f[]) $VALUES.clone();
    }

    public final int a() {
        return c() + this.size;
    }

    public final int b() {
        return this.size;
    }

    public final int c() {
        int i = 0;
        for (Object obj : ze0.F0(values(), 0, ordinal())) {
            i += ((e2f) obj).size;
        }
        return i;
    }
}
