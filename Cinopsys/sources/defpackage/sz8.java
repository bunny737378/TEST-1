package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sz8 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final Integer e;
    public final Integer f;
    public final String g;
    public final String h;
    public final Integer i;
    public final Integer j;
    public final Integer k;
    public final Integer l;
    public final String m;

    public sz8(long j, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Integer num3, Integer num4, Integer num5, Integer num6, String str6, int i) {
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        num = (i & 16) != 0 ? null : num;
        Integer num7 = (i & 32) != 0 ? null : num2;
        String str7 = (i & 128) != 0 ? null : str5;
        Integer num8 = (i & 256) != 0 ? null : num3;
        Integer num9 = (i & 1024) != 0 ? null : num5;
        String str8 = (i & 4096) == 0 ? str6 : null;
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = num;
        this.f = num7;
        this.g = str4;
        this.h = str7;
        this.i = num8;
        this.j = num4;
        this.k = num9;
        this.l = num6;
        this.m = str8;
    }

    public final Integer a() {
        return this.f;
    }

    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public final Integer d() {
        return this.l;
    }

    public final Integer e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz8)) {
            return false;
        }
        sz8 sz8Var = (sz8) obj;
        return this.a == sz8Var.a && this.b.equals(sz8Var.b) && e77.i(this.c, sz8Var.c) && e77.i(this.d, sz8Var.d) && e77.i(this.e, sz8Var.e) && e77.i(this.f, sz8Var.f) && e77.i(this.g, sz8Var.g) && e77.i(this.h, sz8Var.h) && e77.i(this.i, sz8Var.i) && e77.i(this.j, sz8Var.j) && e77.i(this.k, sz8Var.k) && e77.i(this.l, sz8Var.l) && e77.i(this.m, sz8Var.m);
    }

    public final String f() {
        return this.d;
    }

    public final String g() {
        return this.h;
    }

    public final Integer h() {
        return this.k;
    }

    public final int hashCode() {
        int iE = bjb.e(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.e;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.i;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.j;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.k;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.l;
        int iHashCode10 = (iHashCode9 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str5 = this.m;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String i() {
        return this.m;
    }

    public final String j() {
        if (!o()) {
            String str = this.c;
            if (str != null) {
                return str;
            }
            return null;
        }
        return this.d + ":" + this.e + ":" + this.f;
    }

    public final String k() {
        return this.g;
    }

    public final Integer l() {
        return this.j;
    }

    public final String m() {
        return this.b;
    }

    public final Integer n() {
        return this.i;
    }

    public final boolean o() {
        return (this.d == null || this.e == null || this.f == null) ? false : true;
    }

    public final String toString() {
        StringBuilder sbJ = ee6.j(this.a, "PlayRow(playId=", ", watchedAt=", this.b);
        tb2.A(sbJ, ", movieBackendId=", this.c, ", showBackendId=", this.d);
        sbJ.append(", seasonNumber=");
        sbJ.append(this.e);
        sbJ.append(", episodeNumber=");
        sbJ.append(this.f);
        tb2.A(sbJ, ", title=", this.g, ", showTitle=", this.h);
        sbJ.append(", year=");
        sbJ.append(this.i);
        sbJ.append(", tmdbId=");
        sbJ.append(this.j);
        sbJ.append(", showTmdbId=");
        sbJ.append(this.k);
        sbJ.append(", runtime=");
        sbJ.append(this.l);
        return bjb.t(sbJ, ", stillUrl=", this.m, ")");
    }
}
