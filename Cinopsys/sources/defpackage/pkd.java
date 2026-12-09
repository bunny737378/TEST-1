package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pkd implements rkd {
    public final String a;

    public pkd(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pkd) && e77.i(this.a, ((pkd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("Raw(text=", this.a, ")");
    }
}
