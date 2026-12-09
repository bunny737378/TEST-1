package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class umh {
    public static final tmh Companion = new tmh();
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Double i;
    public final Integer j;
    public final String k;

    public /* synthetic */ umh(int i, int i2, String str, String str2, int i3, int i4, String str3, String str4, Integer num, Double d, Integer num2, String str5) {
        if (25 != (i & 25)) {
            n7b.c0(i, 25, smh.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        this.d = i3;
        this.e = i4;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num2;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str5;
        }
    }

    public final String a() {
        return this.g;
    }

    public final int b() {
        return this.e;
    }

    public final String c() {
        return this.k;
    }

    public final int d() {
        return this.a;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof umh)) {
            return false;
        }
        umh umhVar = (umh) obj;
        return this.a == umhVar.a && e77.i(this.b, umhVar.b) && e77.i(this.c, umhVar.c) && this.d == umhVar.d && this.e == umhVar.e && e77.i(this.f, umhVar.f) && e77.i(this.g, umhVar.g) && e77.i(this.h, umhVar.h) && e77.i(this.i, umhVar.i) && e77.i(this.j, umhVar.j) && e77.i(this.k, umhVar.k);
    }

    public final String f() {
        return this.c;
    }

    public final Integer g() {
        return this.h;
    }

    public final String h() {
        String str = this.f;
        if (str != null) {
            return "https://image.tmdb.org/t/p/w780".concat(str);
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iB = bjb.b(this.e, bjb.b(this.d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.f;
        int iHashCode3 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.i;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num2 = this.j;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.k;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String i() {
        String str = this.f;
        if (str != null) {
            return "https://image.tmdb.org/t/p/original".concat(str);
        }
        return null;
    }

    public final Double j() {
        return this.i;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbSeasonEpisode(id=", this.a, ", name=", this.b, ", overview=");
        cg5.w(this.d, this.c, ", seasonNumber=", ", episodeNumber=", sbS);
        fk2.u(this.e, ", stillPath=", this.f, ", airDate=", sbS);
        b3.v(this.h, this.g, ", runtime=", ", voteAverage=", sbS);
        sbS.append(this.i);
        sbS.append(", voteCount=");
        sbS.append(this.j);
        sbS.append(", episodeType=");
        return tb2.q(sbS, this.k, ")");
    }
}
