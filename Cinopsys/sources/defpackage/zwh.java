package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zwh {
    public static final ywh Companion = new ywh();
    public static final zj7[] s = {null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, e77.H(ip7.t, new wwh(0)), null};
    public final int a;
    public final int b;
    public final Integer c;
    public final String d;
    public final String e;
    public final yyh f;
    public final String g;
    public final Integer h;
    public final Double i;
    public final Integer j;
    public final Integer k;
    public final String l;
    public final String m;
    public final String n;
    public final Boolean o;
    public final Boolean p;
    public final List q;
    public final bzh r;

    public /* synthetic */ zwh(int i, int i2, int i3, Integer num, String str, String str2, yyh yyhVar, String str3, Integer num2, Double d, Integer num3, Integer num4, String str4, String str5, String str6, Boolean bool, Boolean bool2, List list, bzh bzhVar) {
        if (35 != (i & 35)) {
            n7b.c0(i, 35, xwh.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        this.f = yyhVar;
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str3;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num2;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = d;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = num3;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = num4;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str4;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str5;
        }
        if ((i & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str6;
        }
        if ((i & 16384) == 0) {
            this.o = null;
        } else {
            this.o = bool;
        }
        if ((32768 & i) == 0) {
            this.p = null;
        } else {
            this.p = bool2;
        }
        if ((65536 & i) == 0) {
            this.q = null;
        } else {
            this.q = list;
        }
        if ((i & 131072) == 0) {
            this.r = null;
        } else {
            this.r = bzhVar;
        }
    }

    public static zwh a(zwh zwhVar, String str, String str2, Integer num, bzh bzhVar, int i) {
        int i2 = zwhVar.a;
        int i3 = zwhVar.b;
        Integer num2 = zwhVar.c;
        String str3 = (i & 8) != 0 ? zwhVar.d : str;
        String str4 = zwhVar.e;
        String str5 = str3;
        yyh yyhVar = zwhVar.f;
        String str6 = (i & 64) != 0 ? zwhVar.g : str2;
        Integer num3 = zwhVar.h;
        String str7 = str6;
        Double d = zwhVar.i;
        Integer num4 = zwhVar.j;
        Integer num5 = (i & 1024) != 0 ? zwhVar.k : num;
        String str8 = zwhVar.l;
        Integer num6 = num5;
        String str9 = zwhVar.m;
        String str10 = zwhVar.n;
        Boolean bool = zwhVar.o;
        Boolean bool2 = zwhVar.p;
        List list = zwhVar.q;
        bzh bzhVar2 = (i & 131072) != 0 ? zwhVar.r : bzhVar;
        zwhVar.getClass();
        yyhVar.getClass();
        return new zwh(i2, i3, num2, str5, str4, yyhVar, str7, num3, d, num4, num6, str8, str9, str10, bool, bool2, list, bzhVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zwh)) {
            return false;
        }
        zwh zwhVar = (zwh) obj;
        return this.a == zwhVar.a && this.b == zwhVar.b && e77.i(this.c, zwhVar.c) && e77.i(this.d, zwhVar.d) && e77.i(this.e, zwhVar.e) && e77.i(this.f, zwhVar.f) && e77.i(this.g, zwhVar.g) && e77.i(this.h, zwhVar.h) && e77.i(this.i, zwhVar.i) && e77.i(this.j, zwhVar.j) && e77.i(this.k, zwhVar.k) && e77.i(this.l, zwhVar.l) && e77.i(this.m, zwhVar.m) && e77.i(this.n, zwhVar.n) && e77.i(this.o, zwhVar.o) && e77.i(this.p, zwhVar.p) && e77.i(this.q, zwhVar.q) && e77.i(this.r, zwhVar.r);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (this.f.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.h;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.i;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.o;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.p;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List list = this.q;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        bzh bzhVar = this.r;
        return iHashCode14 + (bzhVar != null ? bzhVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "TraktEpisode(season=", ", number=", ", numberAbs=");
        fk2.v(this.c, ", title=", this.d, ", originalTitle=", sbS);
        sbS.append(this.e);
        sbS.append(", ids=");
        sbS.append(this.f);
        sbS.append(", overview=");
        b3.v(this.h, this.g, ", runtime=", ", rating=", sbS);
        sbS.append(this.i);
        sbS.append(", votes=");
        sbS.append(this.j);
        sbS.append(", commentCount=");
        fk2.v(this.k, ", firstAired=", this.l, ", updatedAt=", sbS);
        tb2.A(sbS, this.m, ", episodeType=", this.n, ", afterCredits=");
        sbS.append(this.o);
        sbS.append(", duringCredits=");
        sbS.append(this.p);
        sbS.append(", availableTranslations=");
        sbS.append(this.q);
        sbS.append(", images=");
        sbS.append(this.r);
        sbS.append(")");
        return sbS.toString();
    }

    public zwh(int i, int i2, Integer num, String str, String str2, yyh yyhVar, String str3, Integer num2, Double d, Integer num3, Integer num4, String str4, String str5, String str6, Boolean bool, Boolean bool2, List list, bzh bzhVar) {
        yyhVar.getClass();
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = str;
        this.e = str2;
        this.f = yyhVar;
        this.g = str3;
        this.h = num2;
        this.i = d;
        this.j = num3;
        this.k = num4;
        this.l = str4;
        this.m = str5;
        this.n = str6;
        this.o = bool;
        this.p = bool2;
        this.q = list;
        this.r = bzhVar;
    }

    public /* synthetic */ zwh(int i, int i2, String str, yyh yyhVar, String str2, Integer num, Double d, Integer num2, String str3, String str4, bzh bzhVar, int i3) {
        this(i, i2, null, str, null, yyhVar, (i3 & 64) != 0 ? null : str2, num, (i3 & 256) != 0 ? null : d, (i3 & 512) != 0 ? null : num2, null, str3, null, (i3 & 8192) != 0 ? null : str4, null, null, null, (i3 & 131072) != 0 ? null : bzhVar);
    }
}
