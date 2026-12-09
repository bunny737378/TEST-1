package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vs9 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final int f;
    public final boolean g;
    public final Integer h;
    public final boolean i;
    public final boolean j;

    public vs9(int i, int i2, Integer num, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = i2;
        this.g = z;
        this.h = num;
        this.i = z2;
        this.j = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs9)) {
            return false;
        }
        vs9 vs9Var = (vs9) obj;
        return e77.i(this.a, vs9Var.a) && e77.i(this.b, vs9Var.b) && e77.i(this.c, vs9Var.c) && e77.i(this.d, vs9Var.d) && this.e == vs9Var.e && this.f == vs9Var.f && this.g == vs9Var.g && e77.i(this.h, vs9Var.h) && this.i == vs9Var.i && this.j == vs9Var.j;
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iD = tb2.d(bjb.b(this.f, bjb.b(this.e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31, this.g);
        Integer num = this.h;
        return Boolean.hashCode(this.j) + tb2.d((iD + (num != null ? num.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("MostPlayedHeroItem(backendId=", this.a, ", title=", this.b, ", fanartUrl=");
        tb2.A(sbT, this.c, ", posterUrl=", this.d, ", plays=");
        lra.B(sbT, this.e, ", totalMinutes=", this.f, ", isMovie=");
        sbT.append(this.g);
        sbT.append(", tmdbId=");
        sbT.append(this.h);
        sbT.append(", isAnimeFilm=");
        return lra.s(sbT, this.i, ", isAnime=", this.j, ")");
    }

    public /* synthetic */ vs9(String str, String str2, String str3, String str4, int i, int i2, Integer num, boolean z) {
        this(i, i2, num, str, str2, str3, str4, true, z, false);
    }
}
