package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e0d {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final Integer g;
    public final boolean h;

    public e0d(String str, String str2, String str3, String str4, String str5, boolean z, Integer num, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = num;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0d)) {
            return false;
        }
        e0d e0dVar = (e0d) obj;
        return e77.i(this.a, e0dVar.a) && e77.i(this.b, e0dVar.b) && e77.i(this.c, e0dVar.c) && e77.i(this.d, e0dVar.d) && e77.i(this.e, e0dVar.e) && this.f == e0dVar.f && e77.i(this.g, e0dVar.g) && this.h == e0dVar.h;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iD = tb2.d((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f);
        Integer num = this.g;
        return Boolean.hashCode(this.h) + ((iD + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("RecentlyWatchedItem(backendId=", this.a, ", title=", this.b, ", posterUrl=");
        tb2.A(sbT, this.c, ", fanartUrl=", this.d, ", watchedAt=");
        bvc.x(this.e, ", isMovie=", ", tmdbId=", sbT, this.f);
        sbT.append(this.g);
        sbT.append(", isAnimeFilm=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }
}
