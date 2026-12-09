package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p0a {
    public final Integer a;
    public final String b;

    public p0a(Integer num, String str) {
        this.a = num;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final Integer b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0a)) {
            return false;
        }
        p0a p0aVar = (p0a) obj;
        return e77.i(this.a, p0aVar.a) && e77.i(this.b, p0aVar.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "MovieExternalIds(tmdbId=" + this.a + ", imdbId=" + this.b + ")";
    }
}
