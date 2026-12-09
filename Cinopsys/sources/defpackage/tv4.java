package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tv4 {
    public final long a;
    public final int b;
    public final int c;
    public final String d;
    public final Integer e;
    public final String f;
    public final String g;
    public final String h;
    public final Integer i;
    public final Double j;
    public final String k;
    public final String l;

    public tv4(long j, int i, int i2, String str, Integer num, String str2, String str3, String str4, Integer num2, Double d, String str5, String str6) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = num;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = num2;
        this.j = d;
        this.k = str5;
        this.l = str6;
    }

    public final String a() {
        return this.d;
    }

    public final int b() {
        return this.c;
    }

    public final String c() {
        return this.k;
    }

    public final String d() {
        return this.g;
    }

    public final long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tv4)) {
            return false;
        }
        tv4 tv4Var = (tv4) obj;
        return this.a == tv4Var.a && this.b == tv4Var.b && this.c == tv4Var.c && e77.i(this.d, tv4Var.d) && e77.i(this.e, tv4Var.e) && e77.i(this.f, tv4Var.f) && e77.i(this.g, tv4Var.g) && e77.i(this.h, tv4Var.h) && e77.i(this.i, tv4Var.i) && e77.i(this.j, tv4Var.j) && e77.i(this.k, tv4Var.k) && e77.i(this.l, tv4Var.l);
    }

    public final String f() {
        return this.f;
    }

    public final Double g() {
        return this.j;
    }

    public final Integer h() {
        return this.i;
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
        String str = this.d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.i;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.j;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public final int i() {
        return this.b;
    }

    public final String j() {
        return this.l;
    }

    public final String k() {
        return this.h;
    }

    public final Integer l() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sbP = fk2.p(this.b, this.a, "EpisodeMetadataUpdate(id=", ", seasonNumber=");
        sbP.append(", episodeNumber=");
        sbP.append(this.c);
        sbP.append(", backendId=");
        sbP.append(this.d);
        sbP.append(", tmdbId=");
        sbP.append(this.e);
        sbP.append(", imdbId=");
        sbP.append(this.f);
        tb2.A(sbP, ", firstAired=", this.g, ", title=", this.h);
        sbP.append(", runtime=");
        sbP.append(this.i);
        sbP.append(", rating=");
        sbP.append(this.j);
        tb2.A(sbP, ", episodeType=", this.k, ", stillUrl=", this.l);
        sbP.append(")");
        return sbP.toString();
    }
}
