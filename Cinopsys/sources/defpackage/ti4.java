package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ti4 implements ui4 {
    public final String a;

    public ti4(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ti4) && e77.i(this.a, ((ti4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Transient(reason=", this.a, ")");
    }
}
