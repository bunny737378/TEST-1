package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum sn3 implements mka {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("COLLECTION_UNKNOWN"),
    t("COLLECTION_SDK_NOT_INSTALLED"),
    u("COLLECTION_ENABLED"),
    v("COLLECTION_DISABLED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF43("COLLECTION_DISABLED_REMOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF51("COLLECTION_SAMPLED");

    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    sn3(String str) {
        this.q = i;
    }

    @Override // defpackage.mka
    public final int a() {
        return this.q;
    }
}
