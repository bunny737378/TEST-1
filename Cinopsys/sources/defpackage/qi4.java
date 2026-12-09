package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qi4 implements ui4 {
    public final String a;

    public qi4(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qi4) && e77.i(this.a, ((qi4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("QuotaExceeded(reason=", this.a, ")");
    }
}
