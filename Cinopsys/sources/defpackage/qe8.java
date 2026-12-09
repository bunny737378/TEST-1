package defpackage;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 qe8[], still in use, count: 1, list:
  (r0v4 qe8[]) from 0x0119: CONSTRUCTOR (r0v4 qe8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:282) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class qe8 {
    DEBUG(bn1.N("ℹ️")),
    GOOGLE_ERROR(bn1.O("🤖", "‼️")),
    GOOGLE_WARNING(bn1.O("🤖", "‼️")),
    INFO(bn1.N("ℹ️")),
    PURCHASE(bn1.N("💰")),
    RC_ERROR(bn1.O("😿", "‼️")),
    RC_PURCHASE_SUCCESS(bn1.O("😻", "💰")),
    RC_SUCCESS(bn1.N("😻")),
    USER(bn1.N("👤")),
    WARNING(bn1.N("⚠️")),
    AMAZON_WARNING(bn1.O("📦", "‼️")),
    AMAZON_ERROR(bn1.O("📦", "‼️")),
    GALAXY_WARNING(bn1.O("✨", "‼️")),
    GALAXY_ERROR(bn1.O("✨", "‼️"));

    private static final /* synthetic */ vs4 $ENTRIES;
    private final List<String> emojiList;

    static {
        $ENTRIES = new ws4(qe8VarArr);
    }

    public qe8(List list) {
        super(str, i);
        this.emojiList = list;
    }

    public static qe8 valueOf(String str) {
        return (qe8) Enum.valueOf(qe8.class, str);
    }

    public static qe8[] values() {
        return (qe8[]) $VALUES.clone();
    }

    public final List a() {
        return this.emojiList;
    }
}
