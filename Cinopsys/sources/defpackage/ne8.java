package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public enum ne8 {
    t("REASON_UNKNOWN"),
    u("MESSAGE_TOO_OLD"),
    v("CACHE_FULL"),
    w("PAYLOAD_TOO_BIG"),
    x("MAX_RETRIES_REACHED"),
    y("INVALID_PAYLOD"),
    z("SERVER_ERROR");

    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    ne8(String str) {
        this.q = i;
    }

    public final int a() {
        return this.q;
    }
}
