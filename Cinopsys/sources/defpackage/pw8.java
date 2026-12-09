package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pw8 {
    public static final ow8 Companion = new ow8();
    public static final zj7[] n = {null, null, null, null, null, null, null, e77.H(ip7.t, new cl8(18)), null, null, null, null, null};
    public final String a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public final String e;
    public final Integer f;
    public final zs8 g;
    public final List h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;

    public /* synthetic */ pw8(int i, String str, Integer num, Integer num2, Integer num3, String str2, Integer num4, zs8 zs8Var, List list, String str3, String str4, String str5, String str6, String str7) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = zs8Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = list;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str3;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = str4;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = str5;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = str6;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = str7;
        }
    }

    public final List a() {
        return this.h;
    }

    public final Integer b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pw8)) {
            return false;
        }
        pw8 pw8Var = (pw8) obj;
        return e77.i(this.a, pw8Var.a) && e77.i(this.b, pw8Var.b) && e77.i(this.c, pw8Var.c) && e77.i(this.d, pw8Var.d) && e77.i(this.e, pw8Var.e) && e77.i(this.f, pw8Var.f) && e77.i(this.g, pw8Var.g) && e77.i(this.h, pw8Var.h) && e77.i(this.i, pw8Var.i) && e77.i(this.j, pw8Var.j) && e77.i(this.k, pw8Var.k) && e77.i(this.l, pw8Var.l) && e77.i(this.m, pw8Var.m);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.d;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num4 = this.f;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        zs8 zs8Var = this.g;
        int iHashCode7 = (iHashCode6 + (zs8Var == null ? 0 : zs8Var.hashCode())) * 31;
        List list = this.h;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.i;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.l;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.m;
        return iHashCode12 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MdblistMediaInfo(released=", this.a, ", runtime=", this.b, ", score=");
        fk2.y(sbO, this.c, ", scoreAverage=", this.d, ", imdbid=");
        b3.v(this.f, this.e, ", traktid=", ", ids=", sbO);
        sbO.append(this.g);
        sbO.append(", ratings=");
        sbO.append(this.h);
        sbO.append(", status=");
        tb2.A(sbO, this.i, ", certification=", this.j, ", language=");
        tb2.A(sbO, this.k, ", poster=", this.l, ", backdrop=");
        return tb2.q(sbO, this.m, ")");
    }
}
