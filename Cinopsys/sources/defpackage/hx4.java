package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hx4 {
    public final String a;
    public final String b;
    public final int c;
    public final mx6 d;
    public final int e;
    public final String f;
    public final tdb g;
    public final tdb h;
    public final tdb i;
    public final tdb j;
    public final tdb k;
    public final String l;
    public final Integer m;
    public final Integer n;
    public final String o;

    /* JADX WARN: Illegal instructions before constructor call */
    public hx4(String str, String str2, int i, dvf dvfVar, String str3, String str4, Integer num, Integer num2, String str5, int i2) {
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        vdbVar.getClass();
        this(str, str2, i, dvfVar, 0, str3, vdbVar, vdbVar, vdbVar, vdbVar, vdbVar, (i2 & 2048) != 0 ? null : str4, num, (i2 & 8192) != 0 ? null : num2, (i2 & 16384) != 0 ? null : str5);
    }

    public static hx4 a(hx4 hx4Var, mx6 mx6Var, int i, tdb tdbVar, tdb tdbVar2, tdb tdbVar3, tdb tdbVar4, tdb tdbVar5, int i2) {
        String str = hx4Var.a;
        String str2 = hx4Var.b;
        int i3 = hx4Var.c;
        mx6 mx6Var2 = (i2 & 8) != 0 ? hx4Var.d : mx6Var;
        int i4 = (i2 & 16) != 0 ? hx4Var.e : i;
        String str3 = hx4Var.f;
        tdb tdbVar6 = (i2 & 64) != 0 ? hx4Var.g : tdbVar;
        tdb tdbVar7 = (i2 & 128) != 0 ? hx4Var.h : tdbVar2;
        tdb tdbVar8 = (i2 & 256) != 0 ? hx4Var.i : tdbVar3;
        tdb tdbVar9 = (i2 & 512) != 0 ? hx4Var.j : tdbVar4;
        tdb tdbVar10 = (i2 & 1024) != 0 ? hx4Var.k : tdbVar5;
        String str4 = hx4Var.l;
        Integer num = hx4Var.m;
        Integer num2 = hx4Var.n;
        String str5 = hx4Var.o;
        hx4Var.getClass();
        str.getClass();
        str2.getClass();
        mx6Var2.getClass();
        tdbVar6.getClass();
        tdbVar7.getClass();
        tdbVar8.getClass();
        tdbVar9.getClass();
        tdbVar10.getClass();
        return new hx4(str, str2, i3, mx6Var2, i4, str3, tdbVar6, tdbVar7, tdbVar8, tdbVar9, tdbVar10, str4, num, num2, str5);
    }

    public final mx6 b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx4)) {
            return false;
        }
        hx4 hx4Var = (hx4) obj;
        return e77.i(this.a, hx4Var.a) && e77.i(this.b, hx4Var.b) && this.c == hx4Var.c && e77.i(this.d, hx4Var.d) && this.e == hx4Var.e && e77.i(this.f, hx4Var.f) && e77.i(this.g, hx4Var.g) && e77.i(this.h, hx4Var.h) && e77.i(this.i, hx4Var.i) && e77.i(this.j, hx4Var.j) && e77.i(this.k, hx4Var.k) && e77.i(this.l, hx4Var.l) && e77.i(this.m, hx4Var.m) && e77.i(this.n, hx4Var.n) && e77.i(this.o, hx4Var.o);
    }

    public final int hashCode() {
        int iB = bjb.b(this.e, fk2.d(this.d, bjb.b(this.c, bjb.e(this.a.hashCode() * 31, 31, this.b), 31), 31), 31);
        String str = this.f;
        int iF = fk2.f(this.k, fk2.f(this.j, fk2.f(this.i, fk2.f(this.h, fk2.f(this.g, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31);
        String str2 = this.l;
        int iHashCode = (iF + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.m;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.n;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.o;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("EpisodeSheetState(showBackendId=", this.a, ", showTitle=", this.b, ", seasonNumber=");
        sbT.append(this.c);
        sbT.append(", episodes=");
        sbT.append(this.d);
        sbT.append(", initialEpisodeIndex=");
        fk2.u(this.e, ", posterUrl=", this.f, ", episodeUserRatings=", sbT);
        sbT.append(this.g);
        sbT.append(", episodeWatchedStatuses=");
        sbT.append(this.h);
        sbT.append(", episodeWatchedTimestamps=");
        sbT.append(this.i);
        sbT.append(", episodePlays=");
        sbT.append(this.j);
        sbT.append(", episodeNotes=");
        sbT.append(this.k);
        sbT.append(", showImdbId=");
        sbT.append(this.l);
        sbT.append(", showTmdbId=");
        fk2.y(sbT, this.m, ", showYear=", this.n, ", showEnglishTitle=");
        return tb2.q(sbT, this.o, ")");
    }

    public hx4(String str, String str2, int i, mx6 mx6Var, int i2, String str3, tdb tdbVar, tdb tdbVar2, tdb tdbVar3, tdb tdbVar4, tdb tdbVar5, String str4, Integer num, Integer num2, String str5) {
        str.getClass();
        str2.getClass();
        mx6Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = mx6Var;
        this.e = i2;
        this.f = str3;
        this.g = tdbVar;
        this.h = tdbVar2;
        this.i = tdbVar3;
        this.j = tdbVar4;
        this.k = tdbVar5;
        this.l = str4;
        this.m = num;
        this.n = num2;
        this.o = str5;
    }
}
