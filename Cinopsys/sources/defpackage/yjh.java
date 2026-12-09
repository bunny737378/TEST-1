package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yjh {
    public static final xjh Companion = new xjh();
    public static final zj7[] j = {null, null, null, null, null, null, null, null, e77.H(ip7.t, new sjh(3))};
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Double h;
    public final List i;

    public /* synthetic */ yjh(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, Double d, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, wjh.a.e());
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
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = d;
        }
        if ((i & 256) == 0) {
            this.i = mp4.q;
        } else {
            this.i = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yjh)) {
            return false;
        }
        yjh yjhVar = (yjh) obj;
        return this.a == yjhVar.a && e77.i(this.b, yjhVar.b) && e77.i(this.c, yjhVar.c) && e77.i(this.d, yjhVar.d) && e77.i(this.e, yjhVar.e) && e77.i(this.f, yjhVar.f) && e77.i(this.g, yjhVar.g) && e77.i(this.h, yjhVar.h) && e77.i(this.i, yjhVar.i);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d = this.h;
        return this.i.hashCode() + ((iHashCode7 + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("TmdbMovieResult(id=", this.a, ", title=", this.b, ", originalTitle=");
        tb2.A(sbS, this.c, ", overview=", this.d, ", posterPath=");
        tb2.A(sbS, this.e, ", backdropPath=", this.f, ", releaseDate=");
        fk2.z(sbS, this.g, ", voteAverage=", this.h, ", genreIds=");
        return ee6.i(")", sbS, this.i);
    }
}
