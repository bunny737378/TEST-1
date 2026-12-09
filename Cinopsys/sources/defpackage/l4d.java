package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 l4d[], still in use, count: 1, list:
  (r0v1 l4d[]) from 0x0068: CONSTRUCTOR (r0v1 l4d[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:105) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class l4d {
    AdRewards("ad_rewards"),
    Workflows("workflows"),
    UiConfig("ui_config"),
    Sources("sources"),
    CheckpointRules("checkpoint_rules"),
    Audiences("audiences"),
    SdkSettings("sdk_settings"),
    SubscriberDimensions("subscriber_dimensions");

    private static final /* synthetic */ vs4 $ENTRIES;
    private final String wireName;

    static {
        $ENTRIES = new ws4(l4dVarArr);
    }

    public l4d(String str) {
        super(str, i);
        this.wireName = str;
    }

    public static l4d valueOf(String str) {
        return (l4d) Enum.valueOf(l4d.class, str);
    }

    public static l4d[] values() {
        return (l4d[]) $VALUES.clone();
    }

    public final String a() {
        return this.wireName;
    }
}
