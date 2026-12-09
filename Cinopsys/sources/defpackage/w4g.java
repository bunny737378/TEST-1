package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w4g {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final boolean f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final Integer j;

    public w4g(String str, String str2, String str3, String str4, Integer num, boolean z, String str5, Integer num2, Integer num3, Integer num4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = num;
        this.f = z;
        this.g = str5;
        this.h = num2;
        this.i = num3;
        this.j = num4;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final Integer c() {
        return this.i;
    }

    public final String d() {
        return this.c;
    }

    public final Integer e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4g)) {
            return false;
        }
        w4g w4gVar = (w4g) obj;
        return e77.i(this.a, w4gVar.a) && e77.i(this.b, w4gVar.b) && e77.i(this.c, w4gVar.c) && e77.i(this.d, w4gVar.d) && e77.i(this.e, w4gVar.e) && this.f == w4gVar.f && e77.i(this.g, w4gVar.g) && e77.i(this.h, w4gVar.h) && e77.i(this.i, w4gVar.i) && e77.i(this.j, w4gVar.j);
    }

    public final Integer f() {
        return this.h;
    }

    public final String g() {
        return this.g;
    }

    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.e;
        int iD = tb2.d((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f);
        String str3 = this.g;
        int iHashCode3 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public final Integer i() {
        return this.j;
    }

    public final boolean j() {
        return this.f;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("StartedCheckIn(backendId=", this.a, ", title=", this.b, ", posterUrl=");
        tb2.A(sbT, this.c, ", backdropUrl=", this.d, ", runtime=");
        sbT.append(this.e);
        sbT.append(", isEpisode=");
        sbT.append(this.f);
        sbT.append(", showBackendId=");
        b3.v(this.h, this.g, ", seasonNumber=", ", episodeNumber=", sbT);
        return fk2.o(sbT, this.i, ", tmdbId=", this.j, ")");
    }

    public /* synthetic */ w4g(Integer num, Integer num2, String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, num, false, null, null, null, num2);
    }
}
