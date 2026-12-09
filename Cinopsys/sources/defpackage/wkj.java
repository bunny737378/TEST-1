package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wkj implements ykj {
    public final String a;

    public wkj(String str) {
        str.getClass();
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wkj) && e77.i(this.a, ((wkj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Aborted(reason=", this.a, ")");
    }
}
