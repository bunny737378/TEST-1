package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rrc {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final boolean f;
    public final Integer g;
    public final boolean h;

    public rrc(String str, String str2, String str3, String str4, int i, boolean z, Integer num, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = z;
        this.g = num;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rrc)) {
            return false;
        }
        rrc rrcVar = (rrc) obj;
        return e77.i(this.a, rrcVar.a) && e77.i(this.b, rrcVar.b) && e77.i(this.c, rrcVar.c) && e77.i(this.d, rrcVar.d) && this.e == rrcVar.e && this.f == rrcVar.f && e77.i(this.g, rrcVar.g) && this.h == rrcVar.h;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iD = tb2.d(bjb.b(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f);
        Integer num = this.g;
        return Boolean.hashCode(this.h) + ((iD + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("RatedMediaItem(backendId=", this.a, ", title=", this.b, ", posterUrl=");
        tb2.A(sbT, this.c, ", fanartUrl=", this.d, ", rating=");
        bvc.y(sbT, this.e, ", isMovie=", this.f, ", tmdbId=");
        sbT.append(this.g);
        sbT.append(", isAnimeFilm=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
