package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u0a {
    public final int a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;

    public u0a(int i, Integer num, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = num;
        this.e = str3;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.e;
    }

    public final int d() {
        return this.a;
    }

    public final Integer e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0a)) {
            return false;
        }
        u0a u0aVar = (u0a) obj;
        return this.a == u0aVar.a && e77.i(this.b, u0aVar.b) && e77.i(this.c, u0aVar.c) && e77.i(this.d, u0aVar.d) && this.e.equals(u0aVar.e);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        return this.e.hashCode() + ((iE + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("MovieReleaseDateEntity(id=0, tmdbId=", this.a, ", mediaType=", this.b, ", countryCode=");
        b3.v(this.d, this.c, ", type=", ", releaseDate=", sbS);
        return tb2.q(sbS, this.e, ")");
    }
}
