package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jba {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final Integer e;
    public final String f;
    public final Integer g;

    public jba(int i, int i2, String str, String str2, Integer num, String str3, Integer num2) {
        str.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = num;
        this.f = str3;
        this.g = num2;
    }

    public final String a() {
        return this.d;
    }

    public final int b() {
        return this.b;
    }

    public final Integer c() {
        return this.g;
    }

    public final int d() {
        return this.a;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jba)) {
            return false;
        }
        jba jbaVar = (jba) obj;
        return this.a == jbaVar.a && this.b == jbaVar.b && e77.i(this.c, jbaVar.c) && e77.i(this.d, jbaVar.d) && e77.i(this.e, jbaVar.e) && e77.i(this.f, jbaVar.f) && e77.i(this.g, jbaVar.g);
    }

    public final Integer f() {
        return this.e;
    }

    public final String g() {
        return this.c;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
        String str = this.d;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.g;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "NewlyMarkedEpisode(seasonNumber=", ", episodeNumber=", ", watchedAt=");
        tb2.A(sbS, this.c, ", backendId=", this.d, ", tmdbId=");
        fk2.v(this.e, ", title=", this.f, ", runtime=", sbS);
        return fk2.n(sbS, this.g, ")");
    }
}
