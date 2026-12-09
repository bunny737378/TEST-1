package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wv6 implements yv6 {
    public final String a;

    public wv6(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wv6) && e77.i(this.a, ((wv6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ServiceCover(serviceName=", this.a, ")");
    }
}
