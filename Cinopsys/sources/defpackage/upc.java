package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 upc[], still in use, count: 1, list:
  (r0v1 upc[]) from 0x0030: CONSTRUCTOR (r0v1 upc[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class upc {
    NONE("NONE"),
    GZIP("GZIP"),
    BROTLI("BROTLI"),
    ZSTD("ZSTD");

    private static final /* synthetic */ vs4 $ENTRIES;
    public static final tpc Companion = new tpc();
    private final int id;

    static {
        $ENTRIES = new ws4(new upc[]{r0, r1, r2, r3});
    }

    public upc(String str) {
        super(str, i);
        this.id = i;
    }

    public static upc valueOf(String str) {
        return (upc) Enum.valueOf(upc.class, str);
    }

    public static upc[] values() {
        return (upc[]) $VALUES.clone();
    }

    public final int a() {
        return this.id;
    }
}
