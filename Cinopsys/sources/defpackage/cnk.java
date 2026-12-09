package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum cnk implements iok {
    t("PURPOSE_RESTRICTION_NOT_ALLOWED"),
    u("PURPOSE_RESTRICTION_REQUIRE_CONSENT"),
    v("PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST"),
    w("PURPOSE_RESTRICTION_UNDEFINED"),
    x("UNRECOGNIZED");

    public final int q;

    cnk(String str) {
        this.q = i;
    }

    @Override // defpackage.iok
    public final int a() {
        if (this != x) {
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
