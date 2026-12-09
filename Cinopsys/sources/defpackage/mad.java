package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v35 mad[], still in use, count: 1, list:
  (r0v35 mad[]) from 0x0221: CONSTRUCTOR (r0v35 mad[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:546) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class mad {
    EMAIL("$email"),
    DISPLAY_NAME("$displayName"),
    PHONE_NUMBER("$phoneNumber"),
    FCM_TOKENS("$fcmTokens"),
    IDFA("$idfa"),
    IDFV("$idfv"),
    IP("$ip"),
    DEVICE_VERSION("$deviceVersion"),
    GPS_AD_ID("$gpsAdId"),
    AMAZON_AD_ID("$amazonAdId"),
    ADJUST_ID("$adjustId"),
    APPSFLYER_ID("$appsflyerId"),
    APPSTACK_ID("$appstackId"),
    FB_ANON_ID("$fbAnonId"),
    MPARTICLE_ID("$mparticleId"),
    ONESIGNAL_ID("$onesignalId"),
    ONESIGNAL_USER_ID("$onesignalUserId"),
    AIRSHIP_CHANNEL_ID("$airshipChannelId"),
    CLEVER_TAP_ID("$clevertapId"),
    KOCHAVA_DEVICE_ID("$kochavaDeviceId"),
    AIRBRIDGE_DEVICE_ID("$airbridgeDeviceId"),
    SOLAR_ENGINE_DISTINCT_ID("$solarEngineDistinctId"),
    SOLAR_ENGINE_ACCOUNT_ID("$solarEngineAccountId"),
    SOLAR_ENGINE_VISITOR_ID("$solarEngineVisitorId"),
    SINGULAR_DEVICE_ID("$singularDeviceId"),
    MIXPANEL_DISTINCT_ID("$mixpanelDistinctId"),
    FIREBASE_APP_INSTANCE_ID("$firebaseAppInstanceId"),
    TENJIN_ANALYTICS_INSTALLATION_ID("$tenjinId"),
    POSTHOG_USER_ID("$posthogUserId"),
    MEDIA_SOURCE("$mediaSource"),
    CAMPAIGN("$campaign"),
    AD_GROUP("$adGroup"),
    AD("$ad"),
    KEYWORD("$keyword"),
    CREATIVE("$creative");

    private static final /* synthetic */ vs4 $ENTRIES;
    private final String value;

    static {
        $ENTRIES = new ws4(madVarArr);
    }

    public mad(String str) {
        super(str, i);
        this.value = str;
    }

    public static mad valueOf(String str) {
        return (mad) Enum.valueOf(mad.class, str);
    }

    public static mad[] values() {
        return (mad[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
