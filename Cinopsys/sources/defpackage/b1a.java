package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b1a {
    public final int a;
    public final String b;

    public b1a(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1a)) {
            return false;
        }
        b1a b1aVar = (b1a) obj;
        return this.a == b1aVar.a && e77.i(this.b, b1aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("MovieTmdbMediaRef(tmdbId=", this.a, ", mediaType=", this.b, ")");
    }
}
