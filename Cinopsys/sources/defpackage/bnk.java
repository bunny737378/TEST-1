package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum bnk implements iok {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("IAB_TCF_PURPOSE_UNKNOWN"),
    t("IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE"),
    u("IAB_TCF_PURPOSE_SELECT_BASIC_ADS"),
    v("IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE"),
    w("IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_CONTENT_PROFILE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("IAB_TCF_PURPOSE_SELECT_PERSONALISED_CONTENT"),
    x("IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("IAB_TCF_PURPOSE_MEASURE_CONTENT_PERFORMANCE"),
    y("IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS"),
    z("IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF11("IAB_TCF_PURPOSE_USE_LIMITED_DATA_TO_SELECT_CONTENT"),
    A("UNRECOGNIZED");

    public final int q;

    bnk(String str) {
        this.q = i;
    }

    @Override // defpackage.iok
    public final int a() {
        if (this != A) {
            return this.q;
        }
        byte[] bArr = qok.a;
        ds.i("Can't get the number of an unknown enum value.");
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.q);
    }
}
