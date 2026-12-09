package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d1j extends f1j {
    public final String a;

    public d1j(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1j) && e77.i(this.a, ((d1j) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ReleaseDay(releaseDate=", this.a, ")");
    }
}
