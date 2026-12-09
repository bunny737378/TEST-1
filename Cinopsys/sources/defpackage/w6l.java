package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum w6l {
    t("BROADCAST_ACTION_UNSPECIFIED"),
    u("PURCHASES_UPDATED_ACTION"),
    v("LOCAL_PURCHASES_UPDATED_ACTION"),
    w("ALTERNATIVE_BILLING_ACTION"),
    x("IN_APP_BILLING_RESULT_UPDATE_ACTION"),
    y("PLAY_BILLING_ACTIVITY_CREATED_ACTION");

    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    w6l(String str) {
        this.q = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.q);
    }
}
