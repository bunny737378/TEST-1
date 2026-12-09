package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum izk {
    t("uninitialized"),
    u("eu_consent_policy"),
    v("denied"),
    w("granted");

    public final String q;

    izk(String str) {
        this.q = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.q;
    }
}
