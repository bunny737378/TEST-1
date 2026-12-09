package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g4j {
    public final String a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final Integer e;
    public final Double f;
    public final String g;

    public g4j(String str, Integer num, Integer num2, String str2, Integer num3, Double d, String str3) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = str2;
        this.e = num3;
        this.f = d;
        this.g = str3;
    }

    public final String a() {
        return this.d;
    }

    public final Double b() {
        return this.f;
    }

    public final String c() {
        return this.g;
    }

    public final Integer d() {
        return this.e;
    }

    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g4j)) {
            return false;
        }
        g4j g4jVar = (g4j) obj;
        return e77.i(this.a, g4jVar.a) && e77.i(this.b, g4jVar.b) && e77.i(this.c, g4jVar.c) && e77.i(this.d, g4jVar.d) && e77.i(this.e, g4jVar.e) && e77.i(this.f, g4jVar.f) && e77.i(this.g, g4jVar.g);
    }

    public final Integer f() {
        return this.c;
    }

    public final Integer g() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.e;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d = this.f;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        String str2 = this.g;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("WatchedMovieFields(title=", this.a, ", year=", this.b, ", tmdbId=");
        fk2.v(this.c, ", imdbId=", this.d, ", runtime=", sbO);
        fk2.x(sbO, this.e, ", rating=", this.f, ", releaseDate=");
        return tb2.q(sbO, this.g, ")");
    }
}
