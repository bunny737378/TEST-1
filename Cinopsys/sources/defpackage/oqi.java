package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oqi {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final int f;
    public final String g;
    public final Integer h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;
    public final int m;
    public final long n;
    public final long o;
    public final Integer p;
    public final Integer q;
    public final String r;

    public oqi(String str, String str2, String str3, String str4, boolean z, int i, String str5, Integer num, String str6, String str7, String str8, boolean z2, int i2, long j, long j2, Integer num2, Integer num3, String str9) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str7.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
        this.f = i;
        this.g = str5;
        this.h = num;
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.l = z2;
        this.m = i2;
        this.n = j;
        this.o = j2;
        this.p = num2;
        this.q = num3;
        this.r = str9;
    }

    public static oqi a(oqi oqiVar, String str, Integer num, String str2, String str3, String str4, boolean z, Integer num2, Integer num3, int i) {
        String str5 = oqiVar.a;
        String str6 = oqiVar.b;
        String str7 = oqiVar.c;
        String str8 = oqiVar.d;
        boolean z2 = oqiVar.e;
        int i2 = oqiVar.f;
        String str9 = (i & 64) != 0 ? oqiVar.g : str;
        Integer num4 = (i & 128) != 0 ? oqiVar.h : num;
        String str10 = (i & 256) != 0 ? oqiVar.i : str2;
        String str11 = (i & 512) != 0 ? oqiVar.j : str3;
        String str12 = (i & 1024) != 0 ? oqiVar.k : str4;
        boolean z3 = (i & 2048) != 0 ? oqiVar.l : z;
        int i3 = oqiVar.m;
        String str13 = str9;
        Integer num5 = num4;
        String str14 = str10;
        String str15 = str11;
        String str16 = str12;
        boolean z4 = z3;
        long j = oqiVar.n;
        long j2 = oqiVar.o;
        Integer num6 = (i & 32768) != 0 ? oqiVar.p : num2;
        Integer num7 = (i & 65536) != 0 ? oqiVar.q : num3;
        String str17 = oqiVar.r;
        oqiVar.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str13.getClass();
        str15.getClass();
        return new oqi(str5, str6, str7, str8, z2, i2, str13, num5, str14, str15, str16, z4, i3, j, j2, num6, num7, str17);
    }

    public final int b() {
        return this.m;
    }

    public final long c() {
        return this.n;
    }

    public final String d() {
        return this.r;
    }

    public final String e() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oqi)) {
            return false;
        }
        oqi oqiVar = (oqi) obj;
        return e77.i(this.a, oqiVar.a) && e77.i(this.b, oqiVar.b) && e77.i(this.c, oqiVar.c) && e77.i(this.d, oqiVar.d) && this.e == oqiVar.e && this.f == oqiVar.f && e77.i(this.g, oqiVar.g) && e77.i(this.h, oqiVar.h) && e77.i(this.i, oqiVar.i) && e77.i(this.j, oqiVar.j) && e77.i(this.k, oqiVar.k) && this.l == oqiVar.l && this.m == oqiVar.m && this.n == oqiVar.n && this.o == oqiVar.o && e77.i(this.p, oqiVar.p) && e77.i(this.q, oqiVar.q) && e77.i(this.r, oqiVar.r);
    }

    public final String f() {
        return this.a;
    }

    public final String g() {
        return this.b;
    }

    public final long h() {
        return this.o;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.f, tb2.d(bjb.e(bjb.e(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31, this.g);
        Integer num = this.h;
        int iHashCode = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.i;
        int iE2 = bjb.e((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.j);
        String str2 = this.k;
        int iD = bjb.d(bjb.d(bjb.b(this.m, tb2.d((iE2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.l), 31), 31, this.n), 31, this.o);
        Integer num2 = this.p;
        int iHashCode2 = (iD + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.q;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.r;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String i() {
        return this.k;
    }

    public final Integer j() {
        return this.q;
    }

    public final boolean k() {
        return this.l;
    }

    public final Integer l() {
        return this.p;
    }

    public final String m() {
        return this.i;
    }

    public final String n() {
        return this.c;
    }

    public final String o() {
        return this.d;
    }

    public final String p() {
        return this.g;
    }

    public final int q() {
        return this.f;
    }

    public final Integer r() {
        return this.h;
    }

    public final boolean s() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("UnsyncedItemEntity(key=", this.a, ", kind=", this.b, ", reason=");
        tb2.A(sbT, this.c, ", source=", this.d, ", isMovie=");
        sbT.append(this.e);
        sbT.append(", tmdbId=");
        sbT.append(this.f);
        sbT.append(", title=");
        b3.v(this.h, this.g, ", year=", ", posterUrl=", sbT);
        tb2.A(sbT, this.i, ", intentJson=", this.j, ", overrideBackendId=");
        bvc.x(this.k, ", overrideIsAnime=", ", attempts=", sbT, this.l);
        sbT.append(this.m);
        sbT.append(", firstFailedAt=");
        sbT.append(this.n);
        bjb.B(sbT, ", lastFailedAt=", this.o, ", overrideSeason=");
        fk2.y(sbT, this.p, ", overrideEpisode=", this.q, ", heldBecause=");
        return tb2.q(sbT, this.r, ")");
    }
}
