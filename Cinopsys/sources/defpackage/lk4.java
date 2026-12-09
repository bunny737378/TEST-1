package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class lk4 {
    public final String a;
    public final Integer b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final String i;
    public final ArrayList j;
    public final boolean k;
    public final Double l;
    public final Integer m;

    public lk4(String str, Integer num, String str2, Integer num2, String str3, String str4, String str5, int i, String str6, ArrayList arrayList, boolean z, Double d, Integer num3) {
        bjb.z(str, str2, str6);
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = num2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = i;
        this.i = str6;
        this.j = arrayList;
        this.k = z;
        this.l = d;
        this.m = num3;
    }

    public static lk4 a(lk4 lk4Var, Integer num, String str, Integer num2, String str2, ArrayList arrayList, boolean z, Double d, int i) {
        String str3 = lk4Var.a;
        Integer num3 = (i & 2) != 0 ? lk4Var.b : num;
        String str4 = (i & 4) != 0 ? lk4Var.c : str;
        Integer num4 = (i & 8) != 0 ? lk4Var.d : num2;
        String str5 = lk4Var.e;
        String str6 = (i & 32) != 0 ? lk4Var.f : str2;
        String str7 = lk4Var.g;
        int i2 = lk4Var.h;
        String str8 = lk4Var.i;
        ArrayList arrayList2 = (i & 512) != 0 ? lk4Var.j : arrayList;
        boolean z2 = (i & 1024) != 0 ? lk4Var.k : z;
        Double d2 = (i & 2048) != 0 ? lk4Var.l : d;
        Integer num5 = lk4Var.m;
        lk4Var.getClass();
        str3.getClass();
        str4.getClass();
        str8.getClass();
        return new lk4(str3, num3, str4, num4, str5, str6, str7, i2, str8, arrayList2, z2, d2, num5);
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final boolean d() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk4)) {
            return false;
        }
        lk4 lk4Var = (lk4) obj;
        return e77.i(this.a, lk4Var.a) && e77.i(this.b, lk4Var.b) && e77.i(this.c, lk4Var.c) && e77.i(this.d, lk4Var.d) && e77.i(this.e, lk4Var.e) && e77.i(this.f, lk4Var.f) && e77.i(this.g, lk4Var.g) && this.h == lk4Var.h && e77.i(this.i, lk4Var.i) && e77.i(this.j, lk4Var.j) && this.k == lk4Var.k && e77.i(this.l, lk4Var.l) && e77.i(this.m, lk4Var.m);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iE = bjb.e((iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.c);
        Integer num2 = this.d;
        int iHashCode2 = (iE + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iE2 = bjb.e(bjb.b(this.h, (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31, this.i);
        ArrayList arrayList = this.j;
        int iD = tb2.d((iE2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31, 31, this.k);
        Double d = this.l;
        int iHashCode5 = (iD + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.m;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("DroppedSeasonItem(showBackendId=", this.a, ", showTmdbId=", this.b, ", showTitle=");
        b3.v(this.d, this.c, ", showYear=", ", showNetwork=", sbO);
        tb2.A(sbO, this.e, ", showPosterUrl=", this.f, ", showFanartUrl=");
        cg5.w(this.h, this.g, ", seasonNumber=", ", hiddenAt=", sbO);
        sbO.append(this.i);
        sbO.append(", posterColors=");
        sbO.append(this.j);
        sbO.append(", isExtendedInfoLoaded=");
        sbO.append(this.k);
        sbO.append(", showRating=");
        sbO.append(this.l);
        sbO.append(", showUserRating=");
        return fk2.n(sbO, this.m, ")");
    }
}
