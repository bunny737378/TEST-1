package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum dgc {
    u("http/1.0"),
    v("http/1.1"),
    w("spdy/3.1"),
    x("h2"),
    y("h2_prior_knowledge"),
    z("quic"),
    A("h3");

    public static final xw2 t = new xw2((byte) 23);
    public final String q;

    dgc(String str) {
        this.q = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.q;
    }
}
