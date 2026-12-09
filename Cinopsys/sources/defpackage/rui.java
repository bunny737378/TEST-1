package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rui {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;
    public final String m;
    public final String n;
    public final boolean o;
    public final String p;

    public rui(long j, String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, boolean z3, String str11) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = z2;
        this.g = str4;
        this.h = str5;
        this.i = str6;
        this.j = str7;
        this.k = str8;
        this.l = num;
        this.m = str9;
        this.n = str10;
        this.o = z3;
        this.p = str11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rui)) {
            return false;
        }
        rui ruiVar = (rui) obj;
        return this.a == ruiVar.a && e77.i(this.b, ruiVar.b) && e77.i(this.c, ruiVar.c) && e77.i(this.d, ruiVar.d) && this.e == ruiVar.e && this.f == ruiVar.f && e77.i(this.g, ruiVar.g) && e77.i(this.h, ruiVar.h) && e77.i(this.i, ruiVar.i) && e77.i(this.j, ruiVar.j) && e77.i(this.k, ruiVar.k) && e77.i(this.l, ruiVar.l) && e77.i(this.m, ruiVar.m) && e77.i(this.n, ruiVar.n) && this.o == ruiVar.o && e77.i(this.p, ruiVar.p);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iD = tb2.d(tb2.d((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.e), 31, this.f);
        String str4 = this.g;
        int iHashCode4 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.i;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.k;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.l;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.m;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.n;
        int iD2 = tb2.d((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.o);
        String str11 = this.p;
        return iD2 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "UserProfileEntity(id=", ", userName=", this.b);
        tb2.A(sbJ, ", name=", this.c, ", slug=", this.d);
        sbJ.append(", isPrivate=");
        sbJ.append(this.e);
        sbJ.append(", isVip=");
        sbJ.append(this.f);
        tb2.A(sbJ, ", avatar=", this.g, ", coverImage=", this.h);
        tb2.A(sbJ, ", location=", this.i, ", about=", this.j);
        sbJ.append(", gender=");
        sbJ.append(this.k);
        sbJ.append(", age=");
        sbJ.append(this.l);
        tb2.A(sbJ, ", timezone=", this.m, ", dateFormat=", this.n);
        sbJ.append(", time24hr=");
        sbJ.append(this.o);
        sbJ.append(", joinedAt=");
        sbJ.append(this.p);
        sbJ.append(")");
        return sbJ.toString();
    }
}
