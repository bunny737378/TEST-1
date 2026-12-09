package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum le8 implements mka {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("LOG_ENVIRONMENT_UNKNOWN"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("LOG_ENVIRONMENT_AUTOPUSH"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("LOG_ENVIRONMENT_STAGING"),
    t("LOG_ENVIRONMENT_PROD");

    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    le8(String str) {
        this.q = i;
    }

    @Override // defpackage.mka
    public final int a() {
        return this.q;
    }
}
