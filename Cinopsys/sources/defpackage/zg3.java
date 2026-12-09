package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zg3 {
    public final int a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final Double k;
    public final int l;
    public final long m;

    public zg3(int i, String str, int i2, String str2, String str3, String str4, String str5, String str6, String str7, int i3, Double d, int i4, long j, int i5) {
        str4 = (i5 & 64) != 0 ? null : str4;
        String str8 = (i5 & 128) != 0 ? null : str5;
        String str9 = (i5 & 256) != 0 ? null : str6;
        String str10 = (i5 & 512) != 0 ? null : str7;
        int i6 = (i5 & 1024) != 0 ? 0 : i3;
        Double d2 = (i5 & 2048) == 0 ? d : null;
        int i7 = (i5 & 4096) == 0 ? i4 : 0;
        str.getClass();
        str2.getClass();
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str8;
        this.h = str9;
        this.i = str10;
        this.j = i6;
        this.k = d2;
        this.l = i7;
        this.m = j;
    }

    public final String a() {
        return this.f;
    }

    public final String b() {
        return this.e;
    }

    public final String c() {
        return this.h;
    }

    public final int d() {
        return this.j;
    }

    public final int e() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zg3)) {
            return false;
        }
        zg3 zg3Var = (zg3) obj;
        return this.a == zg3Var.a && e77.i(this.b, zg3Var.b) && this.c == zg3Var.c && e77.i(this.d, zg3Var.d) && this.e.equals(zg3Var.e) && e77.i(this.f, zg3Var.f) && e77.i(this.g, zg3Var.g) && e77.i(this.h, zg3Var.h) && e77.i(this.i, zg3Var.i) && this.j == zg3Var.j && e77.i(this.k, zg3Var.k) && this.l == zg3Var.l && this.m == zg3Var.m;
    }

    public final String f() {
        return this.g;
    }

    public final String g() {
        return this.b;
    }

    public final int h() {
        return this.c;
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.e(bjb.b(this.c, bjb.e(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e);
        String str = this.f;
        int iHashCode = (iE + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        int iB = bjb.b(this.j, (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        Double d = this.k;
        return Long.hashCode(this.m) + bjb.b(this.l, (iB + (d != null ? d.hashCode() : 0)) * 31, 31);
    }

    public final String i() {
        return this.d;
    }

    public final Double j() {
        return this.k;
    }

    public final String k() {
        return this.i;
    }

    public final int l() {
        return this.a;
    }

    public final long m() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sbS = tb2.s("CreditEntity(id=0, tmdbId=", this.a, ", mediaType=", this.b, ", personId=");
        fk2.u(this.c, ", personName=", this.d, ", creditType=", sbS);
        tb2.A(sbS, this.e, ", character=", this.f, ", job=");
        tb2.A(sbS, this.g, ", department=", this.h, ", profilePath=");
        cg5.w(this.j, this.i, ", displayOrder=", ", popularity=", sbS);
        sbS.append(this.k);
        sbS.append(", gender=");
        sbS.append(this.l);
        sbS.append(", updatedAt=");
        return cg5.q(sbS, this.m, ")");
    }
}
