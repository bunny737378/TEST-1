package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v29 zw0[], still in use, count: 1, list:
  (r0v29 zw0[]) from 0x01bb: CONSTRUCTOR (r0v29 zw0[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:444) call: ws4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class zw0 {
    BackendInvalidPlatform("BackendInvalidPlatform"),
    BackendStoreProblem("BackendStoreProblem"),
    BackendCannotTransferPurchase("BackendCannotTransferPurchase"),
    BackendInvalidReceiptToken("BackendInvalidReceiptToken"),
    BackendInvalidAppStoreSharedSecret("BackendInvalidAppStoreSharedSecret"),
    BackendInvalidPaymentModeOrIntroPriceNotProvided("BackendInvalidPaymentModeOrIntroPriceNotProvided"),
    BackendProductIdForGoogleReceiptNotProvided("BackendProductIdForGoogleReceiptNotProvided"),
    BackendInvalidPlayStoreCredentials("BackendInvalidPlayStoreCredentials"),
    BackendInternalServerError("BackendInternalServerError"),
    BackendEmptyAppUserId("BackendEmptyAppUserId"),
    BackendInvalidAuthToken("BackendInvalidAuthToken"),
    BackendInvalidAPIKey("BackendInvalidAPIKey"),
    BackendBadRequest("BackendBadRequest"),
    BackendPlayStoreQuotaExceeded("BackendPlayStoreQuotaExceeded"),
    BackendPlayStoreInvalidPackageName("BackendPlayStoreInvalidPackageName"),
    BackendPlayStoreGenericError("BackendPlayStoreGenericError"),
    BackendUserIneligibleForPromoOffer("BackendUserIneligibleForPromoOffer"),
    BackendInvalidAppleSubscriptionKey("BackendInvalidAppleSubscriptionKey"),
    BackendCouldNotCreateAlias("BackendCouldNotCreateAlias"),
    BackendInvalidAppUserId("BackendInvalidAppUserId"),
    BackendInvalidSubscriberAttributes("BackendInvalidSubscriberAttributes"),
    BackendInvalidSubscriberAttributesBody("BackendInvalidSubscriberAttributesBody"),
    BackendSubscriberAttributesAreBeingUpdated("BackendSubscriberAttributesAreBeingUpdated"),
    BackendPaymentNotComplete("BackendPaymentNotComplete"),
    BackendRequestAlreadyInProgress("BackendRequestAlreadyInProgress"),
    BackendProductIDsMalformed("BackendProductIDsMalformed"),
    BackendInvalidWebRedemptionToken("BackendInvalidWebRedemptionToken"),
    BackendPurchaseBelongsToOtherUser("BackendPurchaseBelongsToOtherUser"),
    BackendExpiredWebRedemptionToken("BackendExpiredWebRedemptionToken");

    private static final /* synthetic */ vs4 $ENTRIES;
    public static final yw0 Companion = new yw0();
    private final int value;

    static {
        $ENTRIES = new ws4(new zw0[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1, r0, r1});
    }

    public zw0(String str) {
        super(str, i);
        this.value = i;
    }

    public static zw0 valueOf(String str) {
        return (zw0) Enum.valueOf(zw0.class, str);
    }

    public static zw0[] values() {
        return (zw0[]) $VALUES.clone();
    }

    public final int a() {
        return this.value;
    }
}
