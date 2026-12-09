package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum iaa implements c67 {
    t("HTTP_METHOD_UNKNOWN"),
    u("GET"),
    v("PUT"),
    w("POST"),
    x("DELETE"),
    y("HEAD"),
    z("PATCH"),
    A("OPTIONS"),
    B("TRACE"),
    C("CONNECT");

    public final byte q;

    /* JADX WARN: Multi-variable type inference failed */
    iaa(String str) {
        this.q = i;
    }

    @Override // defpackage.c67
    public final int a() {
        return this.q;
    }
}
