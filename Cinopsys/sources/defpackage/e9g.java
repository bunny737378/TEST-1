package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e9g {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final Integer e;
    public final String f;
    public final String g;
    public final Integer h;
    public final String i;

    public e9g(String str, String str2, boolean z, boolean z2, Integer num, String str3, String str4, Integer num2, String str5, int i) {
        str4 = (i & 64) != 0 ? null : str4;
        num2 = (i & 512) != 0 ? null : num2;
        str5 = (i & 1024) != 0 ? null : str5;
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = num;
        this.f = str3;
        this.g = str4;
        this.h = num2;
        this.i = str5;
    }

    public final String a() {
        return this.a + "_" + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e9g)) {
            return false;
        }
        e9g e9gVar = (e9g) obj;
        return e77.i(this.a, e9gVar.a) && e77.i(this.b, e9gVar.b) && this.c == e9gVar.c && this.d == e9gVar.d && e77.i(this.e, e9gVar.e) && e77.i(this.f, e9gVar.f) && e77.i(this.g, e9gVar.g) && e77.i(this.h, e9gVar.h) && e77.i(this.i, e9gVar.i);
    }

    public final int hashCode() {
        int iD = tb2.d(tb2.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        Integer num = this.e;
        int iHashCode = (iD + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 29791;
        Integer num2 = this.h;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.i;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("StatsPoster(backendId=", this.a, ", title=", this.b, ", isMovie=");
        ee6.t(sbT, this.c, ", isAnimeFilm=", this.d, ", tmdbId=");
        fk2.v(this.e, ", posterUrl=", this.f, ", fanartUrl=", sbT);
        b3.v(this.h, this.g, ", chip=null, rank=null, rating=", ", description=", sbT);
        return tb2.q(sbT, this.i, ")");
    }
}
