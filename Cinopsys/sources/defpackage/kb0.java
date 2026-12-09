package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 kb0[], still in use, count: 1, list:
  (r0v1 kb0[]) from 0x00d6: CONSTRUCTOR (r0v1 kb0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:215) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class kb0 {
    ENGLISH("english", "en", "en-US"),
    /* JADX INFO: Fake field, exist only in values array */
    FRENCH("french", "fr", "fr-FR"),
    /* JADX INFO: Fake field, exist only in values array */
    GERMAN("german", "de", "de-DE"),
    /* JADX INFO: Fake field, exist only in values array */
    SPANISH("spanish", "es", "es-ES"),
    /* JADX INFO: Fake field, exist only in values array */
    CZECH("czech", "cs", "cs-CZ"),
    /* JADX INFO: Fake field, exist only in values array */
    TURKISH("turkish", "tr", "tr-TR"),
    /* JADX INFO: Fake field, exist only in values array */
    ITALIAN("italian", "it", "it-IT"),
    /* JADX INFO: Fake field, exist only in values array */
    DANISH("danish", "da", "da-DK"),
    /* JADX INFO: Fake field, exist only in values array */
    DUTCH("dutch", "nl", "nl-NL"),
    ARABIC("arabic", "ar", "ar-SA"),
    /* JADX INFO: Fake field, exist only in values array */
    POLISH("polish", "pl", "pl-PL"),
    /* JADX INFO: Fake field, exist only in values array */
    RUSSIAN("russian", "ru", "ru-RU"),
    /* JADX INFO: Fake field, exist only in values array */
    PORTUGUESE_BR("portuguese_br", "pt-BR", "pt-BR"),
    /* JADX INFO: Fake field, exist only in values array */
    CHINESE_SIMPLIFIED("chinese_simplified", "zh", "zh-CN");

    public static final ya6 v = new ya6(25);
    public static final /* synthetic */ ws4 z;
    public final String q;
    public final String t;
    public final String u;

    static {
        z = new ws4(new kb0[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, new kb0("polish", "pl", "pl-PL"), new kb0("russian", "ru", "ru-RU"), new kb0("portuguese_br", "pt-BR", "pt-BR"), new kb0("chinese_simplified", "zh", "zh-CN")});
    }

    public kb0(String str, String str2, String str3) {
        super(str, i);
        this.q = str;
        this.t = str2;
        this.u = str3;
    }

    public static kb0 valueOf(String str) {
        return (kb0) Enum.valueOf(kb0.class, str);
    }

    public static kb0[] values() {
        return (kb0[]) y.clone();
    }
}
