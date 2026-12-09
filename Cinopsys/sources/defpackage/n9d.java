package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n9d {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final boolean f;
    public final Integer g;
    public final boolean h;
    public final boolean i;
    public final Integer j;

    public n9d(String str, String str2, String str3, String str4, int i, boolean z, Integer num, boolean z2, boolean z3, Integer num2) {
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
        this.i = z3;
        this.j = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9d)) {
            return false;
        }
        n9d n9dVar = (n9d) obj;
        return e77.i(this.a, n9dVar.a) && e77.i(this.b, n9dVar.b) && e77.i(this.c, n9dVar.c) && e77.i(this.d, n9dVar.d) && this.e == n9dVar.e && this.f == n9dVar.f && e77.i(this.g, n9dVar.g) && this.h == n9dVar.h && this.i == n9dVar.i && e77.i(this.j, n9dVar.j);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iD = tb2.d(bjb.b(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31, this.f);
        Integer num = this.g;
        int iD2 = tb2.d(tb2.d((iD + (num == null ? 0 : num.hashCode())) * 31, 31, this.h), 31, this.i);
        Integer num2 = this.j;
        return iD2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ReplayedMediaItem(backendId=", this.a, ", title=", this.b, ", posterUrl=");
        tb2.A(sbT, this.c, ", fanartUrl=", this.d, ", plays=");
        bvc.y(sbT, this.e, ", isMovie=", this.f, ", tmdbId=");
        sbT.append(this.g);
        sbT.append(", isAnimeFilm=");
        sbT.append(this.h);
        sbT.append(", isAnime=");
        sbT.append(this.i);
        sbT.append(", totalMinutes=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ n9d(int i, int i2, Integer num, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3) {
        this(str, str2, str3, str4, i, z, num, z2, (i2 & 256) != 0 ? false : z3, (Integer) null);
    }
}
