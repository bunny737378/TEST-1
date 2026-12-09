package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cbb {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final boolean g;
    public final String h;
    public final Integer i;
    public final yyh j;

    public cbb(String str, int i, int i2, String str2, String str3, String str4, boolean z, String str5, Integer num, yyh yyhVar) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = z;
        this.h = str5;
        this.i = num;
        this.j = yyhVar;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.h;
    }

    public final int c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final String e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbb)) {
            return false;
        }
        cbb cbbVar = (cbb) obj;
        return e77.i(this.a, cbbVar.a) && this.b == cbbVar.b && this.c == cbbVar.c && e77.i(this.d, cbbVar.d) && e77.i(this.e, cbbVar.e) && e77.i(this.f, cbbVar.f) && this.g == cbbVar.g && e77.i(this.h, cbbVar.h) && e77.i(this.i, cbbVar.i) && e77.i(this.j, cbbVar.j);
    }

    public final Integer f() {
        return this.i;
    }

    public final boolean g() {
        return this.g;
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iD = tb2.d(bjb.e((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f), 31, this.g);
        String str3 = this.h;
        int iHashCode2 = (iD + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.i;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        yyh yyhVar = this.j;
        return iHashCode3 + (yyhVar != null ? yyhVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("PendingEpisodeWatch(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber=");
        fk2.u(this.c, ", episodeTitle=", this.d, ", firstAired=", sbN);
        tb2.A(sbN, this.e, ", showTitle=", this.f, ", isFromPagerSheet=");
        bjb.A(", posterUrl=", this.h, ", showTmdbId=", sbN, this.g);
        sbN.append(this.i);
        sbN.append(", ids=");
        sbN.append(this.j);
        sbN.append(")");
        return sbN.toString();
    }
}
